package org.firstinspires.ftc.teamcode.teleop;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.robot.Constants;
import org.firstinspires.ftc.teamcode.robot.Robot;
import org.firstinspires.ftc.teamcode.robot.subsystems.pinpoint.OpModeStorage;

@TeleOp(name = "BlueTeleOp", group = "!TeleOp")
public class BlueTeleOp extends OpMode {
    Robot robot;

    @Override
    public void init() {
        robot = new Robot(hardwareMap, gamepad1, Constants.AllianceColor.BLUE);
    }

    @Override
    public void start(){
        robot.follower.setPose(OpModeStorage.autonomousEndPose);
        robot.follower.update();
    }

    @Override
    public void loop() {
        robot.update();
    }
}