package org.firstinspires.ftc.teamcode;

import com.pedropathing.api.Paths;
import com.pedropathing.api.PoseFactory;
import com.pedropathing.follower.Follower;
import com.pedropathing.ivy.Command;
import com.pedropathing.ivy.Scheduler;
import com.pedropathing.math.Pose;
import com.pedropathing.math.Velocity;
import com.pedropathing.paths.Path;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;

import static com.pedropathing.ivy.Scheduler.schedule;
import static com.pedropathing.ivy.commands.Commands.waitMs;
import static com.pedropathing.ivy.groups.Groups.parallel;
import static com.pedropathing.ivy.groups.Groups.sequential;
import static com.pedropathing.ivy.pedro.PedroCommands.follow;

import org.firstinspires.ftc.teamcode.pedro.Constants;
import org.firstinspires.ftc.teamcode.robot.subsystem.Intake;
import org.firstinspires.ftc.teamcode.robot.subsystem.Vision;
import org.firstinspires.ftc.teamcode.robot.subsystem.Shooter;
import org.firstinspires.ftc.teamcode.robot.subsystem.Turret;
import org.firstinspires.ftc.teamcode.util.Alliance;
import org.firstinspires.ftc.teamcode.util.OpModeStorage;
import org.firstinspires.ftc.teamcode.util.Pose3D;
import org.firstinspires.ftc.teamcode.util.ShootCommand;
import org.firstinspires.ftc.teamcode.util.ShotCalculator;
import org.firstinspires.ftc.teamcode.util.ShotValues;

import java.util.ArrayList;
import java.util.List;

@Autonomous(name="LimelightAuto", group="!Auto", preselectTeleOp = "BlueTeleOp")
public class Auto extends OpMode {
    private final double TRANSFER_SPEED = 0.9;
    private Intake intake;
    private Shooter shooter;
    private Turret turret;
    private Vision vision;
    
    private ShotCalculator shotCalculator;
    
    private Follower follower;
    private AutoPaths paths;
    
    private boolean hiveUp;
    
    public enum PollenSource {
        GARDEN(
            new Pose(118.5, 135.25, 0),
            new Pose(130, 135.25, 0)
        ),
        PRELOAD(
            new Pose(118.5, 70.5, 0),
            new Pose(130, 70.5, 0)
        ),
        FLOWER_LEFT(
            new Pose(94.5, 22.5, 270),
            new Pose(94.5, 14, 270)
        ),
        FLOWER_RIGHT(
            new Pose(127.5, 94.5, 0),
            new Pose(118.5, 94.5, 0)
        );
        
        public final Pose preIntakePose, intakePose;
        
        PollenSource(Pose preIntakePose, Pose intakePose) {
            this.preIntakePose = preIntakePose;
            this.intakePose = intakePose;
        }
    }
    
    public enum Objective {
        SHOOT,
        INTAKE,
        GO_TO_SHOOTING_LOCATION,
        GO_TO_POLLEN_SOURCE_LOCATION,
        GO_TO_PARKING_LOCATION,
        CHECK_HIVE_TIP,
    }
    
    private List<Objective> Objectives = new ArrayList<>();
    
    private void buildObjectives() {
        Objectives.add(Objective.SHOOT);
        Objectives.add(Objective.GO_TO_POLLEN_SOURCE_LOCATION);
        Objectives.add(Objective.INTAKE);
        Objectives.add(Objective.CHECK_HIVE_TIP);
        Objectives.add(Objective.GO_TO_SHOOTING_LOCATION);
        Objectives.add(Objective.SHOOT);
        Objectives.add(Objective.GO_TO_POLLEN_SOURCE_LOCATION);
        Objectives.add(Objective.INTAKE);
        Objectives.add(Objective.GO_TO_SHOOTING_LOCATION);
    }

