package org.firstinspires.ftc.teamcode.Devices;
import com.qualcomm.hardware.rev.RevBlinkinLedDriver;
import org.firstinspires.ftc.teamcode.Global;

public class BlinkinLEDScript {
    private static Global global;

    // Set any BlinkinPattern or solid color globally
    public static void setPattern(RevBlinkinLedDriver.BlinkinPattern pattern) {
        if (global.blinkin != null && pattern != null && pattern != global.currentPattern) {
            global.blinkin.setPattern(pattern);
            global.currentPattern = pattern;
        }
    }

    public static void blinkinTurnOff(){
        setPattern(RevBlinkinLedDriver.BlinkinPattern.BLACK);
    }
}
