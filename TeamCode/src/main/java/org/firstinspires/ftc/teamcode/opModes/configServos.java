package org.firstinspires.ftc.teamcode.opModes;

import android.annotation.TargetApi;

import com.acmerobotics.dashboard.config.Config;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.subsystems.Intake;
import org.firstinspires.ftc.teamcode.subsystems.Limelight;
import org.firstinspires.ftc.teamcode.subsystems.Shooter;
import org.firstinspires.ftc.teamcode.subsystems.Turret;

import dev.easyfamily.EasyStack.license.EasyLicense;
import dev.easyfamily.EasyStack.opmode.EasyOpMode;

@TeleOp(name = "configServos")
@Config
public class configServos extends EasyOpMode {


    Intake intake;
    Limelight limelight;
    Turret turret;
    Shooter shooter;

    public static double positionHood = 0;
    public static double positionIntake = 0;
    public static double positionLimelight = 0;
    public static double positionTurret = 0.5;
    public static double positionRamp = 0;

    @Override
    public void initialize() {
        EasyLicense.setKey("ES1-eyJ2IjoxLCJ0ZWFtIjoyNjkxNCwiaWF0IjoxNzk1MTEwNTE0LCJleHAiOjE4MDI4ODY1MTR9.MEQCIDLtDFwgNfilqoklWH16cKSnjk1LpCdFoQ1tt9XfoxphAiBr6L-6C5Y64ReypxJM5QWEz5oQhEdC2AWl1IYqWgRUKA");
        intake = new Intake(hardwareMap);
        limelight = new Limelight(hardwareMap);
        turret = new Turret(hardwareMap);
        shooter = new Shooter(hardwareMap);
    }

    @Override
    public void onUpdate() {
        intake.setFeederZero(positionIntake);
        limelight.setLimelightPosition(positionLimelight);
        turret.configurePosition(positionTurret);
        shooter.configurePos(positionHood);
        intake.setRampZero(positionRamp);
    }
}
