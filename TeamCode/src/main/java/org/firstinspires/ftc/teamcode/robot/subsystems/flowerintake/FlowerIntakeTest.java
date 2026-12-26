package org.firstinspires.ftc.teamcode.robot.subsystems.flowerintake;

import com.acmerobotics.dashboard.FtcDashboard;
import com.acmerobotics.dashboard.telemetry.TelemetryPacket;
import com.qualcomm.hardware.lynx.LynxModule;
import com.qualcomm.robotcore.eventloop.opmode.Disabled;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.robotcore.external.navigation.CurrentUnit;
import org.firstinspires.ftc.teamcode.robot.Constants;
import org.firstinspires.ftc.teamcode.robot.subsystems.drivetrain.Drivetrain;

@Disabled
@TeleOp(name="FlowerIntakeTest", group="Test")
public class FlowerIntakeTest extends OpMode {
    FlowerIntake flowerIntake;
    LynxModule expansionHub;
    Drivetrain drivetrain;

    FtcDashboard dashboard;
    TelemetryPacket packet;

    @Override
    public void init() {
        flowerIntake = new FlowerIntake(hardwareMap);
        expansionHub = hardwareMap.get(LynxModule.class, Constants.expansionHub);
        drivetrain = new Drivetrain(hardwareMap);
        dashboard = FtcDashboard.getInstance();
    }

    @Override
    public void loop() {
        // drivetrain.driveFieldCentric(gamepad1.left_stick_x, -gamepad1.left_stick_y, gamepad1.right_stick_x);

        if (gamepad1.x) {
            drivetrain.resetHeading();
        }

        if (gamepad1.bWasPressed()) {
            flowerIntake.switchPosition();
        }

        flowerIntake.update();

        packet = new TelemetryPacket();
        packet.put("Position", flowerIntake.getPosition());
        // packet.put("Current", flowerIntake.getAverageCurrentValue());
        dashboard.sendTelemetryPacket(packet);
    }
}

//package org.firstinspires.ftc.teamcode.robot.subsystems.flowerintake;
//
//import com.acmerobotics.dashboard.FtcDashboard;
//import com.acmerobotics.dashboard.config.Config;
//import com.acmerobotics.dashboard.telemetry.TelemetryPacket;
//import com.qualcomm.hardware.lynx.LynxModule;
//import com.qualcomm.robotcore.eventloop.opmode.OpMode;
//import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
//import com.qualcomm.robotcore.hardware.Servo;
//
//import org.firstinspires.ftc.robotcore.external.navigation.CurrentUnit;
//import org.firstinspires.ftc.teamcode.robot.Constants;
//
//@Config
//@TeleOp(name="FlowerIntakeTest", group="Test")
//public class FlowerIntakeTest extends OpMode {
//    Servo flowerIntake;
//
//    public static double position;
//
//    FtcDashboard dashboard;
//    TelemetryPacket packet;
//
//    @Override
//    public void init() {
//        flowerIntake = hardwareMap.get(Servo.class, Constants.flowerIntakeServo);
//        flowerIntake.setDirection(Servo.Direction.FORWARD);
//        dashboard = FtcDashboard.getInstance();
//    }
//
//    @Override
//    public void loop() {
//        flowerIntake.setPosition(position);
//
//        packet = new TelemetryPacket();
//        packet.put("Position", flowerIntake.getPosition());
//        dashboard.sendTelemetryPacket(packet);
//    }
//}