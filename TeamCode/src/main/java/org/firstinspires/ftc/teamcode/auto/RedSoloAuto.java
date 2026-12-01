package org.firstinspires.ftc.teamcode.auto;

import com.acmerobotics.roadrunner.Pose2d;
import com.acmerobotics.roadrunner.TranslationalVelConstraint;
import com.acmerobotics.roadrunner.VelConstraint;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;

import org.firstinspires.ftc.teamcode.auto.roadrunner.MecanumDrive;

public class RedSoloAuto extends LinearOpMode {
    MecanumDrive drive;

    @Override
    public void runOpMode() throws InterruptedException {
        VelConstraint slow = new TranslationalVelConstraint(5);
        VelConstraint normal = new TranslationalVelConstraint(60);

        Pose2d startPose = new Pose2d(64, -17, Math.toRadians(180));

        drive = new MecanumDrive(hardwareMap, startPose);


    }
}
