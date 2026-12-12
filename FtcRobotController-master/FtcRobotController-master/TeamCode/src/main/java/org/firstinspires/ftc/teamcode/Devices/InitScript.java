package org.firstinspires.ftc.teamcode.Devices;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.Servo;

import org.firstinspires.ftc.teamcode.Global;

public class InitScript {
    private static Global global;

    public static void motorInit(HardwareMap hardwareMap) {
        //Connects the variables to the hardware map
        global.Fleft = hardwareMap.get(DcMotorEx.class,"Fleft");
        global.Fright = hardwareMap.get(DcMotorEx.class,"Fright");
        global.Bleft = hardwareMap.get(DcMotorEx.class,"Bleft");
        global.Bright = hardwareMap.get(DcMotorEx.class,"Bright");
        global.Intake = hardwareMap.get(DcMotorEx.class,"Intake");
        global.Launch1 = hardwareMap.get(DcMotorEx.class,"LaunchL");
        global.Launch2 = hardwareMap.get(DcMotorEx.class,"LaunchR");
        global.Rflower = hardwareMap.get(Servo.class, "Rflower");
        global.Lflower = hardwareMap.get(Servo.class, "Lflower");
        global.Gate = hardwareMap.get(Servo.class, "Gate");
        /*
        CONTROL HUB
            PORT 0 - Front Left (FL)
            PORT 1 - Front Right (FR)
            PORT 2 - Back Left (BL)
            PORT 3 - Back Right (BR)
        EXPANSION HUB
            PORT 0 - Intake (IN)
            PORT 1 -
            PORT 2 - Launcher Left (LNL)
            PORT 3 - Launcher Right (LNR)
        */
        //Sets direction to reverse (mecanum wheels, flower machiney thing)
        global.Fleft.setDirection(DcMotorEx.Direction.REVERSE);
        global.Bleft.setDirection(DcMotorEx.Direction.REVERSE);
        global.Lflower.setDirection(Servo.Direction.REVERSE);
        global.Launch2.setDirection(DcMotorEx.Direction.REVERSE);
        global.Intake.setDirection(DcMotorEx.Direction.REVERSE);
        //Motor stuff ig (thanks to CJ :))))
        for (DcMotorEx m : new DcMotorEx[]{global.Fleft, global.Fright, global.Bleft, global.Bright}) {
            m.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
            m.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
            m.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        }
        /*
        //Limelight
        global.limelight = hardwareMap.get(Limelight3A.class, "limelight");
        if (global.limelight == null) {
            throw new NullPointerException("Limelight named 'limelight' not found in hardwareMap");
        }
        // IMU init
        global.imu = hardwareMap.get(IMU.class, "imu");
        RevHubOrientationOnRobot orientation = new RevHubOrientationOnRobot(
                RevHubOrientationOnRobot.LogoFacingDirection.UP,
                RevHubOrientationOnRobot.UsbFacingDirection.FORWARD);
        global.imu.initialize(new IMU.Parameters(orientation));*/
    }

    public static void checkHardwareMap(HardwareMap hardwareMap){
        global.Fleft = hardwareMap.get(DcMotorEx.class, "Fleft");
        if (global.Fleft == null) {
            throw new NullPointerException("DcMotorEx named 'Fleft' not found in hardwareMap");
        }
        global.Fright = hardwareMap.get(DcMotorEx.class, "Fright");
        if (global.Fright == null) {
            throw new NullPointerException("DcMotorEx named 'Fright' not found in hardwareMap");
        }
        global.Bleft = hardwareMap.get(DcMotorEx.class, "Bleft");
        if (global.Bleft == null) {
            throw new NullPointerException("DcMotorEx named 'Bleft' not found in hardwareMap");
        }
        global.Bright = hardwareMap.get(DcMotorEx.class, "Bright");
        if (global.Bright == null) {
            throw new NullPointerException("DcMotorEx named 'Bright' not found in hardwareMap");
        }
        global.Intake = hardwareMap.get(DcMotorEx.class, "Intake");
        if (global.Intake == null) {
            throw new NullPointerException("DcMotorEx named 'Intake' not found in hardwareMap");
        }
        global.Launch1 = hardwareMap.get(DcMotorEx.class, "Launch1");
        if (global.Launch1 == null) {
            throw new NullPointerException("DcMotorEx named 'Launch1' not found in hardwareMap");
        }
        global.Launch2 = hardwareMap.get(DcMotorEx.class, "Launch2");
        if (global.Launch2 == null) {
            throw new NullPointerException("DcMotorEx named 'Launch2' not found in hardwareMap");
        }
        global.Gate = hardwareMap.get(Servo.class, "Gate");
        if (global.Gate == null) {
            throw new NullPointerException("Servo named 'Gate' not found in hardwareMap");
        }
        global.Rflower = hardwareMap.get(Servo.class, "Rflower");
        if (global.Rflower == null) {
            throw new NullPointerException("Servo named 'Rflower' not found in hardwareMap");
        }
        global.Lflower = hardwareMap.get(Servo.class, "Lflower");
        if (global.Lflower == null) {
            throw new NullPointerException("Servo named 'Lflower' not found in hardwareMap");
        }
    }
}
