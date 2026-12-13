package org.firstinspires.ftc.teamcode.mechanisms;


import static com.pedropathing.ivy.commands.Commands.instant;
import static com.pedropathing.ivy.commands.Commands.waitMs;
import static com.pedropathing.ivy.groups.Groups.sequential;

import com.pedropathing.ivy.CommandBuilder;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.Servo;


public class FlowerArm {

    public static double upPose = 0.8;
    public static double downPose = 0.27;
    public static long unloadTimeMS = 600;

    private final Servo leftFlower;
    private final Servo rightFlower;
    private boolean unloading = false;

    public FlowerArm (HardwareMap hardwareMap) {
    leftFlower = hardwareMap.get(Servo.class, "leftFlower");
    rightFlower = hardwareMap.get(Servo.class, "rightFlower");
    rightFlower.setDirection(Servo.Direction.REVERSE);
    }

    private void setPosition(double pos) {

        leftFlower.setPosition(pos + 0.2);
        rightFlower.setPosition(pos);
    }

    public void up() {setPosition(upPose); unloading = false;}
    public void unload () {setPosition(downPose); unloading = true;}

    public CommandBuilder unloadCommand() {
        return sequential(
                instant(this::unload),
                waitMs(unloadTimeMS),
                instant(this::up)

        );
    }
}