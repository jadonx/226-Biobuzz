//package org.firstinspires.ftc.teamcode.robot.subsystems.limelight;
//
//import com.qualcomm.robotcore.eventloop.opmode.OpMode;
//import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
//
//import org.firstinspires.ftc.teamcode.robot.Constants;
//import org.firstinspires.ftc.teamcode.robot.subsystems.limelight.Limelight;
//
//@TeleOp(name = "Hive Tag Visible", group = "Test")
//public class HiveTagTestOpMode extends OpMode {
//    private Limelight limelight;
//
//    @Override
//    public void init() {
//        limelight = new Limelight(hardwareMap, Constants.AllianceColor.BLUE);
//        telemetry.addLine("Initialized Limelight hive tag test");
//        telemetry.update();
//    }
//
//    @Override
//    public void loop() {
//        boolean blueVisible = limelight.hiveTagVisible();
//
//        telemetry.addData("Blue Hive Visible ", blueVisible);
//        telemetry.addData("Visible Tags", limelight.getVisibleHiveTagsSummary());
//        telemetry.update();
//    }
//}