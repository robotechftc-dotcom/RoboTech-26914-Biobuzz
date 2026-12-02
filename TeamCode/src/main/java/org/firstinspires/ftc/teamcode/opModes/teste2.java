package org.firstinspires.ftc.teamcode.opModes;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.intellij.lang.annotations.JdkConstants;

import dev.easyfamily.EasyStack.hardware.Servo.EasyCRServo;
import dev.easyfamily.EasyStack.hardware.Servo.EasyCRServoGroup;
@TeleOp
public class teste2 extends OpMode {
    EasyCRServo lft;
    EasyCRServo rght;
    EasyCRServoGroup tureti;
    @Override
    public void init() {
        lft = new EasyCRServo(hardwareMap, "lft");
        rght = new EasyCRServo(hardwareMap, "rght");
        tureti = new EasyCRServoGroup(lft, rght);
    }

    @Override
    public void loop() {
        telemetry.addData("oxossi", tureti.getAngle());

    }
}
