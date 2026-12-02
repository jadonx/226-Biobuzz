package org.firstinspires.ftc.teamcode.robot.subsystems.RGBIndicator;

import com.qualcomm.robotcore.hardware.CRServo;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.Servo;

import org.firstinspires.ftc.teamcode.robot.Constants;
import org.firstinspires.ftc.teamcode.robot.utils.Subsystem;

public class RGBIndicator implements Subsystem {
    Servo indicator;

    public RGBIndicator(HardwareMap hardwareMap) {
        indicator = hardwareMap.get(Servo.class, Constants.RGBIndicator);

    }


    public void update(double shooterRPM, double targetRPM){
        if(Math.abs(targetRPM - shooterRPM) < 175){
            indicator.setPosition(0.5);
        } else{
            indicator.setPosition(0.279);
        }



    }

}
