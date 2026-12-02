package org.firstinspires.ftc.teamcode.auto;

import com.acmerobotics.roadrunner.Action;
import com.acmerobotics.roadrunner.Pose2d;
import com.acmerobotics.roadrunner.TranslationalVelConstraint;
import com.acmerobotics.roadrunner.VelConstraint;

import org.firstinspires.ftc.teamcode.auto.roadrunner.MecanumDrive;

public class AutoPaths {
    // Velocity constraints
    public static final VelConstraint SLOW = new TranslationalVelConstraint(5);
    public static final VelConstraint NORMAL = new TranslationalVelConstraint(60);

    public static final Pose2d START_POSE = new Pose2d(-64, -11, Math.toRadians(180));
    public static final Pose2d PRE_INTAKE = new Pose2d(23.5, -50.5, Math.toRadians(270));
    public static final Pose2d INTAKE_POSE = new Pose2d(23.5, -60.5, Math.toRadians(270));
    public static final Pose2d DRIVE_TO_SHOOT_2_POSE = new Pose2d(-36, -36, Math.toRadians(0));
    public static final Pose2d SHOOT_2_POSE = new Pose2d(-64, -9, Math.toRadians(0));
    public static final Pose2d PARK_POSE = new Pose2d(-38, -60, Math.toRadians(90));

    public static Action driveToIntake(MecanumDrive drive) {
        return drive.actionBuilder(START_POSE)
                .strafeToLinearHeading(PRE_INTAKE.position, PRE_INTAKE.heading, NORMAL)
                .strafeTo(INTAKE_POSE.position, SLOW)
                .build();
    }
}
