package org.firstinspires.ftc.teamcode.Devices;

import static org.firstinspires.ftc.robotcore.external.BlocksOpModeCompanion.gamepad1;
import static org.firstinspires.ftc.robotcore.external.BlocksOpModeCompanion.gamepad2;
import static org.firstinspires.ftc.robotcore.external.BlocksOpModeCompanion.telemetry;

import com.qualcomm.hardware.limelightvision.LLResult;
import com.qualcomm.hardware.limelightvision.LLResultTypes;

import org.firstinspires.ftc.robotcore.external.navigation.Pose3D;
import org.firstinspires.ftc.teamcode.Global;

public class TeleOpScript {

    private static Global global;
    private static LimeLightScript limelight;

    public static void simpleDriveTeleOp(double y, double x, double rx){
        //Exists solely for testing purposes.
        global.Fleft.setPower(y + x + rx);
        global.Fright.setPower(y - x - rx);
        global.Bleft.setPower(y - x + rx);
        global.Bright.setPower(y + x - rx);
    }

    public static void driveTeleOp(double y, double  x, double rx, float rt1, float lt1, boolean rb1, boolean rb2, boolean lb2, float rt2, float lt2, boolean b2) {
        global.Fleft.setPower(y + x + rx);
        global.Fright.setPower(y - x - rx);
        global.Bleft.setPower(y - x + rx);
        global.Bright.setPower(y + x - rx);


        //YESSSSSSS LES GOOOOO BROOOOOO
        if (rt1 > 0.2) {
            global.Intake.setPower(0.85);// INTAKE IN
        } else if (lt1 > 0.2) {
            global.Intake.setPower(-0.85);// INTAKE OUT. Outtake?
        } else if (rt2 > 0.2){
            global.Intake.setPower(0.85);
        } else if (lt2 > 0.2){
            global.Intake.setPower(-0.85);
        }
/*
        if (gamepad2.right_trigger > 0.2) {
            global.Transfer.setPower(0.5); // TRANSFER IN
        } else if (gamepad2.left_trigger > 0.2) {
            global.Transfer.setPower(-0.75); // TRANSFER OUT. Ounsfer...? Ounsfer.
        } else {
            global.Transfer.setPower(0);
        }*/

        if (rb1 && !global.lastFlower) {
            global.flowerOn = !global.flowerOn; // Flip the state (true -> false or false -> true)
        }
        global.lastFlower = lb2; // Update the previous state for the next loop

        if (global.flowerOn) {
            global.Rflower.setPosition(0.6);//Flower thingymajigy down
            global.Lflower.setPosition(0.6);
        } else {
            global.Rflower.setPosition(0);//Flower thingymajigy up
            global.Lflower.setPosition(0);
        }

        if (rb2 && !global.lastLaunch) {
            global.launcherOn = !global.launcherOn; // Flip the state (true -> false or false -> true)
        }
        global.lastLaunch = rb2; // Update the previous state for the next loop
        // Set motor power based on the toggle state
        if (global.launcherOn) {
            global.Launch1.setVelocity(1050);
            global.Launch2.setVelocity(1050);
        } else {
            global.Launch1.setVelocity(0);
            global.Launch2.setVelocity(0);
        }

        if (lb2 && !global.lastGate) {
            global.gateOn = !global.gateOn; // Flip the state (true -> false or false -> true)
        }
        global.lastGate= lb2; // Update the previous state for the next loop
        // Set motor power based on the toggle state
        if (global.gateOn) {
            global.Gate.setPosition(0.15);
        } else {
            global.Gate.setPosition(0);
        }


    }

