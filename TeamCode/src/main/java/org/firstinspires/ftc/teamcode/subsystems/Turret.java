package org.firstinspires.ftc.teamcode.subsystems;

import com.qualcomm.robotcore.hardware.HardwareMap;
import dev.easyfamily.EasyStack.hardware.Servo.EasyServo;
import dev.easyfamily.EasyStack.hardware.Servo.EasyServoGroup;

public class Turret {
    public EasyServo lft;
    public EasyServo rght;
    EasyServoGroup tureti;

    public Turret(HardwareMap hardwareMap) {
        lft = new EasyServo(hardwareMap, "lft", 120.0);
        rght = new EasyServo(hardwareMap, "rght", 120.0);
        tureti = new EasyServoGroup(lft, rght)

                .addState("INIT", 0.25);
    }
    public void INIT() {tureti.setState("INIT");}
    public void low() {tureti.setPosition(0.25);}
    public void mid() {tureti.setPosition(0.25);}
    public void high() {tureti.setPosition(0.);}
    public void getpos() {tureti.getPosition();}
}
