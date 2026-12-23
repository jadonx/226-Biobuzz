package org.firstinspires.ftc.teamcode.pedroauto;

import com.pedropathing.api.PoseFactory;
import com.pedropathing.follower.Follower;
import com.pedropathing.ivy.Command;
import com.pedropathing.ivy.Scheduler;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;

import static com.pedropathing.ivy.Scheduler.schedule;
import static com.pedropathing.ivy.groups.Groups.parallel;
import static com.pedropathing.ivy.groups.Groups.sequential;
import static com.pedropathing.ivy.pedro.PedroCommands.follow;

import org.firstinspires.ftc.teamcode.pedro.Constants;
import org.firstinspires.ftc.teamcode.robot.subsystems.shooter.Shooter;

@Autonomous(name="PedroTestAuto", group="Test")
public class PedroTestAuto extends OpMode {
    Shooter shooter;
    Follower follower;
    PedroPaths paths;

    private Command autoRoutine() {
        return sequential(
                follow(follower, paths.path1()),
                follow(follower, paths.path2()),
                follow(follower, paths.path3()),
                follow(follower, paths.path4()),
                follow(follower, paths.path5()),
                follow(follower, paths.path6()),
                follow(follower, paths.path7()),
                follow(follower, paths.path8()),
                follow(follower, paths.path9()),
                follow(follower, paths.path10()),
                follow(follower, paths.path11())
        );
    }

    @Override
    public void init() {
        shooter = new Shooter(hardwareMap);

        Scheduler.reset();
        paths = new PedroPaths();

        follower = Constants.create(hardwareMap);
        follower.setPose(paths.start);
        follower.update();
    }

    @Override
    public void start() {
        schedule(autoRoutine());
    }

    @Override
    public void loop() {
        // shooter.update();

        follower.update();
        Scheduler.execute();
        // add your other methods needed in the loop here

        telemetry.addData("X", follower.pose().x());
        telemetry.addData("Y", follower.pose().y());
        telemetry.addData("Heading", Math.toDegrees(follower.pose().heading()));
        telemetry.addData("Follower Mode", follower.mode());
        telemetry.update();
    }
}