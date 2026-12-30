//package org.firstinspires.ftc.teamcode.robot.subsystems.pinpoint;
//
//import androidx.annotation.NonNull;
//
//import com.acmerobotics.dashboard.telemetry.TelemetryPacket;
//import com.pedropathing.math.Pose;
//
//import java.util.function.Supplier;
//
//public class PoseStorage {
//    public static double xCoord;
//    public static double yCoord;
//    public static double heading;
//
//    public PoseStorage(double x, double y, double head) {
//        xCoord = x;
//        yCoord = y;
//        heading = head;
//    }
//
//    public static void updatePose(double x, double y, double head) {
//        xCoord = x;
//        yCoord = y;
//        heading = head;
//    }
//
//    public static void resetPose() {
//        xCoord = 0;
//        yCoord = 0;
//        heading = 0;
//    }
//
//    public static double getX() {
//        return xCoord;
//    }
//
//    public static double getY() {
//        return yCoord;
//    }
//
//    public static double getHeading() {
//        return heading;
//    }
//    public static void updateFromPedro(Pose pedroPose) {
//        double pedroX = pedroPose.x();
//        double pedroY = pedroPose.y();
//        double pedroDeg = Math.toDegrees(pedroPose.heading());
//
//        // 180° flip of Pedro's [0, 144] visualizer frame with CCW-increasing heading
//        xCoord = 144.0 - pedroX;
//        yCoord = 144.0 - pedroY;
//        heading = normalizeDegrees(pedroDeg + 180.0);
//    }
//    public static void updateFromRoadRunner(Pose2d rrPose) {
//        double rrX = rrPose.position.x;
//        double rrY = rrPose.position.y;
//        double rrDeg = Math.toDegrees(rrPose.heading.toDouble());
//
//        // Pinpoint X+ = RR Y-  =>  pinpointX = -rrY
//        // Pinpoint Y+ = RR X+  =>  pinpointY = rrX
//        xCoord = -rrY;
//        yCoord = rrX;
//        heading = normalizeDegrees(rrDeg + 90.0);
//    }
//
//    private static double normalizeDegrees(double deg) {
//        while (deg > 180.0) deg -= 360.0;
//        while (deg <= -180.0) deg += 360.0;
//        return deg;
//    }
//}