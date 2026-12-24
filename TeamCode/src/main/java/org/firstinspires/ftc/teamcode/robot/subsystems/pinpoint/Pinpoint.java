package org.firstinspires.ftc.teamcode.robot.subsystems.pinpoint;

import com.qualcomm.hardware.gobilda.GoBildaPinpointDriver;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.util.ElapsedTime;

import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;
import org.firstinspires.ftc.robotcore.external.navigation.Pose2D;
import org.firstinspires.ftc.teamcode.robot.Constants;
import org.firstinspires.ftc.teamcode.robot.utils.Subsystem;

public class Pinpoint implements Subsystem {
    private final GoBildaPinpointDriver pinpoint;

    public Pinpoint(HardwareMap hardwareMap) {
        pinpoint = hardwareMap.get(GoBildaPinpointDriver.class, Constants.pinpoint);

        pinpoint.setEncoderResolution(GoBildaPinpointDriver.GoBildaOdometryPods.goBILDA_4_BAR_POD);
        pinpoint.setEncoderDirections(
                GoBildaPinpointDriver.EncoderDirection.FORWARD,
                GoBildaPinpointDriver.EncoderDirection.REVERSED
        );

        pinpoint.setOffsets(Constants.pinpointXOffset, Constants.pinpointYOffset, DistanceUnit.MM);

//        ElapsedTime timer = new ElapsedTime();
//        while (timer.milliseconds() < 500) {
//
//        }

        pinpoint.setPosition(new Pose2D(DistanceUnit.INCH, PoseStorage.getX(), PoseStorage.getY(), AngleUnit.DEGREES, PoseStorage.getHeading()));
        // pinpoint.setPosition(new Pose2D(DistanceUnit.INCH, -64, 66, AngleUnit.DEGREES, 0));
    }

    public void update() {
        pinpoint.update();
    }

    public void setOffsets(double xOffsetMM, double yOffsetMM) {
        pinpoint.setOffsets(xOffsetMM, yOffsetMM, DistanceUnit.MM);
    }

    public void setPose(double xInches, double yInches, double headingDegrees) {
        pinpoint.setPosition(new Pose2D(DistanceUnit.INCH, xInches, yInches, AngleUnit.DEGREES, headingDegrees));
    }

    public void resetPosAndIMU() {
        pinpoint.resetPosAndIMU();
    }

    public void recalibrateIMU() {
        pinpoint.recalibrateIMU();
    }

    public Pose2D getPose() {
        return pinpoint.getPosition();
    }

    public double getX() {
        return pinpoint.getPosition().getX(DistanceUnit.INCH);
    }

    public double getY() {
        return pinpoint.getPosition().getY(DistanceUnit.INCH);
    }

    public double getHeading() {
        return pinpoint.getPosition().getHeading(AngleUnit.DEGREES);
    }

    public double getHeadingRadians() {
        return pinpoint.getPosition().getHeading(AngleUnit.RADIANS);
    }

    public double getDistanceTo(Pose2D target) {
        return Math.hypot(
                target.getX(DistanceUnit.INCH) - getX(),
                target.getY(DistanceUnit.INCH) - getY()
        );
    }

    public Pose2D getClosestGoal(Pose2D goal1, Pose2D goal2) {
        if (getDistanceTo(goal1) <= getDistanceTo(goal2)) {
            return goal1;
        } else {
            return goal2;
        }
    }

    public Pose2D getClosestBlueGoal() {
        return getClosestGoal(Constants.blueGoal1, Constants.blueGoal2);
    }

    public Pose2D getClosestRedGoal() {
        return getClosestGoal(Constants.redGoal1, Constants.redGoal2);
    }

    // Get x distance to goal
    public double getdx(Pose2D target) {
        return target.getX(DistanceUnit.INCH) - getX();
    }

    // Get y distance to goal
    public double getdy(Pose2D target) {
        return target.getY(DistanceUnit.INCH) - getY();
    }

    public double getAngleToRadians(Pose2D target) {
//        double dx = target.getX(DistanceUnit.INCH) - getX();
//        double dy = target.getY(DistanceUnit.INCH) - getY();
//        return Math.atan2(dy, dx);

        double dx = target.getX(DistanceUnit.INCH) - getX();
        double dy = target.getY(DistanceUnit.INCH) - getY();
        double ux = dx / Math.sqrt(dx * dx + dy * dy);
        double uy = dy / Math.sqrt(dx * dx + dy * dy);
        return Math.atan2(uy * 100  - 1.1 * getVelocityY(), ux * 100 - 1.1 * getVelocityX());
    }

    private double getAngleToDegrees(double radians) {
        return Math.toDegrees(radians);
    }

    // Takes calculated radians to goal and converts that to angle error
    public double getAngleError(double radians) {
        double error = getAngleToDegrees(radians) - getHeading();
        while (error > 180) error -= 360;
        while (error <= -180) error += 360;
        return error;
    }

    public double getVelocityX() {
        return pinpoint.getVelX(DistanceUnit.INCH);
    }

    public double getVelocityY() {
        return pinpoint.getVelY(DistanceUnit.INCH);
    }
}