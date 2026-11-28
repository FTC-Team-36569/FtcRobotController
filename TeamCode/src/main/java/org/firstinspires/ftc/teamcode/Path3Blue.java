package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;

@Autonomous(name = "Path3 Blue", group = "Autonomous")
public class Path3Blue extends Path3 {
    @Override
    protected String getTeamColor() {
        return "BLUE";
    }
}