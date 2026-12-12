//
//      |---|  /---/  |---====--\  |----------|   /---------|  |---|   |---|         |---====--\        /--------\           /------\
//      |   | /   /   |   |  |  |  |---    ---|  |          /  |   |   |   |         |   |  |  |       /-----     \         / ,----, \
//      |   |/   /    |   '--'  /      |  |      |    -----    |   |---|   |         |   '--'  /           _/    _/        |  |    |  |
//      |       |     |       \        |  |       \        \   |           |         |       \          _/    _/           |  |    |  |
//      |   |\   \    |   |\   \       |  |        -----    |  |   |---|   |         |   |\   \        /   _/              |  |    |  |
//      |   | \   \   |   | \   \  |---    ---|  /          |  |   |   |   |  |---|  |   | \   \       |   -------|  |---|  \ '----' /
//      |---|  \---\  |---|  \---\ |----------|  |---------/   |---|   |---|  |---|  |---|  \---\      |----------|  |---|   \------/
//      FTC Season 2 (for me) :) :) :)
package org.firstinspires.ftc.teamcode.Auto;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import org.firstinspires.ftc.teamcode.Devices.AutoScript;
import org.firstinspires.ftc.teamcode.Devices.FlyWheelScript;
import org.firstinspires.ftc.teamcode.Devices.InitScript;
import org.firstinspires.ftc.teamcode.Devices.MotorScript;
import org.firstinspires.ftc.teamcode.Devices.ServoScript;
import org.firstinspires.ftc.teamcode.Global;
@Autonomous
public class SquareAuto1 extends LinearOpMode {

    public static MotorScript motorScript;

    public static ServoScript servoScript;
    private static AutoScript robot;
    private static Global global;
    private static InitScript init;
    public void runOpMode(){
        init.motorInit(hardwareMap);
        telemetry.addData("Status", "Initialized");
        telemetry.update();
        waitForStart();
        if (opModeIsActive()) {
            telemetry.clearAll();
            telemetry.addData("Status", "Program Running");
            telemetry.update();

            servoScript.ServoTurnDegAuto(global.Gate, 0);
            FlyWheelScript.FlywheelInit(global.Launch1);
            FlyWheelScript.SingleFlywheelStart(global.Launch1, 0.55);
            servoScript.ServoTurnDegAuto(global.Gate, 0.15);
            sleep(3500);
            motorScript.ControlMotorPwrBasedAuto(global.Intake, 1);
            sleep(2000);
            //FlyWheelScript.SingleFlywheelStop(global.Launch1);
            motorScript.ControlMotorPwrBasedAuto(global.Intake, 0);
            servoScript.ServoTurnDegAuto(global.Gate, 0);

            /*
            robot.forward(0.8, 350);
            robot.sleeep(750);
            global.Launch1.setVelocity(1050);
            global.Launch2.setVelocity(1050);
            global.Gate.setPosition(0.15);
            sleep(6000);
            global.Launch1.setPower(0);
            global.Launch2.setPower(0);
            global.Gate.setPosition(0);
             */

            robot.forward(0.8, 350);
            sleep(750);
            robot.resetEncoder();
            robot.turn(0.8, 682);
            sleep(750);
            robot.resetEncoder();
            robot.forward(0.7, 1150);
            sleep(2000);
            robot.resetEncoder();
            robot.turn(0.8, -688);
            sleep(750);
            robot.resetEncoder();
            robot.forward(0.87, 2100);
            sleep(1500);
            robot.resetEncoder();
            robot.strafe(1.0, -625);
            sleep(2000);
            robot.resetEncoder();/*
            robot.strafe(1.0, 500);
            robot.sleeep(1000);
            robot.turn(0.8, 682);
            robot.sleeep(750);
            global.Launch1.setVelocity(1050);
            global.Launch2.setVelocity(1050);
            global.Gate.setPosition(0.15);
            sleep(2000);
            global.Launch1.setPower(0);
            global.Launch2.setPower(0);
            global.Gate.setPosition(0);
            robot.strafe(1.0, -1300);
            robot.sleeep(1000);
            robot.forward(0.8, 2300);
            robot.sleeep(2000);
            robot.strafe(1.0, -300);
            robot.sleeep(1000);*/
            telemetry.clearAll();
            telemetry.addData("Status", "Program Ended");
            telemetry.update();

        }
    }
}
