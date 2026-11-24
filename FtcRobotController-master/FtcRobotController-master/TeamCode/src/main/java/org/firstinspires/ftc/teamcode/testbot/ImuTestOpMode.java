package org.firstinspires.ftc.teamcode.testbot;

import com.qualcomm.hardware.rev.RevHubOrientationOnRobot;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.IMU;

import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
import org.firstinspires.ftc.robotcore.external.navigation.AngularVelocity;
import org.firstinspires.ftc.robotcore.external.navigation.YawPitchRollAngles;


@TeleOp(name = "IMU Testing", group = "Testing")
public class ImuTestOpMode extends LinearOpMode {

    // Hardware (promoted to fields so IMU helpers can use them)
    private DcMotorEx Fleft, Bleft, Fright, Bright;
    private IMU imu;

    // Variables
    private static final double TICKS_PER_REV   = 537.7;    // goBILDA 5203 13.7:1
    private static final double WHEEL_DIAM_IN   = 3.7795;   // 96 mm
    private static final double TICKS_PER_INCH  =
            TICKS_PER_REV / (WHEEL_DIAM_IN * Math.PI);

    private static final double DRIVE_POWER      = 0.5;
    private static final double TURN_POWER       = 0.4;
    private static final double DRIVE_HEADING_KP = 0.02;
    private static final double TURN_KP          = 0.015;
    private static final double HEADING_TOL_DEG  = 2.0;
    private static final int    ENCODER_TOL      = 20;

    // Movement Variable
    private double speedMultiplier = 0.01;

    // Debounce trackers for the new action buttons
    private boolean lastX = false;
    private boolean lastY = false;
    private boolean lastB = false;

    @Override
    public void runOpMode() throws InterruptedException {

        // IMU
        imu = hardwareMap.get(IMU.class, "imu");

        // Drive train
        Fleft  = hardwareMap.get(DcMotorEx.class, "Fleft");
        Fright = hardwareMap.get(DcMotorEx.class, "Fright");
        Bleft  = hardwareMap.get(DcMotorEx.class, "Bleft");
        Bright = hardwareMap.get(DcMotorEx.class, "Bright");

        // Directions
        Fleft.setDirection(DcMotorSimple.Direction.REVERSE);
        Bleft.setDirection(DcMotorSimple.Direction.REVERSE);

        for (DcMotorEx m : new DcMotorEx[]{Fleft, Fright, Bleft, Bright}) {
            m.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
            m.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
            m.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        }

        // Hub mount (matches your physical mounting - do not change casually)
        RevHubOrientationOnRobot orientationOnRobot = new RevHubOrientationOnRobot(
                RevHubOrientationOnRobot.LogoFacingDirection.UP,
                RevHubOrientationOnRobot.UsbFacingDirection.FORWARD);

        imu.initialize(new IMU.Parameters(orientationOnRobot));

        telemetry.addLine("IMU Initialized");
        telemetry.update();

        waitForStart();

        while (opModeIsActive()) {

            // Manual driving
            double y   = -gamepad1.right_stick_y;
            double x   =  gamepad1.right_stick_x;
            double rot =  gamepad1.left_stick_x;

            double denominator = Math.max(Math.abs(y) + Math.abs(x) + Math.abs(rot), 1);
            Fleft.setPower(((y + x + rot) / denominator) * speedMultiplier);
            Fright.setPower(((y - x - rot) / denominator) * speedMultiplier);
            Bleft.setPower(((y - x + rot) / denominator) * speedMultiplier);
            Bright.setPower(((y + x - rot) / denominator) * speedMultiplier);

            // Change Speed
            if (gamepad1.dpad_left)  speedMultiplier += 0.01;
            if (gamepad1.dpad_right && speedMultiplier > 0) speedMultiplier -= 0.01;

            // Reset Heading
            if (gamepad1.a) {
                telemetry.addLine("Reset heading");
                telemetry.update();
                imu.resetYaw();
            }

            // IMU action buttons
            // X = drive forward 24" holding the heading we're currently facing
            if (gamepad1.x && !lastX) {
                driveStraight(24, DRIVE_POWER, getHeading());
            }
            lastX = gamepad1.x;

            // Y = turn 90 deg from current heading
            if (gamepad1.y && !lastY) {
                turnToHeading(getHeading() + 90, TURN_POWER);
            }
            lastY = gamepad1.y;

            // B = turn back to heading 0
            if (gamepad1.b && !lastB) {
                turnToHeading(0, TURN_POWER);
            }
            lastB = gamepad1.b;

            // Telemetry
            YawPitchRollAngles orientation = imu.getRobotYawPitchRollAngles();
            AngularVelocity angular_velocity = imu.getRobotAngularVelocity(AngleUnit.DEGREES);

            telemetry.addLine("A=Reset heading | X=Drive 24\" | Y=Turn +90 | B=Turn to 0");
            telemetry.addLine("Press A on GamePad 1 to reset heading.");
            telemetry.addData("Speed Multiplier", "%.2f", speedMultiplier);

            telemetry.addData("Yaw (Heading) ", "%.2f deg", orientation.getYaw(AngleUnit.DEGREES));
            telemetry.addData("Pitch ",         "%.2f deg", orientation.getPitch(AngleUnit.DEGREES));
            telemetry.addData("Roll  ",         "%.2f deg", orientation.getRoll(AngleUnit.DEGREES));

            telemetry.addData("Yaw Velocity   ", "%.2f deg/s", angular_velocity.zRotationRate);
            telemetry.addData("Pitch Velocity ", "%.2f deg/s", angular_velocity.xRotationRate);
            telemetry.addData("Roll Velocity  ", "%.2f deg/s", angular_velocity.yRotationRate);

            telemetry.update();
        }
    }

