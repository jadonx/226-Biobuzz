package org.firstinspires.ftc.teamcode.auto;

import com.acmerobotics.roadrunner.Action;
import com.acmerobotics.roadrunner.Pose2d;
import com.acmerobotics.roadrunner.TranslationalVelConstraint;
import com.acmerobotics.roadrunner.VelConstraint;

import org.firstinspires.ftc.teamcode.auto.roadrunner.MecanumDrive;

public class AutoPaths {
    // Velocity constraints
    public static final VelConstraint FLOWER_INTAKE = new TranslationalVelConstraint(50);
    public static final VelConstraint NORMAL = new TranslationalVelConstraint(60);

    public static final Pose2d START_POSE = new Pose2d(64, -11, Math.toRadians(180));
    public static final Pose2d PRE_INTAKE = new Pose2d(28, -35 , Math.toRadians(270));
    public static final Pose2d INTAKE_POSE = new Pose2d(28 , -52, Math.toRadians(270));
    public static final Pose2d INTAKE_POSE_RETRACT = new Pose2d(28 , -46, Math.toRadians(270));
    public static final Pose2d DRIVE_TO_SHOOT_2_POSE = new Pose2d(-36, -36, Math.toRadians(0));
    public static final Pose2d SHOOT_2_POSE = new Pose2d(-64, -4, Math.toRadians(0));
    public static final Pose2d PARK_POSE = new Pose2d(-38, -50, Math.toRadians(90));

    // Red duo auto paths
    public static final Pose2d DUO_START_POSE = new Pose2d(-65, -12, Math.toRadians(0));
    public static final Pose2d DUO_PRE_INTAKE = new Pose2d(-41, -24, Math.toRadians(180));
    public static final Pose2d DUO_INTAKE_POSE = new Pose2d(-56, -24, Math.toRadians(180));
    public static final Pose2d DUO_DRIVE_TO_START_POSE = new Pose2d(-41, -12, Math.toRadians(0));
    public static final Pose2d DUO_PARK_POSE = new Pose2d(-27, -65, Math.toRadians(90));


    public static Action driveToRedFlowerIntake(MecanumDrive drive) {
        return drive.actionBuilder(START_POSE)
                .strafeToLinearHeading(PRE_INTAKE.position, PRE_INTAKE.heading, NORMAL)
                .strafeTo(INTAKE_POSE.position, FLOWER_INTAKE)
                .waitSeconds(1)
//                .strafeTo(INTAKE_POSE_RETRACT.position, SLOW)
//                .strafeTo(INTAKE_POSE.position, SLOW)
                .build();
    }

    public static Action driveToOppositeRedGoal(MecanumDrive drive) {
        return drive.actionBuilder(INTAKE_POSE)
                .strafeToSplineHeading(DRIVE_TO_SHOOT_2_POSE.position, DRIVE_TO_SHOOT_2_POSE.heading, NORMAL)
                .splineToConstantHeading(SHOOT_2_POSE.position, Math.toRadians(135))
                .build();
    }

    public static Action driveToRedPark(MecanumDrive drive) {
        return drive.actionBuilder(SHOOT_2_POSE)
                .setTangent(Math.toRadians(0))
                .splineToSplineHeading(new Pose2d(PARK_POSE.position, PARK_POSE.heading), Math.toRadians(-90), NORMAL)
                .build();
    }

    public static Action driveToRedFlower() {

    }
}
