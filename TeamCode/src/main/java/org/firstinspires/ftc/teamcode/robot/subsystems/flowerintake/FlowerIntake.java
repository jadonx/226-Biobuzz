package org.firstinspires.ftc.teamcode.robot.subsystems.flowerintake;

import androidx.annotation.NonNull;

import com.acmerobotics.dashboard.telemetry.TelemetryPacket;
import com.acmerobotics.roadrunner.Action;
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

    DoubleSupplier currentSupplier;
    List<Double> currentValues = new ArrayList<>();
    double averageCurrentValue;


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

    public FlowerIntake(HardwareMap hardwareMap, DoubleSupplier currentSupplier) {
        flowerIntake = hardwareMap.get(Servo.class, Constants.flowerIntakeServo);
        flowerIntake.setDirection(Servo.Direction.FORWARD);
        this.currentSupplier = currentSupplier;
        position = FlowerIntakePosition.UP;
    }

    public void update() {
        if (currentValues.size() > 5) {
            currentValues.clear();
        } else if (currentValues.size() == 5) {
            currentValues.remove(0);
        }
        currentValues.add(currentSupplier.getAsDouble());

        double sum = 0.0;
        for (int i = 0; i < currentValues.size(); i++) {
            sum += currentValues.get(i);
        }
        averageCurrentValue = sum / currentValues.size();

        if (position == FlowerIntakePosition.DOWN && averageCurrentValue >= 1.5) {
            currentValues.clear();
            switchPosition();
        }

        flowerIntake.setPosition(position.getPosition());
    }

    public void setPosition(FlowerIntakePosition position) {
        currentValues.clear();
        this.position = position;
    }

    public void switchPosition() {
        currentValues.clear();
        if (position == FlowerIntakePosition.UP) {
            position = FlowerIntakePosition.DOWN;
        } else {
            position = FlowerIntakePosition.UP;
        }
    }

    public FlowerIntakePosition getPosition() {
        return position;
    }

    public double getAverageCurrentValue() {
        return averageCurrentValue;
    }

    public Action setPosition(FlowerIntakePosition position, double timeoutSeconds) {
        return new Action() {
            private ElapsedTime timer;
            private boolean initialized = false;

            @Override
            public boolean run(@NonNull TelemetryPacket packet) {
                if (!initialized) {
                    timer = new ElapsedTime();
                    setPosition(position);
                    currentValues.clear();
                    initialized = true;
                }

                update();
                // packet.put("Flower Avg Current", average);

                if (timer.seconds() >= timeoutSeconds) {
                    return false;
                }

                return true;
            }
        };
    }

    public Action deployDown() {
        return setPosition(FlowerIntakePosition.DOWN, 1);
    }

    public Action retractUp() {
        return setPosition(FlowerIntakePosition.UP, 1);
    }
}
