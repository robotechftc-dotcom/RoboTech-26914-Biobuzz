package org.firstinspires.ftc.teamcode.opModes;

import com.pedropathing.api.PoseFactory;
import com.pedropathing.follower.Follower;
import com.pedropathing.math.Pose;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;

import org.firstinspires.ftc.teamcode.pedro.Constants;
import org.firstinspires.ftc.teamcode.subsystems.Limelight;
import org.firstinspires.ftc.teamcode.subsystems.Turret;

import dev.easyfamily.EasyStack.hardware.Motors.EasyMotor;

@TeleOp
public class testqualquerUseparatestaralgo extends OpMode {
    private Turret turret;
    private Follower follower;
    private final PoseFactory p = PoseFactory.degrees();
    private final Pose startPose = p.of(0, 0, 0);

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
        telemetry.addData("Pose", follower.pose());
        telemetry.addData("turret pos", turret.getPos());

        turret.mirarRed();

        telemetry.update();
        follower.update();

    }
}
