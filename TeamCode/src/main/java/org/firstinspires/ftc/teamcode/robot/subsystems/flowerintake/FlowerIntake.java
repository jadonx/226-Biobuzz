package org.firstinspires.ftc.teamcode.robot.subsystems.flowerintake;

import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.Servo;

import org.firstinspires.ftc.teamcode.robot.Constants;

public class FlowerIntake {
    Servo flowerIntake;

    public FlowerIntake(HardwareMap hardwareMap) {
        flowerIntake = hardwareMap.get(Servo.class, Constants.flowerIntakeServo);
        flowerIntake.setDirection(Servo.Direction.FORWARD);
    }

    public void update(double position) {
        flowerIntake.setPosition(position);
    }

    public double getPosition() {
        return flowerIntake.getPosition();
    }
}
