package com.example.meepmeeptesting;

import java.io.File;
import java.io.IOException;

import javax.imageio.ImageIO;

import com.acmerobotics.roadrunner.Action;
import com.acmerobotics.roadrunner.Pose2d;
import com.acmerobotics.roadrunner.TranslationalVelConstraint;
import com.acmerobotics.roadrunner.Vector2d;
import com.acmerobotics.roadrunner.VelConstraint;
import com.noahbres.meepmeep.MeepMeep;
import com.noahbres.meepmeep.roadrunner.DefaultBotBuilder;
import com.noahbres.meepmeep.roadrunner.entity.RoadRunnerBotEntity;

public class MeepMeepTesting {
    public static void main(String[] args) {
        MeepMeep meepMeep = new MeepMeep(600);

        VelConstraint slow = new TranslationalVelConstraint(5);
        VelConstraint normal = new TranslationalVelConstraint(60);

        RoadRunnerBotEntity myBot = new DefaultBotBuilder(meepMeep)
                // Set bot constraints: maxVel, maxAccel, maxAngVel, maxAngAccel, track width
                .setDimensions(12, 13)
                .setConstraints(60, 60, Math.toRadians(180), Math.toRadians(180), 15)
                .build();

        Action soloAutoPath = myBot.getDrive().actionBuilder(new Pose2d(64, -17, Math.toRadians(180)))
                .waitSeconds(2.5)
                .strafeToLinearHeading(new Vector2d(23.5, -50.5), Math.toRadians(270), normal)
                .strafeTo(new Vector2d(23.5, -60.5), slow)
                .waitSeconds(2.5)
                .strafeToSplineHeading(new Vector2d(-36, -36), Math.toRadians(0), normal)
                .splineToConstantHeading(new Vector2d(-64, -9), Math.toRadians(135))
                .waitSeconds(2.5)
                .setTangent(Math.toRadians(0))
                .splineToSplineHeading(new Pose2d(-38, -60, Math.toRadians(90)), Math.toRadians(-90), normal)
                .build();

        Action duoAutoPath = myBot.getDrive().actionBuilder(new Pose2d(-64, -9, Math.toRadians(0)))
                .waitSeconds(2.5)
                .strafeToLinearHeading(new Vector2d(-46, -24), Math.toRadians(180))
                .strafeTo(new Vector2d(-60.5, -24), slow)
                .waitSeconds(2.5)
                .strafeTo(new Vector2d(-46, -24))
                .waitSeconds(2.5)
                .strafeToLinearHeading(new Vector2d(-38, -60), Math.toRadians(90))
                .build();

        myBot.runAction(soloAutoPath);

        try {
            meepMeep.setBackground(ImageIO.read(new File("MeepMeepTesting/res/biobuzz-field-image.png")))
                    .setDarkMode(true)
                    .setBackgroundAlpha(0.95f)
                    .addEntity(myBot)
                    .start();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}