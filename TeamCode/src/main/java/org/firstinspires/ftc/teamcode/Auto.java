//package org.firstinspires.ftc.teamcode;
//
//import com.pedropathing.api.PoseFactory;
//import com.pedropathing.follower.Follower;
//import com.pedropathing.ivy.Command;
//import com.pedropathing.ivy.Scheduler;
//import com.pedropathing.math.Pose;
//import com.pedropathing.paths.Path;
//import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
//import com.qualcomm.robotcore.eventloop.opmode.OpMode;
//
//import static com.pedropathing.ivy.Scheduler.schedule;
//import static com.pedropathing.ivy.commands.Commands.waitMs;
//import static com.pedropathing.ivy.groups.Groups.parallel;
//import static com.pedropathing.ivy.groups.Groups.sequential;
//import static com.pedropathing.ivy.pedro.PedroCommands.follow;
//
//import org.firstinspires.ftc.teamcode.pedro.Constants;
//import org.firstinspires.ftc.teamcode.robot.subsystem.Intake;
//import org.firstinspires.ftc.teamcode.robot.subsystem.Vision;
//import org.firstinspires.ftc.teamcode.robot.subsystem.Shooter;
//import org.firstinspires.ftc.teamcode.robot.subsystem.Turret;
//import org.firstinspires.ftc.teamcode.util.OpModeStorage;
//
//@Autonomous(name="LimelightAuto", group="!Auto", preselectTeleOp = "BlueTeleOp")
//public class Auto extends OpMode {
//    private final double TRANSFER_SPEED = 0.9;
//    Shooter shooter;
//    Intake intake;
//    Transfer transfer;
//    Turret turret;
//    FlowerIntake flowerIntake;
//    Vision vision;
//    Follower follower;
//    Paths paths;
//
//    boolean hiveUp;
//
//    private Command firstShot() {
//        int FIRST_SHOT_RPM = 4300;
//        int FIRST_SHOT_ANGLE = 255;
//
//        return sequential(
//                // shooter.setTargetRPMCommand(FIRST_SHOT_RPM),
//                // turret.setTargetAngleCommand(FIRST_SHOT_ANGLE),
//                shooter.waitUntilAtSpeedCommand(2),
//                parallel(
//                        intake.startIntake(1),
//                        transfer.runForSeconds(1.5, TRANSFER_SPEED)
//                )
//        );
//    }
//
//    private Command intakeAndSecondShot() {
//        int SECOND_SHOT_ANGLE = 215;
//
//        return sequential(
//                follow(follower, paths.path1()),
//                follow(follower, paths.path2()),
//                // turret.setTargetAngleCommand(SECOND_SHOT_ANGLE),
//                shooter.waitUntilAtSpeedCommand(2),
//                transfer.runForSeconds(1.5, TRANSFER_SPEED)
//        );
//    }
//
//    private Command flowerIntakeAndThirdShot() {
//        int THIRD_SHOT_ANGLE = 205;
//
//        return sequential(
//                flowerIntake.deployDown(),
//                // turret.setTargetAngleCommand(THIRD_SHOT_ANGLE),
//                follow(follower, paths.path3()),
//                waitMs(2000),
//                shooter.waitUntilAtSpeedCommand(2),
//                transfer.runForSeconds(1.5, TRANSFER_SPEED)
//        );
//    }
//
//    private Command flowerIntakeAndFourthShot() {
//        int FOURTH_FIFTH_SHOT_RPM = 4200;
//        int FOURTH_FIFTH_SHOT_ANGLE = -20;
//
//        return sequential(
//                // shooter.setTargetRPMCommand(FOURTH_FIFTH_SHOT_RPM),
//                follow(follower, paths.path4()),
//                follow(follower, paths.path5()),
//                waitMs(2000),
//                // turret.setTargetAngleCommand(FOURTH_FIFTH_SHOT_ANGLE),
//                follow(follower, paths.path6()),
//                shooter.waitUntilAtSpeedCommand(2),
//                transfer.runForSeconds(1.5, TRANSFER_SPEED),
//                flowerIntake.retractUp()
//        );
//    }
//
//    private Command allianceIntakeAndFifthShotAndPark() {
//        return sequential(
//                follow(follower, paths.path7()),
//                follow(follower, paths.path8()),
//                follow(follower, paths.path9()),
//                shooter.waitUntilAtSpeedCommand(2),
//                transfer.runForSeconds(1.5, TRANSFER_SPEED),
//                follow(follower, paths.path10())
//        );
//    }
//
//    private Command autoRoutine() {
//        return sequential(
//                firstShot(),
//                intakeAndSecondShot(),
//                flowerIntakeAndThirdShot(),
//                flowerIntakeAndFourthShot(),
//                allianceIntakeAndFifthShotAndPark()
//        );
//    }
//
//    @Override
//    public void init() {
//        shooter = new Shooter(hardwareMap);
//        intake = new Intake(hardwareMap);
//        transfer = new Transfer(hardwareMap);
//        turret = new Turret(hardwareMap);
//        turret.resetTurretEncoder();
//        turret.setTurretBehavior();
//        flowerIntake = new FlowerIntake(hardwareMap);
//        flowerIntake.retractUp();
//        vision = new Vision(hardwareMap);
//
//        Scheduler.reset();
//        paths = new Paths();
//
//        follower = Constants.create(hardwareMap);
//        follower.setPose(paths.start);
//        follower.update();
//
//        turret.setTargetAngleAuto(follower.pose());
//
//        shooter.setTargetVelocityAuto(follower.pose());
//    }
//
//    @Override
//    public void init_loop() {
//        flowerIntake.update();
//        turret.update();
//        hiveUp = vision.isHiveUp();
//        telemetry.addData("X", follower.pose().x());
//        telemetry.addData("Y", follower.pose().y());
//        telemetry.addData("Heading", Math.toDegrees(follower.pose().heading()));
//        telemetry.addData("Follower Mode", follower.mode());
//
//        telemetry.addData("Current RPM", shooter.getCurrentRPM());
//        telemetry.addData("Hive", vision.isHiveUp() ? "UP" : "DOWN");
//
//        telemetry.update();
//    }
//
//    @Override
//    public void start() {
//        schedule(autoRoutine());
//    }
//
//    @Override
//    public void loop() {
//        shooter.setTargetVelocityAuto(follower.pose());
//        shooter.update();
//        turret.setTargetAngleAuto(follower.pose());
//        turret.update();
//        flowerIntake.update();
//
//        hiveUp = vision.isHiveUp();
//
//        follower.update();
//        Scheduler.execute();
//
//        telemetry.addData("X", follower.pose().x());
//        telemetry.addData("Y", follower.pose().y());
//        telemetry.addData("Heading", Math.toDegrees(follower.pose().heading()));
//        telemetry.addData("Follower Mode", follower.mode());
//
//        telemetry.addData("Current RPM", shooter.getCurrentRPM());
//        telemetry.addData("Hive", vision.isHiveUp() ? "UP" : "DOWN");
//
//        telemetry.update();
//    }
//
//    @Override
//    public void stop() {
//        OpModeStorage.autonomousEndPose = follower.pose(); //saves your position in that file
//    }
//
//    public class Paths {
//        private final PoseFactory poseFactory = PoseFactory.degrees();
//
//        public final Pose start = poseFactory.of(101, 135, 0);
//        private final Pose point1 = poseFactory.of(130, 135, 0);
//        private final Pose point2Start = poseFactory.of(130, 135, 0);
//        private final Pose point2 = poseFactory.of(118.5, 14, 270);
//        private final Pose point2Control1 = poseFactory.of(94, 70.5, 0);
//        private final Pose point3Start = poseFactory.of(118.5, 14, 270);
//        private final Pose point3 = poseFactory.of(94, 14, 270);
//        private final Pose point3Control1 = poseFactory.of(94, 35, 0);
//        private final Pose point4Start = poseFactory.of(94, 14, 270);
//        private final Pose point4 = poseFactory.of(118.5, 93, 0);
//        private final Pose point4Control1 = poseFactory.of(118.5, 70.5, 0);
//        private final Pose point5Start = poseFactory.of(118.5, 93, 0);
//        private final Pose point5 = poseFactory.of(125.5, 93, 0);
//        private final Pose point6Start = poseFactory.of(125.5, 93, 0);
//        private final Pose point6 = poseFactory.of(118.5, 127.5, 0);
//        private final Pose point6Control1 = poseFactory.of(118.5, 93, 0);
//        private final Pose point7Start = poseFactory.of(118.5, 127.5, 0);
//        private final Pose point7 = poseFactory.of(118.5, 70.5, 0);
//        private final Pose point8Start = poseFactory.of(118.5, 70.5, 0);
//        private final Pose point8 = poseFactory.of(130, 70.5, 0);
//        private final Pose point9Start = poseFactory.of(130, 70.5, 0);
//        private final Pose point9 = poseFactory.of(118.5, 127.5, 0);
//        private final Pose point10Start = poseFactory.of(118.5, 127.5, 0);
//        private final Pose point10 = poseFactory.of(131.5, 46, 270);
//
//        public Path path1() {
//            return com.pedropathing.api.Paths.line(start, point1).linear(start, point1);
//        }
//
//        public Path path2() {
//            return com.pedropathing.api.Paths.curve(point2Start, point2Control1, point2).linear(point2Start, point2);
//        }
//
//        public Path path3() {
//            return com.pedropathing.api.Paths.curve(point3Start, point3Control1, point3).linear(point3Start, point3);
//        }
//
//        public Path path4() {
//            return com.pedropathing.api.Paths.curve(point4Start, point4Control1, point4).linear(point4Start, point4);
//        }
//
//        public Path path5() {
//            return com.pedropathing.api.Paths.line(point5Start, point5).linear(point5Start, point5);
//        }
//
//        public Path path6() {
//            return com.pedropathing.api.Paths.curve(point6Start, point6Control1, point6).linear(point6Start, point6);
//        }
//
//        public Path path7() {
//            return com.pedropathing.api.Paths.line(point7Start, point7).linear(point7Start, point7);
//        }
//
//        public Path path8() {
//            return com.pedropathing.api.Paths.line(point8Start, point8).linear(point8Start, point8);
//        }
//
//        public Path path9() {
//            return com.pedropathing.api.Paths.line(point9Start, point9).linear(point9Start, point9);
//        }
//
//        public Path path10() {
//            return com.pedropathing.api.Paths.line(point10Start, point10).linear(point10Start, point10);
//        }
//    }
//}