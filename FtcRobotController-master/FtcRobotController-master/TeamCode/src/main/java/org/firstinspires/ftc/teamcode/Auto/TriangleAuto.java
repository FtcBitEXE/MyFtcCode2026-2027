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
import org.firstinspires.ftc.teamcode.Devices.LimeLightScript;
import org.firstinspires.ftc.teamcode.Devices.MotorScript;
import org.firstinspires.ftc.teamcode.Devices.ServoScript;
import org.firstinspires.ftc.teamcode.Global;

@Autonomous
public class TriangleAuto extends LinearOpMode {

    public static MotorScript motorScript;
    public static ServoScript servoScript;
    private static AutoScript auto;
    private static Global global;
    private static InitScript init;
    private static LimeLightScript ll;
    public void runOpMode(){
        init.motorInit(hardwareMap);
        telemetry.addData("Status", "Initialized");
        telemetry.update();
        waitForStart();
        if (opModeIsActive()) {
            telemetry.clearAll();
            telemetry.addData("Status", "Program Running");
            telemetry.update();

            ll.wUintilLLscan(this, 31, 15);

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

            auto.forward(0.8, 350);
            sleep(750);
            auto.resetEncoder();
            auto.turn(0.8, -682);
            sleep(750);
            auto.resetEncoder();
            auto.forward(0.7, 1150);
            sleep(2000);
            auto.resetEncoder();
            /*auto.turn(0.8, -688);
            sleep(750);
            auto.resetEncoder();
            auto.forward(0.87, 2100);
            sleep(1500);
            auto.resetEncoder();
            auto.strafe(1.0, -625);
            sleep(2000);
            auto.resetEncoder();*/
            telemetry.clearAll();
            telemetry.addData("Status", "Program Ended");
            telemetry.update();

        }
    }
}
