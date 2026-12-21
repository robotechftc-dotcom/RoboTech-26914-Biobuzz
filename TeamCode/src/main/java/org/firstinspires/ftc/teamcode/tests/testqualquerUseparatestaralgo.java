package org.firstinspires.ftc.teamcode.tests;

import com.pedropathing.api.PoseFactory;
import com.pedropathing.follower.Follower;
import com.pedropathing.math.Pose;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.pedro.Constants;
import org.firstinspires.ftc.teamcode.subsystems.Limelight;
import org.firstinspires.ftc.teamcode.subsystems.Turret;

import dev.easyfamily.EasyStack.dashboard.EasyDash;
import dev.easyfamily.EasyStack.gamepad.EasyGamepad;


@TeleOp
public class testqualquerUseparatestaralgo extends OpMode {
    private Limelight lime;
    private EasyGamepad pad;
    private Turret turret;
    private Follower follower;
    private final PoseFactory p = PoseFactory.degrees();
    private final Pose startPose = p.of(7.7, 6.3, 0);

    @Override
    public void init() {
        pad = new EasyGamepad(gamepad1)
                .setToggle(EasyGamepad.Button.B, true);
        follower = Constants.create(hardwareMap);
        turret = new Turret(hardwareMap);
        lime = new Limelight(hardwareMap);
        follower.setPose(startPose);
        follower.update();
        turret.INIT();
    }

    @Override
    public void loop() {
        telemetry.addData("PoseX", follower.pose().x());
        telemetry.addData("PoseY", follower.pose().y());
        telemetry.addData("PoseH", Math.toDegrees(follower.pose().heading()));
        telemetry.addData("mira", pad.bToggle());
        telemetry.addData("tag", lime.HasTag());


        EasyDash.pose(follower.pose().x()-72,follower.pose().y()-72,follower.pose().heading());
        pad.update();
        telemetry.update();
        follower.update();
        lime.update();
        EasyDash.tick();
    }
}
