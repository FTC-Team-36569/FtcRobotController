package org.firstinspires.ftc.teamcode.auto;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;

@Autonomous(name = "Path2 Red", group = "Autonomous")
public class Path2Red extends Path2 {
    @Override
    protected String getTeamColor() {
        return "RED";
    }
}
