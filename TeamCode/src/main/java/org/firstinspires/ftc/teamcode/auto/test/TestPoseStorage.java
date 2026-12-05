package org.firstinspires.ftc.teamcode.auto.test;

import com.acmerobotics.roadrunner.Pose2d;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;

import org.firstinspires.ftc.teamcode.auto.AutoPaths;
import org.firstinspires.ftc.teamcode.auto.roadrunner.MecanumDrive;
import org.firstinspires.ftc.teamcode.robot.subsystems.pinpoint.PoseStorage;

@Autonomous(name = "TestPoseStorage", group = "Test")
public class TestPoseStorage extends LinearOpMode {
    Pose2d startPose = AutoPaths.getPose(AutoPaths.SOLO_START_POSE, AutoPaths.Alliance.RED);
    MecanumDrive drive;

    @Override
    public void runOpMode() throws InterruptedException {
        drive = new MecanumDrive(hardwareMap, startPose);
        PoseStorage.updateFromRoadRunner(startPose);

        while (!isStarted() && !isStopRequested()) {
            drive.updatePoseEstimate();
            PoseStorage.updateFromRoadRunner(drive.localizer.getPose());
            // telemetry.addData("drive.pose", drive.pose);

            // TODO: Make sure the localizer matches the points in auto path
            telemetry.addData("RR Pose (in, deg)", "%.1f, %.1f, %.1f°",
                    drive.localizer.getPose().position.x, drive.localizer.getPose().position.y, Math.toDegrees(drive.localizer.getPose().heading.toDouble()));

            // TODO: Make sure the pose storage conversion
            telemetry.addData("PoseStorage (Pinpoint frame)", "%.1f, %.1f, %.1f°",
                    PoseStorage.getX(), PoseStorage.getY(), PoseStorage.getHeading());
            telemetry.update();
        }
    }
}
