//package org.firstinspires.ftc.teamcode.teleop.test;
//
//import com.acmerobotics.dashboard.FtcDashboard;
//import com.acmerobotics.dashboard.config.Config;
//import com.acmerobotics.dashboard.telemetry.TelemetryPacket;
//import com.acmerobotics.roadrunner.Pose2d;
//import com.qualcomm.robotcore.eventloop.opmode.OpMode;
//import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
//
//import org.firstinspires.ftc.teamcode.archived.auto.roadrunner.Drawing;
//import org.firstinspires.ftc.teamcode.robot.Constants;
//import org.firstinspires.ftc.teamcode.robot.Robot;
//
//@Config
//@TeleOp(name = "PrototypeTest", group = "Test")
//public class PrototypeTest extends OpMode {
//    Robot robot;
//
//    FtcDashboard dashboard;
//    TelemetryPacket packet;
//
//    @Override
//    public void init() {
//        robot = new Robot(hardwareMap, gamepad1, Constants.AllianceColor.BLUE);
//        robot.resetPinpointZero();
//
//        dashboard = FtcDashboard.getInstance();
//    }
//
//    @Override
//    public void loop() {
//        robot.update();
//
//        packet = new TelemetryPacket(false);
//
//        packet.put("Target RPM", robot.getTargetRPM());
//        packet.put("Current RPM", robot.getCurrentRPM());
//        packet.put("Distance", robot.getDistance());
//        packet.put("X", robot.getX());
//        packet.put("Y", robot.getY());
//        packet.put("Heading", robot.getHeadingDegrees());
//        packet.put("Error", robot.getTurretAngleError());
//        packet.put("Target Angle", robot.getTurretTargetAngle());
//        packet.put("Current Angle", robot.getTurretCurrentAngle());
//
//
//        packet.fieldOverlay().drawImage("/images/biobuzz-field-image.png", 72, 72, 144, 144, Math.PI, 72, 72, true);
//
//        packet.fieldOverlay().setStroke("#00BFFF");
//        Drawing.drawRobot(
//                packet.fieldOverlay(),
//                new Pose2d(robot.getX(), robot.getY(), robot.getHeadingRadians())
//        );
//
//        dashboard.sendTelemetryPacket(packet);
//    }
//}