package org.firstinspires.ftc.teamcode.robot.subsystems.intake;

import static com.pedropathing.ivy.commands.Commands.instant;
import static com.pedropathing.ivy.commands.Commands.waitMs;
import static com.pedropathing.ivy.groups.Groups.sequential;

import com.acmerobotics.roadrunner.Action;
import com.acmerobotics.roadrunner.InstantAction;
import com.acmerobotics.roadrunner.SequentialAction;
import com.acmerobotics.roadrunner.SleepAction;
import com.pedropathing.ivy.Command;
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
    public Command startIntake(double power) {
        return instant(() -> update(power));
    }

    public Command stopIntake() {
        return instant(() -> update(0));
    }

    public Command runForSeconds(double seconds, double power) {
        return sequential(
                startIntake(power),
                waitMs((long) (seconds * 1000)),
                stopIntake()
        );
    }
}