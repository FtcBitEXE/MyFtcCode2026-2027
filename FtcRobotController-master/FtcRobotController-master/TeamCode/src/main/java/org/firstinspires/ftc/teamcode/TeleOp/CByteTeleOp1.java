package org.firstinspires.ftc.teamcode.TeleOp;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import org.firstinspires.ftc.teamcode.Devices.DriveTrain;
import org.firstinspires.ftc.teamcode.Devices.FlyWheelScript;
import org.firstinspires.ftc.teamcode.Devices.MotorScript;
import org.firstinspires.ftc.teamcode.Devices.ServoScript;
import org.firstinspires.ftc.teamcode.Global;

@TeleOp
public class CByteTeleOp1 extends LinearOpMode {
    private static DriveTrain robot;

    private static MotorScript motorScript;

    private static FlyWheelScript flyWheelScript;
    private static Global global;

    public static ServoScript servoScript;





    public void runOpMode(){
        robot.motorInit(hardwareMap);
        //robot.checkHardwareMap(hardwareMap);
        waitForStart();
        while (opModeIsActive()){
            boolean bump1 = false;
            boolean bump2 = false;

            if (gamepad2.right_trigger >= 0.1) {
                bump1 = true;
            } else if (gamepad2.left_trigger >= 0.1) {
                bump2 = true;
            } else {
                bump1 = false;
                bump2 = false;
            }

            robot.driveTeleOp(-gamepad1.right_stick_y, gamepad1.right_stick_x, gamepad1.left_stick_x, gamepad1.right_trigger, gamepad1.left_trigger, gamepad1.right_bumper, gamepad2.right_bumper);
            motorScript.ControlMotorPwrBased(global.Intake, 1, gamepad2.left_bumper);
            motorScript.ControlMotorPwrBased(global.Intake, 1, bump2);
            flyWheelScript.SingleFlywheelTeleOp(global.Launch1, 1,  bump1);
            ServoScript.ServoTurnDegTeleOp(global.Rflower, 90, gamepad2.right_bumper);
            ServoScript.ServoTurnDegTeleOp(global.Lflower, 90, gamepad2.right_bumper);
            telemetry.addData("Fleft", global.Fleft.getCurrentPosition());
            telemetry.addData("Fright", global.Fright.getCurrentPosition());
            telemetry.addData("Bleft", global.Bleft.getCurrentPosition());
            telemetry.addData("Bright", global.Bright.getCurrentPosition());
            telemetry.addData("Intake", global.Intake.getPower());
            telemetry.update();
        }
    }
}