    // IMU HELPERS

    // Drive straight for a given distance while holding a target heading.
    private void driveStraight(double inches, double power, double targetHeading) {
        resetDriveEncoders();
        int targetTicks = (int) (inches * TICKS_PER_INCH);

        while (opModeIsActive()) {
            int errorTicks = targetTicks - avgDriveTicks();
            if (Math.abs(errorTicks) <= ENCODER_TOL) break;

            // Forward magnitude
            double fwd = Math.signum(errorTicks)
                    * Math.min(power, 0.15 + Math.abs(errorTicks) * 0.0008);

            // IMU heading correction
            double headingError = normalizeAngle(targetHeading - getHeading());
            double turn = Math.max(-0.35, Math.min(0.35,
                    headingError * DRIVE_HEADING_KP));

            setDrive(fwd, 0, turn);

            telemetry.addData("Drive Heading", getHeading());
            telemetry.addData("Drive Ticks",   avgDriveTicks());
            telemetry.update();
        }
        stopDrive();
    }

    // Turn in place to a target heading using the IMU.
    private void turnToHeading(double targetHeading, double power) {
        while (opModeIsActive()) {
            double error = normalizeAngle(targetHeading - getHeading());
            if (Math.abs(error) < HEADING_TOL_DEG) break;

            double turn = error * TURN_KP;
            turn = Math.max(-power, Math.min(power, turn));
            if (Math.abs(turn) < 0.12) turn = Math.signum(turn) * 0.12;

            setDrive(0, 0, turn);

            telemetry.addData("Turn Heading", getHeading());
            telemetry.addData("Turn Error",   error);
            telemetry.update();
        }
        stopDrive();
    }

    private void setDrive(double fwd, double strafe, double turn) {
        Fleft .setPower(clamp(fwd + strafe - turn));
        Fright.setPower(clamp(fwd - strafe + turn));
        Bleft .setPower(clamp(fwd - strafe - turn));
        Bright.setPower(clamp(fwd + strafe + turn));
    }

    private void stopDrive() {
        Fleft.setPower(0);
        Fright.setPower(0);
        Bleft.setPower(0);
        Bright.setPower(0);
    }

    private void resetDriveEncoders() {
        for (DcMotorEx m : new DcMotorEx[]{Fleft, Fright, Bleft, Bright}) {
            m.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
            m.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        }
    }

    private int avgDriveTicks() {
        return (Fleft.getCurrentPosition()
                + Fright.getCurrentPosition()
                + Bleft.getCurrentPosition()
                + Bright.getCurrentPosition()) / 4;
    }

    private double getHeading() {
        return imu.getRobotYawPitchRollAngles().getYaw(AngleUnit.DEGREES);
    }

    private double normalizeAngle(double a) {
        while (a >  180) a -= 360;
        while (a < -180) a += 360;
        return a;
    }

    private double clamp(double v) {
        return Math.max(-1, Math.min(1, v));
    }
}