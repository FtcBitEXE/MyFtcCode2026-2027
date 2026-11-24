package org.firstinspires.ftc.teamcode.modularscripts;

import com.qualcomm.hardware.sparkfun.SparkFunOTOS;
import com.qualcomm.robotcore.hardware.HardwareMap;
import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;

public class OpticalTrackingOdodmetrySystem {
    private SparkFunOTOS otos;
    private SparkFunOTOS.Pose2D currentPosition;

     // Initializes the OTOS sensor and applies the recommended configuration.
     // Call this in the OpMode's runOpMode() before waitForStart().

    public void init(HardwareMap hardwareMap, String deviceName) {
        otos = hardwareMap.get(SparkFunOTOS.class, deviceName);
        configureOtos();
    }

    // Returns the latest pose (x, y, heading) from the sensor.
    public SparkFunOTOS.Pose2D getPosition() {
        currentPosition = otos.getPosition();
        return currentPosition;
    }


     // Resets the tracking origin to (0, 0, 0).
    public void resetTracking() {
        otos.resetTracking();
    }

    // Re‑calibrates the onboard IMU. The robot must be completely stationary and flat during this operation.
    public void calibrateImu() {
        otos.calibrateImu();
    }

    // Set the sensor's reported position to a known value.
    public void setPosition(double x, double y, double headingDegrees) {
        otos.setPosition(new SparkFunOTOS.Pose2D(x, y, headingDegrees));
    }

    // Configuration method
    private void configureOtos() {
        // Set units: inches for linear, degrees for angular.
        otos.setLinearUnit(DistanceUnit.INCH);
        otos.setAngularUnit(AngleUnit.DEGREES);

        // Mounting offset (x, y, heading) relative to robot center.
        // Change these values if the sensor is not centered.
        SparkFunOTOS.Pose2D offset = new SparkFunOTOS.Pose2D(0, 0, 0);
        otos.setOffset(offset);

        // Scalars for fine‑tuning measurements. Leave at 1.0 for initial testing.
        otos.setLinearScalar(1.0);
        otos.setAngularScalar(1.0);

        // Perform a quick IMU calibration (use on EVERY startup).
        otos.calibrateImu();

        // Reset tracking so the robot starts at (0, 0, 0).
        otos.resetTracking();
    }
}