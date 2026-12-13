package org.firstinspires.ftc.teamcode.auto;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;

@Autonomous(name = "Path1 Red", group = "Autonomous")
public class Path1Red extends Path1 {
    @Override
    protected String getTeamColor() {
        return "RED";
    }
}
