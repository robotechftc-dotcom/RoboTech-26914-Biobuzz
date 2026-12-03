package org.firstinspires.ftc.teamcode.opModes;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.AnalogInput;

import org.intellij.lang.annotations.JdkConstants;

import dev.easyfamily.EasyStack.hardware.Servo.EasyAbsoluteAnalogEncoder;
import dev.easyfamily.EasyStack.hardware.Servo.EasyCRServo;
import dev.easyfamily.EasyStack.hardware.Servo.EasyCRServoGroup;
@TeleOp
public class teste2 extends OpMode {
    EasyCRServo lft;
    EasyCRServo rght;
    EasyCRServoGroup tureti;

    EasyAbsoluteAnalogEncoder encoder1;
    EasyAbsoluteAnalogEncoder encoder2;

    @Override
    public void init() {
        encoder1 = new EasyAbsoluteAnalogEncoder(hardwareMap, "encoder1");
        encoder2 = new EasyAbsoluteAnalogEncoder(hardwareMap, "encoder2");
    }

    @Override
    public void loop() {
        telemetry.addData("1", encoder1.getAngle());
        telemetry.addData("2", encoder2.getAngle());
        telemetry.update();

    }
}
