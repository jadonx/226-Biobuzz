package org.firstinspires.ftc.teamcode.test;

import com.acmerobotics.dashboard.FtcDashboard;
import com.acmerobotics.dashboard.config.Config;
import com.pedropathing.ivy.Scheduler;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.robot.subsystem.Intake;
import org.firstinspires.ftc.teamcode.robot.subsystem.Shooter;

@Config
@TeleOp(name = "Shooter Test", group = "Test")
public class ShooterTest extends OpMode {
    private Shooter shooter;
    private Intake intake;
    
    public static double targetRPM = 0;
    
    public static double intakePower = 0;
    public static double transferPower = 0;
    
    @Override
    public void init() {
        shooter = new Shooter(hardwareMap);
        intake = new Intake(hardwareMap);
        telemetry = FtcDashboard.getInstance().getTelemetry();
    }
    
    @Override
    public void start() {
        shooter.runShooter().schedule();
        Scheduler.execute();
    }
    
    @Override
    public void loop() {
        shooter.update(targetRPM, 0);
        shooter.periodic();
        
        intake.setPower(intakePower, transferPower);
        
        telemetry.addData("current rpm", shooter.getCurrentRPM());
        telemetry.addData("target rpm", targetRPM);
        
        telemetry.addData("at target rpm", shooter.atTargetRPM());
        telemetry.addData("state", shooter.getState());
        
        telemetry.update();
    }
}
