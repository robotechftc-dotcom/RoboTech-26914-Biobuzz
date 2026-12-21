package org.firstinspires.ftc.teamcode.Auto;

import static com.pedropathing.ivy.Scheduler.schedule;
import static com.pedropathing.ivy.commands.Commands.instant;
import static com.pedropathing.ivy.commands.Commands.waitMs;
import static com.pedropathing.ivy.groups.Groups.parallel;
import static com.pedropathing.ivy.groups.Groups.sequential;
import static com.pedropathing.ivy.pedro.PedroCommands.follow;

import com.pedropathing.api.Paths;
import com.pedropathing.api.PoseFactory;
import com.pedropathing.follower.Follower;
import com.pedropathing.ivy.Command;
import com.pedropathing.ivy.CommandBuilder;
import com.pedropathing.ivy.Scheduler;
import com.pedropathing.math.Pose;
import com.pedropathing.paths.Path;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;

import org.firstinspires.ftc.teamcode.pedro.Constants;
import org.firstinspires.ftc.teamcode.subsystems.Intake;
import org.firstinspires.ftc.teamcode.subsystems.Robot;
import org.firstinspires.ftc.teamcode.subsystems.Shooter;
import org.firstinspires.ftc.teamcode.subsystems.Turret;
import org.firstinspires.ftc.teamcode.utils.Point;

import dev.easyfamily.EasyStack.license.EasyLicense;
import dev.easyfamily.EasyStack.opmode.EasyOpMode;
import kotlinx.coroutines.Delay;

@Autonomous
public class TesteAuto extends EasyOpMode {

    private Follower follower;

    PoseFactory poseFactory = PoseFactory.degrees();

    private Intake intake;
    private Shooter shooter;
    private Turret turret;

    private final Pose start = poseFactory.of(40, -5, 180);
    private final Pose garden = poseFactory.of(8, -5 , 180);

    private final Pose gardenOut = poseFactory.of(22, 3 , 270);
    private final Pose flowerControl = poseFactory.of(22, 80, 270);
    private final Pose flowerUpOne = poseFactory.of(41, 115, 270);
    private final Pose flowerUpTwo = poseFactory.of(41, 110, 90);
    private final Pose flowerUpCollect = poseFactory.of(41, 114, 90);

    private final Pose flowerDownOne = poseFactory.of(20, 35, 180);

    CommandBuilder RampDown(){
        return parallel(
                instant(() -> {intake.setRampOpen(false);})
        );
    }
    CommandBuilder RampUp(){
        return parallel(
                instant(() -> {intake.setRampOpen(true);})
        );
    }
    CommandBuilder IntakeOn(){
        return parallel(
                instant(() -> {intake.setAllPower(1, 0.65);})
        );
    }
    CommandBuilder IntakeOff(){
        return parallel(
                instant(() -> {intake.setAllPower(0, 0);})
                );
    }

    CommandBuilder Shoot(){
        return parallel(
                instant(() -> {intake.setAllPower(1, 0.65);}),
                instant(() -> {intake.setFeederOpen(true);})
        );
    }
    CommandBuilder UnShoot(){
        return parallel(
                instant(() -> {intake.setFeederOpen(false);})
        );
    }


    public Path path1() {
        return Paths.line(start, garden).tangent().with(Constants.foresightConfig.maxPathSpeed.at(0.33));
    }
    public Path path2() {
        return Paths.line(garden, gardenOut).linear(garden, gardenOut)
                .with(Constants.foresightConfig.maxPathSpeed.at(1.0));
    }
    public Path path3() {
        return Paths.curve(gardenOut, flowerControl, flowerUpOne).linear(gardenOut, flowerUpOne)
                .with(Constants.foresightConfig.maxPathSpeed.at(1.0));
    }
    public Path path4() {
        return Paths.line(flowerUpOne, flowerUpTwo).linear(flowerUpOne, flowerUpTwo)
                .with(Constants.foresightConfig.maxPathSpeed.at(1.0));
    }
    public Path path5() {
        return Paths.line(flowerUpTwo, flowerUpCollect).linear(flowerUpTwo, flowerUpCollect)
                .with(Constants.foresightConfig.maxPathSpeed.at(1.0));
    }

    public Path path6() {
        return Paths.line(flowerUpTwo, flowerDownOne).linear(flowerUpTwo, flowerDownOne)
                .with(Constants.foresightConfig.maxPathSpeed.at(1.0));
    }

    public Command autoRoutine() {
        return sequential(
                waitMs(1500),
                Shoot(),
                waitMs(700),
                UnShoot(),
                follow(follower, path1()),
                waitMs(300),
                IntakeOff(),
                follow(follower, path2()),
                follow(follower, path3()),
                waitMs(800),
                Shoot(),
                waitMs(700),
                UnShoot(),
                follow(follower, path4()),
                IntakeOn(),
                RampDown(),
                follow(follower, path5()),
                waitMs(2000),
                RampUp(),
                IntakeOff(),
                follow(follower, path6())
        );
    }
    @Override
    public void initialize() {
        EasyLicense.setKey("ES1-eyJ2IjoxLCJ0ZWFtIjoyNjkxNCwiaWF0IjoxNzk1MTEwNTE0LCJleHAiOjE4MDI4ODY1MTR9.MEQCIDLtDFwgNfilqoklWH16cKSnjk1LpCdFoQ1tt9XfoxphAiBr6L-6C5Y64ReypxJM5QWEz5oQhEdC2AWl1IYqWgRUKA");
        Scheduler.reset();

        follower = Constants.create(hardwareMap);
        follower.setPose(start);
        follower.update();
        intake = new Intake(hardwareMap);
        shooter = new Shooter(hardwareMap);
        turret = new Turret(hardwareMap);
        follower = Constants.create(hardwareMap);
        shooter.createLUT();
    }

    @Override
    public void onStart() {
        schedule(autoRoutine());
    }

    @Override
    public void onUpdate() {
        Scheduler.execute();
        Pose poseAtual = follower.pose();
        Point CellPos = Robot.getClosestCell(poseAtual.x(), poseAtual.y());
        double distance = Robot.distanceToCell(poseAtual.x(), poseAtual.y());

        double targetRPM = shooter.getTargetRPM();
        double currentRPM = shooter.getRPM();

        shooter.shoot(distance);
        turret.mirar(poseAtual, CellPos);

        telemetry.addLine("---- Robotech FTC TeleOp ----");
        telemetry.addData("X", poseAtual.x());
        telemetry.addData("Y", poseAtual.y());
        telemetry.addData("Heading", Math.toDegrees(poseAtual.heading()));
        telemetry.addData("Distance", distance);
        telemetry.addLine("--------------------------------");
        telemetry.addData("Target RPM", targetRPM);
        telemetry.addData("Current RPM", currentRPM);
        telemetry.addData("Error RPM", targetRPM - currentRPM);
        telemetry.addData("Power", shooter.getPower());
        telemetry.update();

        follower.update();
    }
}
