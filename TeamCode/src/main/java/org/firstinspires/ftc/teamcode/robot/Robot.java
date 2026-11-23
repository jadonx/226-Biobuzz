package org.firstinspires.ftc.teamcode.robot;

import com.qualcomm.hardware.gobilda.GoBildaPinpointDriver;
import com.qualcomm.robotcore.hardware.Gamepad;
import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;
import org.firstinspires.ftc.robotcore.external.navigation.Pose2D;
import org.firstinspires.ftc.teamcode.robot.Constants.AllianceColor;
import org.firstinspires.ftc.teamcode.robot.subsystems.drivetrain.Drivetrain;

public class Robot {
    private Drivetrain drivetrain;

    private GoBildaPinpointDriver pinpoint;


    private Gamepad gamepad1;
    private Gamepad gamepad2;

    // The goal we want to aim at (the one in the same half of the field as we are)
    private Pose2D currentGoalTarget;

    private boolean usingAutoAim;

    private double goalDistance;

    private double angleError;

    public Robot(HardwareMap hardwareMap, Gamepad gamepad1, Gamepad gamepad2, AllianceColor allianceColor) {
        drivetrain = new Drivetrain(hardwareMap);

        pinpoint = hardwareMap.get(GoBildaPinpointDriver.class, Constants.pinpoint);

        this.gamepad1 = gamepad1;
        this.gamepad2 = gamepad2;

        usingAutoAim = false;
    }

    public void update() {
        // logic for updating the drive for regular/auto-aim
        updateDrive();
    }

    public void stop() {

    }

    // DRIVETRAIN
    private void updateDrive() {
        if (gamepad1.aWasPressed()) {
            usingAutoAim = true;
        }
        else if (gamepad1.yWasPressed()) {
            usingAutoAim = false;
        }

        if (usingAutoAim) {
            // TODO: Create update method for drive with auto-aim
        }
        else {
            drivetrain.driveFieldCentric(gamepad1.left_stick_x, -gamepad1.left_stick_y, gamepad1.right_stick_x);
        }
    }

    // PINPOINT
    public void updateGoalTarget(Pose2D currentPosition) {
        // TODO: Logic for updating target goal when we are in either sides of the field
        double currentX = currentPosition.getX(DistanceUnit.INCH);
        double currentY = currentPosition.getY(DistanceUnit.INCH);

        if (currentX > 0) {
            if (currentY > 0) {
                currentGoalTarget = Constants.blueGoal1;
            } else {
                currentGoalTarget = Constants.blueGoal2;
            }
        } else {
            if (currentY > 0) {
                currentGoalTarget = Constants.redGoal1;
            } else {
                currentGoalTarget = Constants.redGoal2;
            }
        }
    }
    public void calculateAutoAimRotation(double currentRotation) {
        // TODO: Given our current rotation + the pinpoint's x/y position, find the angle towards the goal
        pinpoint.update();

        Pose2D pose2D = pinpoint.getPosition();

        double currentX = pose2D.getX(DistanceUnit.INCH);
        double currentY = pose2D.getY(DistanceUnit.INCH);

        double targetX = currentGoalTarget.getX(DistanceUnit.INCH);
        double targetY = currentGoalTarget.getY(DistanceUnit.INCH);

        double targetAngleRadians = Math.atan2(targetY - currentY, targetX - currentX);
        double targetAngleDegrees = Math.toDegrees(targetAngleRadians);

        angleError = targetAngleDegrees - currentRotation;

        while (angleError > 180)
            angleError -= 360;
        while (angleError <= -180)
            angleError += 360;
    }

    public void calculateGoalDistance() {
        // TODO: Using the currentGoalTarget, find our distance from the goal (used for shooter calculation)
        pinpoint.update();

        Pose2D pose2D = pinpoint.getPosition();

        double currentX = pose2D.getX(DistanceUnit.INCH);
        double currentY = pose2D.getY(DistanceUnit.INCH);

        double targetX = currentGoalTarget.getX(DistanceUnit.INCH);
        double targetY = currentGoalTarget.getY(DistanceUnit.INCH);

        goalDistance = Math.sqrt(Math.pow(targetX - currentX, 2) + Math.pow(targetY - currentY, 2));
    }

    // SHOOTER
    private void updateShooter() {

    }

    // INTAKE
    private void updateIntake() {

    }

    public boolean isAutoAimActive() { return usingAutoAim; }
    public Pose2D getCurrentGoalTarget() { return currentGoalTarget; }
    public double getGoalDistance() { return goalDistance; }

    public double getAngleError() { return angleError; }

    public Drivetrain getDrivetrain() { return drivetrain; }

}
