//package org.firstinspires.ftc.teamcode.teleop.test;
//
//import com.acmerobotics.dashboard.FtcDashboard;
//import com.acmerobotics.dashboard.canvas.Canvas;
//import com.acmerobotics.dashboard.config.Config;
//import com.acmerobotics.dashboard.telemetry.TelemetryPacket;
//import com.acmerobotics.roadrunner.Pose2d;
//import com.qualcomm.robotcore.eventloop.opmode.OpMode;
//import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
//
//import org.firstinspires.ftc.teamcode.archived.auto.roadrunner.Drawing;
//import org.firstinspires.ftc.teamcode.robot.Constants;
//import org.firstinspires.ftc.teamcode.robot.Robot;
//import org.firstinspires.ftc.teamcode.robot.subsystems.pinpoint.PoseStorage;
//
//@Config
//@TeleOp(name = "ShootOnTheMoveTest", group = "Test")
//public class ShootOnTheMoveTest extends OpMode {
//    Robot robot;
//    public static double VELOCITY_SCALE = 0.25;
//    FtcDashboard dashboard;
//    TelemetryPacket packet;
//
//    @Override
//    public void init() {
//        robot = new Robot(hardwareMap, gamepad1, Constants.AllianceColor.BLUE);
//        dashboard = FtcDashboard.getInstance();
//    }
//
//    @Override
//    public void loop() {
//        robot.update();
//
//        packet = new TelemetryPacket(false);
//
//        double x = robot.getX();
//        double y = robot.getY();
//        double vx = robot.getVelocityX();
//        double vy = robot.getVelocityY();
//
//        packet.put("Target RPM", robot.getTargetRPM());
//        packet.put("Current RPM", robot.getCurrentRPM());
//        packet.put("Distance", robot.getDistance());
//        packet.put("X", x);
//        packet.put("Y", y);
//        packet.put("Vx", vx);
//        packet.put("Vy", vy);
//        packet.put("Error", robot.getTurretAngleError());
//
//        packet.fieldOverlay().drawImage("/images/biobuzz-field-image.png", 72, 72, 144, 144, Math.PI, 72, 72, true);
//
//        packet.fieldOverlay().setStroke("#00BFFF");
//        Drawing.drawRobot(
//                packet.fieldOverlay(),
//                new Pose2d(x, y, robot.getHeadingRadians())
//        );
//
//        double endX = x + vx * VELOCITY_SCALE;
//        double endY = y + vy * VELOCITY_SCALE;
//        drawVector(packet.fieldOverlay(), x, y, endX, endY, "#FFD700");
//
//        dashboard.sendTelemetryPacket(packet);
//
//        telemetry.addData("storage x ", PoseStorage.getX());
//        telemetry.addData("storage y ", PoseStorage.getY());
//        telemetry.addData("storage heading ", PoseStorage.getHeading());
//
//        telemetry.update();
//    }
//
//    private void drawVector(Canvas canvas, double x1, double y1, double x2, double y2, String color) {
//        double length = Math.hypot(x2 - x1, y2 - y1);
//        if (length < 0.5) return; // Don't draw tiny jitter when stopped
//
//        canvas.setStroke(color);
//        canvas.setStrokeWidth(2);
//        canvas.strokeLine(x1, y1, x2, y2);
//
//        // Arrowhead
//        double angle = Math.atan2(y2 - y1, x2 - x1);
//        double headLen = 2.0; // inches
//        double headAngle = Math.toRadians(25);
//
//        canvas.strokeLine(x2, y2,
//                x2 - headLen * Math.cos(angle - headAngle),
//                y2 - headLen * Math.sin(angle - headAngle));
//        canvas.strokeLine(x2, y2,
//                x2 - headLen * Math.cos(angle + headAngle),
//                y2 - headLen * Math.sin(angle + headAngle));
//    }
//}