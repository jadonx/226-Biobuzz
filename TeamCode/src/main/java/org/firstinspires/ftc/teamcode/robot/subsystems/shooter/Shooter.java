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

import org.firstinspires.ftc.robotcore.external.navigation.CurrentUnit;
import org.firstinspires.ftc.teamcode.robot.Constants;
import org.firstinspires.ftc.teamcode.robot.utils.Subsystem;

@Config
public class Shooter implements Subsystem {
    private DcMotorEx shooter;

    public static double kS = 0.15;
    public static double kV = 0.000415;
    public static double kP = 0;

    private double targetVelocity;

    public Shooter(HardwareMap hardwareMap) {
        shooter = hardwareMap.get(DcMotorEx.class, Constants.shooterMotor);

        shooter.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        shooter.setDirection(DcMotorSimple.Direction.REVERSE);
        shooter.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.FLOAT);
    }

    public void update() {
        if (targetVelocity <= 0) {
            shooter.setPower(0);
            return;
        }

        double error = targetVelocity - shooter.getVelocity();

        double ff = kS + kV * targetVelocity;
        double power = ff + kP * error;

        shooter.setPower(Math.max(0, Math.min(power, 1)));
    }

    public void updateBB() {
        if (targetVelocity <= 0) {
            shooter.setPower(0);
            return;
        }

        double currentVelocity = shooter.getVelocity();

        double ff = kS + kV * targetVelocity;

        if (currentVelocity < targetVelocity) {
            shooter.setPower(1.0);
        } else {
            shooter.setPower(Math.max(0, Math.min(ff, 1.0)));
        }
    }

    public double getCurrentRPM() {
        return shooter.getVelocity() / Constants.ticksPerRev * 60;
    }

    public void setTargetRPM(double targetRPM) {
        targetVelocity = targetRPM * Constants.ticksPerRev / 60;
    }

    public double getTargetRPM() {
        return targetVelocity / Constants.ticksPerRev * 60;
    }

    public double getCurrent() {
        return shooter.getCurrent(CurrentUnit.AMPS);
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

    public Action waitUntilAtSpeedAction() {
        return new Action() {
            @Override
            public boolean run(@NonNull TelemetryPacket packet) {
                return !(Math.abs(getTargetRPM() - getCurrentRPM()) < 100); // keep waiting (true) until at speed (false)
            }
        };
    }
}
