package org.firstinspires.ftc.teamcode.testbot;

import com.qualcomm.hardware.limelightvision.LLResult;
import com.qualcomm.hardware.limelightvision.LLResultTypes;
import com.qualcomm.hardware.limelightvision.Limelight3A;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.util.ElapsedTime;

import java.util.List;

@TeleOp(name = "LimeTeleOp2", group = "Linear OpMode")
public class LimeTeleOp2 extends LinearOpMode {

    // Motors
    //DcMotorEx Fleft, Bleft, Fright, Bright;
    //DcMotorEx SpinDexer, Top_Launch, Bottom_Launch, Intake;

    // Servos
    //Servo LeftKicker, RightKicker;

    // Limelight
    Limelight3A limelight;

    // Variables
    double speedMultiplier = 0.75;

    // Launcher
    double LAUNCH_POWER = 1.0;
    boolean launcherOn = false;

    // Kicker
    double KICK_READY_POS = 0.25;
    double KICK_UP_POS = 0.5;
    double BUMP_DURATION = 150;
    enum KickerState { READY, BUMPING }
    KickerState kickerState = KickerState.READY;
    ElapsedTime kickerTimer = new ElapsedTime();

    // Spindexer (JUST GO WITH IT)
    double SPIN_POWER = 0.5;

    // Limelight State
    boolean limelightEnabled = true;
    boolean autoAlign = false;

    // Limelight Auto-Align Tuning
    double TX_TARGET = 0.0;           // Camera center offset (degrees)
    double TX_DEADBAND = 0.05;         // Acceptable error (degrees)
    double AUTO_ALIGN_KP = 0.02;      // Proportional gain
    double AUTO_ALIGN_KD = 0.002;     // Derivative gain
    double AUTO_ALIGN_MAX_TURN = 0.35; // Max rotation power
    double lastTxError = 0;

    // Distance Calculation Tuning
    double CAMERA_HEIGHT_IN = 0.0;   // Measure on robot
    double TAG_HEIGHT_IN = 48.0;      // AprilTag height from floor
    double CAMERA_PITCH_DEG = 0.0;    // Positive = camera tilted up

    // Edge Detection
    boolean last2A = false;
    boolean last2B = false;
    boolean last2Y = false;

    ElapsedTime loopTimer = new ElapsedTime();

