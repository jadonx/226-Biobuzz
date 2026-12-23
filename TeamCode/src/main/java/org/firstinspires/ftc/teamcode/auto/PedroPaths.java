package org.firstinspires.ftc.teamcode.auto;

import com.pedropathing.api.Paths;

import com.pedropathing.api.PoseFactory;
import com.pedropathing.math.Pose;
import com.pedropathing.paths.Path;

public class PedroPaths {

    private final PoseFactory poseFactory = PoseFactory.degrees();

    private final Pose start = poseFactory.of(86.4544, 133.2216, 270);
    private final Pose point1 = poseFactory.of(122.3139, 95.1515, 0);
    private final Pose point2Start = poseFactory.of(122.3139, 95.1515, 0);
    private final Pose point2 = poseFactory.of(132.6582, 94.9981, 0);
    private final Pose point3Start = poseFactory.of(132.6582, 94.9981, 0);
    private final Pose point3 = poseFactory.of(82.9938, 8.6385, 90);
    private final Pose point3Control1 = poseFactory.of(111.7426, 27.9808, 0);
    private final Pose point4Start = poseFactory.of(82.9938, 8.6385, 90);
    private final Pose point4 = poseFactory.of(129.6062, 28.2987, 180);
    private final Pose point4Control1 = poseFactory.of(90.7886, 28.5318, 0);

    public Path path1() {
        return Paths.line(start, point1).linear(start, point1);
    }

    public Path path2() {
        return Paths.line(point2Start, point2).linear(point2Start, point2);
    }

    public Path path3() {
        return Paths.curve(point3Start, point3Control1, point3).linear(point3Start, point3);
    }

    public Path path4() {
        return Paths.curve(point4Start, point4Control1, point4).linear(point4Start, point4);
    }
}
