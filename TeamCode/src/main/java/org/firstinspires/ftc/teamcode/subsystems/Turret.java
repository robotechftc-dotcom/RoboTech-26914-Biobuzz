package org.firstinspires.ftc.teamcode.subsystems;

import com.qualcomm.robotcore.hardware.HardwareMap;
import dev.easyfamily.EasyStack.hardware.Servo.EasyServo;
import dev.easyfamily.EasyStack.hardware.Servo.EasyServoGroup;

public class Turret {
    public EasyServo lft;
    public EasyServo rght;
    EasyServoGroup tureti;

    public Turret(HardwareMap hardwareMap) {
        lft = new EasyServo(hardwareMap, "lft", 360.0);
        rght = new EasyServo(hardwareMap, "rght", 360.0);
        tureti = new EasyServoGroup(lft, rght)

                .addState("INIT", 0.43);
    }
    public void INIT() {tureti.setState("INIT");}
    public void low() {tureti.setAngle(64.8);}
    public void mid() {tureti.setAngle(154.8);}
    public void high() {tureti.setAngle(244.8);}
    public double getPos() {return tureti.getPosition();}
    public void setPos(double a) {tureti.setPosition(a);}
    public double getAngle() {return tureti.getAngle();}
    public void setAngle(double a) {tureti.setAngle(a);}

    public void mirarRed() {

    }
    public void mirarBlue() {

    }
}
