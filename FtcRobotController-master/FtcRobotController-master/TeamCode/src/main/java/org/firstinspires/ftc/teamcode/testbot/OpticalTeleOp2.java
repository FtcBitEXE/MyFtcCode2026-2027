package org.firstinspires.ftc.teamcode.testbot;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.hardware.sparkfun.SparkFunOTOS;
import org.firstinspires.ftc.teamcode.modularscripts.OpticalTrackingOdodmetrySystem;

@TeleOp(name = "Optical TeleOp 2", group = "Sensor")
public class OpticalTeleOp2 extends LinearOpMode {

    private OpticalTrackingOdodmetrySystem otosSubsystem;

    @Override
    public void runOpMode() throws InterruptedException {
        // 1. Initialize the subsystem
        otosSubsystem = new OpticalTrackingOdodmetrySystem();
        otosSubsystem.init(hardwareMap, "sensor_otos"); // must match Driver Station config

        telemetry.addLine("Status: Idk, man, just start it");
        telemetry.update();

        waitForStart();

        while (opModeIsActive()) {
            // 2. Read the latest position
            SparkFunOTOS.Pose2D pos = otosSubsystem.getPosition();

            // 3. Gamepad controls for testing
            if (gamepad1.y) {
                otosSubsystem.resetTracking();
            }
            if (gamepad1.x) {
                otosSubsystem.calibrateImu();
            }

            // 4. Telemetry
            telemetry.addLine("Press Y to reset tracking");
            telemetry.addLine("Press X to calibrate IMU");
            telemetry.addLine();
            telemetry.addData("X (inches)", pos.x);
            telemetry.addData("Y (inches)", pos.y);
            telemetry.addData("Heading (deg)", pos.h);
            telemetry.update();
        }
    }
}