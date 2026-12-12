package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;

@TeleOp(name = "Flywheel Test", group = "Test")
public class FlywheelTest extends LinearOpMode {
    @Override
    public void runOpMode() {
        DcMotorEx motor = hardwareMap.get(DcMotorEx.class, "shooter");

        telemetry.addData("Status", "Initialized successfully");
        telemetry.update();
        waitForStart();

        while (opModeIsActive()) {
            motor.setPower(1.0); // Force full power
            telemetry.addData("Status", "Sending 100% Power to Port 3 " + motor.getVelocity());

            telemetry.update();
        }
        motor.setPower(0);
    }
}