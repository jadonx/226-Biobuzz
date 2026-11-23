package org.firstinspires.ftc.teamcode.robot;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.Gamepad;
import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;
import org.firstinspires.ftc.robotcore.external.navigation.Pose2D;
import org.firstinspires.ftc.teamcode.robot.subsystems.pinpoint.Pinpoint;

@TeleOp(name="RobotTestOpMode", group="Test")
public class RobotTestOpMode extends LinearOpMode {

    @Override
    public void runOpMode() throws InterruptedException {
        Robot robot = new Robot(hardwareMap, gamepad1, gamepad2, Constants.AllianceColor.RED);
        Pinpoint pinpoint = new Pinpoint(hardwareMap);

        waitForStart();

        while (opModeIsActive()) {
            pinpoint.update();

            Pose2D currentPosition = pinpoint.getPose();

            robot.updateGoalTarget(currentPosition);
            robot.calculateAutoAimRotation(currentPosition.getHeading(AngleUnit.DEGREES));
            robot.calculateGoalDistance();

            robot.update();

            telemetry.addData("X position: ", currentPosition.getX(DistanceUnit.INCH));
            telemetry.addData("Y position: ", currentPosition.getY(DistanceUnit.INCH));
            telemetry.addData("Angle: ", currentPosition.getHeading(AngleUnit.DEGREES));
            telemetry.addData("Goal target: ", robot.getCurrentGoalTarget());
            telemetry.addData("Distance to goal: ", robot.getGoalDistance());
            telemetry.addData("Turn angle: ", robot.getAngleError());
            telemetry.update();


        }
    }
}