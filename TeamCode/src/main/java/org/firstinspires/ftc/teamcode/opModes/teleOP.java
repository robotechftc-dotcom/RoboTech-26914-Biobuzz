package org.firstinspires.ftc.teamcode.opModes;

import static org.firstinspires.ftc.teamcode.subsystems.Constantes.ShooterCostants.RPMtest;

import com.pedropathing.api.PoseFactory;
import com.pedropathing.follower.Follower;
import com.pedropathing.math.Pose;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.pedro.Constants;
import org.firstinspires.ftc.teamcode.subsystems.Intake;
import org.firstinspires.ftc.teamcode.subsystems.Limelight;
import org.firstinspires.ftc.teamcode.subsystems.Robot;
import org.firstinspires.ftc.teamcode.subsystems.Shooter;
import org.firstinspires.ftc.teamcode.subsystems.Turret;
import org.firstinspires.ftc.teamcode.utils.Point;

import dev.easyfamily.EasyStack.dashboard.EasyDash;
import dev.easyfamily.EasyStack.gamepad.EasyGamepad;
import dev.easyfamily.EasyStack.license.EasyLicense;
import dev.easyfamily.EasyStack.opmode.EasyOpMode;

@TeleOp(name = "TeleOp")
public class teleOP extends EasyOpMode {

    private Follower follower;
    private final PoseFactory p = PoseFactory.degrees();
    private Intake intake;
    private Shooter shooter;
    private Turret turret;
    private EasyGamepad pad;
    private Limelight lime;
    private boolean backA = true;
    private final Pose startPose = p.of(7.7, 6.3, 0);

    @Override
    public void initialize() {
        EasyLicense.setKey("ES1-eyJ2IjoxLCJ0ZWFtIjoyNjkxNCwiaWF0IjoxNzk1MTEwNTE0LCJleHAiOjE4MDI4ODY1MTR9.MEQCIDLtDFwgNfilqoklWH16cKSnjk1LpCdFoQ1tt9XfoxphAiBr6L-6C5Y64ReypxJM5QWEz5oQhEdC2AWl1IYqWgRUKA");
        follower = Constants.create(hardwareMap);
        lime = new Limelight(hardwareMap);
        intake = new Intake(hardwareMap);
        shooter = new Shooter(hardwareMap);
        pad = new EasyGamepad(gamepad1).setToggle(EasyGamepad.Button.B, true).setToggle(EasyGamepad.Button.Y, false); // shooter começa ligado e o dumper começa para cima
        turret = new Turret(hardwareMap);
        follower.setPose(startPose);
        Robot.setAlliance(Robot.Alliance.RED);
        turret.INIT();


    }

    @Override
    public void onUpdate() {
        follower.update();
        pad.update();

        Pose poseAtual = follower.pose();

        Point CellPos = Robot.getClosestCell(poseAtual.x(), poseAtual.y());

        Double CellDistance = Robot.distanceToCell(poseAtual.x(), poseAtual.y());

        EasyDash.pose(poseAtual.x(), poseAtual.y(), poseAtual.heading());

        follower.pose();

        follower.manual(pad.leftStickY() * 1, pad.leftStickX() * 1, pad.rightStickX() * 1);

        telemetry.addData("b is pressed", pad.bToggle());

        if (pad.x()) {
            if (backA) intake.setAllPower(1);
            else { intake.setBackPower(0); intake.setInPower(1); }
        } else {
            intake.setInPower(pad.leftTrigger());
            intake.setBackPower(pad.rightTrigger());
        }

        //intake.setTravaOpen(!pad.a());
        if (pad.a()) { intake.setAllPower(1); backA = true; }

        intake.setDumperOpen(pad.yToggle());

        if (intake.getAmp() > 5) backA = false;

        shooter.Shoot(CellDistance);

        turret.mirar(poseAtual, CellPos);

        telemetry.addData("Pose", follower.pose());
        telemetry.addData("RPM shooter",shooter.getRPM());
        //telemetry.addData("turret pos", turret.getPos());
        telemetry.addData("BlueHiveCima", lime.BlueHive());
        telemetry.addData("RedHiveCima", lime.RedHive());

        telemetry.update();
    }
}