package org.firstinspires.ftc.teamcode.robot.subsystem;

import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.Servo;

import org.firstinspires.ftc.teamcode.robot.Constants;

public class RGBIndicator {
    Servo indicator;

    public RGBIndicator(HardwareMap hardwareMap) {
        indicator = hardwareMap.get(Servo.class, Constants.RGBIndicator);

    }


    public void update(double shooterRPM, double targetRPM){
        if(Math.abs(targetRPM - shooterRPM) < 100){
            indicator.setPosition(0.5);
        } else{
            indicator.setPosition(0.279);
        }
    }

}