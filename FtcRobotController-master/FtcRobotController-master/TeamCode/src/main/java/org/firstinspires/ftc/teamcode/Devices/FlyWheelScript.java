package org.firstinspires.ftc.teamcode.Devices;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;

public class FlyWheelScript {




    public static void FlywheelInit(DcMotorEx flywheel) {
        flywheel.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
    }

    public static void DoubleFlywheelPwrTeleop(DcMotorEx flywheel, DcMotorEx flywheel2, double  bankVel, boolean button) {
        if (button) {
            flywheel.setPower(bankVel);
            flywheel2.setPower(-bankVel);

        } else if (!button){
            flywheel.setPower(0);
            flywheel2.setPower(0);
            
        }
    }



    public static void DoubleFlywheelStop(DcMotorEx flywheel, DcMotorEx flywheel2) {
        flywheel.setPower(0);
        flywheel2.setPower(0);
    }

    public static void DoubleFlywheelStart(DcMotorEx flywheel, DcMotorEx flywheel2) {
        flywheel.setPower(1);
        flywheel2.setPower(1);
    }

    public static void SingleFlywheelStop(DcMotorEx flywheel) {
        flywheel.setPower(0);
    }

    public static void SingleFlywheelStart(DcMotorEx flywheel, double target) {
        flywheel.setPower(target);
    }
    
    
    public static void SingleFlywheelTeleOp(DcMotorEx flywheel, int targetVel, boolean button) {
        if (button) {
            flywheel.setVelocity(targetVel);
        } else if (!button && flywheel.getVelocity() == targetVel) {
            flywheel.setVelocity(0);
        }

    }
}
