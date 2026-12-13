package org.firstinspires.ftc.teamcode.KrishTestCode;
import com.qualcomm.hardware.limelightvision.Limelight3A;
import com.qualcomm.robotcore.eventloop.opmode.Disabled;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;

import org.firstinspires.ftc.teamcode.Devices.AutoScript;
import org.firstinspires.ftc.teamcode.Devices.TeleOpScript;
import org.firstinspires.ftc.teamcode.Global;
@Disabled
public class testDrivetrain extends LinearOpMode {
    private static AutoScript robot;
    private static Global global;
    private static TeleOpScript teleop;
    public void runOpMode(){
        //robot.motorInit(hardwareMap);
        global.limelight = hardwareMap.get(Limelight3A.class, "limelight");
        if (global.limelight == null) {
            throw new NullPointerException("Limelight named 'limelight' not found in hardwareMap");
        }
        waitForStart();
        while (opModeIsActive()){
            teleop.driveTeleOpLimelight(-gamepad1.right_stick_y, gamepad1.right_stick_x, gamepad1.left_stick_x, gamepad1.right_trigger, gamepad1.left_trigger, gamepad1.right_bumper, gamepad2.right_bumper, gamepad2.left_bumper, gamepad2.right_trigger, gamepad2.left_trigger, gamepad2.b);
            telemetry.addData("Fleft", global.Fleft.getCurrentPosition());
            telemetry.addData("Fright", global.Fright.getCurrentPosition());
            telemetry.addData("Bleft", global.Bleft.getCurrentPosition());
            telemetry.addData("Bright", global.Bright.getCurrentPosition());
            telemetry.update();
        }
    }
}