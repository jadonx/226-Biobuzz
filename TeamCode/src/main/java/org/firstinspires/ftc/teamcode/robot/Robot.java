//package org.firstinspires.ftc.teamcode.robot;
//
//import com.pedropathing.follower.Follower;
//import com.pedropathing.math.Pose;
//import com.qualcomm.hardware.lynx.LynxModule;
//import com.qualcomm.robotcore.hardware.Gamepad;
//import com.qualcomm.robotcore.hardware.HardwareMap;
//
//import org.firstinspires.ftc.robotcore.external.navigation.CurrentUnit;
//import org.firstinspires.ftc.teamcode.pedro.Constants;
//import org.firstinspires.ftc.teamcode.robot.subsystem.Drive;
//import org.firstinspires.ftc.teamcode.robot.subsystem.Intake;
//import org.firstinspires.ftc.teamcode.robot.subsystem.Shooter;
//import org.firstinspires.ftc.teamcode.robot.subsystem.Turret;
//
//public class Robot {
//    public Follower follower;
//
//    private Drive drive;
//    private Intake intake;
//    private Transfer transfer;
//    private Turret turret;
//    private Shooter shooter;
//    private FlowerIntake flowerIntake;
//    private Pinpoint pinpoint;
//
//    private RGBIndicator indicator;
//
//    private LynxModule expansionHub;
//
//    private Gamepad gamepad1;
//
//    private boolean runTransfer = false;
//    private boolean runShooter = false;
//    private boolean fixedTurret = false;
//    private double targetRPM = 0;
//
//    private org.firstinspires.ftc.teamcode.util.Constants.AllianceColor allianceColor;
//
//    public Robot(HardwareMap hardwareMap, Gamepad gamepad1, org.firstinspires.ftc.teamcode.util.Constants.AllianceColor allianceColor) {
//        follower = Constants.create(hardwareMap);
//        drive = new Drive(hardwareMap);
//        intake = new Intake(hardwareMap);
//        transfer = new Transfer(hardwareMap);
//        turret = new Turret(hardwareMap);
//        turret.setTurretBehavior();
//        shooter = new Shooter(hardwareMap);
//        flowerIntake = new FlowerIntake(hardwareMap);
//        indicator = new RGBIndicator(hardwareMap);
//        pinpoint = new Pinpoint(follower);
//        // pinpoint.setPose(-64, 66, 0);
//
//        expansionHub = hardwareMap.get(LynxModule.class, org.firstinspires.ftc.teamcode.util.Constants.expansionHub);
//
//        this.gamepad1 = gamepad1;
//        this.allianceColor = allianceColor;
//    }
//
//    public void update() {
////        updatePinpoint();
//        follower.update();
//
//        updateDrive();
//        updateIntake();
//        updateTransfer();
//        updateTurret();
//        updateShooter();
//        updateFlowerIntake();
//        updateIndicator();
//    }
//
//    private void updateDrive() {
//        double multiplier;
//
//        if (runTransfer) {
//            multiplier = 0.5;
//        } else {
//            multiplier = 1;
//        }
//
//        drive.driveFieldCentric(gamepad1.left_stick_x, -gamepad1.left_stick_y, gamepad1.right_stick_x, multiplier);
//
//        if (gamepad1.x) {
//            drive.resetHeading();
//        }
//    }
//
//    private void updateIntake() {
//        if (gamepad1.left_trigger > 0) {
//            intake.update(-gamepad1.left_trigger);
//        } else if (gamepad1.right_trigger > 0) {
//            intake.update(gamepad1.right_trigger);
//        } else if (runTransfer) {
//            intake.update(1.0);
//        } else {
//            intake.update(0.0);
//        }
//    }
//
//    private void updateTransfer() {
//        if (gamepad1.a) {
//            runTransfer = true;
//        } else if (!gamepad1.a) {
//            runTransfer = false;
//        }
//
//        if (gamepad1.left_trigger > 0) {
//            transfer.update(-gamepad1.left_trigger);
//        } else if (runTransfer) {
//            transfer.update(0.6);
//        } else {
//            transfer.update(0.0);
//        }
//    }
//
//    private void updateTurret() {
//        if (gamepad1.dpadDownWasPressed()) {
//            fixedTurret = !fixedTurret;
//        }
//
//        double angleError = getSOTMAngleError();
//
//        if (fixedTurret) {
//            turret.setTargetAngle(0);
//        } else {
//            turret.setTargetAngle(angleError);
//        }
//
//        turret.update();
//    }
//
//    private void updateShooter() {
//        if (gamepad1.yWasPressed()) {
//            runShooter = !runShooter;
//        }
//
//        if (allianceColor == org.firstinspires.ftc.teamcode.util.Constants.AllianceColor.BLUE) {
//            targetRPM = shooterRegression(pinpoint.getDistanceTo(pinpoint.getClosestBlueGoal()));
//        } else if (allianceColor == org.firstinspires.ftc.teamcode.util.Constants.AllianceColor.RED) {
//            targetRPM = shooterRegression(pinpoint.getDistanceTo(pinpoint.getClosestRedGoal()));
//        } else {
//            targetRPM = 0;
//        }
//
//        if (runShooter) {
//            if (fixedTurret) {
//                targetRPM = 4300;
//            } else {
//                targetRPM = Math.max(targetRPM, 4000);
//            }
//            shooter.setTargetRPM(targetRPM);
//        } else {
//            shooter.setTargetRPM(0.0);
//        }
//
//        shooter.update();
//    }
//
//    private double shooterRegression(double distance) {
//        return 11.21947 * distance + 3721.01098;
//    }
//
//    // calculates the new ball velocity vector components for shooting on the move
//    public double[] getBallVelocity() {
//        double dx = 0, dy = 0;
//
//        if (allianceColor == org.firstinspires.ftc.teamcode.util.Constants.AllianceColor.BLUE) {
//            dx = pinpoint.getdx(pinpoint.getClosestBlueGoal());
//            dy = pinpoint.getdy(pinpoint.getClosestBlueGoal());
//        } else if (allianceColor == org.firstinspires.ftc.teamcode.util.Constants.AllianceColor.RED) {
//            dx = pinpoint.getdx(pinpoint.getClosestRedGoal());
//            dy = pinpoint.getdy(pinpoint.getClosestRedGoal());
//        }
//
//        double sqrt = Math.sqrt(dx * dx + dy * dy);
//        double ux = dx / sqrt; // get unit vector components of ball velocity
//        double uy = dy / sqrt;
//
//        double ballVelocity = shooterRPMToBallVelocity(getCurrentRPM());
//
//        // 0: x, 1: y
//        return new double[]{ux * ballVelocity, uy * ballVelocity};
//    }
//
//    public double getSOTMAngleError() {
//        double[] ballVelocityComponents = getBallVelocity();
//
//        // k-value may still need to be tuned
//        return pinpoint.getAngleError(Math.atan2(getBallVelocity()[1] - 1.2 * getVelocityY(), getBallVelocity()[0] - 1.2 * getVelocityX()));
//    }
//
//    public double getSOTMRPM() {
//        return 0.0;
//    }
//
//    // conversion between shooter rpm and ball velocity
//    private double shooterRPMToBallVelocity(double rpm) {
//        return (0.0169388 * rpm) + 31.36735;
//    }
//
//    private double ballVelocityToShooterRPM(double velocity) {
//        return (velocity - 31.36735) / 0.0169388;
//    }
//
//    private void updateFlowerIntake() {
//        if (gamepad1.bWasPressed()) {
//            flowerIntake.switchPosition();
//        }
//        flowerIntake.update();
//    }
//
//    private double getIsolatedFlowerCurrent() {
//        return expansionHub.getCurrent(CurrentUnit.AMPS)
//                - drive.getCurrent()
//                - intake.getCurrent()
//                - transfer.getCurrent()
//                - shooter.getCurrent();
//    }
//
//    public void updateIndicator(){
//        indicator.update(shooter.getCurrentRPM(), shooter.getTargetRPM());
//    }
//
//    public void resetPinpointZero() {
//        pinpoint.setPose(0, 0, 0);
//    }
//
//    private void updatePinpoint() {
//        if (gamepad1.dpadUpWasPressed()) {
//            if (allianceColor == org.firstinspires.ftc.teamcode.util.Constants.AllianceColor.RED) {
//                pinpoint.setPose(65, -65, -180);
//            } else if (allianceColor == org.firstinspires.ftc.teamcode.util.Constants.AllianceColor.BLUE) {
//                pinpoint.setPose(-65, 65, 0);
//            }
//        }
//
//        pinpoint.update();
//    }
//
//    public double getFrontLeft() {
//        return drive.getFrontLeftPower();
//    }
//
//    public double getFrontRight() {
//        return drive.getFrontRight();
//    }
//
//    public double getBackLeft() {
//        return drive.getBackLeft();
//    }
//
//    public double getBackRight() {
//        return drive.getBackRight();
//    }
//
////    public double getHeadingDegrees() {
////        return drivetrain.getHeadingDegrees();
////    }
//
//    public double getHeadingDegrees() {
//        return pinpoint.getHeading();
//    }
//
//    public double getShooterCurrentRPM() {
//        return shooter.getCurrentRPM();
//    }
//
//    public double getShooterTargetRPM() {
//        return shooter.getTargetRPM();
//    }
//
//    public double getTurretAngleError() {
//        return turret.getAngleError();
//    }
//
//    public Pose getClosestBlueGoal() {
//        return pinpoint.getClosestBlueGoal();
//    }
//
//    public double getX() {
//        return pinpoint.getX();
//    }
//
//    public double getY() {
//        return pinpoint.getY();
//    }
//
//    public double getHeading() {
//        return pinpoint.getHeading();
//    }
//
//    public double getHeadingRadians() {
//        return pinpoint.getHeading();
//    }
//
//    public double getDistance() {
//        return pinpoint.getDistanceTo(pinpoint.getClosestBlueGoal());
//    }
//
//    public double getTargetRPM() {
//        return shooter.getTargetRPM();
//    }
//
//    public double getCurrentRPM() {
//        return shooter.getCurrentRPM();
//    }
//
//    public double getShooterPower() {
//        return shooter.getPower();
//    }
//
//    public double getTurretCurrentAngle() {
//        return turret.getCurrentAngle();
//    }
//
//    public double getTurretTargetAngle() {
//        return turret.getTargetAngle();
//    }
//
//    public double getVelocityX() {
//        return pinpoint.getVelocityX();
//    }
//
//    public double getVelocityY() {
//        return pinpoint.getVelocityY();
//    }
//}