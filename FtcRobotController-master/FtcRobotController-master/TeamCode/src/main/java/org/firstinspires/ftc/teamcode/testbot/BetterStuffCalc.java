package org.firstinspires.ftc.teamcode.testbot;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotorEx;

@TeleOp(name = "THE Best Stuff", group = "LegitOpModefrfr")
public class BetterStuffCalc extends LinearOpMode {

    // MOTORS
    DcMotorEx Fleft, Bleft, Fright, Bright, SpinDexer, Top_Launch, Bottom_Launch, Intake;

    // MATH VARIABLES
    double operand1 = 0.0;
    double operand2 = 0.0;
    double result = 0.0;
    String operator = "+";
    boolean showFraction = false;
    boolean showGraph = false;

    // Algebra variables
    double varA = 0.0;
    double varB = 0.0;
    double varX = 0.0;
    double varY = 0.0;

    // Gamepad 1 Debounce States
    boolean gp1_lastRB = false, gp1_lastLB = false;
    boolean gp1_lastRT = false, gp1_lastLT = false;
    boolean gp1_lastDUp = false, gp1_lastDDown = false, gp1_lastDLeft = false, gp1_lastDRight = false;
    boolean gp1_lastA = false, gp1_lastB = false;
    boolean gp1_lastRStick = false, gp1_lastLStick = false;

    // Gamepad 2 Debounce States
    boolean gp2_lastDUp = false, gp2_lastDDown = false, gp2_lastDLeft = false, gp2_lastDRight = false;
    boolean gp2_lastA = false, gp2_lastB = false, gp2_lastX = false, gp2_lastY = false;
    boolean gp2_lastRB = false, gp2_lastLB = false, gp2_lastRT = false, gp2_lastLT = false;
    boolean gp2_lastLStick = false, gp2_lastRStick = false;

