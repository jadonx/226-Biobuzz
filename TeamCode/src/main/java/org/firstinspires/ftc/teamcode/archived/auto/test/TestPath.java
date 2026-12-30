//package org.firstinspires.ftc.teamcode.archived.auto.test;
//
//import com.acmerobotics.roadrunner.SequentialAction;
//import com.acmerobotics.roadrunner.ftc.Actions;
//import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
//import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
//
//import org.firstinspires.ftc.teamcode.archived.auto.AutoPaths;
//import org.firstinspires.ftc.teamcode.archived.auto.roadrunner.MecanumDrive;
//
//@Autonomous(name="TestPath", group="Test")
//public class TestPath extends LinearOpMode {
//    MecanumDrive drive;
//
//    @Override
//    public void runOpMode() throws InterruptedException {
//        drive = new MecanumDrive(hardwareMap, AutoPaths.SOLO_START_POSE);
//
//        // turret.goToAngle(170);
//
//        waitForStart();
//
//        if (isStopRequested()) return;
//
//        Actions.runBlocking(
//                new SequentialAction(
//                        AutoPaths.driveToRedFlowerIntake(drive, AutoPaths.Alliance.RED)
//                )
//        );
//    }
//}