package org.firstinspires.ftc.teamcode.robot.subsystems.intake;

import com.acmerobotics.roadrunner.Action;
import com.acmerobotics.roadrunner.InstantAction;
import com.acmerobotics.roadrunner.SequentialAction;
import com.acmerobotics.roadrunner.SleepAction;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.robotcore.external.navigation.CurrentUnit;
import org.firstinspires.ftc.teamcode.robot.Constants;
import org.firstinspires.ftc.teamcode.robot.utils.Subsystem;

public class Intake implements Subsystem {
    DcMotorEx intake;

    public Intake(HardwareMap hardwareMap) {
        intake = hardwareMap.get(DcMotorEx.class, Constants.intakeMotor);

        intake.setDirection(DcMotorSimple.Direction.REVERSE);
        intake.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
    }

    public void update(double power) {
        intake.setPower(power);
    }

    public double getCurrent() {
        return intake.getCurrent(CurrentUnit.AMPS);
    }

    // AUTONOMOUS ACTIONS
    public Action startIntake(double power) {
        return new InstantAction(() -> update(power));
    }

    public Action stopIntake() {
        return new InstantAction(() -> update(0));
    }

    public Action runForSeconds(double seconds, double power) {
        return new SequentialAction(
                startIntake(power),
                new SleepAction(seconds),
                stopIntake()
        );
    }
}