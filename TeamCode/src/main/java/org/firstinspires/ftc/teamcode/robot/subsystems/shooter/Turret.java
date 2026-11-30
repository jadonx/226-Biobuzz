package org.firstinspires.ftc.teamcode.robot.subsystems.shooter;

import com.acmerobotics.dashboard.config.Config;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.HardwareMap;
@Config
public class Turret {
    // TODO: enter total num of ticks for full 360 rotation
    public static double totalTicks = 1070.0; // adjust
    public static double TPD = totalTicks / 360.0;//ticks per degree

    public static double kP = 0.008; // adjust
    public static double kF = 0.05;
    public static double TOLERANCE_DEGREES = 0.5;


    private DcMotorEx turret;
    private double targetAngle = 0.0;

    public Turret(HardwareMap hardwareMap) {
        turret = hardwareMap.get(DcMotorEx.class, "turret");
        turret.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        turret.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        turret.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
    }


    public void update() {
        int currentTicks = turret.getCurrentPosition();
        double currentAngle = currentTicks / TPD;
        // normalize targetAngle to [-180, 180]
        double safeTarget = targetAngle;
        while (safeTarget > 180) {
            safeTarget -= 360;
        }
        while (safeTarget <= -180) {
            safeTarget += 360;
        }
        // forces rotation back through 0 instead of crossing +-180 deg
        double error = safeTarget - currentAngle;
        double motorPower;
        if (Math.abs(error) <= TOLERANCE_DEGREES) {
            motorPower = 0.0;
        } else {
            motorPower = (error * kP) + (Math.signum(error) * kF);
        }
        motorPower = Math.max(-1.0, Math.min(1.0, motorPower));
        // hard-stop failsafe to cut outward power at the +-180 deg limits
        if ((currentAngle >= 180.0 && motorPower > 0) || (currentAngle <= -180.0 && motorPower < 0)) {
            motorPower = 0;
        }
        turret.setPower(motorPower);
            }
/*
        // Safety buffer inside your [0, 360] wire limits (e.g., 10° away from 0° and 360°)
        private static final double MIN_ANGLE = 5.0;
        private static final double MAX_ANGLE = 355.0;

        public void update() {
            int currentTicks = turret.getCurrentPosition();
            double currentAngle = currentTicks / TPD;

            // 1. Normalize targetAngle to [0, 360)
            double safeTarget = targetAngle % 360.0;
            if (safeTarget < 0) {
                safeTarget += 360.0;
            }

            // 2. Clamp the target inside [MIN_ANGLE, MAX_ANGLE] so it never reaches or crosses 0° / 360°
            safeTarget = Math.max(MIN_ANGLE, Math.min(MAX_ANGLE, safeTarget));

            // 3. Linear difference (not wrapped!) forces rotation through 180° instead of crossing 0°
            double error = safeTarget - currentAngle;

            double motorPower;
            if (Math.abs(error) <= TOLERANCE_DEGREES) {
                motorPower = 0.0;
            } else {
                motorPower = (error * kP) + (Math.signum(error) * kF);
            }

            motorPower = Math.max(-1.0, Math.min(1.0, motorPower));

            // 4. Hard-stop failsafe: cut power if trying to push past the 0° (MIN) or 360° (MAX) limits
            if ((currentAngle >= MAX_ANGLE && motorPower > 0) ||
                (currentAngle <= MIN_ANGLE && motorPower < 0)) {
                motorPower = 0.0;
            }

            turret.setPower(motorPower);
        }


*/

    // Getters and Setters
    public void setTargetAngle(double angle) {
        this.targetAngle = angle;
    }

    public double getTargetAngle() {
        return targetAngle;
    }

    public double getCurrentAngle() {
        return turret.getCurrentPosition()/TPD;
    }

    public int getRawTicks() {
        return turret.getCurrentPosition();
    }
}