    @Override
    public void runOpMode() {

        // HARDWARE MAPPING (The Illusion of Functionality)
        try {
            Fleft = hardwareMap.get(DcMotorEx.class, "Fleft");
            Bleft = hardwareMap.get(DcMotorEx.class, "Bleft");
            Fright = hardwareMap.get(DcMotorEx.class, "Fright");
            Bright = hardwareMap.get(DcMotorEx.class, "Bright");
            SpinDexer = hardwareMap.get(DcMotorEx.class, "SpinDexer");
            Top_Launch = hardwareMap.get(DcMotorEx.class, "Top_Launch");
            Bottom_Launch = hardwareMap.get(DcMotorEx.class, "Bottom_Launch");
            Intake = hardwareMap.get(DcMotorEx.class, "Intake");

            // Go to sleep...
            // Put the motors to sleep. Permanently.
            Fleft.setPower(0);
            Bleft.setPower(0);
            Fright.setPower(0);
            Bright.setPower(0);
            SpinDexer.setPower(0);
            Top_Launch.setPower(0);
            Bottom_Launch.setPower(0);
            Intake.setPower(0);
        } catch (IllegalArgumentException e) {
            telemetry.addLine("WARNING: Some motors are missing from the config.");
            telemetry.addLine("But we don't care, we're doing math anyway.");
        }

        telemetry.addData("Status", "ADVANCED ALGEBRA & GRAPHING MODE INITIALIZED.");
        telemetry.update();

        waitForStart();

        while (opModeIsActive()) {

            // GAMEPAD 1: BASIC OPERANDS & OPERATORS

            // Adjust Operand 1 (Bumpers for 1s, Stick for 10s)
            if (gamepad1.right_bumper && !gp1_lastRB) operand1++;
            if (gamepad1.left_bumper && !gp1_lastLB) operand1--;

            boolean currentGp1RStickY = gamepad1.right_stick_y < -0.5;
            boolean currentGp1RStickYDown = gamepad1.right_stick_y > 0.5;
            if (currentGp1RStickY && !gp1_lastRStick) operand1 += 10;
            if (currentGp1RStickYDown && !gp1_lastRStick) operand1 -= 10;
            gp1_lastRStick = currentGp1RStickY || currentGp1RStickYDown;

            // Adjust Operand 2 (Triggers for 1s, Stick for 10s)
            boolean gp1_currentRT = gamepad1.right_trigger > 0.5;
            boolean gp1_currentLT = gamepad1.left_trigger > 0.5;
            if (gp1_currentRT && !gp1_lastRT) operand2++;
            if (gp1_currentLT && !gp1_lastLT) operand2--;

            boolean currentGp1LStickY = gamepad1.left_stick_y < -0.5;
            boolean currentGp1LStickYDown = gamepad1.left_stick_y > 0.5;
            if (currentGp1LStickY && !gp1_lastLStick) operand2 += 10;
            if (currentGp1LStickYDown && !gp1_lastLStick) operand2 -= 10;
            gp1_lastLStick = currentGp1LStickY || currentGp1LStickYDown;

            // Basic Operators
            if (gamepad1.dpad_up && !gp1_lastDUp) operator = "+";
            if (gamepad1.dpad_down && !gp1_lastDDown) operator = "-";
            if (gamepad1.dpad_left && !gp1_lastDLeft) operator = "*";
            if (gamepad1.dpad_right && !gp1_lastDRight) operator = "/";

            // Clear Operands
            if (gamepad1.b && !gp1_lastB) {
                operand1 = 0;
                operand2 = 0;
                result = 0;
            }

            // GAMEPAD 2: ADVANCED MATH, ALGEBRA & GRAPHING

            // Advanced Operators
            if (gamepad2.dpad_up && !gp2_lastDUp) operator = "^";
            if (gamepad2.dpad_down && !gp2_lastDDown) operator = "%";
            if (gamepad2.dpad_left && !gp2_lastDLeft) operator = "!";
            if (gamepad2.dpad_right && !gp2_lastDRight) operator = "sqrt";

            // Toggle Fraction View
            if (gamepad2.left_stick_button && !gp2_lastLStick) showFraction = !showFraction;

            // Toggle Graphing View
            if (gamepad2.right_stick_button && !gp2_lastRStick) showGraph = !showGraph;

            // Save variables
            if (gamepad2.a && !gp2_lastA) varA = result;
            if (gamepad2.b && !gp2_lastB) varB = result;
            if (gamepad2.x && !gp2_lastX) varX = result;
            if (gamepad2.y && !gp2_lastY) varY = result;

            // Load variables to operands
            if (gamepad2.left_bumper && !gp2_lastLB) operand1 = varA;
            if (gamepad2.right_bumper && !gp2_lastRB) operand1 = varB;

            boolean gp2_currentLT = gamepad2.left_trigger > 0.5;
            boolean gp2_currentRT = gamepad2.right_trigger > 0.5;
            if (gp2_currentLT && !gp2_lastLT) operand2 = varX;
            if (gp2_currentRT && !gp2_lastRT) operand2 = varY;

            // CALCULATION LOGIC (Gamepad 1 A Button)

            if (gamepad1.a && !gp1_lastA) {
                switch (operator) {
                    case "+": result = operand1 + operand2; break;
                    case "-": result = operand1 - operand2; break;
                    case "*": result = operand1 * operand2; break;
                    case "/":
                        if (operand2 != 0) result = operand1 / operand2;
                        else result = 999999999.0; // Universe collapse scenario
                        break;
                    case "^": result = Math.pow(operand1, operand2); break;
                    case "%": result = operand1 % operand2; break;
                    case "sqrt": result = Math.sqrt(operand1); break;
                    case "!":
                        double fact = 1;
                        for (int i = 1; i <= Math.abs((int)operand1); i++) {
                            fact *= i;
                        }
                        result = (operand1 < 0) ? -fact : fact;
                        break;
                }
            }

            // Update state variables for debounce
            gp1_lastRB = gamepad1.right_bumper;
            gp1_lastLB = gamepad1.left_bumper;
            gp1_lastRT = gp1_currentRT;
            gp1_lastLT = gp1_currentLT;
            gp1_lastDUp = gamepad1.dpad_up;
            gp1_lastDDown = gamepad1.dpad_down;
            gp1_lastDLeft = gamepad1.dpad_left;
            gp1_lastDRight = gamepad1.dpad_right;
            gp1_lastA = gamepad1.a;
            gp1_lastB = gamepad1.b;

            gp2_lastDUp = gamepad2.dpad_up;
            gp2_lastDDown = gamepad2.dpad_down;
            gp2_lastDLeft = gamepad2.dpad_left;
            gp2_lastDRight = gamepad2.dpad_right;
            gp2_lastA = gamepad2.a;
            gp2_lastB = gamepad2.b;
            gp2_lastX = gamepad2.x;
            gp2_lastY = gamepad2.y;
            gp2_lastLB = gamepad2.left_bumper;
            gp2_lastRB = gamepad2.right_bumper;
            gp2_lastLT = gp2_currentLT;
            gp2_lastRT = gp2_currentRT;
            gp2_lastLStick = gamepad2.left_stick_button;
            gp2_lastRStick = gamepad2.right_stick_button;

            // TELEMETRY DISPLAY

            telemetry.addLine("THE GOOD STUFF: ALGEBRA & GRAPHING EDITION");
            telemetry.addLine();
            telemetry.addData("Operand 1", operand1);
            telemetry.addData("Operator", operator);
            telemetry.addData("Operand 2", operand2);
            telemetry.addLine();

            if (operator.equals("!") || operator.equals("sqrt")) {
                telemetry.addLine("Note: !, sqrt ignore Operand 2 in normal mode.");
            }

            telemetry.addData(">>> DECIMAL RESULT", result);

            if (showFraction) {
                telemetry.addData(">>> FRACTION RESULT", decimalToFraction(result));
            } else {
                telemetry.addLine(">>> FRACTION RESULT (Hidden - Press GP2 LStick)");
            }

            // GRAPHING CALCULATOR DISPLAY (Plots y = operand1 [operator] x)
            if (showGraph) {
                telemetry.addLine();
                telemetry.addLine("GRAPHING: y = " + operand1 + " " + operator + " x ===");

                // Plot an 11x11 grid (-5 to 5 on both axes)
                for (int y = 5; y >= -5; y--) {
                    StringBuilder row = new StringBuilder();
                    for (int x = -5; x <= 5; x++) {
                        double val = evaluateFunctionForGraph(x);

                        if (Double.isNaN(val) || Double.isInfinite(val) || val == 999999999.0) {
                            if (x == 0 && y == 0) row.append("+ ");
                            else if (x == 0) row.append("| ");
                            else if (y == 0) row.append("- ");
                            else row.append("  ");
                            continue;
                        }

                        long roundedVal = Math.round(val);

                        if (roundedVal == y) {
                            row.append("O "); // The plotted line
                        } else if (x == 0 && y == 0) {
                            row.append("+ "); // Origin
                        } else if (x == 0) {
                            row.append("| "); // Y-axis
                        } else if (y == 0) {
                            row.append("- "); // X-axis
                        } else {
                            row.append("  "); // Empty space
                        }
                    }
                    telemetry.addLine(row.toString());
                }
            } else {
                telemetry.addLine(">>> GRAPH VIEW (Hidden - Press GP2 RStick)");
            }

            telemetry.addLine();
            telemetry.addLine("SAVED VARIABLES (GP2 X/Y/A/B to save)");
            telemetry.addData("A", varA);
            telemetry.addData("B", varB);
            telemetry.addData("X", varX);
            telemetry.addData("Y", varY);

            if (result == 999999999.9) {
                telemetry.addLine();
                telemetry.addLine("WARNING: YOU DIVIDED BY ZERO.");
                telemetry.addLine("THE EYES ARE WAKING UP.");
            }

            telemetry.update();
        }
    }

