package org.firstinspires.ftc.teamcode.pedroauto;

import static com.pedropathing.api.Paths.*;
import com.pedropathing.api.Paths;

import com.pedropathing.api.PoseFactory;
import com.pedropathing.math.Pose;
import com.pedropathing.paths.Path;

public class PedroAutoPaths {

    public static final PoseFactory poseFactory = PoseFactory.degrees();

    public static final Pose start = poseFactory.of(56, 8, 90);
    public static final Pose path1 = poseFactory.of(56, 36, 180);

    public static Path path1() {
        return Paths.line(start, path1).linear(start, path1);
    }
}
