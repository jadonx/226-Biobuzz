package org.firstinspires.ftc.teamcode.auto;

import com.pedropathing.api.PoseFactory;
import com.pedropathing.math.Pose;
import com.pedropathing.paths.Path;

public class PedroPaths {
    private final PoseFactory poseFactory = PoseFactory.degrees();

    public final Pose start = poseFactory.of(101, 135, 0);
    private final Pose point1 = poseFactory.of(130, 135, 0);
    private final Pose point2Start = poseFactory.of(130, 135, 0);
    private final Pose point2 = poseFactory.of(118.5, 14, 270);
    private final Pose point2Control1 = poseFactory.of(94, 70.5, 0);
    private final Pose point3Start = poseFactory.of(118.5, 14, 270);
    private final Pose point3 = poseFactory.of(94, 14, 270);
    private final Pose point3Control1 = poseFactory.of(94, 35, 0);
    private final Pose point4Start = poseFactory.of(94, 14, 270);
    private final Pose point4 = poseFactory.of(118.5, 93, 0);
    private final Pose point4Control1 = poseFactory.of(118.5, 70.5, 0);
    private final Pose point5Start = poseFactory.of(118.5, 93, 0);
    private final Pose point5 = poseFactory.of(125.5, 93, 0);
    private final Pose point6Start = poseFactory.of(125.5, 93, 0);
    private final Pose point6 = poseFactory.of(118.5, 127.5, 0);
    private final Pose point6Control1 = poseFactory.of(118.5, 93, 0);
    private final Pose point7Start = poseFactory.of(118.5, 127.5, 0);
    private final Pose point7 = poseFactory.of(118.5, 70.5, 0);
    private final Pose point8Start = poseFactory.of(118.5, 70.5, 0);
    private final Pose point8 = poseFactory.of(130, 70.5, 0);
    private final Pose point9Start = poseFactory.of(130, 70.5, 0);
    private final Pose point9 = poseFactory.of(118.5, 127.5, 0);
    private final Pose point10Start = poseFactory.of(118.5, 127.5, 0);
    private final Pose point10 = poseFactory.of(131.5, 46, 270);

    public Path path1() {
        return com.pedropathing.api.Paths.line(start, point1).linear(start, point1);
    }

    public Path path2() {
        return com.pedropathing.api.Paths.curve(point2Start, point2Control1, point2).linear(point2Start, point2);
    }

    public Path path3() {
        return com.pedropathing.api.Paths.curve(point3Start, point3Control1, point3).linear(point3Start, point3);
    }

    public Path path4() {
        return com.pedropathing.api.Paths.curve(point4Start, point4Control1, point4).linear(point4Start, point4);
    }

    public Path path5() {
        return com.pedropathing.api.Paths.line(point5Start, point5).linear(point5Start, point5);
    }

    public Path path6() {
        return com.pedropathing.api.Paths.curve(point6Start, point6Control1, point6).linear(point6Start, point6);
    }

    public Path path7() {
        return com.pedropathing.api.Paths.line(point7Start, point7).linear(point7Start, point7);
    }

    public Path path8() {
        return com.pedropathing.api.Paths.line(point8Start, point8).linear(point8Start, point8);
    }

    public Path path9() {
        return com.pedropathing.api.Paths.line(point9Start, point9).linear(point9Start, point9);
    }

    public Path path10() {
        return com.pedropathing.api.Paths.line(point10Start, point10).linear(point10Start, point10);
    }
}