package org.firstinspires.ftc.teamcode.auto;

import com.pedropathing.api.Paths;

import com.pedropathing.api.PoseFactory;
import com.pedropathing.math.Pose;
import com.pedropathing.paths.Path;

public class PedroPaths {

    private final PoseFactory poseFactory = PoseFactory.degrees();

    private final Pose start = poseFactory.of(118.75, 118.75, 270);
    private final Pose path1 = poseFactory.of(118.75, 70.75, 270);

    public Path path1() {
        return Paths.line(start, path1).linear(start, path1);
    }
}