package org.firstinspires.ftc.teamcode.testbot;

import com.qualcomm.hardware.limelightvision.LLResult;
import com.qualcomm.hardware.limelightvision.LLResultTypes;
import com.qualcomm.hardware.limelightvision.Limelight3A;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.util.ElapsedTime;
import org.firstinspires.ftc.robotcore.external.navigation.Pose3D;

import java.util.List;

@TeleOp(name = "LimeTeleOp4", group = "Linear OpMode")
public class LimeTeleOp4 extends LinearOpMode {

    // Limelight
    Limelight3A limelight;

    // Variables
    double speedMultiplier = 0.75;

    // Launcher
    double LAUNCH_POWER = 1.0;
    boolean launcherOn = false;

    // Limelight State
    boolean limelightEnabled = true;
    boolean autoAlign = false;

    // Limelight Auto-Align Tuning
    double TX_TARGET = 0.0;
    double TX_DEADBAND = 0.05;
    double AUTO_ALIGN_KP = 0.02;
    double AUTO_ALIGN_KD = 0.002;
    double AUTO_ALIGN_MAX_TURN = 0.35;
    double lastTxError = 0;

    // DISTANCE FILTERING (NEW & IMPROVED)
    // Use a moving average instead of a median.
    static final int DISTANCE_AVG_SIZE = 10; // Larger sample for more stability
    double[] distanceAvgBuffer = new double[DISTANCE_AVG_SIZE];
    int distanceAvgIndex = 0;
    int distanceAvgCount = 0;
    double filteredDistanceMeters = -1;

    // Outlier gate: if a new reading differs from the current average by more
    // than this amount, ignore it. This rejects sudden false readings.
    static final double MAX_DISTANCE_JUMP_METERS = 0.3; // ~12 inches

    // Keep the last distance for a short time if the tag is briefly lost.
    ElapsedTime distanceTimer = new ElapsedTime();
    static final double DISTANCE_TIMEOUT_SEC = 0.3;

    // Tag locking to prevent jumping between different tags in a cluster.
    int lockedTagId = -1;

    // Edge Detection
    boolean last2A = false;
    boolean last2B = false;
    boolean last2Y = false;

    ElapsedTime loopTimer = new ElapsedTime();

