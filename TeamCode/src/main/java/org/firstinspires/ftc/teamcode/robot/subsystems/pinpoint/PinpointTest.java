//package org.firstinspires.ftc.teamcode.robot.subsystems.pinpoint;
//
//import com.acmerobotics.dashboard.FtcDashboard;
//import com.acmerobotics.dashboard.telemetry.TelemetryPacket;
//import com.acmerobotics.roadrunner.Pose2d;
//import com.qualcomm.hardware.gobilda.GoBildaPinpointDriver;
//import com.qualcomm.robotcore.eventloop.opmode.OpMode;
//import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
//import com.qualcomm.robotcore.util.ElapsedTime;
//
//import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
//import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;
//import org.firstinspires.ftc.robotcore.external.navigation.Pose2D;
//import org.firstinspires.ftc.teamcode.archived.auto.roadrunner.Drawing;
//import org.firstinspires.ftc.teamcode.robot.Constants;
//
//@TeleOp(name="PinpointTest", group="Test")
//public class PinpointTest extends OpMode {
//    private GoBildaPinpointDriver pinpoint;
//
//    FtcDashboard dashboard;
//    TelemetryPacket packet;
//
//    @Override
//    public void init() {
//        pinpoint = hardwareMap.get(GoBildaPinpointDriver.class, Constants.pinpoint);
//
//        pinpoint.setEncoderResolution(GoBildaPinpointDriver.GoBildaOdometryPods.goBILDA_4_BAR_POD);
//        pinpoint.setEncoderDirections(
//                GoBildaPinpointDriver.EncoderDirection.FORWARD,
//                GoBildaPinpointDriver.EncoderDirection.REVERSED
//        );
//
//        pinpoint.setOffsets(Constants.pinpointXOffset, Constants.pinpointYOffset, DistanceUnit.MM);
//
//        pinpoint.resetPosAndIMU();
//        pinpoint.recalibrateIMU();
//
//        ElapsedTime timer = new ElapsedTime();
//
//        while (timer.seconds() < 5) {
//        }
//
//        pinpoint.setPosition(new Pose2D(DistanceUnit.INCH, -64, 66, AngleUnit.DEGREES, 0));
//
//        dashboard = FtcDashboard.getInstance();
//    }
//
//    @Override
//    public void loop() {
//        pinpoint.update();
//
//        packet = new TelemetryPacket();
//
//        packet.fieldOverlay().setStroke("#3F51B5");
//        Drawing.drawRobot(packet.fieldOverlay(), new Pose2d(pinpoint.getPosX(DistanceUnit.INCH), pinpoint.getPosY(DistanceUnit.INCH), pinpoint.getHeading(AngleUnit.RADIANS)));
//
//        dashboard.sendTelemetryPacket(packet);
//    }
//}