    private Command firstShot() {
        int FIRST_SHOT_RPM = 4300;
        int FIRST_SHOT_ANGLE = 255;

        return sequential(
                // shooter.setTargetRPMCommand(FIRST_SHOT_RPM),
                // turret.setTargetAngleCommand(FIRST_SHOT_ANGLE),
                shooter.waitUntilAtSpeedCommand(2),
                parallel(
                        intake.startIntake(1),
                        intake.runTransferForSeconds(1.5, TRANSFER_SPEED)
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
                intake.runTransferForSeconds(1.5, TRANSFER_SPEED)
        );
    }

    private Command flowerIntakeAndThirdShot() {
        int THIRD_SHOT_ANGLE = 205;

        return sequential(
                intake.lowerFlower(),
                // turret.setTargetAngleCommand(THIRD_SHOT_ANGLE),
                follow(follower, paths.path3()),
                waitMs(2000),
                shooter.waitUntilAtSpeedCommand(2),
                intake.runTransferForSeconds(1.5, TRANSFER_SPEED)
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
                intake.runIntakeForSeconds(1.5, TRANSFER_SPEED),
                intake.raiseFlower()
        );
    }

    private Command allianceIntakeAndFifthShotAndPark() {
        return sequential(
                follow(follower, paths.path7()),
                follow(follower, paths.path8()),
                follow(follower, paths.path9()),
                shooter.waitUntilAtSpeedCommand(2),
                intake.runTransferForSeconds(1.5, TRANSFER_SPEED),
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
        Alliance.set(Alliance.BLUE);
        
        intake = new Intake(hardwareMap);
        shooter = new Shooter(hardwareMap);
        turret = new Turret(hardwareMap);
        vision = new Vision(hardwareMap);
        
        shotCalculator = new ShotCalculator();

        Scheduler.reset();
        paths = new AutoPaths();

        follower = Constants.create(hardwareMap);
        follower.setPose(paths.start);
        follower.update();
    }

    @Override
    public void init_loop() {
        hiveUp = vision.isHiveUp();
        
        showTelemetry();
    }

    @Override
    public void start() {
        schedule(autoRoutine());
    }

    @Override
    public void loop() {
        periodic();

        hiveUp = vision.isHiveUp();

        follower.update();
        Scheduler.execute();
        
        showTelemetry();
    }

    @Override
    public void stop() {
        OpModeStorage.autonomousEndPose = follower.pose(); //saves your position in that file
    }
    
    public Command shoot() {
        return new ShootCommand(shooter, turret, intake);
    }
    
    public Command suck() {
        return sequential(
            intake.outtake(),
            shooter.suck(),
            waitMs(100),
            intake.outtake(),
            waitMs(20),
            intake.stop(),
            shooter.stopShooter()
        );
    }
    
    public void periodic() {
        Pose robotPose = follower.pose();
        Velocity robotVelocity = follower.velocity();
        
        shotCalculator.update(Pose3D.of(robotPose), robotVelocity);
        ShotValues shotValues = shotCalculator.getLatestShotValues();
        
        turret.update(shotValues.turretAngle, shotValues.turretVelocity);
        shooter.update(shotValues.rpm, shotValues.hoodAngle);
        
        telemetry.addData(
            "Pose", "(%.2f in, %.2f in, %.2f deg)",
            robotPose.x(), robotPose.y(), Math.toDegrees(robotPose.heading())
        );
        
        telemetry.addData(
            "Velocity", "(%.2f in/s, %.2f in/s, %.2f deg/s)",
            robotVelocity.vx, robotVelocity.vy, Math.toDegrees(robotVelocity.omega)
        );
    }
    
    public void showTelemetry() {
        telemetry.addData("X", follower.pose().x());
        telemetry.addData("Y", follower.pose().y());
        telemetry.addData("Heading", Math.toDegrees(follower.pose().heading()));
        telemetry.addData("Follower Mode", follower.mode());
        
        telemetry.addData("Current RPM", shooter.getCurrentRPM());
        telemetry.addData("Hive", vision.isHiveUp() ? "UP" : "DOWN");
        
        telemetry.update();
    }

    public class AutoPaths {
        private final PoseFactory poseFactory = PoseFactory.degrees();
        
        private final Pose start = poseFactory.of(101.25, 135.25, 0);
        private final Pose path1 = poseFactory.of(130, 135.25, 0);
        private final Pose point2Start = poseFactory.of(130, 135.25, 0);
        private final Pose point2 = poseFactory.of(94.5, 23, 90);
        private final Pose point2Control1 = poseFactory.of(118.5, 70.5, 0);
        private final Pose point3Start = poseFactory.of(94.5, 23, 90);
        private final Pose point3 = poseFactory.of(94.5, 22.5, 270);
        private final Pose point4Start = poseFactory.of(94.5, 22.5, 270);
        private final Pose point4 = poseFactory.of(94.5, 14, 270);
        private final Pose point5Start = poseFactory.of(94.5, 14, 270);
        private final Pose point5 = poseFactory.of(118.5, 70.5, 0);
        private final Pose point6Start = poseFactory.of(118.5, 70.5, 0);
        private final Pose point6 = poseFactory.of(130, 70.5, 0);
        private final Pose point7Start = poseFactory.of(130, 70.5, 0);
        private final Pose point7 = poseFactory.of(94.5, 118.5, 270);
        private final Pose point8Start = poseFactory.of(94.5, 118.5, 270);
        private final Pose point8 = poseFactory.of(118.5, 94.5, 0);
        private final Pose point9Start = poseFactory.of(118.5, 94.5, 0);
        private final Pose point9 = poseFactory.of(127.5, 94.5, 0);
        private final Pose point10Start = poseFactory.of(127.5, 94.5, 0);
        private final Pose point10 = poseFactory.of(94.5, 118.5, 270);
        private final Pose point11Start = poseFactory.of(94.5, 118.5, 270);
        private final Pose point11 = poseFactory.of(130, 46, 180);
        private final Pose point11Control1 = poseFactory.of(118.5, 118.75, 0);
        
        public Path path1() {
            return Paths.line(start, path1).linear(start, path1);
        }
        
        public Path path2() {
            return Paths.curve(point2Start, point2Control1, point2).linear(point2Start, point2);
        }
        
        public Path path3() {
            return Paths.line(point3Start, point3).linear(point3Start, point3);
        }
        
        public Path path4() {
            return Paths.line(point4Start, point4).linear(point4Start, point4);
        }
        
        public Path path5() {
            return Paths.line(point5Start, point5).linear(point5Start, point5);
        }
        
        public Path path6() {
            return Paths.line(point6Start, point6).linear(point6Start, point6);
        }
        
        public Path path7() {
            return Paths.line(point7Start, point7).linear(point7Start, point7);
        }
        
        public Path path8() {
            return Paths.line(point8Start, point8).linear(point8Start, point8);
        }
        
        public Path path9() {
            return Paths.line(point9Start, point9).linear(point9Start, point9);
        }
        
        public Path path10() {
            return Paths.line(point10Start, point10).linear(point10Start, point10);
        }
        
        public Path path11() {
            return Paths.curve(point11Start, point11Control1, point11).linear(point11Start, point11);
        }
    }
}