package org.firstinspires.ftc.teamcode.Devices;

import static org.firstinspires.ftc.robotcore.external.BlocksOpModeCompanion.linearOpMode;
import static org.firstinspires.ftc.robotcore.external.BlocksOpModeCompanion.telemetry;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;

import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
import org.firstinspires.ftc.robotcore.external.navigation.YawPitchRollAngles;
import org.firstinspires.ftc.teamcode.Global;

public class AutoScript {

    private static Global global;

    //initializes movement that uses velocity
    //only use if using velocity based movement
    public static void posBasedMovementInit() {
        global.Fleft.setMode(DcMotor.RunMode.RUN_USING_ENCODER);

        global.Fleft.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);

        global.Fleft.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);



        global.Fright.setMode(DcMotor.RunMode.RUN_USING_ENCODER);

        global.Fright.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);

        global.Fright.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);


        global.Bleft.setMode(DcMotor.RunMode.RUN_USING_ENCODER);

        global.Bleft.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);

        global.Bleft.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);




        global.Bright.setMode(DcMotor.RunMode.RUN_USING_ENCODER);

        global.Bright.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);

        global.Bright.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);


    }

    // drives using the setVelocity Function
    //vel must be a positive number
    // if F_B_L_R is 1 it will go forward
    // if F_B_L_R is 2 it will go backward
    // if F_B_L_R is 3 it will go left
    // if F_B_L_R is 4 it will go right
    public static void drivePosBased(int F_B_L_R, double vel) {
        if (F_B_L_R == 1) {
            global.Fleft.setVelocity(vel);
            global.Fright.setVelocity(vel);
            global.Bleft.setVelocity(vel);
            global.Bright.setVelocity(vel);
        } else if (F_B_L_R == 2) {
            global.Fleft.setVelocity(-vel);
            global.Fright.setVelocity(-vel);
            global.Bleft.setVelocity(-vel);
            global.Bright.setVelocity(-vel);
        } else if (F_B_L_R == 3) {
            global.Fleft.setVelocity(-vel);
            global.Fright.setVelocity(vel);
            global.Bleft.setVelocity(vel);
            global.Bright.setVelocity(-vel);
        } else if (F_B_L_R == 4) {
            global.Fleft.setVelocity(vel);
            global.Fright.setVelocity(-vel);
            global.Bleft.setVelocity(-vel);
            global.Bright.setVelocity(vel);
        }
    }

    // drives using the setPower Function
    // if F_B_L_R is 1 it will go forward
    // if F_B_L_R is 2 it will go backward
    // if F_B_L_R is 3 it will go left
    // if F_B_L_R is 4 it will go right
    public static void drivePwrBased(int F_B_L_R, double pwr) {

        if (F_B_L_R == 1) {
            global.Fleft.setPower(pwr);
            global.Fright.setPower(pwr);
            global.Bleft.setPower(pwr);
            global.Bright.setPower(pwr);
        } else if (F_B_L_R == 2) {
            global.Fleft.setPower(-pwr);
            global.Fright.setPower(-pwr);
            global.Bleft.setPower(-pwr);
            global.Bright.setPower(-pwr);
        } else if (F_B_L_R == 3) {
            global.Fleft.setPower(-pwr);
            global.Fright.setPower(pwr);
            global.Bleft.setPower(pwr);
            global.Bright.setPower(-pwr);
        } else if (F_B_L_R == 4) {
            global.Fleft.setPower(pwr);
            global.Fright.setPower(-pwr);
            global.Bleft.setPower(-pwr);
            global.Bright.setPower(pwr);
        }

    }

    public static void RotatePwrBased(boolean L_R, double pwr) {
        if (L_R) {
            global.Fleft.setPower(-pwr);
            global.Fright.setPower(pwr);
            global.Bleft.setPower(-pwr);
            global.Bright.setPower(pwr);
        } else if (!L_R) {
            global.Fleft.setPower(pwr);
            global.Fright.setPower(-pwr);
            global.Bleft.setPower(pwr);
            global.Bright.setPower(-pwr);
        }
    }

    public static void RotatePosBased(boolean L_R, double vel) {
        if (L_R) {
            global.Fleft.setVelocity(-vel);
            global.Fright.setVelocity(vel);
            global.Bleft.setVelocity(-vel);
            global.Bright.setVelocity(vel);
        } else if (!L_R) {
            global.Fleft.setVelocity(vel);
            global.Fright.setVelocity(-vel);
            global.Bleft.setVelocity(vel);
            global.Bright.setVelocity(-vel);
        }
    }

    //      |---|  /---/  |---====--\  |----------|   /---------|  |---|   |---|         |---====--\        /--------\           /------\