    // Helper method to evaluate functions for the graphing grid (y = operand1 [operator] x)
    private double evaluateFunctionForGraph(double x) {
        switch (operator) {
            case "+": return operand1 + x;
            case "-": return operand1 - x;
            case "*": return operand1 * x;
            case "/": return (x != 0) ? operand1 / x : 999999999.9;
            case "^": return Math.pow(operand1, x);
            case "%": return (x != 0) ? operand1 % x : 999999999.9;
            case "sqrt": return Math.sqrt(x);
            case "!":
                double fact = 1;
                for (int i = 1; i <= Math.abs((int)x); i++) {
                    fact *= i;
                }
                return (x < 0) ? -fact : fact;
            default: return 0;
        }
    }

    // Helper method to turn a decimal into a fraction string using continued fractions
    private String decimalToFraction(double decimal) {
        if (Double.isNaN(decimal) || Double.isInfinite(decimal) || decimal == 999999999.9) {
            return "N/A";
        }
        double tolerance = 1.0E-6;
        double h1 = 1, h2 = 0, k1 = 0, k2 = 1;
        double b = Math.abs(decimal);

        do {
            double a = Math.floor(b);
            double aux = h1;
            h1 = a * h1 + h2;
            h2 = aux;
            aux = k1;
            k1 = a * k1 + k2;
            k2 = aux;
            b = 1 / (b - a);
        } while (Math.abs(Math.abs(decimal) - h1 / k1) > Math.abs(decimal) * tolerance && k1 < 10000);

        String sign = (decimal < 0) ? "-" : "";
        return sign + (long)h1 + "/" + (long)k1;
    }
}