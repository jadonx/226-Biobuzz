package org.firstinspires.ftc.teamcode.robot.subsystems.pinpoint;

public class PoseStorage {
    public static double xCoord;
    public static double yCoord;
    public static double heading;

    public PoseStorage(double x, double y, double head) {
        xCoord = x;
        yCoord = y;
        heading = head;
    }

    public static void updatePose(double x, double y, double head) {
        xCoord = x;
        yCoord = y;
        heading = head;
    }

    public static void resetPose() {
        xCoord = 0;
        yCoord = 0;
        heading = 0;
    }

    public static double getX() {
        return xCoord;
    }

    public static double getY() {
        return yCoord;
    }

    public static double getHeading() {
        return heading;
    }
}