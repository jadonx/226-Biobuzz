package org.firstinspires.ftc.teamcode.robot.subsystems.flowerintake;

import androidx.annotation.NonNull;

import com.acmerobotics.dashboard.telemetry.TelemetryPacket;
import com.acmerobotics.roadrunner.Action;
import com.qualcomm.robotcore.hardware.CRServo;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.util.ElapsedTime;

import org.firstinspires.ftc.teamcode.robot.Constants;
import org.firstinspires.ftc.teamcode.robot.utils.Subsystem;

import java.util.ArrayList;
import java.util.List;
import java.util.function.DoubleSupplier;

public class FlowerIntake implements Subsystem {
    CRServo flowerIntake;
    DoubleSupplier currentSupplier;

    List<Double> currents = new ArrayList<>();
    double average = 0.0;

    boolean moving = false;

    public FlowerIntake(HardwareMap hardwareMap, DoubleSupplier currentSupplier) {
        flowerIntake = hardwareMap.get(CRServo.class, Constants.flowerIntakeMotor);
        flowerIntake.setDirection(DcMotorSimple.Direction.FORWARD);
        this.currentSupplier = currentSupplier;
    }

    public boolean update(double power) {
        if (power == 0.0) {
            flowerIntake.setPower(0.0);
            moving = false;
            currents.clear();
            return false;
        }

        if (!moving) {
            moving = true;
            currents.clear();
        }

        if (currents.size() >= 5) {
            currents.remove(0);
        }
        currents.add(currentSupplier.getAsDouble());

        double sum = 0.0;
        for (int i = 0; i < currents.size(); i++) {
            sum += currents.get(i);
        }
        average = sum / currents.size();

        if (average >= 0.6) {
            flowerIntake.setPower(0.0);
            moving = false;
            currents.clear();
            return true;
        }

        flowerIntake.setPower(power);

        return false;
    }
    public Action moveUntilStall(double power, double timeoutSeconds) {
        return new Action() {
            private ElapsedTime timer;
            private boolean initialized = false;

            @Override
            public boolean run(@NonNull TelemetryPacket packet) {
                if (!initialized) {
                    timer = new ElapsedTime();
                    moving = false;
                    currents.clear();
                    initialized = true;
                }

                boolean stalled = update(power);
                // packet.put("Flower Avg Current", average);

                if (stalled || timer.seconds() >= timeoutSeconds) {
                    update(0.0);
                    return false;
                }

                return true;
            }
        };
    }

    public Action deployDown() {
        return moveUntilStall(1.0, 4.5);
    }

    public Action retractUp() {
        return moveUntilStall(-1.0, 4.5);
    }

}
