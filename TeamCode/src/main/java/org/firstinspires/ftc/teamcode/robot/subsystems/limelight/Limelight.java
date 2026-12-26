package org.firstinspires.ftc.teamcode.robot.subsystems.limelight;

import com.qualcomm.hardware.limelightvision.LLResult;
import com.qualcomm.hardware.limelightvision.LLResultTypes;
import com.qualcomm.hardware.limelightvision.Limelight3A;
import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.teamcode.robot.Constants;

import java.util.ArrayList;
import java.util.Formatter;
import java.util.List;
import java.util.Set;

public class Limelight {
    public Limelight3A limelight;
    private double tx = 0.0;
    private Constants.AllianceColor allianceColor;

    private static final Set<Integer> BLUE_HIVE_IDS = Set.of(38, 39, 40, 41, 42, 43, 44, 45);
    private static final Set<Integer> RED_HIVE_IDS  = Set.of(30, 31, 32, 33, 34, 35, 36, 37);

    public Limelight(HardwareMap hardwareMap, Constants.AllianceColor allianceColor) {
        limelight = hardwareMap.get(Limelight3A.class, Constants.limelight);
        limelight.pipelineSwitch(0);
        limelight.setPollRateHz(100);
        limelight.start();

        this.allianceColor = allianceColor;
    }

    public void getClosest(){
        LLResult result = limelight.getLatestResult();
        if (result != null && result.isValid()) {
            tx = result.getTx();
        }
    }

    public boolean hiveTagVisible() {
        LLResult result = limelight.getLatestResult();
        if (result == null || !result.isValid()) {
            return false;
        }

        List<LLResultTypes.FiducialResult> fiducials = result.getFiducialResults();
        if (fiducials == null || fiducials.isEmpty()) {
            return false;
        }

        Set<Integer> allowedIds = (allianceColor == Constants.AllianceColor.BLUE)
                ? BLUE_HIVE_IDS
                : RED_HIVE_IDS;

        for (LLResultTypes.FiducialResult fiducial : fiducials) {
            if (allowedIds.contains(fiducial.getFiducialId())) {
                return true;
            }
        }
        return false;
    }

    public String getVisibleHiveTagsSummary() {
        LLResult result = limelight.getLatestResult();
        if (result == null || !result.isValid()) {
            return "none";
        }

        List<LLResultTypes.FiducialResult> fiducials = result.getFiducialResults();
        if (fiducials == null || fiducials.isEmpty()) {
            return "none";
        }

        List<String> tags = new ArrayList<>();
        for (LLResultTypes.FiducialResult fiducial : fiducials) {
            int id = fiducial.getFiducialId();
            if (BLUE_HIVE_IDS.contains(id)) {
                tags.add("B" + id);
            } else if (RED_HIVE_IDS.contains(id)) {
                tags.add("R" + id);
            } else {
                tags.add(String.valueOf(id));
            }
        }

        return tags.isEmpty() ? "none" : String.join(", ", tags);
    }
    public double getTx() {
        return tx;
    }

    public void switchPipeline(int pipeline) {
        limelight.pipelineSwitch(pipeline);
    }
}