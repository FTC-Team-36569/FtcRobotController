package org.firstinspires.ftc.teamcode.auto;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;

@Autonomous(name = "Path1 Blue", group = "Autonomous")
public class Path1Blue extends Path1 {
    @Override
    protected String getTeamColor() {
        return "BLUE";
    }
}
