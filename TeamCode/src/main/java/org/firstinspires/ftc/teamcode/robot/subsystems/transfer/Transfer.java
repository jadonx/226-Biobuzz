package org.firstinspires.ftc.teamcode.robot.subsystems.transfer;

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

    // AUTONOMOUS ACTIONS
    public Action startTransfer(double power) {
        return new InstantAction(() -> update(power));
    }

    public Action stopTransfer() {
        return new InstantAction(() -> update(0));
    }

    public Action runForSeconds(double seconds, double power) {
        return new SequentialAction(
                startTransfer(power),
                new SleepAction(seconds),
                stopTransfer()
        );
    }
}