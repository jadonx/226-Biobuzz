//package org.firstinspires.ftc.teamcode.archived.auto.test;
//
//import com.acmerobotics.roadrunner.Pose2d;
//import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
//import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
//
//import org.firstinspires.ftc.teamcode.archived.auto.AutoPaths;
//import org.firstinspires.ftc.teamcode.archived.auto.roadrunner.MecanumDrive;
//import org.firstinspires.ftc.teamcode.robot.subsystems.pinpoint.PoseStorage;
//import org.firstinspires.ftc.teamcode.robot.subsystems.turret.Turret;
//
//@Autonomous(name = "TestPoseStorage", group = "Test")
//public class TestPoseStorage extends LinearOpMode {
//    Pose2d startPose = AutoPaths.getPose(AutoPaths.SOLO_START_POSE, AutoPaths.Alliance.RED);
//    MecanumDrive drive;
//    Turret turret;
//
//    @Override
//    public void runOpMode() throws InterruptedException {
//        drive = new MecanumDrive(hardwareMap, startPose);
//        turret = new Turret(hardwareMap);
//        turret.resetTurretEncoder();
//        turret.setTurretBehavior();
//        PoseStorage.updateFromRoadRunner(startPose);
//
//        while (!isStarted() && !isStopRequested()) {
//            drive.updatePoseEstimate();
//            PoseStorage.updateFromRoadRunner(drive.localizer.getPose());
//            // telemetry.addData("drive.pose", drive.pose);
//
//            // TODO: Make sure the localizer matches the points in auto path
//            telemetry.addData("RR Pose (in, deg)", "%.1f, %.1f, %.1f°",
//                    drive.localizer.getPose().position.x, drive.localizer.getPose().position.y, Math.toDegrees(drive.localizer.getPose().heading.toDouble()));
//
//            // TODO: Make sure the pose storage conversion
//            telemetry.addData("PoseStorage (Pinpoint frame)", "%.1f, %.1f, %.1f°",
//                    PoseStorage.getX(), PoseStorage.getY(), PoseStorage.getHeading());
//            telemetry.update();
//        }
//    }
//}
