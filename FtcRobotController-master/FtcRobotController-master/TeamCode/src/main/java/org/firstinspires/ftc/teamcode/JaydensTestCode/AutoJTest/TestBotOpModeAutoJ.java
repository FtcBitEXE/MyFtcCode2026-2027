package org.firstinspires.ftc.teamcode.JaydensTestCode.AutoJTest;

import com.qualcomm.robotcore.eventloop.opmode.Disabled;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;

import org.firstinspires.ftc.teamcode.Devices.AutoScript;
import org.firstinspires.ftc.teamcode.Global;

@Disabled
public class TestBotOpModeAutoJ extends LinearOpMode {

    private Global global;

    private AutoScript autoScript;

    @Override
    public void runOpMode() throws InterruptedException {
        //global.FLeft = hardwareMap.get(DcMotorEx.class, "FrontLeft");

        //global.FRight = hardwareMap.get(DcMotorEx.class, "FrontRight");

        //global.BRight = hardwareMap.get(DcMotorEx.class, "BackRight");

        //global.BLeft = hardwareMap.get(DcMotorEx.class, "BackLeft");

        //global.FRight.setDirection(DcMotorSimple.Direction.REVERSE);
        //global.BRight.setDirection(DcMotorSimple.Direction.REVERSE);


        waitForStart();
        resetRuntime();

        autoScript.drivePwrBased(1, 0.8);
        sleep(500);
        autoScript.drivePwrBased(2, 0.8);
        sleep(500);
        autoScript.drivePwrBased(3, 0.8);
        sleep(500);
        autoScript.drivePwrBased(4, 0.8);
        sleep(500);
        autoScript.RotatePwrBased(true, 0.8);
        sleep(500);
        autoScript.RotatePwrBased(false, 0.8);
        sleep(500);
        autoScript.RotatePwrBased(false, 0.0);

        while (opModeIsActive()) {

            telemetry.addData("TestBot", "Hello World");

        }

    }
}
