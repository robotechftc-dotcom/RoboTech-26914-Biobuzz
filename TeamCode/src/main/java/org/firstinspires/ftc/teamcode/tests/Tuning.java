package org.firstinspires.ftc.teamcode.tests;

import static org.firstinspires.ftc.teamcode.subsystems.Constantes.ShooterCostants.kD;
import static org.firstinspires.ftc.teamcode.subsystems.Constantes.ShooterCostants.kF;
import static org.firstinspires.ftc.teamcode.subsystems.Constantes.ShooterCostants.kI;
import static org.firstinspires.ftc.teamcode.subsystems.Constantes.ShooterCostants.kP;
import static org.firstinspires.ftc.teamcode.subsystems.Constantes.ShooterCostants.kS;
import static org.firstinspires.ftc.teamcode.subsystems.Constantes.ShooterCostants.kV;
import static org.firstinspires.ftc.teamcode.subsystems.Constantes.ShooterCostants.RPMtest;
import static org.firstinspires.ftc.teamcode.subsystems.Constantes.ShooterCostants.posHood;

import com.acmerobotics.dashboard.FtcDashboard;
import com.acmerobotics.dashboard.telemetry.MultipleTelemetry;
import com.pedropathing.api.PoseFactory;
import com.pedropathing.follower.Follower;
import com.pedropathing.math.Pose;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.pedro.Constants;
import org.firstinspires.ftc.teamcode.subsystems.Constantes.ShooterCostants;
import org.firstinspires.ftc.teamcode.subsystems.Intake;
import org.firstinspires.ftc.teamcode.subsystems.Robot;
import org.firstinspires.ftc.teamcode.subsystems.Shooter;
import org.firstinspires.ftc.teamcode.subsystems.Turret;
import org.firstinspires.ftc.teamcode.utils.Point;

import dev.easyfamily.EasyStack.dashboard.EasyDash;
import dev.easyfamily.EasyStack.dashboard.EasyTunable;
import dev.easyfamily.EasyStack.feedforward.EasyFFController;
import dev.easyfamily.EasyStack.gamepad.EasyGamepad;

@TeleOp
public class Tuning extends OpMode {

    private Follower follower;

    private Shooter shooter;
    private EasyGamepad driver;

    private Turret turret;

    private Intake intake;


    PoseFactory poseFactory = PoseFactory.degrees();

    @Override
    public void init() {
        telemetry = new MultipleTelemetry(
                telemetry,
                FtcDashboard.getInstance().getTelemetry()
        );
        follower = Constants.create(hardwareMap);
        shooter = new Shooter(hardwareMap);
        driver = new EasyGamepad(gamepad1).setToggle(EasyGamepad.Button.B, false);
        intake = new Intake(hardwareMap);
        turret = new Turret(hardwareMap);

        follower.setPose(poseFactory.of(0,0,0));
        follower.update();
    }

    @Override
    public void loop() {
        follower.update();
        driver.update();

        Pose poseAtual = follower.pose();
        Point CellPos = Robot.getClosestCell(poseAtual.x(), poseAtual.y());
        double distance = Robot.distanceToCell(poseAtual.x(), poseAtual.y());
        shooter.shooterGroup.setVelocityPIDF(kP, kI, kD, kF).setVelocityFF(kS, kV);
        double targetRPM = driver.yToggle() ? RPMtest : 0;
        shooter.setRPM(targetRPM);
        shooter.configurePos(posHood);

        double currentRPM = shooter.getRPM();

        // Lógica do Intake
        if (driver.b()) {
            intake.setAllPower(-1, -1);
        } else if (driver.leftTrigger() > 0.1 || driver.rightTrigger() > 0.1) {
            if (driver.rightTrigger() > 0.1) {
                intake.setFeederOpen(true);
            } else {
                intake.setFeederOpen(false);
            }
            intake.setAllPower(1, 0.7);
        } else {
            intake.setAllPower(0, 0);
            intake.setFeederOpen(false);
        }
        //turret.mirar(poseAtual, CellPos);

        telemetry.addData("X", poseAtual.x());
        telemetry.addData("Y", poseAtual.y());
        telemetry.addData("Heading", Math.toDegrees(poseAtual.heading()));
        telemetry.addData("Distance", distance);
        telemetry.addLine("------------------");
        telemetry.addData("Target RPM", targetRPM);
        telemetry.addData("Current RPM", currentRPM);
        telemetry.addData("Error RPM", targetRPM - currentRPM);
        telemetry.addData("Power", shooter.getPower());

        telemetry.addData("kP", kP);
        telemetry.addData("kI", kI);
        telemetry.addData("kD", kD);
        telemetry.addData("kS", kS);
        telemetry.addData("kV", kV);

        telemetry.update();
        EasyDash.tunables(ShooterCostants.class);
    }
}