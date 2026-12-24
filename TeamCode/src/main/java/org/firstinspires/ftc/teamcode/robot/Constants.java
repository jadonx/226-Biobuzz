package org.firstinspires.ftc.teamcode.robot;

import com.pedropathing.math.Pose;

import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;
import org.firstinspires.ftc.robotcore.external.navigation.Pose2D;

public class Constants {
    // Hardware Map
    public static String driveMotorFL = "frontLeft"; // 0 control hub
    public static String driveMotorFR = "frontRight"; // 1 control hub
    public static String driveMotorBL = "backLeft"; // 2 control hub
    public static String driveMotorBR = "backRight"; // 3 control hub

    public static String imu = "imu";

    public static String pinpoint = "pinpoint";
    public static String limelight = "limelight";
    public static String shooterMotor = "shooter"; // 0 expansion
    public static String intakeMotor = "intake"; // 3 expansion
    public static String transferMotor = "transfer"; // 2 expansion
    public static String turretMotor = "turret"; // 1 expansion

    public static String flowerIntakeServo = "flowerIntake";

    public static String RGBIndicator = " RGBIndicator";


    public static String expansionHub = "Expansion Hub 2";

    // Values
    public static Double ticksPerRev = 28.0;

    public static Double pinpointXOffset = 54.5;
    public static Double pinpointYOffset = -130.0;

    public static Pose redGoal1 = new Pose(57.5, 57.5);
    public static Pose redGoal2 = new Pose(57.5,84.0);
    public static Pose blueGoal1 = new Pose(84.0, 84.0);
    public static Pose blueGoal2 = new Pose(84.0, 57.5);

//    public static Pose2D redGoal1 = new Pose2D(DistanceUnit.INCH, 12.25, -10, AngleUnit.DEGREES, 0);
//    public static Pose2D redGoal2 = new Pose2D(DistanceUnit.INCH, 12.25, 10, AngleUnit.DEGREES, 0);
//    public static Pose2D blueGoal1 = new Pose2D(DistanceUnit.INCH, -12.25, -10, AngleUnit.DEGREES, 0);
//    public static Pose2D blueGoal2 = new Pose2D(DistanceUnit.INCH, -12.25, 10, AngleUnit.DEGREES, 0);

    public static enum AllianceColor {
        RED, BLUE
    }
}