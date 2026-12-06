package org.firstinspires.ftc.teamcode.auto;

import android.security.keystore.SecureKeyImportUnavailableException;

import com.acmerobotics.roadrunner.ParallelAction;
import com.acmerobotics.roadrunner.Pose2d;
import com.acmerobotics.roadrunner.RaceAction;
import com.acmerobotics.roadrunner.SequentialAction;
import com.acmerobotics.roadrunner.TrajectoryActionBuilder;
import com.acmerobotics.roadrunner.TranslationalVelConstraint;
import com.acmerobotics.roadrunner.Vector2d;
import com.acmerobotics.roadrunner.VelConstraint;
import com.acmerobotics.roadrunner.ftc.Actions;
import com.qualcomm.hardware.lynx.LynxModule;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;

import org.firstinspires.ftc.robotcore.external.navigation.CurrentUnit;
import org.firstinspires.ftc.teamcode.auto.roadrunner.MecanumDrive;
import org.firstinspires.ftc.teamcode.robot.Constants;
import org.firstinspires.ftc.teamcode.robot.subsystems.flowerintake.FlowerIntake;
import org.firstinspires.ftc.teamcode.robot.subsystems.intake.Intake;
import org.firstinspires.ftc.teamcode.robot.subsystems.pinpoint.PoseStorage;
import org.firstinspires.ftc.teamcode.robot.subsystems.shooter.Shooter;
import org.firstinspires.ftc.teamcode.robot.subsystems.transfer.Transfer;
import org.firstinspires.ftc.teamcode.robot.subsystems.turret.Turret;

@Autonomous(name="BlueSoloAuto", group="Auto")
public class BlueSoloAuto extends LinearOpMode {
    MecanumDrive drive;
    Shooter shooter;
    Intake intake;
    Transfer transfer;
    Turret turret;
    FlowerIntake flowerIntake;
    LynxModule expansionHub;

    @Override
    public void runOpMode() throws InterruptedException {
        expansionHub = hardwareMap.get(LynxModule.class, Constants.expansionHub);

        drive = new MecanumDrive(hardwareMap, AutoPaths.getPose(AutoPaths.SOLO_START_POSE, AutoPaths.Alliance.BLUE));
        intake = new Intake(hardwareMap);
        shooter = new Shooter(hardwareMap);
        transfer = new Transfer(hardwareMap);
        turret = new Turret(hardwareMap);
        turret.resetTurretEncoder();
        turret.setTurretBehavior();
        flowerIntake = new FlowerIntake(hardwareMap, () ->
                expansionHub.getCurrent(CurrentUnit.AMPS)
                        - drive.getCurrent()
                        - intake.getCurrent()
                        - transfer.getCurrent()
                        - shooter.getCurrent()
        );

        PoseStorage.updateFromRoadRunner(AutoPaths.getPose(AutoPaths.SOLO_START_POSE, AutoPaths.Alliance.BLUE));

        waitForStart();

        if (isStopRequested()) return;

        Actions.runBlocking(
                new ParallelAction(
                        PoseStorage.continuousUpdateFromRR(() -> drive.localizer.getPose()),
                        turret.updateAction(),
                        shooter.updateAction(),
                        new SequentialAction(
                                turret.setTargetAngleAction(-5),
                                shooter.setTargetRPMAction(4300),
                                shooter.waitUntilAtSpeedAction(5),
                                new ParallelAction(
                                        intake.runForSeconds(2, 1),
                                        transfer.runForSeconds(2, 0.5)
                                ),
                                intake.stopIntake(),
                                transfer.stopTransfer(),
                                new ParallelAction(
                                        AutoPaths.driveToRedFlowerIntake(drive, AutoPaths.Alliance.BLUE),
                                        flowerIntake.deployDown(),
                                        new SequentialAction(
                                                new ParallelAction(
                                                        intake.runForSeconds(1, -1),
                                                        transfer.runForSeconds(1, -1)
                                                ),
                                                intake.startIntake(1)
                                        )
                                ),
                                new ParallelAction(
                                        AutoPaths.driveToOppositeGoal(drive, AutoPaths.Alliance.BLUE),
                                        turret.setTargetAngleAction(0)
                                ),
                                shooter.waitUntilAtSpeedAction(5),
                                flowerIntake.retractUp(),
                                new ParallelAction(
                                        intake.runForSeconds(2, 1),
                                        transfer.runForSeconds(2, 0.5)
                                ),
                                AutoPaths.driveToRedPark(drive, AutoPaths.Alliance.BLUE),
                                shooter.stopAction(),
                                intake.stopIntake(),
                                transfer.stopTransfer()
                        )
                )
        );
    }
}
