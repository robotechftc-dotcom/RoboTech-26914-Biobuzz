package org.firstinspires.ftc.teamcode.Auto;

import static com.pedropathing.ivy.Scheduler.schedule;
import static com.pedropathing.ivy.commands.Commands.conditional;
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

import org.firstinspires.ftc.teamcode.pedro.Constants;
import org.firstinspires.ftc.teamcode.subsystems.Intake;
import org.firstinspires.ftc.teamcode.subsystems.Limelight;
import org.firstinspires.ftc.teamcode.subsystems.Robot;
import org.firstinspires.ftc.teamcode.subsystems.Shooter;
import org.firstinspires.ftc.teamcode.subsystems.Turret;
import org.firstinspires.ftc.teamcode.utils.Point;

import dev.easyfamily.EasyStack.license.EasyLicense;
import dev.easyfamily.EasyStack.opmode.EasyOpMode;

@Autonomous
public class TesteAuto extends EasyOpMode {

    private Follower follower;

    PoseFactory poseFactory = PoseFactory.degrees();

    private Intake intake;
    private Shooter shooter;
    private Turret turret;

    private Limelight lime;

    private final Pose start = poseFactory.of(40, -4, 180);
    private final Pose garden = poseFactory.of(8, -4 , 180);

    private final Pose gardenOut = poseFactory.of(21, 7 , 270);
    private final Pose flowerControl = poseFactory.of(22, 90, 270);
    private final Pose flowerUpOne = poseFactory.of(41, 119, 270);
    private final Pose flowerUpTwo = poseFactory.of(41, 110, 90);
    private final Pose flowerUpCollect = poseFactory.of(41, 113, 90);
    private final Pose flowerDownOne = poseFactory.of(20, 36, 180);
    private final Pose flowerDownCollect = poseFactory.of(14, 36, 180);
    private final Pose verify = poseFactory.of(50, 6, 90);
    private final Pose maybe = poseFactory.of(55, 103, 100);
    private final Pose maybecontrol = poseFactory.of(55, 38, 90);
    private final Pose parkControl = poseFactory.of(17, 31, 90);
    private final Pose park = poseFactory.of(7, 81, 90);
    CommandBuilder LimeUp(){
        return parallel(
                instant(() -> {lime.setLimelightPosition(0.74);})
        );
    }
    CommandBuilder LimeDown(){
        return parallel(
                instant(() -> {lime.setLimelightPosition(0);})
        );
    }
    CommandBuilder RampDown(){
        return parallel(
                instant(() -> {intake.setRampUp(false);})
        );
    }
    CommandBuilder RampUp(){
        return parallel(
                instant(() -> {intake.setRampUp(true);})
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
        return Paths.line(start, garden).tangent().with(Constants.foresightConfig.maxPathSpeed.at(0.35));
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
    public Path path7() {
        return Paths.line(flowerDownOne, flowerDownCollect).linear(flowerDownOne, flowerDownCollect)
                .with(Constants.foresightConfig.maxPathSpeed.at(1.0));
    }
    public Path path8() {
        return Paths.line(flowerDownCollect, verify).linear(flowerDownCollect, verify)
                .with(Constants.foresightConfig.maxPathSpeed.at(1.0));
    }
    public Path maypath9() {
        return Paths.curve(verify, maybecontrol, maybe).linear(verify, maybe)
                .with(Constants.foresightConfig.maxPathSpeed.at(1.0));
    }
    public Path maypath10() {
        return Paths.line(maybe, park).linear(maybe, park)
                .with(Constants.foresightConfig.maxPathSpeed.at(1.0));
    }
    public Path path9() {
        return Paths.curve(verify, parkControl, park).linear(verify, park)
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
                IntakeOn(),
                RampDown(),
                waitMs(1000),
                follow(follower, path4()),
                follow(follower, path5()),
                waitMs(2000),
                IntakeOff(),
                Shoot(),
                waitMs(500),
                UnShoot(),
                IntakeOff(),
                follow(follower, path6()),
                waitMs(100),
                IntakeOn(),
                RampDown(),
                waitMs(500),
                follow(follower, path7()),
                waitMs(500),
                RampUp(),
                LimeUp(),
                follow(follower, path8()),
                waitMs(1000),
                conditional(
                        () -> lime.HasTag(),
                        sequential( // Caso TRUE (2º argumento)
                                Shoot(),
                                waitMs(700),
                                IntakeOff(),
                                UnShoot(),
                                follow(follower, path9())
                        ),
                        sequential( // Caso FALSE (3º argumento - agrupado!)
                                follow(follower, maypath9()),
                                waitMs(500),
                                Shoot(),
                                waitMs(700),
                                UnShoot(),
                                follow(follower, maypath10())
                        )
                )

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
        lime = new Limelight(hardwareMap);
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
        lime.update();

        telemetry.addLine("---- Robotech FTC Autonomous ----");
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
