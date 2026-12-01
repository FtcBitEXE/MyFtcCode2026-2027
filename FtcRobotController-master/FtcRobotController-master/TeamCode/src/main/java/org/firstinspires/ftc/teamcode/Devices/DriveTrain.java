package org.firstinspires.ftc.teamcode.Devices;

import static org.firstinspires.ftc.robotcore.external.BlocksOpModeCompanion.gamepad1;
import static org.firstinspires.ftc.robotcore.external.BlocksOpModeCompanion.gamepad2;
import static org.firstinspires.ftc.robotcore.external.BlocksOpModeCompanion.linearOpMode;
import static org.firstinspires.ftc.robotcore.external.BlocksOpModeCompanion.telemetry;

import com.qualcomm.hardware.limelightvision.LLResult;
import com.qualcomm.hardware.limelightvision.LLResultTypes;
import com.qualcomm.hardware.limelightvision.Limelight3A;
import com.qualcomm.hardware.rev.RevHubOrientationOnRobot;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.IMU;

import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
import org.firstinspires.ftc.robotcore.external.navigation.Pose3D;
import org.firstinspires.ftc.robotcore.external.navigation.YawPitchRollAngles;
import org.firstinspires.ftc.teamcode.Global;

import java.util.Arrays;
import java.util.List;
public class DriveTrain {

    private static Global global;

    private static MotorScript motorScript;

    //initializes movement that uses velocity
    //only use if using velocity based movement
    public static void posBasedMovementInit() {
        global.FLeft.setMode(DcMotor.RunMode.RUN_USING_ENCODER);

        global.FLeft.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);

