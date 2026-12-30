package org.firstinspires.ftc.teamcode.test;

import com.acmerobotics.dashboard.FtcDashboard;
import com.acmerobotics.dashboard.config.Config;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.robot.subsystem.Turret;

@Config
@TeleOp(name = "Turret Test", group = "Test")
public class TurretTest  extends OpMode {
    private Turret turret;
    
    public static double targetAngle = 0;
    public static double targetVelocity = 0;
    
    @Override
    public void init() {
        turret = new Turret(hardwareMap);
        telemetry = FtcDashboard.getInstance().getTelemetry();
    }
    
    @Override
    public void loop() {
        turret.update(targetAngle, targetVelocity);
        turret.periodic();
        
        
        telemetry.addData("current angle (deg)", turret.getCurrentAngle());
        telemetry.addData("target angle (deg)", targetAngle);
        
        telemetry.addData("current velocity (deg/s)", turret.getCurrentVelocity());
        telemetry.addData("target velocity (deg/s)", targetVelocity);
        
        telemetry.addData("is wrapping", turret.isWrapping());
        telemetry.addData("at target angle", turret.atTargetAngle());
        
        telemetry.update();
    }
}
