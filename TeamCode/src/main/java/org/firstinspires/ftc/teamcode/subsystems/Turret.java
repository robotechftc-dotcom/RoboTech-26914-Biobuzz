package org.firstinspires.ftc.teamcode.subsystems;

import com.pedropathing.follower.Follower;
import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.teamcode.pedro.Constants;

import dev.easyfamily.EasyStack.hardware.Servo.EasyServo;
import dev.easyfamily.EasyStack.hardware.Servo.EasyServoGroup;

public class Turret {

    //public EasyServo lft;
    public EasyServo rght;
    //EasyServoGroup tureti;

    Double lasti = 0.0;

    public final double ppd = (0.755 - 0.5) / (90 - 0);

    public Turret(HardwareMap hardwareMap) {
        //lft = new EasyServo(hardwareMap, "lft", 360.0).reverse();
        rght = new EasyServo(hardwareMap, "lft", 360.0);
        //tureti = new EasyServoGroup(lft, rght);
    }
    public void INIT() {
        //lft.setPosition(0.5);
        rght.setPosition(0.5);}
    //public double getPos() {return lft.getPosition();}
    public void setPos(double a) {
        //lft.setPosition(a);
        rght.setPosition(a);}
   // public double getAngle() {return tureti.getAngle();}
    //public void setAngle(double a) {tureti.setPosition(a);}
    public void setFinal(double a) {
        a = normalizeAngle(a);
        setPos(0.5 + ppd * a);
    }
    public double normalizeAngle(double angle) {
        if (angle > 180) angle -= 360;
        if (angle < -180) angle += 360;
        return angle;
    }

    public void mirarRed(Follower follower) {
        double alvoX;
        double alvoY;
        double robotX = follower.pose().x();
        double robotY = follower.pose().y();
        double robotH = follower.pose().heading();

        robotX = (double) Math.round(robotX * 100) / 100;
        robotY = (double) Math.round(robotY * 100) / 100;
        robotH = (double) Math.round(robotH * 100) / 100;

        if (robotY > 70.75) {
            alvoX = 50.7;
            alvoY = 77.1;
        } else {
           alvoX = 50.7;
           alvoY = 48;
        }
        double X = alvoX - robotX;
        double Y = alvoY - robotY;

        double Rad = Math.atan2(Y, X);
        double Ang = Math.toDegrees(Rad - robotH);

        setFinal(Ang);
    }
    public void mirarBlue(Follower follower) {
        double alvoX;
        double alvoY;
        double robotX = follower.pose().x();
        double robotY = follower.pose().y();
        double robotH = follower.pose().heading();

        robotX = (double) Math.round(robotX * 10) / 10;
        robotY = (double) Math.round(robotY * 10) / 10;
        robotH = (double) Math.round(robotH * 10) / 10;

        if (robotY > 70.75) {
            alvoX = 77;
            alvoY = 77.1;
            // n calibrei ainda, numeros de exemplo
        } else {
            alvoX = 77;
            alvoY = 77.1;
            // n calibrei ainda, numeros de exemplo
        }
        double X = alvoX - robotX;
        double Y = alvoY - robotY;

        double Rad = Math.atan2(Y, X);
        double Ang = Math.toDegrees(Rad - robotH);


        setFinal(Ang);
    }
}
