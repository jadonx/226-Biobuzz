//package org.firstinspires.ftc.teamcode.archived.auto.test;
//
//import com.acmerobotics.roadrunner.Action;
//import com.acmerobotics.roadrunner.ParallelAction;
//import com.acmerobotics.roadrunner.SequentialAction;
//import com.acmerobotics.roadrunner.ftc.Actions;
//import com.qualcomm.hardware.lynx.LynxModule;
//import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
//import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
//
//import org.firstinspires.ftc.robotcore.external.navigation.CurrentUnit;
//import org.firstinspires.ftc.teamcode.archived.auto.AutoPaths;
//import org.firstinspires.ftc.teamcode.archived.auto.roadrunner.MecanumDrive;
//import org.firstinspires.ftc.teamcode.robot.Constants;
//import org.firstinspires.ftc.teamcode.archived.FlowerIntake;
//import org.firstinspires.ftc.teamcode.robot.subsystems.intake.Intake;
//import org.firstinspires.ftc.teamcode.robot.subsystems.shooter.Shooter;
//import org.firstinspires.ftc.teamcode.robot.subsystems.transfer.Transfer;
//
//@Autonomous(name="TestSubsystemActions", group="Test")
//public class TestSubsystemActions extends LinearOpMode {
//    LynxModule expansionHub;
//
//    @Override
//    public void runOpMode() throws InterruptedException {
//        Intake intake = new Intake(hardwareMap);
//        Shooter shooter = new Shooter(hardwareMap);
//        Transfer transfer = new Transfer(hardwareMap);
//        MecanumDrive drive = new MecanumDrive(hardwareMap, AutoPaths.SOLO_START_POSE);
//        FlowerIntake flowerIntake = new FlowerIntake(hardwareMap, () ->
//                expansionHub.getCurrent(CurrentUnit.AMPS)
//                        - drive.getCurrent()
//                        - intake.getCurrent()
//                        - transfer.getCurrent()
//                        - shooter.getCurrent()
//        );
//
//        expansionHub = hardwareMap.get(LynxModule.class, Constants.expansionHub);
//
//        Action testRoutine = new ParallelAction(
//                shooter.updateAction(),
//                new SequentialAction(
//                        flowerIntake.deployDown()
////                    shooter.setTargetRPMAction(500),
////                    intake.runForSeconds(5, 0.5),
////                    shooter.stopAction(),
////                    new ParallelAction(
////                            intake.runForSeconds(5, 0.2),
////                            transfer.runForSeconds(3, 0.3)
////                    ),
////                    shooter.setTargetRPMAction(2000)
//                )
//        );
//
//        waitForStart();
//
//        if (isStopRequested()) return;
//
//        Actions.runBlocking(testRoutine);
//    }
//}
