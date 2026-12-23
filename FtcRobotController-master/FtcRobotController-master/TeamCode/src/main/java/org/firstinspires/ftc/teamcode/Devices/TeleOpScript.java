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
}
