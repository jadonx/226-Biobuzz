package org.firstinspires.ftc.teamcode.robot.subsystem;

import static com.pedropathing.ivy.commands.Commands.conditional;
import static com.pedropathing.ivy.commands.Commands.infinite;
import static com.pedropathing.ivy.commands.Commands.instant;
import static com.pedropathing.ivy.commands.Commands.waitMs;
import static com.pedropathing.ivy.groups.Groups.sequential;

import com.arcrobotics.ftclib.gamepad.GamepadEx;
import com.arcrobotics.ftclib.gamepad.GamepadKeys;
import com.pedropathing.ivy.Command;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.Servo;

public class Intake {
    private final DcMotorEx intakeMotor;
    private final DcMotorEx transferMotor;
    private final Servo flowerServo;

    private static final double FLOWER_UP_POSITION = 0.395;
    private static final double FLOWER_DOWN_POSITION = 0.04;

    private FlowerState flowerState = FlowerState.UP;

    public enum FlowerState {
        UP,
        DOWN
    }

    public Intake(HardwareMap h) {
        intakeMotor = h.get(DcMotorEx.class, "intake");
        transferMotor = h.get(DcMotorEx.class, "transfer");
        flowerServo = h.get(Servo.class, "flower");

        intakeMotor.setDirection(DcMotorSimple.Direction.REVERSE);
        intakeMotor.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        intakeMotor.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);

        transferMotor.setDirection(DcMotorSimple.Direction.FORWARD);
        transferMotor.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        transferMotor.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);

        flowerServo.setDirection(Servo.Direction.FORWARD);
    }

    public Command manualIntakeCommand(GamepadEx gamepad) {
        return infinite(() -> {
            double power = gamepad.getTrigger(GamepadKeys.Trigger.RIGHT_TRIGGER) -
                    gamepad.getTrigger(GamepadKeys.Trigger.LEFT_TRIGGER);

            if (Math.abs(power) > 0.2)
                intakeMotor.setPower(power);
            else
                intakeMotor.setPower(0);
        });
    }

    public Command intake() {
        return instant(() -> setPower(1, 0));
    }

    public Command transfer() {
        return instant(() -> setPower(1, 0.9));
    }

    public Command outtake() {
        return instant(() -> setPower(-1, -1));
    }

    public Command stop() {
        return instant(() -> setPower(0, 0));
    }

    public void setPower(double intakePower, double transferPower) {
        intakeMotor.setPower(intakePower);
        transferMotor.setPower(transferPower);
    }

    public Command raiseFlower() {
        return instant(() -> {
            flowerServo.setPosition(FLOWER_UP_POSITION);
            flowerState = FlowerState.UP;
        });
    }

    public Command lowerFlower() {
        return instant(() -> {
            flowerServo.setPosition(FLOWER_DOWN_POSITION);
            flowerState = FlowerState.DOWN;
        });
    }

    public Command toggleFLower() {
        return conditional(
                () -> flowerState.equals(flowerState.DOWN),
                raiseFlower(),
                lowerFlower()
        );
    }
    
    // Legacy
    public Command startIntake(double power) {
        return instant(() -> intakeMotor.setPower(power));
    }
    
    public Command stopIntake() {
        return instant(() -> intakeMotor.setPower(0));
    }
    
    public Command runIntakeForSeconds(double seconds, double power) {
        return sequential(
            startIntake(power),
            waitMs((long) (seconds * 1000)),
            stopIntake()
        );
    }
    
    public Command startTransfer(double power) {
        return instant(() -> transferMotor.setPower(power));
    }
    
    public Command stopTransfer() {
        return instant(() -> transferMotor.setPower(0));
    }
    
    public Command runTransferForSeconds(double seconds, double power) {
        return sequential(
            startTransfer(power),
            waitMs((long) (seconds * 1000)),
            stopTransfer()
        );
    }
}
