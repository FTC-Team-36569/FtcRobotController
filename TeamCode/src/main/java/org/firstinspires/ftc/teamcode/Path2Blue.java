package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;

@Autonomous(name = "Path2 Blue", group = "Autonomous")
public class Path2Blue extends Path2 {
    @Override
    protected String getTeamColor() {
        return "BLUE";
    }
}