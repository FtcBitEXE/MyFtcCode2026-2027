package Auto;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.Devices.DriveTrain;
import org.firstinspires.ftc.teamcode.Devices.FlyWheelScript;
import org.firstinspires.ftc.teamcode.Devices.MotorScript;
import org.firstinspires.ftc.teamcode.Devices.ServoScript;
import org.firstinspires.ftc.teamcode.Global;

import static org.firstinspires.ftc.robotcore.external.BlocksOpModeCompanion.gamepad1;
import static org.firstinspires.ftc.robotcore.external.BlocksOpModeCompanion.gamepad2;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import org.firstinspires.ftc.teamcode.Devices.DriveTrain;
import org.firstinspires.ftc.teamcode.Global;

@Autonomous
public class CByteAuto1 extends LinearOpMode {

    private static DriveTrain robot;
    private static Global global;

    public static MotorScript motorScript;

    public static ServoScript servoScript;

    public static FlyWheelScript flyWheelScript;


    public void runOpMode() {
        robot.motorInit(hardwareMap);
        //robot.checkHardwareMap(hardwareMap);
        waitForStart();
        servoScript.ServoTurnDegAuto(global.Gate, 0);
        FlyWheelScript.FlywheelInit(global.Launch1);
        FlyWheelScript.SingleFlywheelStart(global.Launch1, 0.55);
        servoScript.ServoTurnDegAuto(global.Gate, 0.15);
        sleep(3500);
        motorScript.ControlMotorPwrBasedAuto(global.Intake, 1);
        sleep(2000);
        FlyWheelScript.SingleFlywheelStop(global.Launch1);
        motorScript.ControlMotorPwrBasedAuto(global.Intake, 0);
        servoScript.ServoTurnDegAuto(global.Gate, 0);


    }

}
