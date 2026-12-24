
package org.firstinspires.ftc.teamcode.robot.subsystems.turret;

import static com.pedropathing.ivy.commands.Commands.infinite;
import static com.pedropathing.ivy.commands.Commands.instant;
import static com.pedropathing.ivy.commands.Commands.waitMs;
import static com.pedropathing.ivy.commands.Commands.waitUntil;

import androidx.annotation.NonNull;

import com.acmerobotics.dashboard.config.Config;
import com.acmerobotics.dashboard.telemetry.TelemetryPacket;
import com.acmerobotics.roadrunner.Action;
import com.acmerobotics.roadrunner.InstantAction;
import com.pedropathing.ivy.Command;
import com.pedropathing.math.Pose;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;
import org.firstinspires.ftc.robotcore.external.navigation.Pose2D;
import org.firstinspires.ftc.teamcode.robot.Constants;

@Config
public class Turret {

    public static double totalTicks = 1113.0;
    public static double TPD = totalTicks / 360.0;

    public static double kP = 0.008;
    public static double kF = 0.05;
    public static double TOLERANCE_DEGREES = 0.5;

    public static final double MIN_ANGLE = -90.0;
    public static final double MAX_ANGLE = 270.0;

    private final DcMotorEx turret;
    private double targetAngle = 0.0;

    public Turret(HardwareMap hardwareMap) {
        turret = hardwareMap.get(DcMotorEx.class, Constants.turretMotor);
    }

    public double getSafeTargetAngle() {
        double safeTarget = targetAngle;

        // Normalize target angle to [-90, 270].
        while (safeTarget > MAX_ANGLE) {
            safeTarget -= 360.0;
        }

        while (safeTarget < MIN_ANGLE) {
            safeTarget += 360.0;
        }

        // At the wrapping boundary, choose the closer endpoint.
        if (safeTarget == MIN_ANGLE || safeTarget == MAX_ANGLE) {
            double currentAngle = getCurrentAngle();

            if (Math.abs(MAX_ANGLE - currentAngle)
                    < Math.abs(MIN_ANGLE - currentAngle)) {
                safeTarget = MAX_ANGLE;
            } else {
                safeTarget = MIN_ANGLE;
            }
        }

        return safeTarget;
    }

    public void update() {
        double currentAngle = getCurrentAngle();
        double safeTarget = getSafeTargetAngle();

        // Do not wrap the error itself.
        double error = safeTarget - currentAngle;

        double motorPower;

        if (Math.abs(error) <= TOLERANCE_DEGREES) {
            motorPower = 0.0;
        } else {
            motorPower = (error * kP)
                    + (Math.signum(error) * kF);
        }

        // Limit motor power.
        motorPower = Math.max(-1.0, Math.min(1.0, motorPower));

        // Prevent rotation beyond the physical limits.
        if ((currentAngle >= MAX_ANGLE && motorPower > 0)
                || (currentAngle <= MIN_ANGLE && motorPower < 0)) {
            motorPower = 0.0;
        }

        turret.setPower(motorPower);
    }

    public double getAngleError() {
        return getSafeTargetAngle() - getCurrentAngle();
    }

    // GETTERS AND SETTERS

    public void setTargetAngle(double targetAngle) {
        if (Double.isFinite(targetAngle)) {
            this.targetAngle = targetAngle;
        }
    }

    public double getTargetAngle() {
        return targetAngle;
    }

    public double getCurrentAngle() {
        return turret.getCurrentPosition() / TPD;
    }

    public int getRawTicks() {
        return turret.getCurrentPosition();
    }

    public void resetTurretEncoder() {
        turret.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
    }

    public void setTurretBehavior() {
        turret.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        turret.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
    }

    // AUTONOMOUS COMMANDS
    public Command setTargetAngleCommand(double angle) {
        return instant(() -> setTargetAngle(angle));
    }

    public void setTargetAngleAuto(@NonNull Pose pose) {
        Pose goalPose;

        double distance1 = Math.hypot(84.0 - pose.x(), 84.0 - pose.y());

        double distance2 = Math.hypot(84.0 - pose.x(), 57.5 - pose.y());

        if (distance1 <= distance2) {
            goalPose = new Pose(84.0, 84.0);
        } else {
            goalPose = new Pose(84.0, 57.5);
        }

        double dx = goalPose.x() - pose.x();
        double dy = goalPose.y() - pose.y();

        double goalAngle = Math.atan2(dy, dx);

        double turretAngle = Math.toDegrees(goalAngle - pose.heading());

        setTargetAngle(turretAngle);
    }

    public Command waitUntilAtTargetCommand(double timeoutSeconds) {
        return waitMs((long) (timeoutSeconds * 1000))
                .until(() -> Math.abs(getAngleError()) < 1.5);
    }
}