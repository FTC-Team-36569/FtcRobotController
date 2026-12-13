package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.Servo;

import org.firstinspires.ftc.teamcode.mechanisms.FlowerArm;

@TeleOp(name = "Arm test", group = "Test")
public class ArmTest extends LinearOpMode {

//    private Servo rightFlower = null;
//    private Servo leftFlower = null;
    FlowerArm flowerArm = null;

    @Override
    public void runOpMode() {
//        rightFlower = hardwareMap.get(Servo.class, "rightFlower");
//        leftFlower = hardwareMap.get(Servo.class, "leftFlower");

        telemetry.addData("Status", "Initialized successfully");
        telemetry.update();
        waitForStart();
        flowerArm = new FlowerArm(hardwareMap);

        while (opModeIsActive()) {
            if (gamepad1.triangle){
                flowerArm.unload();
            }

            if (gamepad1.circle) {
                flowerArm.up();
            }

//            if (gamepad1.circle){
//                rightFlower.setPosition(0.0);
//                leftFlower.setPosition(1.0);
//            }
//            if (gamepad1.triangle){
//                rightFlower.setPosition(0.8);
//                leftFlower.setPosition(0.2);
//            }
//            telemetry.addData("right flower", rightFlower.getPosition());
//            telemetry.addData("Left flower", leftFlower.getPosition());
//
//            telemetry.addData("Status", "Sending 100% Power to Port 3");
//            telemetry.update();


        }

    }
}