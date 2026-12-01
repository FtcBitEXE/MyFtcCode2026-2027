package org.firstinspires.ftc.teamcode.TeleOp;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import org.firstinspires.ftc.teamcode.Devices.DriveTrain;
import org.firstinspires.ftc.teamcode.Devices.FlyWheelScript;
import org.firstinspires.ftc.teamcode.Devices.MotorScript;
import org.firstinspires.ftc.teamcode.Global;
@TeleOp
public class CByteTeleOp1 extends LinearOpMode {
    private DriveTrain driveTrain;
    private FlyWheelScript flyWheelScript;
    private MotorScript motorScript;
    private Global global;
    @Override
    public void runOpMode() throws InterruptedException {
        driveTrain.checkHardwareMap(hardwareMap);
        waitForStart();
        resetRuntime();
        while (opModeIsActive()) {

            flyWheelScript.SingleFlywheelTeleOp(Global.Launch,100, gamepad1.right_bumper);
            driveTrain.driveTeleOp(-gamepad1.left_stick_y, gamepad1.left_stick_x, gamepad1.right_stick_x);
            motorScript.ControlMotorPosBased(global.Intake, 1, gamepad1.left_bumper);
            motorScript.ControlMotorPosBased(global.Intake, -1, gamepad1.a);
        }
    }
}
