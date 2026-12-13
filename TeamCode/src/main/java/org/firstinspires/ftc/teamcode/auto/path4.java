package org.firstinspires.ftc.teamcode.auto;

import static com.pedropathing.ivy.commands.Commands.instant;
import static com.pedropathing.ivy.groups.Groups.sequential;
import static com.pedropathing.ivy.pedro.PedroCommands.follow;

import com.pedropathing.api.Paths;
import com.pedropathing.api.PoseFactory;
import com.pedropathing.ivy.Command;
import com.pedropathing.math.Pose;
import com.pedropathing.paths.Path;

import org.firstinspires.ftc.teamcode.mechanisms.FlowerArm;
import org.firstinspires.ftc.teamcode.pedro.BaseLinearOpMode;

public abstract class path4 extends BaseLinearOpMode {



    //this set the points
    private final PoseFactory poseFactory = PoseFactory.degrees();

    private final Pose start = poseFactory.of(10.7757, 133.6652, 90);
    private final Pose path1 = poseFactory.of(10.9024, 120.3679, 0);

    @Override
    protected Pose startPose() {
        return start;
    }

    private FlowerArm flowerArm;

    @Override
    public Command autoRoutine() {
        if (flowerArm == null) {
            flowerArm = new FlowerArm(hardwareMap);
        }

        return sequential(
                instant(() -> flowerArm.up()),
                follow(follower, path1())
        );
    }

    public Path path1() {
        return Paths.line(start, path1).linear(start, path1);
    }
}