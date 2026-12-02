package org.firstinspires.ftc.teamcode.robot;

import com.qualcomm.hardware.lynx.LynxModule;
import com.qualcomm.robotcore.hardware.Gamepad;
import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.robotcore.external.navigation.CurrentUnit;
import org.firstinspires.ftc.robotcore.external.navigation.Pose2D;
import org.firstinspires.ftc.teamcode.robot.subsystems.RGBIndicator.RGBIndicator;
import org.firstinspires.ftc.teamcode.robot.subsystems.drivetrain.Drivetrain;
import org.firstinspires.ftc.teamcode.robot.subsystems.flowerintake.FlowerIntake;
import org.firstinspires.ftc.teamcode.robot.subsystems.intake.Intake;
import org.firstinspires.ftc.teamcode.robot.subsystems.pinpoint.Pinpoint;
import org.firstinspires.ftc.teamcode.robot.subsystems.shooter.Shooter;
import org.firstinspires.ftc.teamcode.robot.subsystems.pinpoint.PoseStorage;
import org.firstinspires.ftc.teamcode.robot.subsystems.transfer.Transfer;
import org.firstinspires.ftc.teamcode.robot.subsystems.turret.Turret;

public class Robot {
    private Drivetrain drivetrain;
    private Intake intake;
    private Transfer transfer;
    private Turret turret;
    private Shooter shooter;
    private FlowerIntake flowerIntake;
    private Pinpoint pinpoint;

    private RGBIndicator indicator;

    private LynxModule expansionHub;

    private Gamepad gamepad1;

    private boolean runTransfer = false;
    private boolean runShooter = false;

    private boolean flowerIntakeIsUp = true;
    private boolean flowerIntakeMoving = false;

    public Robot(HardwareMap hardwareMap, Gamepad gamepad1) {
        drivetrain = new Drivetrain(hardwareMap);
        intake = new Intake(hardwareMap);
        transfer = new Transfer(hardwareMap);
        turret = new Turret(hardwareMap);
        shooter = new Shooter(hardwareMap);
        flowerIntake = new FlowerIntake(hardwareMap);
        indicator = new RGBIndicator(hardwareMap);
        pinpoint = new Pinpoint(hardwareMap);
        // pinpoint.setPose(PoseStorage.getX(), PoseStorage.getY(), PoseStorage.getHeading());
        pinpoint.setPose(-64, 66, 0);

        expansionHub = hardwareMap.get(LynxModule.class, Constants.expansionHub);

        this.gamepad1 = gamepad1;
    }

    public void update() {
        updateDrive();
        updateIntake();
        updateTransfer();
        updateTurret();
        updateShooter();
        updateFlowerIntake();
        updatePinpoint();
        updateIndicator();

        //PoseStorage.updatePose(pinpoint.getX(), pinpoint.getY(), pinpoint.getHeading());
    }

    private void updateDrive() {
        drivetrain.driveFieldCentric(gamepad1.left_stick_x, -gamepad1.left_stick_y, gamepad1.right_stick_x);

        if (gamepad1.x) {
            drivetrain.resetHeading();
        }
    }

    private void updateIntake() {
        if (gamepad1.left_trigger > 0) {
            intake.update(-gamepad1.left_trigger);
        } else if (gamepad1.right_trigger > 0) {
            intake.update(gamepad1.right_trigger);
        } else {
            if (runTransfer) {
                intake.update(1.0);
            } else {
                intake.update(0.0);
            }
        }
    }

    private void updateTransfer() {
        if (gamepad1.left_trigger > 0) {
            transfer.update(-gamepad1.left_trigger);
        } else if (gamepad1.b) {
            runTransfer = true;
        } else if (!gamepad1.b) {
            runTransfer = false;
        } else {
            if (runTransfer) {
                transfer.update(1.0);
            } else {
                transfer.update(0.0);
            }
        }
    }

    private void updateTurret() {
        double angleError = pinpoint.getAngleError(pinpoint.getClosestBlueGoal());
        turret.setTargetAngle(angleError);
        turret.update();
    }

    private void updateShooter() {
        if (gamepad1.yWasPressed()) {
            runShooter = !runShooter;
        }

        if (runShooter) {
            shooter.setTargetRPM(11.21947 * pinpoint.getDistanceTo(pinpoint.getClosestRedGoal()) + 3721.01098 + 100);
        } else {
            shooter.setTargetRPM(0.0);
        }

        shooter.update();
    }

    private void updateFlowerIntake() {
        double current = expansionHub.getCurrent(CurrentUnit.AMPS)
                - drivetrain.getCurrent()
                - intake.getCurrent()
                - transfer.getCurrent()
                - shooter.getCurrent();

        if (gamepad1.aWasPressed() && !flowerIntakeMoving) {
            flowerIntakeMoving = true;
        }

        if (flowerIntakeMoving) {
            double power = flowerIntakeIsUp ? -1.0 : 1.0;

            boolean stalled = flowerIntake.update(power, current);

            if (stalled) {
                flowerIntakeMoving = false;
                flowerIntakeIsUp = !flowerIntakeIsUp;
            }
        }
    }

    public void updateIndicator(){
        indicator.update(shooter.getCurrentRPM(), shooter.getTargetRPM());
    }

    private void updatePinpoint() {
        /*
        if (gamepad1.bWasPressed()) {
            pinpoint.setPose(-64 , 66, 0);
        }

         */
        pinpoint.update();
    }

    public double getFrontLeft() {
        return drivetrain.getFrontLeftPower();
    }

    public double getFrontRight() {
        return drivetrain.getFrontRight();
    }

    public double getBackLeft() {
        return drivetrain.getBackLeft();
    }

    public double getBackRight() {
        return drivetrain.getBackRight();
    }

    public double getHeadingDegrees() {
        return drivetrain.getHeadingDegrees();
    }

//    public double getHeadingRadians() {
//        return drivetrain.getHeadingRadians();
//    }

    public double getShooterCurrentRPM() {
        return shooter.getCurrentRPM();
    }

    public double getShooterTargetRPM() {
        return shooter.getTargetRPM();
    }

    public double getTurretAngleError() {
        return turret.getAngleError();
    }

    public Pose2D getClosestBlueGoal() {
        return pinpoint.getClosestBlueGoal();
    }

    public double getX() {
        return pinpoint.getX();
    }

    public double getY() {
        return pinpoint.getY();
    }

    public double getHeading() {
        return pinpoint.getHeading();
    }

    public double getHeadingRadians() {
        return pinpoint.getHeadingRadians();
    }

    public double getDistance() {
        return pinpoint.getDistanceTo(pinpoint.getClosestBlueGoal());
    }

    public double getTargetRPM() {
        return shooter.getTargetRPM();
    }

    public double getCurrentRPM() {
        return shooter.getCurrentRPM();
    }

    public double getShooterPower() {
        return shooter.getPower();
    }

    public double getCurrentAngle() {
        return turret.getCurrentAngle();
    }

    public double getTargetAngle() {
        return turret.getTargetAngle();
    }
}