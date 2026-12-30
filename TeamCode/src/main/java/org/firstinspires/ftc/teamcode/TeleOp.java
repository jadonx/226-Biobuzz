//package org.firstinspires.ftc.teamcode;
//
//import com.qualcomm.robotcore.eventloop.opmode.OpMode;
//
//import org.firstinspires.ftc.teamcode.robot.Robot;
//import org.firstinspires.ftc.teamcode.util.Constants;
//import org.firstinspires.ftc.teamcode.util.OpModeStorage;
//
//@com.qualcomm.robotcore.eventloop.opmode.TeleOp(name = "BlueTeleOp", group = "!TeleOp")
//public class TeleOp extends OpMode {
//    Robot robot;
//
//    @Override
//    public void init() {
//        robot = new Robot(hardwareMap, gamepad1, Constants.AllianceColor.BLUE);
//    }
//
//    @Override
//    public void start(){
//        robot.follower.setPose(OpModeStorage.autonomousEndPose);
//        robot.follower.update();
//    }
//
//    @Override
//    public void loop() {
//        robot.update();
//    }
//}