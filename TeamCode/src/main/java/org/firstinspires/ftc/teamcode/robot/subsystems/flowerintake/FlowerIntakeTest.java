package org.firstinspires.ftc.teamcode.robot.subsystems.flowerintake;

import com.acmerobotics.dashboard.FtcDashboard;
import com.acmerobotics.dashboard.config.Config;
import com.acmerobotics.dashboard.telemetry.TelemetryPacket;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

@Config
@TeleOp(name="FlowerIntakeTest", group="Test")
public class FlowerIntakeTest extends OpMode {
    FlowerIntake flowerIntake;

    public static double position;

    FtcDashboard dashboard;
    TelemetryPacket packet;

    @Override
    public void init() {
        flowerIntake = new FlowerIntake(hardwareMap);
        dashboard = FtcDashboard.getInstance();
    }

    @Override
    public void loop() {
        flowerIntake.update(position);

        if (gamepad1.dpad_up) {
            position += 0.01;
        } else if (gamepad1.dpad_down) {
            position -= 0.01;
        }

        packet = new TelemetryPacket();
        packet.put("Position", flowerIntake.getPosition());
        dashboard.sendTelemetryPacket(packet);
    }
}
