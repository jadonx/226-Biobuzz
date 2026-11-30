package org.firstinspires.ftc.teamcode.auto.test;

import com.acmerobotics.roadrunner.Action;
import com.acmerobotics.roadrunner.ParallelAction;
import com.acmerobotics.roadrunner.SequentialAction;
import com.acmerobotics.roadrunner.ftc.Actions;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;

import org.firstinspires.ftc.teamcode.robot.subsystems.intake.Intake;
import org.firstinspires.ftc.teamcode.robot.subsystems.transfer.Transfer;

@Autonomous(name="TestSubsystemActions", group="AutoTest")
public class TestSubsystemActions extends LinearOpMode {
    @Override
    public void runOpMode() throws InterruptedException {
        Intake intake = new Intake(hardwareMap);
        Transfer transfer = new Transfer(hardwareMap);

        Action testRoutine = new SequentialAction(
                intake.runForSeconds(5, 0.5),
                new ParallelAction(
                        intake.runForSeconds(5, 0.2),
                        transfer.runForSeconds(3, 0.3)
                ),
                intake.runForSeconds(5, 0.8)
        );

        waitForStart();

        if (isStopRequested()) return;

        Actions.runBlocking(testRoutine);
    }
}
