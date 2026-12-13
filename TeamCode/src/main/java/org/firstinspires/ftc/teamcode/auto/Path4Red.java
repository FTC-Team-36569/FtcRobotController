package org.firstinspires.ftc.teamcode.auto;


import com.qualcomm.robotcore.eventloop.opmode.Autonomous;

@Autonomous(name = "Path4 red", group = "Autonomous")
public class Path4Red extends path4 {
    @Override
    protected String getTeamColor() {
        return "RED";
    }
}