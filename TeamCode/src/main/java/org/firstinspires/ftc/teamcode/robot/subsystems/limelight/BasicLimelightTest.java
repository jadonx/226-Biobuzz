package org.firstinspires.ftc.teamcode.robot.subsystems.limelight;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

@TeleOp(name = "BasicLimelightTest", group = "Test")
public class BasicLimelightTest extends OpMode {
    private Limelight limelight;

    @Override
    public void init() {
        limelight = new Limelight(hardwareMap);
    }

    @Override
    public void loop() {
        telemetry.addData("Hive", limelight.isHiveUp() ? "UP" : "DOWN");
    }
}


//package org.firstinspires.ftc.teamcode.robot.subsystems.limelight;
//
//import com.qualcomm.robotcore.eventloop.opmode.OpMode;
//import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
//
//@TeleOp(name = "BasicLimelightTest", group = "Test")
//public class BasicLimelightTest extends OpMode {
//    private Limelight limelight;
//
//    @Override
//    public void init() {
//        limelight = new Limelight(hardwareMap);
//    }
//
//    @Override
//    public void loop() {
//        limelight.update();
//
//        telemetry.addData("Hive Cell Up", limelight.isRightUp() ? "Right" : "Left");
//        telemetry.addData("tilt", limelight.getPitchMagnitude());
//        telemetry.addData("z", limelight.getZ());
//        telemetry.addData("y", limelight.getY());
//        telemetry.addData("valid", limelight.getResult().isValid());
//        telemetry.addData("pipeline", limelight.getResult().getPipelineIndex());
//        telemetry.addData("tagCount", limelight.getResult().getFiducialResults().size());
//        telemetry.addData("tx", limelight.getResult().getTx());
//    }
//}
