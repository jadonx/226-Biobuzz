package org.firstinspires.ftc.teamcode.auto.test;

import androidx.annotation.NonNull;

import com.acmerobotics.dashboard.telemetry.TelemetryPacket;
import com.acmerobotics.roadrunner.Action;
import com.acmerobotics.roadrunner.ParallelAction;
import com.acmerobotics.roadrunner.Pose2d;
import com.acmerobotics.roadrunner.SequentialAction;
import com.acmerobotics.roadrunner.TrajectoryActionBuilder;
import com.acmerobotics.roadrunner.TranslationalVelConstraint;
import com.acmerobotics.roadrunner.Vector2d;
import com.acmerobotics.roadrunner.VelConstraint;
import com.acmerobotics.roadrunner.ftc.Actions;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.Disabled;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;

import org.firstinspires.ftc.teamcode.auto.roadrunner.MecanumDrive;

@Autonomous(name="TestPath", group="AutoTest")
public class TestPath extends LinearOpMode {
    MecanumDrive drive;

    @Override
    public void runOpMode() throws InterruptedException {
        Pose2d startPose = new Pose2d(64, -11, Math.toRadians(180));

        drive = new MecanumDrive(hardwareMap, startPose);

        VelConstraint slow = new TranslationalVelConstraint(5);
        VelConstraint normal = new TranslationalVelConstraint(60);

        Action testPath = drive.actionBuilder(startPose)
                .waitSeconds(2.5)
                .strafeToLinearHeading(new Vector2d(23.5, -50.5), Math.toRadians(270), normal)
                .strafeTo(new Vector2d(23.5, -60.5), slow)
                .waitSeconds(2.5)
                .strafeToSplineHeading(new Vector2d(-36, -36), Math.toRadians(0), normal)
                .splineToConstantHeading(new Vector2d(-64, -9), Math.toRadians(135))
                .waitSeconds(2.5)
                .setTangent(Math.toRadians(0))
                .splineToSplineHeading(new Pose2d(-38, -60, Math.toRadians(90)), Math.toRadians(-90), normal).build();

        // turret.goToAngle(170);

        waitForStart();

        if (isStopRequested()) return;

        Actions.runBlocking(
                new SequentialAction(
                        testPath
                )
        );
    }
}