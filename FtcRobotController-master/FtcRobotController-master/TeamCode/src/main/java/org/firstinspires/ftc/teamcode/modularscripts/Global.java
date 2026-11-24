package org.firstinspires.ftc.teamcode.modularscripts;

import com.qualcomm.hardware.limelightvision.Limelight3A;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.IMU;

public class Global {

    public static DcMotorEx Fleft;
    public static DcMotorEx Fright;
    public static DcMotorEx Bleft;
    public static DcMotorEx Bright;

    public static IMU imu;

    // Globalized Limelight hardware reference
    public static Limelight3A limelight;

    public static final double TICKS_PER_REV   = 537.7;    // goBILDA 5203 13.7:1
    public static final double WHEEL_DIAM_IN   = 3.7795;   // 96 mm
    public static final double TICKS_PER_INCH  =
            TICKS_PER_REV / (WHEEL_DIAM_IN * Math.PI);

    public static final double DRIVE_POWER      = 0.25;
    public static final double TURN_POWER       = 0.45;
    public static final double DRIVE_HEADING_KP = 0.02;
    public static final double TURN_KP          = 0.015;
    public static final double HEADING_TOL_DEG  = 2.0;
    public static final int    ENCODER_TOL      = 20;
}