    public static void driveTeleOpLimelight(double y, double  x, double rx, float rt1, float lt1, boolean rb1, boolean rb2, boolean lb2, float rt2, float lt2, boolean b2) {
        global.Fleft.setPower(y + x + rx);
        global.Fright.setPower(y - x - rx);
        global.Bleft.setPower(y - x + rx);
        global.Bright.setPower(y + x - rx);


        //YESSSSSSS LES GOOOOO BROOOOOO
        if (rt1 > 0.2) {
            global.Intake.setPower(0.85);// INTAKE IN
        } else if (lt1 > 0.2) {
            global.Intake.setPower(-0.85);// INTAKE OUT. Outtake?
        } else if (rt2 > 0.2){
            global.Intake.setPower(0.85);
        } else if (lt2 > 0.2){
            global.Intake.setPower(-0.85);
        }
/*
        if (gamepad2.right_trigger > 0.2) {
            global.Transfer.setPower(0.5); // TRANSFER IN
        } else if (gamepad2.left_trigger > 0.2) {
            global.Transfer.setPower(-0.75); // TRANSFER OUT. Ounsfer...? Ounsfer.
        } else {
            global.Transfer.setPower(0);
        }*/

        if (rb1 && !global.lastFlower) {
            global.flowerOn = !global.flowerOn; // Flip the state (true -> false or false -> true)
        }
        global.lastFlower = lb2; // Update the previous state for the next loop

        if (global.flowerOn) {
            global.Rflower.setPosition(0.6);//Flower thingymajigy down
            global.Lflower.setPosition(0.6);
        } else {
            global.Rflower.setPosition(0);//Flower thingymajigy up
            global.Lflower.setPosition(0);
        }

        if (rb2 && !global.lastLaunch) {
            global.launcherOn = !global.launcherOn; // Flip the state (true -> false or false -> true)
        }
        global.lastLaunch = rb2; // Update the previous state for the next loop
        // Set motor power based on the toggle state
        if (global.launcherOn) {
            global.Launch1.setVelocity(1050);
            global.Launch2.setVelocity(1050);
        } else {
            global.Launch1.setVelocity(0);
            global.Launch2.setVelocity(0);
        }

        if (lb2 && !global.lastGate) {
            global.gateOn = !global.gateOn; // Flip the state (true -> false or false -> true)
        }
        global.lastGate= lb2; // Update the previous state for the next loop
        // Set motor power based on the toggle state
        if (global.gateOn) {
            global.Gate.setPosition(0.15);
        } else {
            global.Gate.setPosition(0);
        }

        double dt = global.loopTimer.seconds();
        global.loopTimer.reset();

        // LIMELIGHT READ
        boolean llValid = false;
        double tx = 0, ty = 0;
        double rawDistanceMeters = -1;
        double distanceInches = -1;
        int tagId = -1;

        if (global.limelightEnabled) {
            LLResult result = global.limelight.getLatestResult();
            if (result != null && result.isValid()) {
                LLResultTypes.FiducialResult best = limelight.getBestTag(result, global.lockedTagId);

                if (best != null) {
                    tagId = best.getFiducialId();
                    global.lockedTagId = tagId;

                    tx = best.getTargetXDegrees();
                    ty = best.getTargetYDegrees();

                    // Use full 3D distance from robot pose in target space.
                    // This is much more reliable than only using .y.
                    Pose3D robotPoseTargetSpace = best.getRobotPoseTargetSpace();
                    if (robotPoseTargetSpace != null) {
                        double px = robotPoseTargetSpace.getPosition().x;
                        double py = robotPoseTargetSpace.getPosition().y;
                        double pz = robotPoseTargetSpace.getPosition().z;

                        rawDistanceMeters = Math.sqrt(px * px + py * py + pz * pz);
                    }

                    llValid = true;
                } else {
                    // Fallback to overall target data if no fiducial array
                    tx = result.getTx();
                    ty = result.getTy();
                    llValid = true;
                }
            }
        }

        if (!llValid) {
            global.lockedTagId = -1;
        }

        if (llValid && rawDistanceMeters > 0) {
            limelight.updateDistanceFilter(rawDistanceMeters, dt, tagId);
            distanceInches = global.filteredDistanceMeters * 39.3701;
        } else {
            // Keep last distance briefly, then reset so stale data does not linger.
            if (global.distanceTimer.seconds() > global.DISTANCE_TIMEOUT_SEC) {
                limelight.resetDistanceFilter();
            }

            distanceInches = global.filteredDistanceMeters > 0
                    ? global.filteredDistanceMeters * 39.3701
                    : -1;
        }

        //if (autoAlign && llValid) {
        //    rot = calculateAutoAlignTurn(tx, dt);
        //} else if (autoAlign && !llValid) {
        //    rot = 0;
        //}

        // LIMELIGHT TOGGLE
        if (gamepad2.b && !global.last2B) {
            global.limelightEnabled = !global.limelightEnabled;

            if (global. limelightEnabled) {
                global.limelight.start();
                global.limelight.pipelineSwitch(0);
            } else {
                global.limelight.stop();
                global.autoAlign = false;
                global.lockedTagId = -1;
                limelight.resetDistanceFilter();
            }
        }
        global.last2B = gamepad2.b;

        // AUTO-ALIGN TOGGLE
        if (gamepad2.a && !global.last2A) {
            global.autoAlign = !global.autoAlign;
            if (!global.autoAlign) global.lastTxError = 0;
        }
        global.last2A = gamepad2.a;

        // TELEMETRY
        telemetry.addData("Limelight", global.limelightEnabled ? "ON" : "OFF");
        telemetry.addData("Auto Align", global.autoAlign ? "ON" : "OFF");
        telemetry.addData("LL Valid", llValid);
        telemetry.addData("Locked Tag ID", global.lockedTagId);
        telemetry.addData("Tag ID", tagId);
        telemetry.addData("tx (deg)", "%.2f", tx);
        telemetry.addData("ty (deg)", "%.2f", ty);

        telemetry.addData("Raw Dist (m)", rawDistanceMeters > 0
                ? String.format("%.3f", rawDistanceMeters)
                : "---");

        telemetry.addData("Filtered Dist (m)", global.filteredDistanceMeters > 0
                ? String.format("%.3f", global.filteredDistanceMeters)
                : "---");

        telemetry.addData("Filtered Dist (in)", distanceInches > 0
                ? String.format("%.2f", distanceInches)
                : "---");
    }
}
