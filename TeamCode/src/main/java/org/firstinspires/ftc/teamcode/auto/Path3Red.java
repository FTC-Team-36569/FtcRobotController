package org.firstinspires.ftc.teamcode.auto;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;

@Autonomous(name = "Path3 Red", group = "Autonomous")
public class Path3Red extends Path3 {
    @Override
    protected String getTeamColor() {
        return "RED";
    }
}
