package org.firstinspires.ftc.teamcode.teleop;

import com.acmerobotics.dashboard.FtcDashboard;
import com.acmerobotics.dashboard.config.Config;
import com.acmerobotics.dashboard.telemetry.TelemetryPacket;
import com.acmerobotics.roadrunner.Pose2d;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;
import org.firstinspires.ftc.teamcode.auto.roadrunner.Drawing;
import org.firstinspires.ftc.teamcode.robot.Constants;
import org.firstinspires.ftc.teamcode.robot.Robot;
import org.firstinspires.ftc.teamcode.robot.subsystems.pinpoint.PoseStorage;

@Config
@TeleOp(name = "RedTeleOp", group = "TeleOp")
public class RedTeleOp extends OpMode {
    Robot robot;

    FtcDashboard dashboard;
    TelemetryPacket packet;

    public static double targetRPM;

    @Override
    public void init() {
        robot = new Robot(hardwareMap, gamepad1, Constants.AllianceColor.RED);

        // dashboard = FtcDashboard.getInstance();
    }

    @Override
    public void loop() {
        robot.update();

        /*
        packet = new TelemetryPacket(false);

        packet.put("Target RPM", robot.getTargetRPM());
        packet.put("Current RPM", robot.getCurrentRPM());
        packet.put("Distance", robot.getDistance());
        packet.put("X", robot.getX());
        packet.put("Y", robot.getY());
        packet.put("Error", robot.getTurretAngleError());
        packet.put("Target Angle", robot.getTurretTargetAngle());
        packet.put("Current Angle", robot.getTurretCurrentAngle());

        packet.fieldOverlay().drawImage("/images/biobuzz-field-image.png", 72, 72, 144, 144, Math.PI, 72, 72, true);

        packet.fieldOverlay().setStroke("#00BFFF");
        Drawing.drawRobot(
                packet.fieldOverlay(),
                new Pose2d(robot.getX(), robot.getY(), robot.getHeadingRadians())
        );

        dashboard.sendTelemetryPacket(packet);

        telemetry.addData("storage x ", PoseStorage.getX());
        telemetry.addData("storage y ", PoseStorage.getY());
        telemetry.addData("storage heading ", PoseStorage.getHeading());

        telemetry.update();
        */
    }
}