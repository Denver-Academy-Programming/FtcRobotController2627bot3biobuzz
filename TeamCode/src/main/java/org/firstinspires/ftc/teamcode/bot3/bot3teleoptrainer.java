/*   MIT License
 *   Copyright (c) [2026] [Base 10 Assets, LLC]
 *
 *   Permission is hereby granted, free of charge, to any person obtaining a copy
 *   of this software and associated documentation files (the "Software"), to deal
 *   in the Software without restriction, including without limitation the rights
 *   to use, copy, modify, merge, publish, distribute, sublicense, and/or sell
 *   copies of the Software, and to permit persons to whom the Software is
 *   furnished to do so, subject to the following conditions:

 *   The above copyright notice and this permission notice shall be included in all
 *   copies or substantial portions of the Software.

 *   THE SOFTWARE IS PROVIDED "AS IS", WITHOUT WARRANTY OF ANY KIND, EXPRESS OR
 *   IMPLIED, INCLUDING BUT NOT LIMITED TO THE WARRANTIES OF MERCHANTABILITY,
 *   FITNESS FOR A PARTICULAR PURPOSE AND NONINFRINGEMENT. IN NO EVENT SHALL THE
 *   AUTHORS OR COPYRIGHT HOLDERS BE LIABLE FOR ANY CLAIM, DAMAGES OR OTHER
 *   LIABILITY, WHETHER IN AN ACTION OF CONTRACT, TORT OR OTHERWISE, ARISING FROM,
 *   OUT OF OR IN CONNECTION WITH THE SOFTWARE OR THE USE OR OTHER DEALINGS IN THE
 *   SOFTWARE.
 */

package org.firstinspires.ftc.teamcode.bot3;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
/*
 * Driver-controlled OpMode for the goBILDA BIOBUZZ StarterBot (2 rear drive motors, no webcam).
 *
 * CONTROLS (gamepad1 = driver, gamepad2 = optional operator; mechanism buttons work on either)
 *   Left stick Y        Drive forward / back
 *   Right stick X       Turn
 *                       Copy the final value into bot3teleoptrainerHardware.LAUNCHER_DEFAULT_POWER (auto uses it too).
 */
@TeleOp(name = "bot3teleoptrainer TeleOp", group = "bot3teleoptrainer")
public class bot3teleoptrainer extends OpMode {

    private static final double STICK_DEADZONE = 0.05;

    private final StarterBotHardware robot = new StarterBotHardware();
    double scale = 1;

    @Override
    public void init() {
        robot.init(hardwareMap);
    }

    @Override
    public void init_loop() {
        String missing = robot.missing();
        telemetry.addData("Status", missing.isEmpty() ? "Ready" : "Running without some hardware");
        if (!missing.isEmpty()) telemetry.addData("MISSING (check config names)", missing);
        telemetry.addData("Battery", "%.1f V", robot.batteryVoltage());
    }

    @Override
    public void loop() {
        // ---------------- DEBUG ----------------
        // set to true to have gamepad 2 and gamepad 1 have the same controls. set to false to have gamepad 2 have debug controls
        boolean dpad1_2 = false;
        if (!dpad1_2 && gamepad2.dpadDownWasPressed()) scale -= 0.2;
        if (!dpad1_2 && gamepad2.dpadUpWasPressed()) scale += 0.2;

        // ---------------- Drive ----------------
        double forward = deadzone(-gamepad1.left_stick_y); // stick forward is negative
        double turn = deadzone(gamepad1.right_stick_x);
        robot.drive(forward * scale, turn * scale);

        // ---------------- Telemetry ----------------
        String missing = robot.missing();
        if (!missing.isEmpty()) telemetry.addData("MISSING (check config names)", missing);
        telemetry.addData("Debug", "On");
        telemetry.addData("Scale", scale);
        telemetry.addData("Battery", "%.1f V", robot.batteryVoltage());

    }

    @Override
    public void stop() {
        robot.stopAll();
    }


    private static double deadzone(double v) {
        return Math.abs(v) < STICK_DEADZONE ? 0 : v;
    }
}
