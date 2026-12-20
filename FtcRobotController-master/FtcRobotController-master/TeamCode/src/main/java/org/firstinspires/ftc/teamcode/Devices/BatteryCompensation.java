package org.firstinspires.ftc.teamcode.Devices;

import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.VoltageSensor;

// Battery voltage compensation.

public class BatteryCompensation {

    // Voltage the robot is supposed to run at. 
    public static double NOMINAL_VOLTAGE = 12.5;

    // Don't let the multiplier go below this
    public static double MIN_COMP = 0.85;

    // Don't let the multiplier go above this
    public static double MAX_COMP = 1.35;

    private static VoltageSensor sensor;
    private static double lastVoltage = NOMINAL_VOLTAGE;
    private static double lastComp    = 1.0;

    public static void init(HardwareMap hardwareMap) {
        try {
            sensor = hardwareMap.voltageSensor.iterator().next();
        } catch (Exception e) {
            sensor = null;
        }
    }

    public static double getVoltage() {
        if (sensor == null) return NOMINAL_VOLTAGE;
        double v = sensor.getVoltage();
        if (v < 1.0) v = 1.0; // sanity
        lastVoltage = v;
        return v;
    }

    public static double getComp() {
        double comp = NOMINAL_VOLTAGE / getVoltage();
        if (comp < MIN_COMP) comp = MIN_COMP;
        if (comp > MAX_COMP) comp = MAX_COMP;
        lastComp = comp;
        return comp;
    }

    public static double getLastComp() { return lastComp; }
    public static double getLastVoltage() { return lastVoltage; }
}