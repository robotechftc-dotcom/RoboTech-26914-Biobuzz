package org.firstinspires.ftc.teamcode.opModes;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.Servo;

import dev.easyfamily.EasyStack.gamepad.EasyGamepad;

@TeleOp
public class teste2 extends OpMode {
    EasyGamepad pad;
    public Servo servo1;
    public Servo servo2;
    public Servo servo3;
    public Servo servo4;
    public Servo servo5;
    public Servo servo6;


    @Override
    public void init() {
        pad = new EasyGamepad(gamepad1);
        servo1 = hardwareMap.get(Servo.class, "servo1");
        servo2 = hardwareMap.get(Servo.class, "servo2");
        servo3 = hardwareMap.get(Servo.class, "servo3");
        servo4 = hardwareMap.get(Servo.class, "servo4");
        servo5 = hardwareMap.get(Servo.class, "servo5");
        servo6 = hardwareMap.get(Servo.class, "servo6");

        servo1.setPosition(0);
        servo2.setPosition(0);
        servo3.setPosition(0);
        servo4.setPosition(0);
        servo5.setPosition(0);
        servo6.setPosition(0);


    }

    @Override
    public void loop() {
        servo1.setPosition((-pad.leftStickY()+ 1) / 2);
        servo2.setPosition((-pad.leftStickY()+ 1) / 2);
        servo3.setPosition((-pad.leftStickY()+ 1) / 2);
        servo4.setPosition((-pad.leftStickY()+ 1) / 2);
        servo5.setPosition((-pad.leftStickY()+ 1) / 2);
        servo6.setPosition((-pad.leftStickY()+ 1) / 2);
        telemetry.addData("servo", (-pad.leftStickY()+ 1) / 2);
        telemetry.update();
        pad.update();
    }
}
