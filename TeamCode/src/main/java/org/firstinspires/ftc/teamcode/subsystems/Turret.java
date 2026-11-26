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

                .addState("INIT", 0.31);
    }
    public void INIT() {tureti.setState("INIT");}
    public void low() {tureti.setAngle(21.6);}
    public void mid() {tureti.setAngle(111.6);}
    public void high() {tureti.setAngle(201.6);}
    public double getpos() {return tureti.getPosition();}
}
