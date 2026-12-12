package org.firstinspires.ftc.teamcode.mechanisms;

import static com.pedropathing.ivy.commands.Commands.instant;
import static com.pedropathing.ivy.commands.Commands.waitMs;
import static com.pedropathing.ivy.groups.Groups.sequential;

import com.pedropathing.ivy.CommandBuilder;
import com.qualcomm.robotcore.hardware.CRServo;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.HardwareMap;

public class Shooter {

    public static final double MIN_SHOOT_DISTANCE = 45;
    private CRServo windmill = null;
    private DcMotorEx shooter = null;

    private double targetSpeed = 0;
    public Shooter(HardwareMap hardwareMap) {
        windmill = hardwareMap.get(CRServo.class, "windmill");
        shooter = hardwareMap.get(DcMotorEx.class, "shooter");

        shooter.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        shooter.setVelocityPIDFCoefficients(25.0, 0.0, 0.0, 32767.0 / 2400.0); // F ≈ 13.1
    }

    public static double speedForDistance(double range) {
        if (range > 70) {
            return 1275;
        } else if (range > 60) {
            return 1200;

        }
        return 1200;
    }

    public void spinUp(){
        shooter.setVelocity(1250);
        targetSpeed = 1250;
    }

    public void stop(){
        shooter.setPower(0);
        targetSpeed = 0;

    }

    public CommandBuilder shoot4 (){
        return sequential(
                instant(() -> windmill.setPower(-0.6)),
                waitMs(4000),
                instant(() -> windmill.setPower(0.0))
        );
    }

    public CommandBuilder shoot(){
        return sequential(
                waitMs(250),
                instant(() -> windmill.setPower(-0.6)),
                waitMs(500),
                instant(() -> windmill.setPower(0.0))
        );
    }

    public void setSpeed(double speed) {
        shooter.setVelocity(speed);
        targetSpeed = speed;
    }

    public double getSpeed(){
        return shooter.getVelocity();
    }
    public boolean isAtSpeed() {
        if (targetSpeed > (getSpeed()-40) && targetSpeed < (getSpeed()+40)){
            return true;
        } else {
            return  false;
        }
    }
}