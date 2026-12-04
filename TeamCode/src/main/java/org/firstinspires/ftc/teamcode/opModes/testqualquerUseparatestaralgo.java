package org.firstinspires.ftc.teamcode.opModes;

import com.pedropathing.api.PoseFactory;
import com.pedropathing.follower.Follower;
import com.pedropathing.math.Pose;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.pedro.Constants;
import org.firstinspires.ftc.teamcode.subsystems.Shooter;
import org.firstinspires.ftc.teamcode.subsystems.Turret;

import dev.easyfamily.EasyStack.gamepad.EasyGamepad;


@TeleOp
public class testqualquerUseparatestaralgo extends OpMode {
    private Turret turret;
    private Follower follower;
    private Shooter shooter;
    private final PoseFactory p = PoseFactory.degrees();
    private EasyGamepad pad;
    private final Pose startPose = p.of(0, 0, 0);

    @Override
    public void init() {
        follower = Constants.create(hardwareMap);
        turret = new Turret(hardwareMap);
        follower.setPose(startPose);
        follower.update();
        shooter = new Shooter(hardwareMap);
        pad = new EasyGamepad(gamepad1);
        //turret.INIT();

    }

    @Override
    public void loop() {
        telemetry.addData("PoseX", follower.pose().x());
        telemetry.addData("PoseY", follower.pose().y());
        telemetry.addData("PoseH", Math.toDegrees(follower.pose().heading()));
        shooter.setRPM(pad.bToggle() ? shooter.getRPMRed(follower) : 0);

        turret.mirarRed(follower);

        telemetry.update();
        follower.update();
    }
}
