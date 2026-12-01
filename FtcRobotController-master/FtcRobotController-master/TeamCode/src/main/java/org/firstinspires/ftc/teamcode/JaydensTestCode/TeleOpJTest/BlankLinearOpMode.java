/*
Copyright 2021 FIRST Tech Challenge Team 0000

Permission is hereby granted, free of charge, to any person obtaining a copy of this software and
associated documentation files (the "Software"), to deal in the Software without restriction,
including without limitation the rights to use, copy, modify, merge, publish, distribute,
sublicense, and/or sell copies of the Software, and to permit persons to whom the Software is
furnished to do so, subject to the following conditions:

The above copyright notice and this permission notice shall be included in all copies or substantial
portions of the Software.

THE SOFTWARE IS PROVIDED "AS IS", WITHOUT WARRANTY OF ANY KIND, EXPRESS OR IMPLIED, INCLUDING BUT
NOT LIMITED TO THE WARRANTIES OF MERCHANTABILITY, FITNESS FOR A PARTICULAR PURPOSE AND
NONINFRINGEMENT. IN NO EVENT SHALL THE AUTHORS OR COPYRIGHT HOLDERS BE LIABLE FOR ANY CLAIM,
DAMAGES OR OTHER LIABILITY, WHETHER IN AN ACTION OF CONTRACT, TORT OR OTHERWISE, ARISING FROM,
OUT OF OR IN CONNECTION WITH THE SOFTWARE OR THE USE OR OTHER DEALINGS IN THE SOFTWARE.
*/
package org.firstinspires.ftc.teamcode.JaydensTestCode.TeleOpJTest;

import com.qualcomm.hardware.limelightvision.LLResultTypes;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.util.ElapsedTime;

import com.qualcomm.robotcore.hardware.DcMotorEx;

import com.qualcomm.robotcore.hardware.HardwareMap;


import android.graphics.Color;

import com.qualcomm.robotcore.hardware.DistanceSensor;
import com.qualcomm.robotcore.hardware.NormalizedColorSensor;
import com.qualcomm.robotcore.hardware.NormalizedRGBA;

import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;


/**
 * This file contains an minimal example of a Linear "OpMode". An OpMode is a 'program' that runs in either
 * the autonomous or the teleop period of an FTC match. The names of OpModes appear on the menu
 * of the FTC Driver Station. When an selection is made from the menu, the corresponding OpMode
 * class is instantiated on the Robot Controller and executed.
 *
 * This particular OpMode just executes a basic Tank Drive Teleop for a PushBot
 * It includes all the skeletal structure that all linear OpModes contain.
 *
 * Remove a @Disabled the on the next line or two (if present) to add this opmode to the Driver Station OpMode list,
 * or add a @Disabled annotation to prevent this OpMode from being added to the Driver Station
 */



@TeleOp
public class BlankLinearOpMode extends LinearOpMode {


    public  DcMotorEx FLeft;

    public  DcMotorEx FRight;

    public  DcMotorEx BLeft;

    public  DcMotorEx BRight;

    public  double speedMultiplyer;

    public  boolean limelightEnabled;
    public  boolean autoAlign;
    public  double TX_TARGET;
    public  double TX_DEADBAND;
    public  double AUTO_ALIGN_KP;
    public  double AUTO_ALIGN_KD;
    public  double AUTO_ALIGN_MAX_TURN;
    public  double lastTXError;

    public  double CAMERA_HEIGHT_IN;

    public  double TAG_HEIGHT_IN;

    public  double CAMERA_PITCH_DEG;


    public  double tx;
    public  double ty;
    public  double distance;
    public  int tagId;

    public  boolean llvaid = false;

    public  int lockedTagId = -1;

    public  double rawDistanceMeters = -1;

    public  double filteredDistanceMeters = -1;

    public  LLResultTypes.FiducialResult best;

    public ElapsedTime distanceTimer = new ElapsedTime();

    public int lastDistanceTagId = -1;
    public int distanceMedianIndex = 0;
    public int distanceMedianCount = 0;
    public int DISTANCE_MEDIAN_SIZE = 7;


    public  DcMotorEx Intake;

    public  DcMotorEx Launch;

    public  DcMotorEx Transfer;

    public double[] distanceMedianBuffer = new double[DISTANCE_MEDIAN_SIZE];

    public  final double DISTANCE_FILTER_TAU = 0.12;
    public  final double MAX_DISTANCE_JUMP_METERS = 0.45;
    public  final double DISTANCE_TIMEOUT_SEC = 0.5;
    public ElapsedTime loopTimer = new ElapsedTime();


    //initializes movement that uses velocity
    //only use if using velocity based movement
    public void posBasedMovementInit() {
        FLeft.setMode(DcMotor.RunMode.RUN_USING_ENCODER);

        FLeft.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);

