package org.firstinspires.ftc.teamcode.robot.subsystems.limelight;

import com.qualcomm.hardware.limelightvision.Limelight3A;
import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.teamcode.robot.Constants;
import org.firstinspires.ftc.teamcode.robot.utils.Command;
import org.firstinspires.ftc.teamcode.robot.utils.Subsystem;

public class Limelight implements Subsystem {
    Limelight3A limelight;

    public Limelight(HardwareMap hardwareMap) {
        limelight = hardwareMap.get(Limelight3A.class, Constants.limelight);
        limelight.pipelineSwitch(0);
        limelight.setPollRateHz(20);
        limelight.start();
    }

    public boolean isHiveUp() {
        return limelight.getLatestResult().isValid();
    }
}

//package org.firstinspires.ftc.teamcode.robot.subsystems.limelight;
//
//import static com.pedropathing.ivy.commands.Commands.instant;
//
//import com.pedropathing.ivy.Command;
//import com.qualcomm.hardware.limelightvision.LLResult;
//import com.qualcomm.hardware.limelightvision.Limelight3A;
//import com.qualcomm.robotcore.hardware.HardwareMap;
//
//import org.firstinspires.ftc.robotcore.external.navigation.Position;
//import org.firstinspires.ftc.teamcode.robot.Constants;
//import org.firstinspires.ftc.teamcode.robot.utils.Subsystem;
//
//public class Limelight implements Subsystem {
//    public enum Pipeline {
//        LEFT_UP_PIPELINE(0),
//        RIGHT_UP_PIPELINE(1);
//
//        public final int pipelineSlot;
//
//        Pipeline(int slot) {
//            this.pipelineSlot = slot;
//        }
//
//        // Returns the opposite pipeline of the same alliance
//        public Pipeline opposite() {
//            if (pipelineSlot == 0) {
//                return RIGHT_UP_PIPELINE;
//            }
//            return LEFT_UP_PIPELINE;
//        }
//    }
//
//    private final Limelight3A limelight;
//    private Pipeline currentPipeline;
//    private double pitchMagnitude = 0;
//
//    public Limelight(HardwareMap hardwareMap) {
//        limelight = hardwareMap.get(Limelight3A.class, Constants.limelight);
//        limelight.setPollRateHz(20);
//
//        setPipeline(Pipeline.RIGHT_UP_PIPELINE);
//        limelight.start();
//    }
//
//    public Command track() {
//        return instant(limelight::start);
//    }
//
//    public Command stop() {
//        return instant(limelight::pause);
//    }
//
//    public void setPipeline(Pipeline pipeline) {
//        limelight.pipelineSwitch(pipeline.pipelineSlot);
//        currentPipeline = pipeline;
//    }
//
//    // Right side is up if the right side pipeline is being used
//    public boolean isRightUp() {
//        return currentPipeline == Pipeline.RIGHT_UP_PIPELINE;
//    }
//
//    public void update() {
//        LLResult snapshot = limelight.getLatestResult();
//
//        if (snapshot != null && snapshot.isValid()) {
//            // Used to determine hive state
//            Position botPose = snapshot.getBotpose().getPosition();
//            pitchMagnitude = Math.toDegrees(Math.atan2(botPose.z, botPose.y));
//
//            if (pitchMagnitude > 45) {
//                // Bot thinks it is facing significantly upwards or downwards - signifying incorrect pipeline
//                setPipeline(currentPipeline.opposite());
//            }
//        }
//    }
//
//    public double getPitchMagnitude() {
//        return pitchMagnitude;
//    }
//
//    public double getZ() {
//        LLResult snapshot = limelight.getLatestResult();
//        return snapshot.getBotpose().getPosition().z;
//    }
//
//    public double getY() {
//        LLResult snapshot = limelight.getLatestResult();
//        return snapshot.getBotpose().getPosition().y;
//    }
//
//    public LLResult getResult() {
//        return limelight.getLatestResult();
//    }
//}