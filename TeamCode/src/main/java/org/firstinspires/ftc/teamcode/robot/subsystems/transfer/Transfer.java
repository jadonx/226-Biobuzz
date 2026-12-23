package org.firstinspires.ftc.teamcode.robot.subsystems.transfer;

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

public class Transfer implements Subsystem {
    DcMotorEx transfer;

    public Transfer(HardwareMap hardwareMap) {
        transfer = hardwareMap.get(DcMotorEx.class, Constants.transferMotor);

        transfer.setDirection(DcMotorSimple.Direction.FORWARD);
        transfer.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
    }

    public void update(double power) {
        transfer.setPower(power);
    }

    public double getCurrent() {
        return transfer.getCurrent(CurrentUnit.AMPS);
    }

    // AUTONOMOUS COMMANDS
    public Command startTransfer(double power) {
        return instant(() -> update(power));
    }

    public Command stopTransfer() {
        return instant(() -> update(0));
    }

    public Command runForSeconds(double seconds, double power) {
        return sequential(
                startTransfer(power),
                waitMs((long) (seconds * 1000)),
                stopTransfer()
        );
    }
}