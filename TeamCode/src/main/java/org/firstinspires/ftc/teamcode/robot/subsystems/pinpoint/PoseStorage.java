package org.firstinspires.ftc.teamcode.robot.subsystems.pinpoint;

import androidx.annotation.NonNull;

import com.acmerobotics.dashboard.telemetry.TelemetryPacket;
import com.acmerobotics.roadrunner.Action;
import com.acmerobotics.roadrunner.InstantAction;
import com.acmerobotics.roadrunner.Pose2d;

import java.util.function.Supplier;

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

    public static void updateFromRoadRunner(Pose2d rrPose) {
        double rrX = rrPose.position.x;
        double rrY = rrPose.position.y;
        double rrDeg = Math.toDegrees(rrPose.heading.toDouble());

        // Pinpoint X+ = RR Y-  =>  pinpointX = -rrY
        // Pinpoint Y+ = RR X+  =>  pinpointY = rrX
        xCoord = -rrY;
        yCoord = rrX;
        heading = normalizeDegrees(rrDeg + 90.0);
    }

    private static double normalizeDegrees(double deg) {
        while (deg > 180.0) deg -= 360.0;
        while (deg <= -180.0) deg += 360.0;
        return deg;
    }

    // AUTO ACTIONS
    public static Action continuousUpdateFromRR(Supplier<Pose2d> rrPoseSupplier) {
        return new Action() {
            @Override
            public boolean run(@NonNull TelemetryPacket packet) {
                updateFromRoadRunner(rrPoseSupplier.get());
                return true;
            }
        };
    }

    public static Action updateOnceAction(Supplier<Pose2d> poseSupplier) {
        return new InstantAction(() -> updatePose(poseSupplier.get().position.x, poseSupplier.get().position.y, poseSupplier.get().heading.toDouble()));
    }
}