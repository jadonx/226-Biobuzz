package org.firstinspires.ftc.teamcode.auto;

import static com.pedropathing.api.Paths.*;
import com.pedropathing.api.Paths;

import com.pedropathing.api.PoseFactory;
import com.pedropathing.math.Pose;
import com.pedropathing.paths.Path;

public class PedroPaths {

    private final PoseFactory poseFactory = PoseFactory.degrees();

    public final Pose start = poseFactory.of(101, 135, 0);
    private final Pose point1 = poseFactory.of(130, 135, 0);
    private final Pose point2Start = poseFactory.of(130, 135, 0);
    private final Pose point2 = poseFactory.of(108.5, 23, 270);
    private final Pose point3Start = poseFactory.of(108.5, 23, 270);
    private final Pose point3 = poseFactory.of(94, 23, 270);
    private final Pose point4Start = poseFactory.of(94, 23, 270);
    private final Pose point4 = poseFactory.of(94, 15, 270);
    private final Pose point5Start = poseFactory.of(94, 15, 270);
    private final Pose point5 = poseFactory.of(118.5, 93, 0);
    private final Pose point5Control1 = poseFactory.of(118.5, 70.5, 0);
    private final Pose point6Start = poseFactory.of(118.5, 93, 0);
    private final Pose point6 = poseFactory.of(125.5, 93, 0);
    private final Pose point7Start = poseFactory.of(125.5, 93, 0);
    private final Pose point7 = poseFactory.of(108.5, 121.5, 270);
    private final Pose point8Start = poseFactory.of(108.5, 121.5, 270);
    private final Pose point8 = poseFactory.of(135, 77, 270);
    private final Pose point8Control1 = poseFactory.of(108.5, 93, 0);
    private final Pose point9Start = poseFactory.of(135, 77, 270);
    private final Pose point9 = poseFactory.of(135, 67, 270);
    private final Pose point10Start = poseFactory.of(135, 67, 270);
    private final Pose point10 = poseFactory.of(108.5, 121.5, 270);
    private final Pose point11Start = poseFactory.of(108.5, 121.5, 270);
    private final Pose point11 = poseFactory.of(131.5, 46, 270);

    public Path path1() {
        return Paths.line(start, point1).linear(start, point1);
    }

    public Path path2() {
        return Paths.line(point2Start, point2).linear(point2Start, point2);
    }

    public Path path3() {
        return Paths.line(point3Start, point3).linear(point3Start, point3);
    }

    public Path path4() {
        return Paths.line(point4Start, point4).linear(point4Start, point4);
    }

    public Path path5() {
        return Paths.curve(point5Start, point5Control1, point5).linear(point5Start, point5);
    }

    public Path path6() {
        return Paths.line(point6Start, point6).linear(point6Start, point6);
    }

    public Path path7() {
        return Paths.line(point7Start, point7).linear(point7Start, point7);
    }

    public Path path8() {
        return Paths.curve(point8Start, point8Control1, point8).linear(point8Start, point8);
    }

    public Path path9() {
        return Paths.line(point9Start, point9).linear(point9Start, point9);
    }

    public Path path10() {
        return Paths.line(point10Start, point10).linear(point10Start, point10);
    }

    public Path path11() {
        return Paths.line(point11Start, point11).linear(point11Start, point11);
    }
}