    @Override
    public void runOpMode() {/*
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
        SpinDexer = hardwareMap.get(DcMotorEx.class, "SpinDexer");
        if (SpinDexer == null) {
            throw new NullPointerException("DcMotorEx named 'SpinDexer' not found in hardwareMap");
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

        // Motor Directions
        /*
        Fleft.setDirection(DcMotorSimple.Direction.REVERSE);
        Bleft.setDirection(DcMotorSimple.Direction.REVERSE);
        SpinDexer.setDirection(DcMotorSimple.Direction.REVERSE);
        Top_Launch.setDirection(DcMotorSimple.Direction.FORWARD);
        Bottom_Launch.setDirection(DcMotorSimple.Direction.REVERSE);

        LeftKicker.setDirection(Servo.Direction.FORWARD);
        RightKicker.setDirection(Servo.Direction.REVERSE);

        // Motor Modes
        SpinDexer.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        Top_Launch.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        Bottom_Launch.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
         */

        // Limelight Init
        limelight.setPollRateHz(100);
        limelight.pipelineSwitch(0);
        limelight.start();

        telemetry.addData("Status", "Initialized. Limelight Pipeline 0 (AprilTag)");
        telemetry.update();

        waitForStart();
        loopTimer.reset();

        while (opModeIsActive()) {
            double dt = loopTimer.seconds();
            loopTimer.reset();

            // LIMELIGHT READ
            boolean llValid = false;
            double tx = 0, ty = 0, distance = -1;
            int tagId = -1;

            if (limelightEnabled) {
                LLResult result = limelight.getLatestResult();
                if (result != null && result.isValid()) {
                    // Use the best AprilTag
                    LLResultTypes.FiducialResult best = getBestTag(result);
                    if (best != null) {
                        tx = best.getTargetXDegrees();
                        ty = best.getTargetYDegrees();
                        tagId = best.getFiducialId();
                    } else {
                        // Fallback to overall target data if no fiducial array
                        tx = result.getTx();
                        ty = result.getTy();
                    }
                    llValid = true;
                    distance = getDistanceInches(ty);
                }
            }

            // DRIVE & STRAFE
            double y = -gamepad1.right_stick_y;
            double x = gamepad1.right_stick_x;
            double rot = gamepad1.left_stick_x;

            if (autoAlign && llValid) {
                rot = calculateAutoAlignTurn(tx, dt);
            } else if (autoAlign && !llValid) {
                rot = 0; // Stop turning if no valid target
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

            if (gamepad1.dpad_up && limelightEnabled == true && TAG_HEIGHT_IN == 48) {
                TAG_HEIGHT_IN = 36;
            }
            if (gamepad1.dpad_up && limelightEnabled == true && TAG_HEIGHT_IN == 36) {
                TAG_HEIGHT_IN = 48;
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

            if (launcherOn) {
                //Top_Launch.setPower(LAUNCH_POWER);
                //Bottom_Launch.setPower(LAUNCH_POWER);
            } else {
                //Top_Launch.setPower(0);
                //Bottom_Launch.setPower(0);
            }

            // SPINDEXER
            double spinPower = 0;
            if (gamepad2.dpad_up) spinPower = SPIN_POWER;
            if (gamepad2.dpad_down) spinPower = -SPIN_POWER;
            //SpinDexer.setPower(spinPower);

            // KICKER
            //handleKicker();

            // TELEMETRY
            telemetry.addData("Limelight", limelightEnabled ? "ON" : "OFF");
            telemetry.addData("Auto Align", autoAlign ? "ON" : "OFF");
            telemetry.addData("LL Valid", llValid);
            telemetry.addData("Tag ID", tagId);
            telemetry.addData("tx (deg)", "%.2f", tx);
            telemetry.addData("ty (deg)", "%.2f", ty);
            telemetry.addData("Distance (in)", distance > 0 ? String.format("%.2f", distance) : "---");
            telemetry.addData("Launcher", launcherOn ? "ON" : "OFF");
            telemetry.addData("Launch Power", LAUNCH_POWER);
            telemetry.addData("Spin Power", spinPower);
            telemetry.update();
        }
    }

    // Selects the best AprilTag to target. Prefers tags closest to the crosshair and larger (closer) tags.
    private LLResultTypes.FiducialResult getBestTag(LLResult result) {
        List<LLResultTypes.FiducialResult> tags = result.getFiducialResults();
        if (tags == null || tags.isEmpty()) return null;

        LLResultTypes.FiducialResult best = null;
        double bestScore = Double.MAX_VALUE;

        for (LLResultTypes.FiducialResult tag : tags) {
            // Score is horizontal distance from target.
            double txOffset = Math.abs(tag.getTargetXDegrees() - TX_TARGET);
            double score = txOffset;
            if (score < bestScore) {
                bestScore = score;
                best = tag;
            }
        }
        return best;
    }

    // Calculates the turn power to center the AprilTag.
    // Uses a PD controller for smooth, accurate alignment.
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

    // Estimates distance to the AprilTag using camera geometry.
    // Update CAMERA_HEIGHT_IN, TAG_HEIGHT_IN, and CAMERA_PITCH_DEG for the robot.
    private double getDistanceInches(double ty) {
        double angleDeg = CAMERA_PITCH_DEG + ty;
        double heightDiff = TAG_HEIGHT_IN - CAMERA_HEIGHT_IN;

        if (Math.abs(angleDeg) < 0.1) return -1;
        if (Math.abs(heightDiff) < 0.1) return -1;

        double angleRad = Math.toRadians(angleDeg);
        double distance = heightDiff / Math.tan(angleRad);
        return Math.abs(distance);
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