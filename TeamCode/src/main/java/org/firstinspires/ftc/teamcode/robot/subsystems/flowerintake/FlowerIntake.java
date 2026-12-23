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

    public Action setPosition(FlowerIntakePosition position, double timeoutSeconds) {
        return new Action() {
            private ElapsedTime timer;
            private boolean initialized = false;

            @Override
            public boolean run(@NonNull TelemetryPacket packet) {
                if (!initialized) {
                    timer = new ElapsedTime();
                    setPosition(position);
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