        global.FLeft.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);



        global.FRight.setMode(DcMotor.RunMode.RUN_USING_ENCODER);

        global.FRight.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);

        global.FRight.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);


        global.BLeft.setMode(DcMotor.RunMode.RUN_USING_ENCODER);

        global.BLeft.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);

        global.BLeft.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);




        global.BRight.setMode(DcMotor.RunMode.RUN_USING_ENCODER);

        global.BRight.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);

        global.BRight.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);


    }

    // drives using the setVelocity Function
    //vel must be a positive number
    // if F_B_L_R is 1 it will go forward
    // if F_B_L_R is 2 it will go backward
    // if F_B_L_R is 3 it will go left
    // if F_B_L_R is 4 it will go right
    public static void drivePosBased(int F_B_L_R, double vel) {
        if (F_B_L_R == 1) {
            global.FLeft.setVelocity(vel);
            global.FRight.setVelocity(vel);
            global.BLeft.setVelocity(vel);
            global.BRight.setVelocity(vel);
        } else if (F_B_L_R == 2) {
            global.FLeft.setVelocity(-vel);
            global.FRight.setVelocity(-vel);
            global.BLeft.setVelocity(-vel);
            global.BRight.setVelocity(-vel);
        } else if (F_B_L_R == 3) {
            global.FLeft.setVelocity(-vel);
            global.FRight.setVelocity(vel);
            global.BLeft.setVelocity(vel);
            global.BRight.setVelocity(-vel);
        } else if (F_B_L_R == 4) {
            global.FLeft.setVelocity(vel);
            global.FRight.setVelocity(-vel);
            global.BLeft.setVelocity(-vel);
            global.BRight.setVelocity(vel);
        }
    }

    // drives using the setPower Function
    // if F_B_L_R is 1 it will go forward
    // if F_B_L_R is 2 it will go backward
    // if F_B_L_R is 3 it will go left
    // if F_B_L_R is 4 it will go right
    public static void drivePwrBased(int F_B_L_R, double pwr) {

        if (F_B_L_R == 1) {
            global.FLeft.setPower(pwr);
            global.FRight.setPower(pwr);
            global.BLeft.setPower(pwr);
            global.BRight.setPower(pwr);
        } else if (F_B_L_R == 2) {
            global.FLeft.setPower(-pwr);
            global.FRight.setPower(-pwr);
            global.BLeft.setPower(-pwr);
            global.BRight.setPower(-pwr);
        } else if (F_B_L_R == 3) {
            global.FLeft.setPower(-pwr);
            global.FRight.setPower(pwr);
            global.BLeft.setPower(pwr);
            global.BRight.setPower(-pwr);
        } else if (F_B_L_R == 4) {
            global.FLeft.setPower(pwr);
            global.FRight.setPower(-pwr);
            global.BLeft.setPower(-pwr);
            global.BRight.setPower(pwr);
        }

    }

    public static void RotatePwrBased(boolean L_R, double pwr) {
        if (L_R) {
            global.FLeft.setPower(-pwr);
            global.FRight.setPower(pwr);
            global.BLeft.setPower(-pwr);
            global.BRight.setPower(pwr);
        } else if (!L_R) {
            global.FLeft.setPower(pwr);
            global.FRight.setPower(-pwr);
            global.BLeft.setPower(pwr);
            global.BRight.setPower(-pwr);
        }
    }

    public static void RotatePosBased(boolean L_R, double vel) {
        if (L_R) {
            global.FLeft.setVelocity(-vel);
            global.FRight.setVelocity(vel);
            global.BLeft.setVelocity(-vel);
            global.BRight.setVelocity(vel);
        } else if (!L_R) {
            global.FLeft.setVelocity(vel);
            global.FRight.setVelocity(-vel);
            global.BLeft.setVelocity(vel);
            global.BRight.setVelocity(-vel);
        }
    }

    public static void driveTeleOp(double y, double  x, double rx) {
        boolean lTriggerWord = false;

        boolean rTriggerWord = false;

        boolean lTriggerWord1 = false;

        boolean rTriggerWord1 = false;

        global.FLeft.setPower(y + x + rx);
        global.FRight.setPower(y - x + rx);
        global.BLeft.setPower(y - x - rx);
        global.BRight.setPower(y + x - rx);

        if (gamepad2.left_trigger >= 0.1) {
            lTriggerWord = true;
        } else {
            lTriggerWord = false;
        }

        if (gamepad2.right_trigger >= 0.1) {
            rTriggerWord = true;
        } else {
            rTriggerWord = false;
        }

        motorScript.ControlMotorPosBased(global.Transfer, 100, rTriggerWord);
        motorScript.ControlMotorPosBased(global.Transfer, 100, lTriggerWord);
        motorScript.ControlMotorPosBased(global.Intake, 100, rTriggerWord1);
        motorScript.ControlMotorPosBased(global.Intake, -100, lTriggerWord1);
    }



    //Khrish Methods Here:

    public static void checkHardwareMap(HardwareMap hardwareMap){
        global.FLeft = hardwareMap.get(DcMotorEx.class, "Fleft");
        if (global.FLeft == null) {
            throw new NullPointerException("DcMotorEx named 'Fleft' not found in hardwareMap");
        }
        global.FRight = hardwareMap.get(DcMotorEx.class, "Fright");
        if (global.FRight == null) {
            throw new NullPointerException("DcMotorEx named 'Fright' not found in hardwareMap");
        }
        global.BLeft = hardwareMap.get(DcMotorEx.class, "Bleft");
        if (global.BLeft == null) {
            throw new NullPointerException("DcMotorEx named 'Bleft' not found in hardwareMap");
        }
        global.BRight = hardwareMap.get(DcMotorEx.class, "Bright");
        if (global.BRight == null) {
            throw new NullPointerException("DcMotorEx named 'Bright' not found in hardwareMap");
        }
        global.Intake = hardwareMap.get(DcMotorEx.class, "Intake");
        if (global.Intake == null) {
            throw new NullPointerException("DcMotorEx named 'Intake' not found in hardwareMap");
        }
        global.Launch = hardwareMap.get(DcMotorEx.class, "Launch");
        if (global.Launch == null) {
            throw new NullPointerException("DcMotorEx named 'Launch' not found in hardwareMap");
        }
        global.Transfer = hardwareMap.get(DcMotorEx.class, "Transfer");
        if (global.Transfer == null) {
            throw new NullPointerException("DcMotorEx named 'Transfer' not found in hardwareMap");
        }
    }
}


