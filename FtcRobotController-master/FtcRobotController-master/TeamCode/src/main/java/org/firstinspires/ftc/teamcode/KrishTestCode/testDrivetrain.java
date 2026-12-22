package org.firstinspires.ftc.teamcode.KrishTestCode;
import com.qualcomm.hardware.limelightvision.Limelight3A;
import com.qualcomm.robotcore.eventloop.opmode.Disabled;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;

import org.firstinspires.ftc.teamcode.Devices.AutoScript;
import org.firstinspires.ftc.teamcode.Devices.TeleOpScript;
import org.firstinspires.ftc.teamcode.Global;
@TeleOp
public class testDrivetrain extends LinearOpMode {
    private static AutoScript auto;
    private static Global global;
    private static TeleOpScript teleop;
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
        waitForStart();
        while (opModeIsActive()){
            teleop.simpleDriveTeleOp(-gamepad1.right_stick_y, gamepad1.right_stick_x, gamepad1.left_stick_x);
            telemetry.addData("Fleft", auto.ticksToInches(global.Fleft.getCurrentPosition()));
            telemetry.addData("Fright", auto.ticksToInches(global.Fright.getCurrentPosition()));
            telemetry.addData("Bleft", auto.ticksToInches(global.Bleft.getCurrentPosition()));
            telemetry.addData("Bright", auto.ticksToInches(global.Bright.getCurrentPosition()));
            telemetry.update();
        }
    }
}