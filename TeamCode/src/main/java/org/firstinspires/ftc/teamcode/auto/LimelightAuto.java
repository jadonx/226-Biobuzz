package org.firstinspires.ftc.teamcode.auto;

import com.pedropathing.follower.Follower;
import com.pedropathing.ivy.Command;
import com.pedropathing.ivy.Scheduler;
import com.pedropathing.math.Pose;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;

import static com.pedropathing.ivy.Scheduler.schedule;
import static com.pedropathing.ivy.commands.Commands.waitMs;
import static com.pedropathing.ivy.groups.Groups.parallel;
import static com.pedropathing.ivy.groups.Groups.sequential;
import static com.pedropathing.ivy.pedro.PedroCommands.follow;

import org.firstinspires.ftc.teamcode.auto.pedro.PedroConstants;
import org.firstinspires.ftc.teamcode.robot.subsystems.flowerintake.FlowerIntake;
import org.firstinspires.ftc.teamcode.robot.subsystems.intake.Intake;
import org.firstinspires.ftc.teamcode.robot.subsystems.limelight.Limelight;
import org.firstinspires.ftc.teamcode.robot.subsystems.pinpoint.OpModeStorage;
import org.firstinspires.ftc.teamcode.robot.subsystems.shooter.Shooter;
import org.firstinspires.ftc.teamcode.robot.subsystems.transfer.Transfer;
import org.firstinspires.ftc.teamcode.robot.subsystems.turret.Turret;

@Autonomous(name="LimelightAuto", group="!Auto", preselectTeleOp = "BlueTeleOp")
public class LimelightAuto extends OpMode {
    private final double TRANSFER_SPEED = 0.9;
    Shooter shooter;
    Intake intake;
    Transfer transfer;
    Turret turret;
    FlowerIntake flowerIntake;
    Limelight limelight;
    Follower follower;
    PedroPaths paths;

    boolean hiveUp;

    private Command firstShot() {
        int FIRST_SHOT_RPM = 4300;
        int FIRST_SHOT_ANGLE = 255;

        return sequential(
                // shooter.setTargetRPMCommand(FIRST_SHOT_RPM),
                // turret.setTargetAngleCommand(FIRST_SHOT_ANGLE),
                shooter.waitUntilAtSpeedCommand(2),
                parallel(
                        intake.startIntake(1),
                        transfer.runForSeconds(1.5, TRANSFER_SPEED)
                )
        );
    }

    private Command intakeAndSecondShot() {
        int SECOND_SHOT_ANGLE = 215;

        return sequential(
                follow(follower, paths.path1()),
                follow(follower, paths.path2()),
                // turret.setTargetAngleCommand(SECOND_SHOT_ANGLE),
                shooter.waitUntilAtSpeedCommand(2),
                transfer.runForSeconds(1.5, TRANSFER_SPEED)
        );
    }

    private Command flowerIntakeAndThirdShot() {
        int THIRD_SHOT_ANGLE = 205;

        return sequential(
                flowerIntake.deployDown(),
                // turret.setTargetAngleCommand(THIRD_SHOT_ANGLE),
                follow(follower, paths.path3()),
                waitMs(2000),
                shooter.waitUntilAtSpeedCommand(2),
                transfer.runForSeconds(1.5, TRANSFER_SPEED)
        );
    }

    private Command flowerIntakeAndFourthShot() {
        int FOURTH_FIFTH_SHOT_RPM = 4200;
        int FOURTH_FIFTH_SHOT_ANGLE = -20;

        return sequential(
                // shooter.setTargetRPMCommand(FOURTH_FIFTH_SHOT_RPM),
                follow(follower, paths.path4()),
                follow(follower, paths.path5()),
                waitMs(2000),
                // turret.setTargetAngleCommand(FOURTH_FIFTH_SHOT_ANGLE),
                follow(follower, paths.path6()),
                shooter.waitUntilAtSpeedCommand(2),
                transfer.runForSeconds(1.5, TRANSFER_SPEED),
                flowerIntake.retractUp()
        );
    }

    private Command allianceIntakeAndFifthShotAndPark() {
        return sequential(
                follow(follower, paths.path7()),
                follow(follower, paths.path8()),
                follow(follower, paths.path9()),
                shooter.waitUntilAtSpeedCommand(2),
                transfer.runForSeconds(1.5, TRANSFER_SPEED),
                follow(follower, paths.path10())
        );
    }

    private Command autoRoutine() {
        return sequential(
                firstShot(),
                intakeAndSecondShot(),
                flowerIntakeAndThirdShot(),
                flowerIntakeAndFourthShot(),
                allianceIntakeAndFifthShotAndPark()
        );
    }

    @Override
    public void init() {
        shooter = new Shooter(hardwareMap);
        intake = new Intake(hardwareMap);
        transfer = new Transfer(hardwareMap);
        turret = new Turret(hardwareMap);
        turret.resetTurretEncoder();
        turret.setTurretBehavior();
        flowerIntake = new FlowerIntake(hardwareMap);
        flowerIntake.retractUp();
        limelight = new Limelight(hardwareMap);

        Scheduler.reset();
        paths = new PedroPaths();

        follower = PedroConstants.create(hardwareMap);
        follower.setPose(paths.start);
        follower.update();

        turret.setTargetAngleAuto(follower.pose());

        shooter.setTargetVelocityAuto(follower.pose());
    }

    @Override
    public void init_loop() {
        flowerIntake.update();
        turret.update();
        hiveUp = limelight.isHiveUp();
        telemetry.addData("X", follower.pose().x());
        telemetry.addData("Y", follower.pose().y());
        telemetry.addData("Heading", Math.toDegrees(follower.pose().heading()));
        telemetry.addData("Follower Mode", follower.mode());

        telemetry.addData("Current RPM", shooter.getCurrentRPM());
        telemetry.addData("Hive", limelight.isHiveUp() ? "UP" : "DOWN");

        telemetry.update();
    }

    @Override
    public void start() {
        schedule(autoRoutine());
    }

    @Override
    public void loop() {
        shooter.setTargetVelocityAuto(follower.pose());
        shooter.update();
        turret.setTargetAngleAuto(follower.pose());
        turret.update();
        flowerIntake.update();

        hiveUp = limelight.isHiveUp();

        follower.update();
        Scheduler.execute();

        telemetry.addData("X", follower.pose().x());
        telemetry.addData("Y", follower.pose().y());
        telemetry.addData("Heading", Math.toDegrees(follower.pose().heading()));
        telemetry.addData("Follower Mode", follower.mode());

        telemetry.addData("Current RPM", shooter.getCurrentRPM());
        telemetry.addData("Hive", limelight.isHiveUp() ? "UP" : "DOWN");

        telemetry.update();
    }

    @Override
    public void stop() {
        OpModeStorage.autonomousEndPose = follower.pose(); //saves your position in that file
    }
}