    @Override
    public void runOpMode() {
        /*
        // Hardware Mapping
        Fleft = hardwareMap.get(DcMotorEx.class, "Fleft");
        if (Fleft == null) {
            throw new NullPointerException("DcMotorEx named 'Fleft' not found in hardwareMap");
        }
        Fright = hardwareMap.get(DcMotorEx.class, "Fright");
        if (Fright == null) {
            throw new NullPointerException("DcMotorEx named 'Fright' not found in hardwareMap");
        }
        Bleft = hardwareMap.get(DcMotorEx.class, "Bleft");
        if (Bleft == null) {
            throw new NullPointerException("DcMotorEx named 'Bleft' not found in hardwareMap");
        }
        Bright = hardwareMap.get(DcMotorEx.class, "Bright");
        if (Bright == null) {
            throw new NullPointerException("DcMotorEx named 'Bright' not found in hardwareMap");
        }

        Intake = hardwareMap.get(DcMotorEx.class, "Intake");
        if (Intake == null) {
            throw new NullPointerException("DcMotorEx named 'Intake' not found in hardwareMap");
        }
        Top_Launch = hardwareMap.get(DcMotorEx.class, "Top_Launch");
        if (Top_Launch == null) {
            throw new NullPointerException("DcMotorEx named 'Top Launch' not found in hardwareMap");
        }
        Bottom_Launch = hardwareMap.get(DcMotorEx.class, "Bottom_Launch");
        if (Bottom_Launch == null) {
            throw new NullPointerException("DcMotorEx named 'Bottom_Launch' not found in hardwareMap");
        }

        LeftKicker = hardwareMap.get(Servo.class, "LK");
        if (LeftKicker == null) {
            throw new NullPointerException("Servo named 'LK' not found in hardwareMap");
        }
        RightKicker = hardwareMap.get(Servo.class, "RK");
        if (RightKicker == null) {
            throw new NullPointerException("Servo named 'RK' not found in hardwareMap");
        }
        */

        limelight = hardwareMap.get(Limelight3A.class, "limelight");
        if (limelight == null) {
            throw new NullPointerException("Limelight named 'limelight' not found in hardwareMap");
        }

        // Limelight Init
        limelight.setPollRateHz(100);
        limelight.pipelineSwitch(0);
        limelight.start();

        telemetry.addData("Status", "Initialized");
        telemetry.update();

        waitForStart();
        loopTimer.reset();
        distanceTimer.reset();

        while (opModeIsActive()) {
            double dt = loopTimer.seconds();
            loopTimer.reset();

            // LIMELIGHT READ
            boolean llValid = false;
            double tx = 0, ty = 0;
            double rawDistanceMeters = -1;
            double distanceInches = -1;
            double trueInches = distanceInches - 5;
            int tagId = -1;

            if (limelightEnabled) {
                LLResult result = limelight.getLatestResult();
                if (result != null && result.isValid()) {
                    LLResultTypes.FiducialResult best = getBestTag(result, lockedTagId);

                    if (best != null) {
                        tagId = best.getFiducialId();
                        lockedTagId = tagId;

                        tx = best.getTargetXDegrees();
                        ty = best.getTargetYDegrees();

                        // *** CRITICAL FIX: Use full 3D distance, not just Y. ***
                        Pose3D robotPoseTargetSpace = best.getRobotPoseTargetSpace();
                        if (robotPoseTargetSpace != null) {
                            double px = robotPoseTargetSpace.getPosition().x;
                            double py = robotPoseTargetSpace.getPosition().y;
                            double pz = robotPoseTargetSpace.getPosition().z;
                            // Euclidean distance is the true straight-line distance to the tag.
                            rawDistanceMeters = Math.sqrt(px * px + py * py + pz * pz);
                        }
                        llValid = true;
                    } else {
                        // Fallback if no fiducial array is present.
                        tx = result.getTx();
                        ty = result.getTy();
                        llValid = true;
                    }
                }
            }

            if (!llValid) {
                lockedTagId = -1;
            }

            // DISTANCE FILTERING
            if (llValid && rawDistanceMeters > 0) {
                updateDistanceFilter(rawDistanceMeters);
                distanceInches = filteredDistanceMeters * 39.3701;
            } else {
                // If the tag is lost, keep the last valid distance for a short time.
                if (distanceTimer.seconds() > DISTANCE_TIMEOUT_SEC) {
                    resetDistanceFilter();
                }
                distanceInches = filteredDistanceMeters > 0
                        ? filteredDistanceMeters * 39.3701
                        : -1;
            }

            // DRIVE & STRAFE
            double y = -gamepad1.right_stick_y;
            double x = gamepad1.right_stick_x;
            double rot = gamepad1.left_stick_x;

            if (autoAlign && llValid) {
                rot = calculateAutoAlignTurn(tx, dt);
            } else if (autoAlign && !llValid) {
                rot = 0;
            }

            double denominator = Math.max(Math.abs(y) + Math.abs(x) + Math.abs(rot), 1);
            //Fleft.setPower(((y + x + rot) / denominator) * speedMultiplier);
            //Fright.setPower(((y - x - rot) / denominator) * speedMultiplier);
            //Bleft.setPower(((y - x + rot) / denominator) * speedMultiplier);
            //Bright.setPower(((y + x - rot) / denominator) * speedMultiplier);

            // INTAKE
            if (gamepad1.right_trigger > 0.2) {
                //Intake.setPower(0.75);
            } else if (gamepad1.left_trigger > 0.2) {
                //Intake.setPower(-0.75);
            } else {
                //Intake.setPower(0);
            }

            // LIMELIGHT TOGGLE
            if (gamepad2.b && !last2B) {
                limelightEnabled = !limelightEnabled;
                if (limelightEnabled) {
                    limelight.start();
                    limelight.pipelineSwitch(0);
                } else {
                    limelight.stop();
                    autoAlign = false;
                    lockedTagId = -1;
                    resetDistanceFilter();
                }
            }
            last2B = gamepad2.b;

            // AUTO-ALIGN TOGGLE
            if (gamepad2.a && !last2A) {
                autoAlign = !autoAlign;
                if (!autoAlign) lastTxError = 0;
            }
            last2A = gamepad2.a;

            // LAUNCHER
            if (gamepad2.y && !last2Y) {
                launcherOn = !launcherOn;
            }
            last2Y = gamepad2.y;

            // TELEMETRY
            telemetry.addData("Limelight", limelightEnabled ? "ON" : "OFF");
            telemetry.addData("Auto Align", autoAlign ? "ON" : "OFF");
            telemetry.addData("LL Valid", llValid);
            telemetry.addData("Locked Tag ID", lockedTagId);
            telemetry.addData("Tag ID", tagId);
            telemetry.addData("tx (deg)", "%.2f", tx);
            telemetry.addData("ty (deg)", "%.2f", ty);
            telemetry.addData("Raw Dist (m)", rawDistanceMeters > 0
                    ? String.format("%.3f", rawDistanceMeters) : "---");
            telemetry.addData("Filtered Dist (m)", filteredDistanceMeters > 0
                    ? String.format("%.3f", filteredDistanceMeters) : "---");
            telemetry.addData("Filtered Dist (in)", distanceInches > 0
                    ? String.format("%.2f", distanceInches) : "---");
            telemetry.addData("Real Dist (in)", trueInches > 0
                    ? String.format("%.2f", trueInches) : "---");
            telemetry.update();
        }
    }

