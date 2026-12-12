package org.firstinspires.ftc.teamcode.TeleOp;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import org.firstinspires.ftc.teamcode.Devices.AutoScript;
import org.firstinspires.ftc.teamcode.Devices.InitScript;
import org.firstinspires.ftc.teamcode.Global;

@TeleOp
public class StickDriftTest extends LinearOpMode {
    private static AutoScript robot;
    private static Global global;
    private static InitScript init;
    public void runOpMode(){
        init.motorInit(hardwareMap);
        //robot.checkHardwareMap(hardwareMap);
        waitForStart();
        while (opModeIsActive()){
            telemetry.addData("Right Stick X", gamepad1.right_stick_x);
            telemetry.addData("Right Stick Y", gamepad1.right_stick_y);
            telemetry.addData("Left Stick X", gamepad1.left_stick_x);
            telemetry.addData("Left Stick Y", gamepad1.left_stick_y);
            telemetry.update();
            }
        }
    }