//      |   | /   /   |   |  |  |  |---    ---|  |          /  |   |   |   |         |   |  |  |       /-----     \         / ,----, \
//      |   |/   /    |   '--'  /      |  |      |    -----    |   |---|   |         |   '--'  /           _/    _/        |  |    |  |
//      |       |     |       \        |  |       \        \   |           |         |       \          _/    _/           |  |    |  |
//      |   |\   \    |   |\   \       |  |        -----    |  |   |---|   |         |   |\   \        /   _/              |  |    |  |
//      |   | \   \   |   | \   \  |---    ---|  /          |  |   |   |   |  |---|  |   | \   \       |   -------|  |---|  \ '----' /
//      |---|  \---\  |---|  \---\ |----------|  |---------/   |---|   |---|  |---|  |---|  \---\      |----------|  |---|   \------/
//      FTC Season 2 (for me) :) :) :)
//      KRISH Methods here:

    // Median pre-filter + exponential smoothing + outlier rejection.


    // Calculates the turn power to center the AprilTag.

    //-strafe is strafeLeft, strafe is strafeRight
    public static void strafe(double power, int ticks){
        global.Fleft.setTargetPosition(ticks);
        global.Fright.setTargetPosition(-ticks);
        global.Bleft.setTargetPosition(-ticks);
        global.Bright.setTargetPosition(ticks);
        global.Fleft.setMode(DcMotor.RunMode.RUN_TO_POSITION);
        global.Fright.setMode(DcMotor.RunMode.RUN_TO_POSITION);
        global.Bleft.setMode(DcMotor.RunMode.RUN_TO_POSITION);
        global.Bright.setMode(DcMotor.RunMode.RUN_TO_POSITION);
        global.Fleft.setPower(power);
        global.Fright.setPower(power);
        global.Bleft.setPower(power);
        global.Bright.setPower(power);
    }
    // forward is forward, -forward is backwards
    //int ticks = (int) (centimeters * Math.round(global.T_TO_D));
    public static void forward(double power, int ticks){

        global.Fleft.setTargetPosition(ticks);
        global.Fright.setTargetPosition(ticks);
        global.Bleft.setTargetPosition(ticks);
        global.Bright.setTargetPosition(ticks);
        global.Fleft.setMode(DcMotor.RunMode.RUN_TO_POSITION);
        global.Fright.setMode(DcMotor.RunMode.RUN_TO_POSITION);
        global.Bleft.setMode(DcMotor.RunMode.RUN_TO_POSITION);
        global.Bright.setMode(DcMotor.RunMode.RUN_TO_POSITION);
        global.Fleft.setPower(power);
        global.Fright.setPower(power);
        global.Bleft.setPower(power);
        global.Bright.setPower(power);
    }

    public static int inchesToTicks(double inches) {
        return (int) Math.round(inches * global.TPI);
    }

    public static int ticksToInches(double ticks){
        return (int) Math.round(ticks / global.TPI);
    }

    public static void forwardDtoT(double power, double inches) {
        int ticks = inchesToTicks(inches);
        global.Fleft.setTargetPosition(ticks);
        global.Fright.setTargetPosition(ticks);
        global.Bleft.setTargetPosition(ticks);
        global.Bright.setTargetPosition(ticks);
        global.Fleft.setMode(DcMotor.RunMode.RUN_TO_POSITION);
        global.Fright.setMode(DcMotor.RunMode.RUN_TO_POSITION);
        global.Bleft.setMode(DcMotor.RunMode.RUN_TO_POSITION);
        global.Bright.setMode(DcMotor.RunMode.RUN_TO_POSITION);
        global.Fleft.setPower(power);
        global.Fright.setPower(power);
        global.Bleft.setPower(power);
        global.Bright.setPower(power);
    }

    //diagonalRight can go northeast (diagonalRight) and southwest (-diagonalRight)
    public static void diagonalRight(double power, int ticks){
        global.Fleft.setTargetPosition(ticks);
        global.Fright.setTargetPosition(ticks);
        global.Bleft.setTargetPosition(ticks);
        global.Bright.setTargetPosition(ticks);
        global.Fleft.setMode(DcMotor.RunMode.RUN_TO_POSITION);
        global.Fright.setMode(DcMotor.RunMode.RUN_TO_POSITION);
        global.Bleft.setMode(DcMotor.RunMode.RUN_TO_POSITION);
        global.Bright.setMode(DcMotor.RunMode.RUN_TO_POSITION);
        global.Fleft.setPower(power);
        global.Bright.setPower(power);
    }
    //diagonalLeft can go northwest (diagonalLeft) and southeast (-diagonalLeft)
    public static void diagonalLeft(double power, int ticks){
        global.Fleft.setTargetPosition(ticks);
        global.Fright.setTargetPosition(ticks);
        global.Bleft.setTargetPosition(ticks);
        global.Bright.setTargetPosition(ticks);
        global.Fleft.setMode(DcMotor.RunMode.RUN_TO_POSITION);
        global.Fright.setMode(DcMotor.RunMode.RUN_TO_POSITION);
        global.Bleft.setMode(DcMotor.RunMode.RUN_TO_POSITION);
        global.Bright.setMode(DcMotor.RunMode.RUN_TO_POSITION);
        global.Fright.setPower(power);
        global.Bleft.setPower(power);
    }
    //turn is turning right, -turn is turning left
    public static void turn(double power, int ticks){
        global.Fleft.setTargetPosition(-ticks);
        global.Fright.setTargetPosition(ticks);
        global.Bleft.setTargetPosition(-ticks);
        global.Bright.setTargetPosition(ticks);
        global.Fleft.setMode(DcMotor.RunMode.RUN_TO_POSITION);
        global.Fright.setMode(DcMotor.RunMode.RUN_TO_POSITION);
        global.Bleft.setMode(DcMotor.RunMode.RUN_TO_POSITION);
        global.Bright.setMode(DcMotor.RunMode.RUN_TO_POSITION);
        global.Fleft.setPower(power);
        global.Bleft.setPower(power);
        global.Fright.setPower(power);
        global.Bright.setPower(power);
    }
    //1 is collect; 0 is hidden
    public static void flower(int pos){
        if (pos == 1){
            global.Rflower.setPosition(0.6);
            global.Lflower.setPosition(0.6);
        } else if (pos == 0) {
            global.Rflower.setPosition(0);
            global.Lflower.setPosition(0);
        }
    }
    // Helpers
    // fwd: + forward | strafe: + right | turn: + CCW
    public static void setDrive(double fwd, double strafe, double turn) {
        global.Fleft .setPower(clamp(fwd + strafe - turn));
        global.Fright.setPower(clamp(fwd - strafe + turn));
        global.Bleft .setPower(clamp(fwd - strafe - turn));
        global.Bright.setPower(clamp(fwd + strafe + turn));
    }

    public static void stopDrive() {
        global.Fleft.setPower(0);
        global.Fright.setPower(0);
        global.Bleft.setPower(0);
        global.Bright.setPower(0);
    }

    public static void resetEncoder() {
        global.Fleft.setMode(DcMotorEx.RunMode.STOP_AND_RESET_ENCODER);
        global.Fright.setMode(DcMotorEx.RunMode.STOP_AND_RESET_ENCODER);
        global.Bleft.setMode(DcMotorEx.RunMode.STOP_AND_RESET_ENCODER);
        global.Bright.setMode(DcMotorEx.RunMode.STOP_AND_RESET_ENCODER);
    }

    public static void resetDriveEncoders() {
        for (DcMotorEx m : new DcMotorEx[]{global.Fleft, global.Fright, global.Bleft, global.Bright}) {
            m.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
            m.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        }
    }
    public static int avgDriveTicks() {
        return (global.Fleft.getCurrentPosition()
                + global.Fright.getCurrentPosition()
                + global.Bleft.getCurrentPosition()
                + global.Bright.getCurrentPosition()) / 4;
    }

    public static double getHeading() {
        YawPitchRollAngles a = global.imu.getRobotYawPitchRollAngles();
        return a.getYaw(AngleUnit.DEGREES);
    }

    public static double normalizeAngle(double a) {
        while (a >  180) a -= 360;
        while (a < -180) a += 360;
        return a;
    }

    public static double clamp(double v) {
        return Math.max(-1, Math.min(1, v));
    }

    //sleeep is sleep plus resetEncoder combined so its easier to type.
    public void sleeep(int milliseconds){
        linearOpMode.sleep(milliseconds);
        resetEncoder();
    }

    public void driveStraight(double inches, double power, double targetHeading) {
        resetDriveEncoders();
        int targetTicks = (int)(inches * global.TICKS_PER_INCH);

        while (linearOpMode.opModeIsActive()) {
            int errorTicks = targetTicks - avgDriveTicks();
            if (Math.abs(errorTicks) <= global.ENCODER_TOL) break;

            // Forward magnitude with a gentle taper near the end
            double fwd = Math.signum(errorTicks)
                    * Math.min(power, 0.15 + Math.abs(errorTicks) * 0.0008);

            // IMU heading correction
            double headingError = normalizeAngle(targetHeading - getHeading());
            double turn = Math.max(-0.35, Math.min(0.35,
                    headingError * global.DRIVE_HEADING_KP));

            setDrive(fwd, 0, turn);

            telemetry.addData("Heading", getHeading());
            telemetry.addData("Ticks",   avgDriveTicks());
            //telemetry.addData("Acceleromoter", global.imu.);
            telemetry.update();
        }
        stopDrive();
    }

    // Turn in place using IMU
    public void turnToHeading(double targetHeading, double power) {
        while (linearOpMode.opModeIsActive()) {
            double error = normalizeAngle(targetHeading - getHeading());
            if (Math.abs(error) < global.HEADING_TOL_DEG) break;

            double turn = error * global.TURN_KP;
            turn = Math.max(-power, Math.min(power, turn));
            if (Math.abs(turn) < 0.12) turn = Math.signum(turn) * 0.12;

            setDrive(0, 0, turn);

            telemetry.addData("Heading", getHeading());
            telemetry.addData("Error",   error);
            telemetry.update();
        }
        stopDrive();
    }
}

