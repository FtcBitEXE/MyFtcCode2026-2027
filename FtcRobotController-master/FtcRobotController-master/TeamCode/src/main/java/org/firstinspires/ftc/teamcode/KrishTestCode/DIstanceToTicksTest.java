//
//      |---|  /---/  |---====--\  |----------|   /---------|  |---|   |---|         |---====--\        /--------\           /------\
//      |   | /   /   |   |  |  |  |---    ---|  |          /  |   |   |   |         |   |  |  |       /-----     \         / ,----, \
//      |   |/   /    |   '--'  /      |  |      |    -----    |   |---|   |         |   '--'  /           _/    _/        |  |    |  |
//      |       |     |       \        |  |       \        \   |           |         |       \          _/    _/           |  |    |  |
//      |   |\   \    |   |\   \       |  |        -----    |  |   |---|   |         |   |\   \        /   _/              |  |    |  |
//      |   | \   \   |   | \   \  |---    ---|  /          |  |   |   |   |  |---|  |   | \   \       |   -------|  |---|  \ '----' /
//      |---|  \---\  |---|  \---\ |----------|  |---------/   |---|   |---|  |---|  |---|  \---\      |----------|  |---|   \------/
//      FTC Season 2 (for me) :) :) :)
package org.firstinspires.ftc.teamcode.KrishTestCode;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;

import org.firstinspires.ftc.teamcode.Devices.AutoScript;
import org.firstinspires.ftc.teamcode.Devices.InitScript;
import org.firstinspires.ftc.teamcode.Global;

@Autonomous
public class DIstanceToTicksTest extends LinearOpMode {
    private static AutoScript auto;
    private static Global global;
    private static InitScript init;
    public void runOpMode(){
        global.Fleft = hardwareMap.get(DcMotorEx.class, "Fleft");
        global.Fright = hardwareMap.get(DcMotorEx.class, "Fright");
        global.Bleft = hardwareMap.get(DcMotorEx.class, "Bleft");
        global.Bright = hardwareMap.get(DcMotorEx.class, "Bright");
        global.Fleft.setDirection(DcMotorEx.Direction.REVERSE);
        global.Bleft.setDirection(DcMotorEx.Direction.REVERSE);
        for (DcMotorEx m : new DcMotorEx[]{global.Fleft, global.Fright, global.Bleft, global.Bright}) {
            m.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
            m.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
            m.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        }
        telemetry.addData("Status", "Initialized");
        telemetry.update();
        waitForStart();
        if (opModeIsActive()) {
            telemetry.clearAll();
            telemetry.addData("Status", "Program Running");
            telemetry.update();

            auto.resetEncoder();
            auto.forwardDtoT(0.3, 48);
            sleep(5000);
            auto.resetEncoder();
            telemetry.clearAll();
            telemetry.addData("Status", "Program Ended");
            telemetry.update();

        }
    }
}
