package org.firstinspires.ftc.teamcode.opModes;

import static org.firstinspires.ftc.teamcode.subsystems.Constantes.ShooterCostants.RPMtest;

import com.pedropathing.api.PoseFactory;
import com.pedropathing.follower.Follower;
import com.pedropathing.math.Pose;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.pedro.Constants;
import org.firstinspires.ftc.teamcode.subsystems.Intake;
import org.firstinspires.ftc.teamcode.subsystems.Limelight;
import org.firstinspires.ftc.teamcode.subsystems.Shooter;
import org.firstinspires.ftc.teamcode.subsystems.Turret;
import dev.easyfamily.EasyStack.gamepad.EasyGamepad;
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
    private boolean backA = true, first = true;
    private final Pose startPose = p.of(24, 24, 0);

    @Override
    public void initialize() {

        follower = Constants.create(hardwareMap);
        lime = new Limelight(hardwareMap);
        intake = new Intake(hardwareMap);
        shooter = new Shooter(hardwareMap);
        pad = new EasyGamepad(gamepad1).setToggle(EasyGamepad.Button.B, true).setToggle(EasyGamepad.Button.Y, false); // shooter começa ligado e o dumper começa para cima
        turret = new Turret(hardwareMap);
        follower.setPose(startPose);
        turret.INIT();

    }

    @Override
    public void onUpdate() {
        pad.update(); // obrigatório no início de todo loop

        follower.manual(pad.leftStickY() * 1, pad.leftStickX() * 1, pad.rightStickX() * 1);

        shooter.setRPM(pad.bToggle() ? RPMtest : 0);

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

        if (!first && intake.getAmp() > 5) backA = false;
        first = false;

        if (pad.dpadLeft()) turret.high();
        else if (pad.dpadRight()) turret.low();
        else if (pad.dpadDown()) turret.mid();

        telemetry.addData("Pose", follower.pose());
        telemetry.addData("RPM shooter",shooter.getRPM());
        telemetry.addData("turret pos", turret.getPos());
        telemetry.addData("BlueHiveCima", lime.BlueHive());
        telemetry.addData("RedHiveCima", lime.RedHive());

        telemetry.update();
        follower.update();
    }
}