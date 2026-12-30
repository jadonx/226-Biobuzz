package org.firstinspires.ftc.teamcode.robot.subsystem;

import static com.pedropathing.ivy.commands.Commands.instant;
import static com.pedropathing.ivy.commands.Commands.waitMs;

import com.acmerobotics.dashboard.config.Config;
import com.arcrobotics.ftclib.util.MathUtils;
import com.pedropathing.ivy.Command;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.Servo;
import com.qualcomm.robotcore.hardware.VoltageSensor;

@Config
public class Shooter  {
    private final DcMotorEx shooterMotor;
//    private final Servo hoodServo;

    private final VoltageSensor voltageSensor;
    
    public static double kV = 0.00022;
    public static double kP_SPINUP = 0.002;
    public static double kP_SHOOTING = 0.005;

    private boolean shooterReady = false;

    private ShooterState state = ShooterState.STOPPED;

    private static final double RPM_TOLERANCE = 35;

    private static final double SUCK_RPM = -3000;

    private static final double HOOD_MIN_POSITION = 0;
    private static final double HOOD_MAX_POSITION = 0;

    private static final double HOOD_MIN_ANGLE = 0;
    private static final double HOOD_MAX_ANGLE = 0;

    private static final double TICKS_PER_REVOLUTION = 28;

    private double currentRPM = 0, targetRPM = 0;

    public enum ShooterState {
        SHOOTING,
        SPINUP,
        SUCKING,
        STOPPED
    }

    public Shooter(HardwareMap h) {
        shooterMotor = h.get(DcMotorEx.class, "shooter");
//        hoodServo = h.get(Servo.class, "hood");

        voltageSensor = h.voltageSensor.iterator().next();

        shooterMotor.setDirection(DcMotorSimple.Direction.FORWARD);
        shooterMotor.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.FLOAT);
        shooterMotor.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);

//        hoodServo.setDirection(Servo.Direction.FORWARD);
    }

    public Command runShooter() {
        return instant(() -> state = ShooterState.SHOOTING);
    }

    public Command spinupShooter() {
        return instant(() -> state = ShooterState.SPINUP);
    }

    public Command suck() {
        return instant(() -> state = ShooterState.SUCKING);
    }

    public Command stopShooter() {
        return instant(() -> state = ShooterState.STOPPED);
    }

    public ShooterState getState() {
        return state;
    }

    public void update(double rpm, double hoodAngle) {
        targetRPM = state.equals(ShooterState.SUCKING) ? SUCK_RPM : rpm;

        double angle = MathUtils.clamp(hoodAngle, HOOD_MIN_ANGLE, HOOD_MAX_ANGLE);
        
        double servoPosition = HOOD_MAX_POSITION - // HOOD_MIN_POSITION + if angle increases as position increases
            (angle - HOOD_MIN_ANGLE) /
            (HOOD_MAX_ANGLE - HOOD_MIN_ANGLE) *
            (HOOD_MAX_POSITION - HOOD_MIN_POSITION);
        
//        hoodServo.setPosition(MathUtils.clamp(servoPosition, HOOD_MIN_POSITION, HOOD_MAX_POSITION));
    }
    
    public boolean atTargetRPM() {
        return Math.abs(currentRPM - targetRPM) < RPM_TOLERANCE;
    }
    
    public double getCurrentRPM() {
        return shooterMotor.getVelocity() * 60 / TICKS_PER_REVOLUTION;
    }
    
    public void periodic() {
        currentRPM = getCurrentRPM();
        
        if (!state.equals(ShooterState.STOPPED)) {
            double batteryVoltage = voltageSensor.getVoltage();
            double error = targetRPM - currentRPM;
            
            if (atTargetRPM() && state.equals(ShooterState.SHOOTING))
                shooterReady = true;
            
            double kP = shooterReady ? kP_SHOOTING : kP_SPINUP;
            double output = (kV * targetRPM + kP * error) * (12 / batteryVoltage);
            
            shooterMotor.setPower(output);
        }
    }
    
    // Legacy
    public Command setTargetRPMCommand(double rpm) {
        return instant(() -> update(rpm,0));
    }
    
    public Command stopCommand() {
        return instant(() -> update(0, 0));
    }
    
    public Command waitUntilAtSpeedCommand(double timeoutSeconds) {
        return waitMs((long) (timeoutSeconds * 1000))
            .until(() -> Math.abs(targetRPM - getCurrentRPM()) < 150);
    }
}
