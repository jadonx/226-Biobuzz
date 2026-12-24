package org.firstinspires.ftc.teamcode.robot.subsystems.pinpoint;

import com.qualcomm.robotcore.eventloop.opmode.Disabled;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

@Disabled
@TeleOp(name="PoseStorageTest", group="Test")
public class PoseStorageTest extends OpMode {
    private Pinpoint pinpoint;

    @Override
    public void init() {
        pinpoint = new Pinpoint(hardwareMap);
        pinpoint.setPose(PoseStorage.getX(), PoseStorage.getY(), PoseStorage.getHeading());
    }

    @Override
    public void loop() {
        pinpoint.update();
        PoseStorage.updatePose(pinpoint.getX(), pinpoint.getY(), pinpoint.getHeading());

        telemetry.addData("pinpoint ", pinpoint.getX() + " " + pinpoint.getY() + " " + pinpoint.getHeading());
        telemetry.addData("pose storage ", PoseStorage.getX() + " " + PoseStorage.getY() + " " + PoseStorage.getHeading());
        telemetry.update();
    }
}
