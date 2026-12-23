package org.firstinspires.ftc.teamcode.robot.subsystems.flowerintake;

import static com.pedropathing.ivy.commands.Commands.instant;
import static com.pedropathing.ivy.commands.Commands.waitMs;
import static com.pedropathing.ivy.groups.Groups.sequential;

import androidx.annotation.NonNull;

import com.acmerobotics.dashboard.telemetry.TelemetryPacket;
import com.acmerobotics.roadrunner.Action;
import com.pedropathing.ivy.Command;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.Servo;
import com.qualcomm.robotcore.util.ElapsedTime;

import org.firstinspires.ftc.teamcode.robot.Constants;

import java.util.ArrayList;
import java.util.List;
import java.util.function.DoubleSupplier;

public class FlowerIntake {
    Servo flowerIntake;

    FlowerIntakePosition position;

//    DoubleSupplier currentSupplier;
//    List<Double> currentValues = new ArrayList<>();
//    double averageCurrentValue;


    enum FlowerIntakePosition {
        UP(0.395),
        DOWN(0.040);

        private double position;

        FlowerIntakePosition(double position) {
            this.position = position;
        }

        public double getPosition() {
            return position;
        }
    }

    public FlowerIntake(HardwareMap hardwareMap) {
        flowerIntake = hardwareMap.get(Servo.class, Constants.flowerIntakeServo);
        flowerIntake.setDirection(Servo.Direction.FORWARD);
        position = FlowerIntakePosition.UP;
    }

    public void update() {
        flowerIntake.setPosition(position.getPosition());
    }

    public void setPosition(FlowerIntakePosition position) {
        this.position = position;
    }

    public void switchPosition() {
        if (position == FlowerIntakePosition.UP) {
            position = FlowerIntakePosition.DOWN;
        } else {
            position = FlowerIntakePosition.UP;
        }
    }

    public FlowerIntakePosition getPosition() {
        return position;
    }

    // AUTONOMOUS COMMANDS
    public Command deployDown() {
        return instant(() -> setPosition(FlowerIntakePosition.DOWN));
    }

    public Command retractUp() {
        return instant(() -> setPosition(FlowerIntakePosition.UP));
    }
}
