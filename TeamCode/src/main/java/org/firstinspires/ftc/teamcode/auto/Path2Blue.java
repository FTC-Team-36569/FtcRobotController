package org.firstinspires.ftc.teamcode.auto;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;

@Autonomous(name = "Path2 Blue", group = "Autonomous")
public class Path2Blue extends Path2 {
    @Override
    protected String getTeamColor() {
        return "BLUE";
    }
}