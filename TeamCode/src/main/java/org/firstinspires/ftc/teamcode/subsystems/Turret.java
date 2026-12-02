package org.firstinspires.ftc.teamcode.subsystems;

import com.pedropathing.follower.Follower;
import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.teamcode.pedro.Constants;

import dev.easyfamily.EasyStack.hardware.Servo.EasyServo;
import dev.easyfamily.EasyStack.hardware.Servo.EasyServoGroup;

public class Turret {

    public Follower follower;
    public EasyServo lft;
    public EasyServo rght;
    EasyServoGroup tureti;

    public Turret(HardwareMap hardwareMap) {
        follower = Constants.create(hardwareMap);
        lft = new EasyServo(hardwareMap, "lft", 360.0);
        rght = new EasyServo(hardwareMap, "rght", 360.0);
        tureti = new EasyServoGroup(lft, rght)
                .addState("INIT", 0.5);
    }
    public void INIT() {tureti.setState("INIT");}
    public void low() {tureti.setAngle(64.8);}
    public void mid() {tureti.setAngle(180);}
    public void high() {tureti.setAngle(244.8);}
    public double getPos() {return tureti.getPosition();}
    public void setPos(double a) {tureti.setPosition(a);}
    public double getAngle() {return tureti.getAngle();}
    public void setAngle(double a) {tureti.setAngle(a+180);}

    public void mirarRed() {
        double alvoX = 20;
        double alvoY = 0;
        double robotX = follower.pose().x();
        double robotY = follower.pose().y();
        double robotH = follower.pose().heading();

        if (robotX > 70.75) {
            alvoX = 65.75;
            alvoY = 75.75;
            // n calibrei ainda, numeros de exemplo
        } else {
           alvoX = 65.75;
           alvoY = 65.75;
            // n calibrei ainda, numeros de exemplo
        }
        double X = alvoX - robotX;
        double Y = alvoY - robotY;

        double RadRel = Math.atan2(Y, X);
        double Rad = RadRel - robotH;
        double Ang = Math.toDegrees(Rad);

        // ou -ang
        // a depender do 0 da turret a gente faz igual la em cima somando algo para ficar no 0
        tureti.setAngle(Ang);

    }
    public void mirarBlue() {
        double alvoX = 20;
        double alvoY = 0;
        double robotX = follower.pose().x();
        double robotY = follower.pose().y();
        double robotH = follower.pose().heading();

        if (robotX > 70.75) {
            alvoX = 75.75;
            alvoY = 75.75;
            // n calibrei ainda, numeros de exemplo
        } else {
            alvoX = 75.75;
            alvoY = 65.75;
            // n calibrei ainda, numeros de exemplo
        }
        double X = alvoX - robotX;
        double Y = alvoY - robotY;

        double RadRel = Math.atan2(Y, X);
        double Rad = RadRel - (robotH + 90);
        double Ang = Math.toDegrees(Rad);

        // ou -ang
        // a depender do 0 da turret a gente faz igual la em cima somando algo para ficar no 0
        tureti.setAngle(Ang);

    }
}