    // Selects the best AprilTag to target. Prefers the locked tag if still visible.
    private LLResultTypes.FiducialResult getBestTag(LLResult result, int lockedTagId) {
        List<LLResultTypes.FiducialResult> tags = result.getFiducialResults();
        if (tags == null || tags.isEmpty()) return null;

        // Keep the same tag when possible so distance does not jump between tags.
        if (lockedTagId != -1) {
            for (LLResultTypes.FiducialResult tag : tags) {
                if (tag.getFiducialId() == lockedTagId) {
                    return tag;
                }
            }
        }

        // Otherwise, pick the tag closest to the crosshair (tx = 0).
        LLResultTypes.FiducialResult best = null;
        double bestScore = Double.MAX_VALUE;
        for (LLResultTypes.FiducialResult tag : tags) {
            double txOffset = Math.abs(tag.getTargetXDegrees() - TX_TARGET);
            if (txOffset < bestScore) {
                bestScore = txOffset;
                best = tag;
            }
        }
        return best;
    }

    // MOVING AVERAGE WITH OUTLIER GATE
    private void updateDistanceFilter(double rawDistanceMeters) {
        distanceTimer.reset();

        // If we have a valid filtered value, check if the new raw value is a wild outlier.
        if (filteredDistanceMeters > 0 && Math.abs(rawDistanceMeters - filteredDistanceMeters) > MAX_DISTANCE_JUMP_METERS) {
            // This reading is too far from the average to be trusted.
            return;
        }

        // Add the raw value to the buffer.
        distanceAvgBuffer[distanceAvgIndex] = rawDistanceMeters;
        distanceAvgIndex = (distanceAvgIndex + 1) % DISTANCE_AVG_SIZE;
        if (distanceAvgCount < DISTANCE_AVG_SIZE) {
            distanceAvgCount++;
        }

        // Compute the average of the values currently in the buffer.
        double sum = 0;
        for (int i = 0; i < distanceAvgCount; i++) {
            sum += distanceAvgBuffer[i];
        }
        filteredDistanceMeters = sum / distanceAvgCount;
    }

    private void resetDistanceFilter() {
        distanceAvgCount = 0;
        distanceAvgIndex = 0;
        filteredDistanceMeters = -1;
        distanceTimer.reset();
    }

    // Calculates the turn power to center the AprilTag.
    private double calculateAutoAlignTurn(double tx, double dt) {
        double error = tx - TX_TARGET;

        if (Math.abs(error) < TX_DEADBAND) {
            lastTxError = error;
            return 0;
        }

        double derivative = (error - lastTxError) / Math.max(dt, 0.001);
        double turn = (AUTO_ALIGN_KP * error) + (AUTO_ALIGN_KD * derivative);

        turn = Math.max(-AUTO_ALIGN_MAX_TURN, Math.min(AUTO_ALIGN_MAX_TURN, turn));
        lastTxError = error;
        return turn;
    }

/*
    // KICKER
    private void handleKicker() {
        switch (kickerState) {
            case READY:
                if (gamepad2.right_trigger > 0.5) {
                    fireOneShot();
                } else {
                    LeftKicker.setPosition(KICK_READY_POS);
                    RightKicker.setPosition(KICK_READY_POS);
                }
                break;
            case BUMPING:
                if (kickerTimer.milliseconds() > BUMP_DURATION) {
                    kickerState = KickerState.READY;
                }
                break;
        }
    }
/*
    private void fireOneShot() {
        LeftKicker.setPosition(KICK_UP_POS);
        RightKicker.setPosition(KICK_UP_POS);
        kickerTimer.reset();
        kickerState = KickerState.BUMPING;
    }*/
}