package org.firstinspires.ftc.teamcode.auto;


import com.qualcomm.robotcore.eventloop.opmode.Autonomous;

@Autonomous(name = "Path4 Blue", group = "Autonomous")
public class Path4Blue extends path4 {
    @Override
    protected String getTeamColor() {
        return "BLUE";
    }
}