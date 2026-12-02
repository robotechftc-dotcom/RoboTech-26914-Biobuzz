package org.firstinspires.ftc.teamcode.opModes;

import com.pedropathing.api.PoseFactory;
import com.pedropathing.follower.Follower;
import com.pedropathing.math.Pose;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.pedro.Constants;
import org.firstinspires.ftc.teamcode.subsystems.Turret;


@TeleOp
public class testqualquerUseparatestaralgo extends OpMode {
    private Turret turret;
    private Follower follower;
    private final PoseFactory p = PoseFactory.degrees();
    private final Pose startPose = p.of(51, 2, 90);

    @Override
    public void init() {
        follower = Constants.create(hardwareMap);
        turret = new Turret(hardwareMap);
        follower.setPose(startPose);
        follower.update();
        turret.INIT();

    }

    @Override
    public void loop() {
        double a = 0;
        if(gamepad1.dpadDownWasPressed()) {
            a=-0.5;
        }
        else if(gamepad1.dpadUpWasPressed()) {
            a=+0.5;
        }
        else if(gamepad1.dpadLeftWasPressed()) {
            a=-0.1;
        }
        else if(gamepad1.dpadRightWasPressed()) {
            a=+0.1;
        }
        turret.setPos(a);
        telemetry.addData("PoseX", follower.pose().x());
        telemetry.addData("PoseY", follower.pose().y());
        telemetry.addData("PoseH", Math.toDegrees(follower.pose().heading()));

        turret.mirarRed(follower);

        telemetry.update();
        follower.update();

    }
}
