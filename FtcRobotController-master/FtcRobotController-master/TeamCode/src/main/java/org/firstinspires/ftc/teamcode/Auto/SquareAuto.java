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
import com.qualcomm.robotcore.eventloop.opmode.Disabled;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import org.firstinspires.ftc.teamcode.Devices.AutoScript;
import org.firstinspires.ftc.teamcode.Devices.FlyWheelScript;
import org.firstinspires.ftc.teamcode.Devices.InitScript;
import org.firstinspires.ftc.teamcode.Devices.LimeLightScript;
import org.firstinspires.ftc.teamcode.Devices.MotorScript;
import org.firstinspires.ftc.teamcode.Devices.ServoScript;
import org.firstinspires.ftc.teamcode.Global;
@Disabled
public class SquareAuto extends LinearOpMode {
    private static AutoScript robot;
    private static Global global;
    private static LimeLightScript limelight;
    private static InitScript init;

    private static ServoScript servoScript;
    private static MotorScript motorScript;
    public void runOpMode(){
        init.motorInit(hardwareMap);
        telemetry.addData("Status", "Initialized");
        telemetry.update();
        waitForStart();
        global.imu.resetYaw();
        if (opModeIsActive()) {
            telemetry.clearAll();
            telemetry.addData("Status", "Program Running");
            telemetry.update();
            robot.forward(0.8, 350);
            robot.sleeep(750);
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
            robot.turn(0.8, -682);
            robot.sleeep(750);
            robot.strafe(1.0, -500);
            robot.sleeep(1000);
            global.Intake.setPower(0.8);
            robot.forward(0.7, 1400);
            robot.sleeep(2000);
            global.Intake.setPower(0);
            robot.forward(0.87, -1500);
            robot.sleeep(1500);
            robot.strafe(1.0, -150);
            robot.sleeep(500);
            robot.strafe(1.0, 500);
            robot.sleeep(1000);
            robot.turn(0.8, 682);
            robot.sleeep(750);
            limelight.wUintilLLscan(this, 35, 15); //unsure if work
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
            robot.strafe(1.0, -1300);
            robot.sleeep(1000);
            robot.forward(0.8, 2300);
            robot.sleeep(2000);
            robot.strafe(1.0, -300);
            robot.sleeep(1000);
            telemetry.clearAll();
            telemetry.addData("Status", "Program Ended");
            telemetry.update();

        }
    }
}
