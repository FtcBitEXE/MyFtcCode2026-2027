package org.firstinspires.ftc.teamcode.TeleOp;
import static org.firstinspires.ftc.robotcore.external.BlocksOpModeCompanion.gamepad1;
import static org.firstinspires.ftc.robotcore.external.BlocksOpModeCompanion.gamepad2;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import org.firstinspires.ftc.teamcode.Devices.DriveTrain;
import org.firstinspires.ftc.teamcode.Global;

@TeleOp
public class CByteTeleOp1 extends LinearOpMode {
    private static DriveTrain robot;
    private static Global global;
    public void runOpMode(){
        robot.motorInit(hardwareMap);
        //robot.checkHardwareMap(hardwareMap);
        waitForStart();
        while (opModeIsActive()){
            robot.driveTeleOp(-gamepad1.right_stick_y, gamepad1.right_stick_x, gamepad1.left_stick_x, gamepad1.right_trigger, gamepad1.left_trigger, gamepad1.right_bumper, gamepad2.right_bumper, gamepad2.left_bumper, gamepad2.right_trigger, gamepad2.left_trigger);
            telemetry.addData("Fleft", global.Fleft.getCurrentPosition());
            telemetry.addData("Fright", global.Fright.getCurrentPosition());
            telemetry.addData("Bleft", global.Bleft.getCurrentPosition());
            telemetry.addData("Bright", global.Bright.getCurrentPosition());
            telemetry.addData("Intake", global.Intake.getPower());
            telemetry.update();
        }
    }
}