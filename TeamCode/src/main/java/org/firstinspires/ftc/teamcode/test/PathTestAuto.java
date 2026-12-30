package org.firstinspires.ftc.teamcode.test;

import com.pedropathing.api.Paths;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;

import com.pedropathing.api.PoseFactory;
import com.pedropathing.follower.Follower;
import com.pedropathing.math.Pose;
import com.pedropathing.paths.Path;

import com.pedropathing.ivy.Command;
import com.pedropathing.ivy.Scheduler;

import static com.pedropathing.api.Paths.*;
import static com.pedropathing.ivy.Scheduler.schedule;
import static com.pedropathing.ivy.groups.Groups.sequential;
import static com.pedropathing.ivy.pedro.PedroCommands.follow;

import org.firstinspires.ftc.teamcode.pedro.Constants;

@Autonomous(name = "PathTestAuto", group = "Test")
public class PathTestAuto extends OpMode {
    private Follower follower;
    private final PoseFactory poseFactory = PoseFactory.degrees();
    
    private final Pose start = poseFactory.of(101.25, 135.25, 0);
    private final Pose path1 = poseFactory.of(130, 135.25, 0);
    private final Pose point2Start = poseFactory.of(130, 135.25, 0);
    private final Pose point2 = poseFactory.of(94.5, 23, 90);
    private final Pose point2Control1 = poseFactory.of(118.5, 70.5, 0);
    private final Pose point3Start = poseFactory.of(94.5, 23, 90);
    private final Pose point3 = poseFactory.of(94.5, 22.5, 270);
    private final Pose point4Start = poseFactory.of(94.5, 22.5, 270);
    private final Pose point4 = poseFactory.of(94.5, 14, 270);
    private final Pose point5Start = poseFactory.of(94.5, 14, 270);
    private final Pose point5 = poseFactory.of(118.5, 70.5, 0);
    private final Pose point6Start = poseFactory.of(118.5, 70.5, 0);
    private final Pose point6 = poseFactory.of(130, 70.5, 0);
    private final Pose point7Start = poseFactory.of(130, 70.5, 0);
    private final Pose point7 = poseFactory.of(94.5, 118.5, 270);
    private final Pose point8Start = poseFactory.of(94.5, 118.5, 270);
    private final Pose point8 = poseFactory.of(118.5, 94.5, 0);
    private final Pose point9Start = poseFactory.of(118.5, 94.5, 0);
    private final Pose point9 = poseFactory.of(127.5, 94.5, 0);
    private final Pose point10Start = poseFactory.of(127.5, 94.5, 0);
    private final Pose point10 = poseFactory.of(94.5, 118.5, 270);
    private final Pose point11Start = poseFactory.of(94.5, 118.5, 270);
    private final Pose point11 = poseFactory.of(130, 46, 180);
    private final Pose point11Control1 = poseFactory.of(118.5, 118.75, 0);
    
    public Path path1() {
        return Paths.line(start, path1).linear(start, path1);
    }
    
    public Path path2() {
        return Paths.curve(point2Start, point2Control1, point2).linear(point2Start, point2);
    }
    
    public Path path3() {
        return Paths.line(point3Start, point3).linear(point3Start, point3);
    }
    
    public Path path4() {
        return Paths.line(point4Start, point4).linear(point4Start, point4);
    }
    
    public Path path5() {
        return Paths.line(point5Start, point5).linear(point5Start, point5);
    }
    
    public Path path6() {
        return Paths.line(point6Start, point6).linear(point6Start, point6);
    }
    
    public Path path7() {
        return Paths.line(point7Start, point7).linear(point7Start, point7);
    }
    
    public Path path8() {
        return Paths.line(point8Start, point8).linear(point8Start, point8);
    }
    
    public Path path9() {
        return Paths.line(point9Start, point9).linear(point9Start, point9);
    }
    
    public Path path10() {
        return Paths.line(point10Start, point10).linear(point10Start, point10);
    }
    
    public Path path11() {
        return Paths.curve(point11Start, point11Control1, point11).linear(point11Start, point11);
    }
    
    private Command autoRoutine() {
        return sequential(
            follow(follower, path1()),
            follow(follower, path2()),
            follow(follower, path3()),
            follow(follower, path4()),
            follow(follower, path5()),
            follow(follower, path6()),
            follow(follower, path7()),
            follow(follower, path8()),
            follow(follower, path9()),
            follow(follower, path10()),
            follow(follower, path11())
        );
    }
    
    @Override
    public void init() {
        Scheduler.reset();
        
        follower = Constants.create(hardwareMap);
        follower.setPose(start);
        follower.update();
    }
    
    @Override
    public void start() {
        schedule(autoRoutine());
    }
    
    @Override
    public void loop() {
        follower.update();
        Scheduler.execute();
        
        telemetry.addData("X", follower.pose().x());
        telemetry.addData("Y", follower.pose().y());
        telemetry.addData("Heading", Math.toDegrees(follower.pose().heading()));
        telemetry.addData("Follower Mode", follower.mode());
        telemetry.update();
    }
}