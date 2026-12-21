package org.firstinspires.ftc.teamcode.robot.subsystems.flowerintake;

import com.acmerobotics.dashboard.FtcDashboard;
import com.acmerobotics.dashboard.telemetry.TelemetryPacket;
import com.qualcomm.hardware.lynx.LynxModule;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.robotcore.external.navigation.CurrentUnit;
import org.firstinspires.ftc.teamcode.robot.Constants;

@TeleOp(name="FlowerIntakeTest", group="Test")
public class FlowerIntakeTest extends OpMode {
    FlowerIntake flowerIntake;
    LynxModule expansionHub;

    FtcDashboard dashboard;
    TelemetryPacket packet;

    @Override
    public void init() {
        flowerIntake = new FlowerIntake(hardwareMap, () -> expansionHub.getCurrent(CurrentUnit.AMPS));
        expansionHub = hardwareMap.get(LynxModule.class, Constants.expansionHub);
        dashboard = FtcDashboard.getInstance();
    }

    @Override
    public void loop() {
        if (gamepad1.bWasPressed()) {
            flowerIntake.switchPosition();
        }

        flowerIntake.update();

        packet = new TelemetryPacket();
        packet.put("Position", flowerIntake.getPosition());
        packet.put("Current", flowerIntake.getAverageCurrentValue());
        dashboard.sendTelemetryPacket(packet);
    }
}
