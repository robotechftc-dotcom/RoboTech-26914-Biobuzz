package org.firstinspires.ftc.teamcode.opModes;

import com.pedropathing.api.PoseFactory;
import com.pedropathing.follower.Follower;
import com.pedropathing.math.Pose;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.pedro.Constants;
import org.firstinspires.ftc.teamcode.subsystems.Constantes.ShooterCostants;
import org.firstinspires.ftc.teamcode.subsystems.Intake;
import org.firstinspires.ftc.teamcode.subsystems.Robot;
import org.firstinspires.ftc.teamcode.subsystems.Shooter;
import org.firstinspires.ftc.teamcode.subsystems.Turret;
import org.firstinspires.ftc.teamcode.utils.Point;

import dev.easyfamily.EasyStack.dashboard.EasyDash;
import dev.easyfamily.EasyStack.gamepad.EasyGamepad;
import dev.easyfamily.EasyStack.license.EasyLicense;
import dev.easyfamily.EasyStack.opmode.EasyOpMode;

@TeleOp
public class teleOP_Oficial extends EasyOpMode {

    private Follower follower;
    private Intake intake;
    private Shooter shooter;
    private Turret turret;
    private EasyGamepad driver;

    PoseFactory poseFactory = PoseFactory.degrees();

    public void initialize() {
        EasyLicense.setKey("ES1-eyJ2IjoxLCJ0ZWFtIjoyNjkxNCwiaWF0IjoxNzk1MTEwNTE0LCJleHAiOjE4MDI4ODY1MTR9.MEQCIDLtDFwgNfilqoklWH16cKSnjk1LpCdFoQ1tt9XfoxphAiBr6L-6C5Y64ReypxJM5QWEz5oQhEdC2AWl1IYqWgRUKA");
        driver = new EasyGamepad(gamepad1);
        intake = new Intake(hardwareMap);
        shooter = new Shooter(hardwareMap);
        turret = new Turret(hardwareMap);
        follower = Constants.create(hardwareMap);

        shooter.createLUT();

        Robot.setAlliance(Robot.Alliance.RED);
        follower.setPose(poseFactory.of(0,0,0));
        follower.update();
    }

    @Override
    public void onUpdate() {
        follower.update();
        driver.update();

        // Posição
        Pose poseAtual = follower.pose();
        Point CellPos = Robot.getClosestCell(poseAtual.x(), poseAtual.y());
        double distance = Robot.distanceToCell(poseAtual.x(), poseAtual.y());

        // Alvo e RPM atual do shooter
        double targetRPM = shooter.getTargetRPM();
        double currentRPM = shooter.getRPM();

        // Movimentação
        follower.manual(-driver.leftStickY(), -driver.leftStickX(), -driver.rightStickX());

        // Lógica do Intake e automação da flower
        if (driver.b()) {
            intake.setAllPower(-1, -1);
        } else if (driver.leftTrigger() > 0.1 || driver.rightTrigger() > 0.1 || driver.yToggle()) {
            if (driver.yToggle()) {
                intake.setRampUp(false);
            } else {
                intake.setRampUp(true);
            }
            if (driver.rightTrigger() > 0.1) {
                intake.setFeederOpen(true);
            } else {
                intake.setFeederOpen(false);
            }
            intake.setAllPower(1, 0.65);
        } else {
            intake.setRampUp(true);
            intake.setAllPower(0, 0);
            intake.setFeederOpen(false);
        }

        // Shooter
        shooter.shoot(distance);

        // Turret
        turret.mirar(poseAtual, CellPos);

        // Relocalização da flower de cima
        if (driver.dpadUp()) {
            follower.setPose(PoseFactory.degrees().of(35,123.5,90));
        }

        // Relocalização da flower de baixo
        if (driver.dpadDown()) {
            follower.setPose(poseFactory.of(2, 31, 180));
        }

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
        EasyDash.tunables(ShooterCostants.class);

    }
}
