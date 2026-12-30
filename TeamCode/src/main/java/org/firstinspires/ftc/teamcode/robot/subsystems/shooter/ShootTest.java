package org.firstinspires.ftc.teamcode.robot.subsystems.shooter;

import com.acmerobotics.dashboard.FtcDashboard;
import com.acmerobotics.dashboard.config.Config;
import com.acmerobotics.dashboard.telemetry.TelemetryPacket;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.util.ElapsedTime;

import org.firstinspires.ftc.teamcode.robot.Constants;

@Config
@TeleOp(name = "ShootTest", group = "Test")
public class ShootTest extends OpMode {
    private Shooter shooter;
    private DcMotorEx intake;
    private DcMotorEx transfer;

    private FtcDashboard dashboard;

    // Shooter RPM
    public static double targetRPM = 4300;

    // Shooting sequence timing
    public static double forwardTimeMs = 1000;
    public static double reverseTimeMs = 400;
    public static double repushTimeMs = 300;

    // Intake power
    public static double intakeForwardPower = 1.0;
    public static double intakeReversePower = 1.0;
    public static double intakeRepushPower = 1.0;

    // Transfer power
    public static double transferForwardPower = 0.9;
    public static double transferReversePower = -1.0;
    public static double transferRepushPower = 1.0;

    private final ElapsedTime shootingTimer = new ElapsedTime();

    private boolean shooting = false;
    private boolean previousA = false;

    @Override
    public void init() {
        shooter = new Shooter(hardwareMap);

        intake = hardwareMap.get(DcMotorEx.class, Constants.intakeMotor);
        intake.setDirection(DcMotorSimple.Direction.REVERSE);
        intake.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);

        transfer = hardwareMap.get(DcMotorEx.class, Constants.transferMotor);
        transfer.setDirection(DcMotorSimple.Direction.FORWARD);
        transfer.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);

        dashboard = FtcDashboard.getInstance();

        shooting = false;
        previousA = false;
    }

    @Override
    public void loop() {
        shooter.setTargetRPM(targetRPM);
        shooter.update();

        // Trigger shooting once per A button press
        if (gamepad1.a && !previousA && !shooting) {
            shooting = true;
            shootingTimer.reset();
        }

        previousA = gamepad1.a;

        updateShooting();

        // Dashboard telemetry
        TelemetryPacket packet = new TelemetryPacket();

        packet.put("Current RPM", shooter.getCurrentRPM());
        packet.put("Target RPM", shooter.getTargetRPM());
        packet.put("Shooter Power", shooter.getPower());

        packet.put("Intake Power", intake.getPower());
        packet.put("Transfer Power", transfer.getPower());

        packet.put("Shooting", shooting);
        packet.put("Shooting Time (ms)", shooting ? shootingTimer.milliseconds() : 0);

        dashboard.sendTelemetryPacket(packet);
    }

    private void updateShooting() {
        // Idle
        if (!shooting) {
            intake.setPower(intakeForwardPower);
            transfer.setPower(0);
            return;
        }

        double elapsed = shootingTimer.milliseconds();

        if (elapsed < forwardTimeMs) {
            // Phase 1: Shoot balls
            intake.setPower(intakeForwardPower);
            transfer.setPower(transferForwardPower);

        } else if (elapsed < forwardTimeMs + reverseTimeMs) {
            // Phase 2: Reposition the stuck ball
            intake.setPower(intakeReversePower);
            transfer.setPower(transferReversePower);

        } else if (elapsed < forwardTimeMs + reverseTimeMs + repushTimeMs) {
            // Phase 3: Shoot the remaining ball
            intake.setPower(intakeRepushPower);
            transfer.setPower(transferRepushPower);

        } else {
            // Shooting sequence completed
            intake.setPower(intakeForwardPower);
            transfer.setPower(0);

            shooting = false;
        }
    }

    @Override
    public void stop() {
        shooting = false;

        shooter.setTargetRPM(0);
        shooter.update();

        intake.setPower(0);
        transfer.setPower(0);
    }
}