        FLeft.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);



        FRight.setMode(DcMotor.RunMode.RUN_USING_ENCODER);

        FRight.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);

        FRight.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);


        BLeft.setMode(DcMotor.RunMode.RUN_USING_ENCODER);

        BLeft.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);

        BLeft.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);




        BRight.setMode(DcMotor.RunMode.RUN_USING_ENCODER);

        BRight.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);

        BRight.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);


    }

    // drives using the setVelocity Function
    //vel must be a positive number
    // if F_B_L_R is 1 it will go forward
    // if F_B_L_R is 2 it will go backward
    // if F_B_L_R is 3 it will go left
    // if F_B_L_R is 4 it will go right
    public void drivePosBased(int F_B_L_R, double vel) {
        if (F_B_L_R == 1) {
            FLeft.setVelocity(vel);
            FRight.setVelocity(vel);
            BLeft.setVelocity(vel);
            BRight.setVelocity(vel);
        } else if (F_B_L_R == 2) {
            FLeft.setVelocity(-vel);
            FRight.setVelocity(-vel);
            BLeft.setVelocity(-vel);
            BRight.setVelocity(-vel);
        } else if (F_B_L_R == 3) {
            FLeft.setVelocity(-vel);
            FRight.setVelocity(vel);
            BLeft.setVelocity(vel);
            BRight.setVelocity(-vel);
        } else if (F_B_L_R == 4) {
            FLeft.setVelocity(vel);
            FRight.setVelocity(-vel);
            BLeft.setVelocity(-vel);
            BRight.setVelocity(vel);
        }
    }

    // drives using the setPower Function
    // if F_B_L_R is 1 it will go forward
    // if F_B_L_R is 2 it will go backward
    // if F_B_L_R is 3 it will go left
    // if F_B_L_R is 4 it will go right
    public void drivePwrBased(int F_B_L_R, double pwr) {

        if (F_B_L_R == 1) {
            FLeft.setPower(pwr);
            FRight.setPower(pwr);
            BLeft.setPower(pwr);
            BRight.setPower(pwr);
        } else if (F_B_L_R == 2) {
            FLeft.setPower(-pwr);
            FRight.setPower(-pwr);
            BLeft.setPower(-pwr);
            BRight.setPower(-pwr);
        } else if (F_B_L_R == 3) {
            FLeft.setPower(-pwr);
            FRight.setPower(pwr);
            BLeft.setPower(pwr);
            BRight.setPower(-pwr);
        } else if (F_B_L_R == 4) {
            FLeft.setPower(pwr);
            FRight.setPower(-pwr);
            BLeft.setPower(-pwr);
            BRight.setPower(pwr);
        }

    }

    public void RotatePwrBased(boolean L_R, double pwr) {
        if (L_R) {
            FLeft.setPower(-pwr);
            FRight.setPower(pwr);
            BLeft.setPower(-pwr);
            BRight.setPower(pwr);
        } else if (!L_R) {
            FLeft.setPower(pwr);
            FRight.setPower(-pwr);
            BLeft.setPower(pwr);
            BRight.setPower(-pwr);
        }
    }

    public void RotatePosBased(boolean L_R, double vel) {
        if (L_R) {
            FLeft.setVelocity(-vel);
            FRight.setVelocity(vel);
            BLeft.setVelocity(-vel);
            BRight.setVelocity(vel);
        } else if (!L_R) {
            FLeft.setVelocity(vel);
            FRight.setVelocity(-vel);
            BLeft.setVelocity(vel);
            BRight.setVelocity(-vel);
        }
    }

    public void driveTeleOp(double y, double  x, double rx) {
        boolean lTriggerWord = false;

        boolean rTriggerWord = false;

        boolean lTriggerWord1 = false;

        boolean rTriggerWord1 = false;

        FLeft.setPower(y + x + rx);
        FRight.setPower(y - x + rx);
        BLeft.setPower(y - x - rx);
        BRight.setPower(y + x - rx);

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

        ControlMotorPosBased(Transfer, 100, rTriggerWord);
        ControlMotorPosBased(Transfer, 100, lTriggerWord);
        ControlMotorPosBased(Intake, 100, rTriggerWord1);
        ControlMotorPosBased(Intake, -100, lTriggerWord1);
    }



    //Khrish Methods Here:

    public void checkHardwareMap(HardwareMap hardwareMap){
        FLeft = hardwareMap.get(DcMotorEx.class, "Fleft");
        if (FLeft == null) {
            throw new NullPointerException("DcMotorEx named 'Fleft' not found in hardwareMap");
        }
        FRight = hardwareMap.get(DcMotorEx.class, "Fright");
        if (FRight == null) {
            throw new NullPointerException("DcMotorEx named 'Fright' not found in hardwareMap");
        }
        BLeft = hardwareMap.get(DcMotorEx.class, "Bleft");
        if (BLeft == null) {
            throw new NullPointerException("DcMotorEx named 'Bleft' not found in hardwareMap");
        }
        BRight = hardwareMap.get(DcMotorEx.class, "Bright");
        if (BRight == null) {
            throw new NullPointerException("DcMotorEx named 'Bright' not found in hardwareMap");
        }
        Intake = hardwareMap.get(DcMotorEx.class, "Intake");
        if (Intake == null) {
            throw new NullPointerException("DcMotorEx named 'Intake' not found in hardwareMap");
        }
        Launch = hardwareMap.get(DcMotorEx.class, "Launch");
        if (Launch == null) {
            throw new NullPointerException("DcMotorEx named 'Launch' not found in hardwareMap");
        }
        Transfer = hardwareMap.get(DcMotorEx.class, "Transfer");
        if (Transfer == null) {
            throw new NullPointerException("DcMotorEx named 'Transfer' not found in hardwareMap");
        }
    }



    public void setMotorDir(DcMotorEx Motor, int dir) {
        if (dir == 1) {
            Motor.setDirection(DcMotorSimple.Direction.FORWARD);
        } else if (dir == 2) {
            Motor.setDirection(DcMotorSimple.Direction.REVERSE);
        }
    }


    public void ControlMotorPosBased(DcMotorEx Motor, double vel, boolean button) {
        if (button) {
            Motor.setVelocity(vel);
        }else if (!button) {
            Motor.setVelocity(0);
        }
    }


    public static void ControlMotorPwrBased(DcMotorEx Motor, double pwr,  boolean button) {
        if (button) {
            Motor.setPower(pwr);
        } else if (!button) {
            Motor.setPower(0);
        }
    }



    public NormalizedRGBA GetColor(NormalizedColorSensor colorSensor) {
        NormalizedRGBA color = colorSensor.getNormalizedColors();

        return color;
    }


    public  double GetDistance(DistanceSensor distanceSensor) {
        double Distance = distanceSensor.getDistance(DistanceUnit.CM);

        return Distance;

    }
    //Biobuzz specific

    public String GetBuzz(NormalizedColorSensor colorSensor) {
        final float[] hsv_values = new float[3];
        NormalizedRGBA colors = colorSensor.getNormalizedColors();
        Color.colorToHSV(colors.toColor(), hsv_values);
        final float SAT_THRESHOLD = 0.30f;
        final float VAL_THRESHOLD = 0.10f;

        float hue = hsv_values[0]; // 0 - 360
        float sat = hsv_values[1]; // 0 - 1
        float val = hsv_values[2]; // 0 - 1
        String detected = "Empty";
        boolean detected_latly = false;

        if (sat >= SAT_THRESHOLD && val >= VAL_THRESHOLD) {
            if (!detected_latly) {
                if (hue >= 30f && hue < 150f) {
                    detected = "Pollen";
                    detected_latly = true;
                } else {
                    detected = "Empty";
                }
            }   else {
                return "late";
            }
        }

        return detected;


    }




    public  void FlywheelInit(DcMotorEx flywheel) {
        flywheel.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
    }

    public  void DoubleFlywheelPwrTeleop(DcMotorEx flywheel, DcMotorEx flywheel2, double  bankVel, boolean button) {
        if (button) {
            flywheel.setPower(bankVel);
            flywheel2.setPower(-bankVel);

        } else if (!button){
            flywheel.setPower(0);
            flywheel2.setPower(0);

        }
    }

    public  void DoubleFlywheelVel(DcMotorEx flywheel, DcMotorEx flywheel2, double targetVel, int bankVel, int maxVel, int farVel, int B_F) {

        flywheel.setVelocity(bankVel);
        if (flywheel.getVelocity() >= bankVel-50) {
            flywheel2.setPower(1);
        } else {
            flywheel2.setPower(0);
        }

    }

    public  void DoubleFlywheelStop(DcMotorEx flywheel, DcMotorEx flywheel2) {
        flywheel.setVelocity(0);
        flywheel2.setPower(0);
    }


    public  void SingleFlywheelTeleOp(DcMotorEx flywheel, int targetVel, boolean button) {
        if (button) {
            flywheel.setVelocity(targetVel);
        } else if (!button && flywheel.getVelocity() == targetVel) {
            flywheel.setVelocity(0);
        }

    }

    @Override
    public void runOpMode() throws InterruptedException {
        checkHardwareMap(hardwareMap);
        waitForStart();
        resetRuntime();
        while (opModeIsActive()) {

            SingleFlywheelTeleOp(Launch, 100, gamepad1.right_bumper);
            driveTeleOp(-gamepad1.left_stick_y, gamepad1.left_stick_x, gamepad1.right_stick_x);
            ControlMotorPosBased(Intake, 1, gamepad1.left_bumper);
            ControlMotorPosBased(Intake, -1, gamepad1.a);
        }


    }  
    
}



