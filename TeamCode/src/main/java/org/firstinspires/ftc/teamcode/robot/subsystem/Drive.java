package org.firstinspires.ftc.teamcode.robot.subsystem;

import static com.pedropathing.ivy.commands.Commands.infinite;
import static com.pedropathing.ivy.commands.Commands.instant;

import com.arcrobotics.ftclib.gamepad.GamepadEx;
import com.arcrobotics.ftclib.gamepad.GamepadKeys;
import com.pedropathing.follower.Follower;
import com.pedropathing.follower.ManualDrive;
import com.pedropathing.ivy.Command;
import com.pedropathing.math.Pose;
import com.pedropathing.math.Velocity;
import com.qualcomm.hardware.gobilda.GoBildaPinpointDriver;
import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.teamcode.pedro.Constants;
import org.firstinspires.ftc.teamcode.util.Alliance;

public class Drive {
    private final Follower follower;

    public enum PoseResetLocation {
        LEFT_CORNER(
                new Pose(6.5, 135.25, Math.toRadians(0)),
                new Pose(135, 6.25, Math.toRadians(180))
        ),
        RIGHT_CORNER(
                new Pose(6.5, 6.25, Math.toRadians(0)),
                new Pose(135, 135.25, Math.toRadians(180))
        ),
        FRONT_FLOWER(
                new Pose(56.25, 135, Math.toRadians(270)), // Rotate BACK_FLOWER.redPose 90 degrees clockwise
                new Pose(85.25, 6.5, Math.toRadians(90))
        ),
        BACK_FLOWER(
                new Pose(6.5, 56.25, Math.toRadians(0)),
                new Pose(135, 85.25, Math.toRadians(180))
        );

        private final Pose redPose, bluePose;

        PoseResetLocation(Pose redPose, Pose bluePose) {
            this.redPose = redPose;
            this.bluePose = bluePose;
        }

        public Pose getPose() {
            return Alliance.select(redPose, bluePose);
        }
    }

    public Drive(HardwareMap h) {
        GoBildaPinpointDriver pinpoint = h.get(GoBildaPinpointDriver.class, "pinpoint");

        // Find scalar by diving actual rotation by experimental rotation
        // pinpoint.setYawScalar(0.9999);

        follower = Constants.create(h);
    }

    public Command manualDriveCommand(GamepadEx gamepad) {
        return infinite(() -> {
            if (gamepad.getButton(GamepadKeys.Button.RIGHT_STICK_BUTTON))
                follower.setHeading(Alliance.select(0.0, Math.toRadians(180)));

            double yInput = -gamepad.getLeftY() * Alliance.select(-1, 1);
            double xInput = gamepad.getLeftX() * Alliance.select(-1, 1);
            double rotInput = -gamepad.getRightX();

            yInput = Math.pow(yInput, 2) * Math.signum(yInput);
            xInput = Math.pow(xInput, 2) * Math.signum(xInput);
            rotInput = Math.pow(rotInput, 3);

            follower.manual(ManualDrive.fieldCentric(
                    yInput,
                    xInput,
                    rotInput,
                    follower.pose().heading()
            ));
        });
    }

    public Command resetPoseTo(PoseResetLocation resetLocation) {
        return instant(() -> follower.setPose(resetLocation.getPose()));
    }

    public Follower getFollower() {
        return follower;
    }

    public void setPose(Pose p) {
        follower.setPose(p);
    }

    public Pose getPose() {
        return follower.pose();
    }

    public Velocity getVelocity() {
        return follower.velocity();
    }

    public void periodic() {
        follower.update();
    }
}