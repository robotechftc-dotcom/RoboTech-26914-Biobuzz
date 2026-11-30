package org.firstinspires.ftc.teamcode.opModes;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;

import org.firstinspires.ftc.teamcode.subsystems.Limelight;
import org.firstinspires.ftc.teamcode.subsystems.Turret;

import dev.easyfamily.EasyStack.hardware.Motors.EasyMotor;

@TeleOp
public class testqualquerUseparatestaralgo extends OpMode {
    private Turret tureti;

    @Override
    public void init() {
        tureti = new Turret(hardwareMap);

    }

    @Override
    public void loop() {
        double a = tureti.getpos();
        telemetry.addData("oi", a);
        telemetry.update();

    }
}
