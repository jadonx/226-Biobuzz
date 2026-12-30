package org.firstinspires.ftc.teamcode.util;

import com.pedropathing.math.Velocity;

public class ShotCalculator {
    private static final Pose3D ROBOT_TO_TURRET_OFFSET = new Pose3D(-2.5, 0, 9.5);
    
    private static final Pose3D BLUE_RIGHT_CELL = new Pose3D(84,86,60);
    private static final Pose3D BLUE_LEFT_CELL = new Pose3D(84, 55.5, 60);
    private static final Pose3D RED_RIGHT_CELL = new Pose3D(57.5,55.5,60);
    private static final Pose3D RED_LEFT_CELL = new Pose3D(57.5, 86, 60);
    
    private static final int CONVERGENCE_ITERATIONS = 5;
    
    private ShotValues latestValues;
    
    public void update(Pose3D robotPose, Velocity robotVelocity) {
        Pose3D targetPose = Alliance.isRed() ?
            (robotPose.y() > 72 ? RED_LEFT_CELL : RED_RIGHT_CELL) :
            (robotPose.y() > 72 ? BLUE_RIGHT_CELL : BLUE_LEFT_CELL);
        
        Pose3D turretOffset = ROBOT_TO_TURRET_OFFSET.rotateBy(robotPose.heading());
        
        double initialDistance = Math.hypot(
            targetPose.x() - (robotPose.x() + turretOffset.x()),
            targetPose.y() - (robotPose.y() + turretOffset.y())
        );
        
        double turretX = robotPose.x() + turretOffset.x();
        double turretY = robotPose.y() + turretOffset.y();
        
        double turretVelocityX = robotVelocity.vx - robotVelocity.omega * turretOffset.y();
        double turretVelocityY = robotVelocity.vy + robotVelocity.omega * turretOffset.x();
        
        double flightTime = (0.0169388 * (11.21947 * initialDistance + 3721.01098) + 31.36735) * initialDistance;
        
        double dx = 0;
        double dy = 0;
        double predictedDistance = initialDistance;
        
        for (int i = 0; i < CONVERGENCE_ITERATIONS; i++) {
            // Compensate for the velocity inherited by the projectile
            dx = targetPose.x() - turretX - turretVelocityX * flightTime;
            dy = targetPose.y() - turretY - turretVelocityY * flightTime;
            
            predictedDistance = Math.hypot(dx, dy);
            
            flightTime = (0.0169388 * (11.21947 * predictedDistance + 3721.01098) + 31.36735) * predictedDistance;
        }
        
        double targetBearing = Math.atan2(dy, dx);
        
        double turretTargetAngle = Math.toDegrees(targetBearing - robotPose.heading());
        
        double relativeVelocityX = -turretVelocityX;
        double relativeVelocityY = -turretVelocityY;
        
        double distanceSquared = dx * dx + dy * dy;
        
        double bearingVelocity = (dx * relativeVelocityY - dy * relativeVelocityX) / distanceSquared;
        
        double turretTargetVelocity = Math.toDegrees(
            bearingVelocity - robotVelocity.omega
        );
        
        latestValues = new ShotValues(
            11.21947 * predictedDistance + 3721.01098,
            0,
            turretTargetAngle,
            turretTargetVelocity
        );
    }
    
    public ShotValues getLatestShotValues() {
        return latestValues;
    }
}
