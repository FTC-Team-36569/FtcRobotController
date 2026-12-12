package org.firstinspires.ftc.teamcode.pedro;

import static com.pedropathing.ivy.Scheduler.schedule;
import static com.pedropathing.ivy.commands.Commands.conditional;
import static com.pedropathing.ivy.commands.Commands.instant;
import static com.pedropathing.ivy.commands.Commands.waitMs;
import static com.pedropathing.ivy.commands.Commands.waitUntil;
import static com.pedropathing.ivy.groups.Groups.race;

import com.pedropathing.follower.Follower;
import com.pedropathing.ivy.Command;
import com.pedropathing.ivy.CommandBuilder;
import com.pedropathing.ivy.Scheduler;
import com.pedropathing.math.Pose;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.CRServo;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.Servo;

import org.firstinspires.ftc.teamcode.mechanisms.AprilTagWebcam;
import org.firstinspires.ftc.teamcode.mechanisms.Shooter;
import org.firstinspires.ftc.vision.apriltag.AprilTagClusterDetection;

public abstract class BaseLinearOpMode extends LinearOpMode {

    private CRServo intakeServoLeft = null;

    private CRServo intakeServoRight = null;
    private DcMotor intake = null;
    private AprilTagWebcam webcam;

    private Servo rightFlower = null;
    private Servo leftFlower = null;


    protected Follower follower;

    protected Shooter shooter;
    @Override
    public void runOpMode() {
        Scheduler.reset();
        follower = Constants.create(hardwareMap);
        follower.setPose(startPose());
        follower.update();
        shooter = new Shooter(hardwareMap);
        //this set the motor names
        intake = hardwareMap.get(DcMotor.class, "intake_motor");
        intakeServoLeft = hardwareMap.get(CRServo.class, "intakeLeft");
        intakeServoRight = hardwareMap.get(CRServo.class, "intakeRight");
        rightFlower = hardwareMap.get(Servo.class, "rightFlower");
        leftFlower = hardwareMap.get(Servo.class, "leftFlower");

        waitForStart();
        shooter.spinUp();
        schedule(autoRoutine());
        webcam = new AprilTagWebcam();
        webcam.init(hardwareMap, telemetry);

        while (opModeIsActive()) {
            follower.update();
            Scheduler.execute();

            intake.setPower(1.0);
            intakeServoLeft.setPower(1.0);
            intakeServoRight.setPower(-1.0);

            webcam.update();
            AprilTagClusterDetection target = webcam.getClosestCluster(getTeamColor());
            if (target != null) {
                telemetry.addData("Target", target.metadata.name);
                telemetry.addData("Distance (in)", "%.1f", target.ftcPose.range);
                telemetry.addData("Aim error (deg)", "%.1f", target.ftcPose.bearing + getAimOffset());
                telemetry.addData("Speed for this distance", "%.0f", Shooter.speedForDistance(target.ftcPose.range));
            } else {
                telemetry.addData("Target", "NOT FOUND");
            }

            //this set what is on the screen
            telemetry.addData("x", follower.pose().x());
            telemetry.addData("y", follower.pose().y());
            telemetry.addData("heading", Math.toDegrees(follower.pose().heading()));

            if (follower.currentPath() != null) {
                telemetry.addData("Current path distance remaining", follower.distanceToEndpoint());
                telemetry.addData("Path number", follower.pathIndex());
            }

            telemetry.update();
        }
        OpModeStorage.autonomousEndPose = follower.pose();
        //saves our position in that file
        shooter.stop();
        //then stops the shooter
    }

    protected abstract String getTeamColor();

    public double getAimOffset() {
        if (getTeamColor().startsWith("BLUE")){
            return 4.0;
        } else {
            return 6.0;
        }
    }

    protected boolean tagVisible() {
        return webcam.getClosestCluster(getTeamColor()) != null;
    }

    protected Command waitForTag(double ms) {
        return race(waitMs(ms), waitUntil(this::tagVisible));
    }

    //needs to add a waitForSpeed so we have a smart shoot on auto

    protected Command shot4IfTag(){
        return conditional(this::tagVisible,shooter.shoot4(),instant(()->{}));
    }
    protected Command waitIfTag(double ms){
        return conditional(this::tagVisible,waitMs(ms),instant(()->{}));
    }
    protected abstract Pose startPose();

    protected abstract Command autoRoutine();
}