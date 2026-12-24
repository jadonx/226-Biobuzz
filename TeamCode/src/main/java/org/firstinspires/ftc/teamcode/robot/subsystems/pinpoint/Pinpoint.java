package org.firstinspires.ftc.teamcode.robot.subsystems.pinpoint;

import com.pedropathing.follower.Follower;
import com.pedropathing.math.Pose;
import com.qualcomm.hardware.gobilda.GoBildaPinpointDriver;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.util.ElapsedTime;

import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;
import org.firstinspires.ftc.robotcore.external.navigation.Pose2D;
import org.firstinspires.ftc.teamcode.robot.Constants;
import org.firstinspires.ftc.teamcode.robot.utils.Subsystem;

public class Pinpoint implements Subsystem {
    private Follower follower;

    public Pinpoint(Follower follower) {
        this.follower = follower;
    }

    public void update() {
        follower.update();
    }

    public void setPose(double x, double y, double heading) {
        follower.setPose(new Pose(x, y, heading)); // heading in radians
    }

    public Pose getPose() {
        return follower.pose();
    }

    public double getX() {
        return follower.pose().x();
    }

    public double getY() {
        return follower.pose().y();
    }

    public double getHeading() {
        return follower.pose().heading(); // heading in radians
    }

    public double getDistanceTo(Pose target) {
        return Math.hypot(target.x() - getX(), target.y() - getY());
    }

    public Pose getClosestGoal(Pose goal1, Pose goal2) {
        if (getDistanceTo(goal1) <= getDistanceTo(goal2)) {
            return goal1;
        } else {
            return goal2;
        }
    }

    public Pose getClosestBlueGoal() {
        return getClosestGoal(Constants.blueGoal1, Constants.blueGoal2);
    }

    public Pose getClosestRedGoal() {
        return getClosestGoal(Constants.redGoal1, Constants.redGoal2);
    }

    public double getAngleTo(Pose target) {
        double dx = target.x() - getX();
        double dy = target.y() - getY();
        return Math.atan2(dy, dx);
//        double ux = dx / Math.sqrt(dx * dx + dy * dy);
//        double uy = dy / Math.sqrt(dx * dx + dy * dy);
//        return Math.atan2(uy * 100  - 1.1 * getVelocityY(), ux * 100 - 1.1 * getVelocityX());
    }

    public double getAngleError(Pose target) {
        return Math.toDegrees(getAngleTo(target) - getHeading());
    }

    public double getVelocityX() {
        return follower.velocity().vx;
    }

    public double getVelocityY() {
        return follower.velocity().vy;
    }
}