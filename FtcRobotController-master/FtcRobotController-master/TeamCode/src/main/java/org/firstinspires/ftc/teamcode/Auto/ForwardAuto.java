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
import org.firstinspires.ftc.teamcode.Devices.InitScript;
import org.firstinspires.ftc.teamcode.Global;

@Autonomous
public class ForwardAuto extends LinearOpMode {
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
            //CRITICAL ERROR
            //Forward is backward, and vice versa. Same problem for teleop, but that was fixed by inverting controls on controller
            //It is clearly not a control error tho
            //Additional testing needed

            //Hunches I have on the error:
            //The motors are not plugged in properly and SUBBU is wrong
            //I reversd the wrong motors (:O) probably the reason
            //IMU forward and center of robot is set to the wrong side
            //But otherwise, hunch 2 is probably the problem
            robot.forward(0.8, 350);
            sleep(1000);
            robot.resetEncoder();
            telemetry.clearAll();
            telemetry.addData("Status", "Program Ended");
            telemetry.update();

        }
    }
}
