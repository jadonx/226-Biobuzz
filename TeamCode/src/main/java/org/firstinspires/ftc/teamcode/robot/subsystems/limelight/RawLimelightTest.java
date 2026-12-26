package org.firstinspires.ftc.teamcode.robot.subsystems.limelight;

import com.qualcomm.hardware.limelightvision.LLResult;
import com.qualcomm.hardware.limelightvision.LLResultTypes;
import com.qualcomm.hardware.limelightvision.Limelight3A;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.robot.Constants;

import java.util.List;

@TeleOp(name = "Raw Limelight Check", group="Test")
public class RawLimelightTest extends OpMode {
    private Limelight3A limelight;

    @Override
    public void init() {
        limelight = hardwareMap.get(Limelight3A.class, Constants.limelight);
        limelight.pipelineSwitch(0);
        limelight.setPollRateHz(50);
        limelight.start();
        telemetry.addLine("Raw Limelight Check ready");
    }

    @Override
    public void loop() {
        LLResult result = limelight.getLatestResult();

        if (result == null) {
            telemetry.addData("Status", "RESULT IS NULL (check config name / USB / power)");
            telemetry.update();
            return;
        }

        List<LLResultTypes.FiducialResult> fiducials = result.getFiducialResults();
        int tagCount = (fiducials == null) ? 0 : fiducials.size();

        telemetry.addData("Status", "Connected");
        telemetry.addData("Valid", result.isValid());
        telemetry.addData("Pipeline", result.getPipelineIndex());
        telemetry.addData("TagCount", tagCount);
        telemetry.addData("tx", result.getTx());

        if (fiducials != null && !fiducials.isEmpty()) {
            telemetry.addData("FirstTagID", fiducials.get(0).getFiducialId());
        }

        telemetry.update();
    }

    @Override
    public void stop() {
        if (limelight != null) {
            limelight.stop();
        }
    }
}