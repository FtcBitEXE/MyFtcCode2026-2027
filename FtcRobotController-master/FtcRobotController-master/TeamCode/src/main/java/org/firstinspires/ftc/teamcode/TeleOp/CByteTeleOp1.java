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
            robot.driveTeleOp(gamepad1.right_stick_y, -gamepad1.right_stick_x, -gamepad1.left_stick_x);
            telemetry.addData("Fleft", global.Fleft.getCurrentPosition());
            telemetry.addData("Fright", global.Fright.getCurrentPosition());
            telemetry.addData("Bleft", global.Bleft.getCurrentPosition());
            telemetry.addData("Bright", global.Bright.getCurrentPosition());
            telemetry.addData("Intake", global.Intake.getPower());
            telemetry.update();
            if (gamepad1.right_trigger > 0.2) {
                global.Intake.setPower(-0.75);
                global.Transfer.setPower(0.75);// INTAKE IN
            } else if (gamepad1.left_trigger > 0.2) {
                global.Intake.setPower(0.75);
                global.Transfer.setPower(-0.75);// INTAKE OUT. Outtake?
            } else {
                global.Intake.setPower(0);
                global.Transfer.setPower(0);
            }/*

            if (gamepad1.right_bumper) {
                global.Rflower.setPosition(1);//Flower thingymajigy up. On? In? Up? Working.
                global.Lflower.setPosition(1);
            } else {
                global.Rflower.setPosition(0);//Flower thingymajigy down
                global.Lflower.setPosition(0);
            }
*/
            if (gamepad2.right_bumper) {
                global.Lblocker.setPosition(0.5); //Shot blocker up
            } else {
                global.Lblocker.setPosition(1); //Shot blocker down
            }
        }
    }
}