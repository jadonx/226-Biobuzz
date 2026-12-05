package org.firstinspires.ftc.teamcode.auto;

import com.acmerobotics.roadrunner.Action;
import com.acmerobotics.roadrunner.Pose2d;
import com.acmerobotics.roadrunner.TranslationalVelConstraint;
import com.acmerobotics.roadrunner.VelConstraint;

import org.firstinspires.ftc.teamcode.auto.roadrunner.MecanumDrive;

public class AutoPaths {
    public enum Alliance {
        RED, BLUE
    }

    // Velocity constraints
    public static final VelConstraint FLOWER_INTAKE = new TranslationalVelConstraint(25);
    public static final VelConstraint NORMAL = new TranslationalVelConstraint(30);

    // SOLO AUTO
    public static final Pose2d SOLO_START_POSE = new Pose2d(59, -23, Math.toRadians(180));
    public static final Pose2d SOLO_PRE_INTAKE = new Pose2d(22, -45, Math.toRadians(270));
    public static final Pose2d SOLO_INTAKE_POSE = new Pose2d(22, -58, Math.toRadians(270));
    public static final Pose2d SOLO_INTAKE_POSE_RETRACT = new Pose2d(28 , -46, Math.toRadians(270));
    public static final Pose2d SOLO_DRIVE_TO_SHOOT_2_POSE = new Pose2d(-42.8, -24.5, Math.toRadians(0));
    public static final Pose2d SOLO_SHOOT_2_POSE = new Pose2d(-69.5, -7, Math.toRadians(0));
    public static final Pose2d SOLO_PARK_POSE = new Pose2d(-51.5 , -63, Math.toRadians(90));

    // DUO AUTO
    public static final Pose2d DUO_START_POSE = new Pose2d(-69, -1, Math.toRadians(0)); // -65 -12
    public static final Pose2d DUO_PRE_INTAKE = new Pose2d(-46, -28, Math.toRadians(180)); // -41 -24
    public static final Pose2d DUO_INTAKE_POSE = new Pose2d(-62, -28, Math.toRadians(180));
    public static final Pose2d DUO_DRIVE_TO_START_POSE = new Pose2d(-45, -1, Math.toRadians(0));
    public static final Pose2d DUO_PARK_POSE = new Pose2d(-34, -64, Math.toRadians(90));

    public static Pose2d getPose(Pose2d redPose, Alliance alliance) {
        if (alliance == Alliance.RED) {
            return redPose;
        }
        // Mirror across X-axis (flip Y and negate heading)
        return new Pose2d(
                -redPose.position.x,
                -redPose.position.y,
                getAngle(redPose.heading.toDouble(), alliance)
        );
    }

    public static double getAngle(double redAngleRad, Alliance alliance) {
        return (alliance == Alliance.RED) ? redAngleRad : redAngleRad + Math.toRadians(180);
    }

    // SOLO AUTO ACTIONS

    public static Action driveToRedFlowerIntake(MecanumDrive drive, Alliance alliance) {
        Pose2d start = getPose(SOLO_START_POSE, alliance);
        Pose2d preIntake = getPose(SOLO_PRE_INTAKE, alliance);
        Pose2d intake = getPose(SOLO_INTAKE_POSE, alliance);

        return drive.actionBuilder(start)
                .strafeToLinearHeading(preIntake.position, preIntake.heading, NORMAL)
                .strafeTo(intake.position, FLOWER_INTAKE)
                .waitSeconds(1)
//                .strafeTo(INTAKE_POSE_RETRACT.position, SLOW)
//                .strafeTo(INTAKE_POSE.position, SLOW)
                .build();
    }

    public static Action driveToOppositeGoal(MecanumDrive drive, Alliance alliance) {
        Pose2d intake = getPose(SOLO_INTAKE_POSE, alliance);
        Pose2d driveToShoot = getPose(SOLO_DRIVE_TO_SHOOT_2_POSE, alliance);
        Pose2d shoot2Position = getPose(SOLO_SHOOT_2_POSE, alliance);

        return drive.actionBuilder(intake)
                .strafeToSplineHeading(driveToShoot.position, driveToShoot.heading, NORMAL)
                .splineToConstantHeading(shoot2Position.position, getAngle(Math.toRadians(135), alliance))
                .build();
    }

    public static Action driveToRedPark(MecanumDrive drive, Alliance alliance) {
        Pose2d shoot2Position = getPose(SOLO_SHOOT_2_POSE, alliance);
        Pose2d parkPosition = getPose(SOLO_PARK_POSE, alliance);

        return drive.actionBuilder(shoot2Position)
                .setTangent(getAngle(Math.toRadians(0), alliance))
                .splineToSplineHeading(new Pose2d(parkPosition.position, parkPosition.heading), getAngle(Math.toRadians(-90), alliance), NORMAL)
                .build();
    }

    // DUO AUTO ACTIONS

    public static Action driveToRedFlowerIntakeDuo(MecanumDrive drive, Alliance alliance) {
        Pose2d start = getPose(DUO_START_POSE, alliance);
        Pose2d preIntake = getPose(DUO_PRE_INTAKE, alliance);
        Pose2d intake = getPose(DUO_INTAKE_POSE, alliance);

        return drive.actionBuilder(start)
                .strafeToLinearHeading(preIntake.position, preIntake.heading, NORMAL)
                .strafeTo(intake.position, FLOWER_INTAKE)
                .waitSeconds(1)
//                .strafeTo(INTAKE_POSE_RETRACT.position, SLOW)
//                .strafeTo(INTAKE_POSE.position, SLOW)
                .build();
    }

    public static Action driveToRedStartDuo(MecanumDrive drive, Alliance alliance) {
        Pose2d intake = getPose(DUO_INTAKE_POSE, alliance);
        Pose2d driveToStart = getPose(DUO_DRIVE_TO_START_POSE, alliance);
        Pose2d start = getPose(DUO_START_POSE, alliance);

        return drive.actionBuilder(intake)
                .strafeToSplineHeading(driveToStart.position, driveToStart.heading, NORMAL)
                .splineToConstantHeading(start.position, getAngle(Math.toRadians(135), alliance))
                .build();
    }

    public static Action driveToRedParkDuo(MecanumDrive drive, Alliance alliance) {
        Pose2d shoot = getPose(DUO_START_POSE, alliance);
        Pose2d park = getPose(DUO_PARK_POSE, alliance);

        return drive.actionBuilder(shoot)
                .setTangent(getAngle(Math.toRadians(0), alliance))
                .splineToSplineHeading(new Pose2d(park.position, park.heading), getAngle(Math.toRadians(-90), alliance), NORMAL)
                .build();
    }
}
