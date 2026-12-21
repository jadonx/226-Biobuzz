package org.firstinspires.ftc.teamcode.robot.subsystems.shooter;

import androidx.annotation.NonNull;

import com.acmerobotics.dashboard.config.Config;
import com.acmerobotics.dashboard.telemetry.TelemetryPacket;
import com.acmerobotics.roadrunner.Action;
import com.acmerobotics.roadrunner.InstantAction;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.VoltageSensor;
import com.qualcomm.robotcore.util.ElapsedTime;

import org.firstinspires.ftc.robotcore.external.navigation.CurrentUnit;
import org.firstinspires.ftc.teamcode.robot.Constants;
import org.firstinspires.ftc.teamcode.robot.utils.Subsystem;

import java.util.List;

@Config
public class Shooter implements Subsystem {

    private final DcMotorEx shooter;
    private final List<VoltageSensor> voltageSensors;

    // Feedforward + P
    public static double kS = 0.14;
    public static double kV = 0.000363;
    public static double kP = 0.005;

    // Battery compensation
    private double nominalVoltage = 12.0;

    private double targetVelocity;

    public Shooter(HardwareMap hardwareMap) {
        shooter = hardwareMap.get(DcMotorEx.class, Constants.shooterMotor);

        voltageSensors = hardwareMap.getAll(VoltageSensor.class);

        shooter.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        shooter.setDirection(DcMotorSimple.Direction.FORWARD);
        shooter.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.FLOAT);
    }

    // Read battery voltage
    public double getBatteryVoltage() {
        double voltage = Double.POSITIVE_INFINITY;

        for (VoltageSensor sensor : voltageSensors) {
            double reading = sensor.getVoltage();

            if (reading > 0 && Double.isFinite(reading)) {
                voltage = Math.min(voltage, reading);
            }
        }

        return Double.isInfinite(voltage)
                ? nominalVoltage
                : voltage;
    }

    // Battery compensation multiplier
    public double getVoltageCompensation() {
        return nominalVoltage / getBatteryVoltage();
    }

    private double clamp(double power) {
        return Math.max(0.0, Math.min(power, 1.0));
    }

    private void ensurePowerMode() {
        if (shooter.getMode() !=
                DcMotor.RunMode.RUN_WITHOUT_ENCODER) {
            shooter.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        }
    }

    // Feedforward + P + Voltage Compensation
    // Optional fast spin-up
    public void update() {
        ensurePowerMode();

        if (targetVelocity <= 0) {
            shooter.setPower(0);
            return;
        }

        double currentVelocity = shooter.getVelocity();
        double error = targetVelocity - currentVelocity;

        double ff = kS + kV * targetVelocity;

        double power = ff + kP * error;

        // Compensate for battery voltage
        power *= getVoltageCompensation();

        // Accelerate quickly when far below target
        if (error > toTicksPerSecond(150)) {
            power = 1.0;
        }

        shooter.setPower(clamp(power));
    }

    // FTC built-in velocity controller
    public void update2() {
        if (shooter.getMode() !=
                DcMotor.RunMode.RUN_USING_ENCODER) {
            shooter.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        }

        if (targetVelocity <= 0) {
            shooter.setPower(0);
            return;
        }

        shooter.setVelocity(targetVelocity);
    }

    // Bang-Bang + Voltage Compensation
    public void updateBB() {
        ensurePowerMode();

        if (targetVelocity <= 0) {
            shooter.setPower(0);
            return;
        }

        double currentVelocity = shooter.getVelocity();

        double ff = kS + kV * targetVelocity;

        // Compensate feedforward for battery voltage
        ff *= getVoltageCompensation();

        if (currentVelocity < targetVelocity) {
            shooter.setPower(1.0);
        } else {
            shooter.setPower(clamp(ff));
        }
    }

    public double getCurrentTPS() {
        return Math.abs(shooter.getVelocity());
    }

    public void setTargetTPS(double targetVelocity) {
        this.targetVelocity = targetVelocity;
    }

    public double getTargetTPS() {
        return targetVelocity;
    }

    public double getCurrentRPM() {
        return Math.abs(shooter.getVelocity() / Constants.ticksPerRev * 60);
    }

    public void setTargetRPM(double targetRPM) {
        targetVelocity =
                targetRPM * Constants.ticksPerRev / 60;
    }

    public double getTargetRPM() {
        return targetVelocity
                / Constants.ticksPerRev * 60;
    }

    public double getCurrent() {
        return shooter.getCurrent(CurrentUnit.AMPS);
    }

    public boolean atTargetRPM(double thresholdRPM) {
        return Math.abs(getCurrentRPM() - getTargetRPM()) < thresholdRPM;
    }

    public double  getPower() {
        return shooter.getPower();
    }

    public double toTicksPerSecond(double rpm) {
        return rpm * Constants.ticksPerRev / 60;
    }

    // AUTONOMOUS ACTIONS
    public Action updateAction() {
        return new Action() {
            @Override
            public boolean run(@NonNull TelemetryPacket packet) {
                update();
                return true; // always keep PID running
            }
        };
    }

    public Action setTargetRPMAction(double rpm) {
        return new InstantAction(() -> setTargetRPM(rpm));
    }

    public Action stopAction() {
        return new InstantAction(() -> setTargetRPM(0));
    }

    public Action waitUntilAtSpeedAction(double timeoutSeconds) {
        return new Action() {
            private ElapsedTime timer;
            private boolean initialized = false;

            @Override
            public boolean run(@NonNull TelemetryPacket packet) {
                if (!initialized) {
                    timer = new ElapsedTime();
                    initialized = true;
                }

                boolean reachedRPM = Math.abs(getTargetRPM() - getCurrentRPM()) < 150;

                if (reachedRPM || timer.seconds() >= timeoutSeconds) {
                    return false;
                }

                return true;
            }
        };
    }
}