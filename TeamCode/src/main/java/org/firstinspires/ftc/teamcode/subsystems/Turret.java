package org.firstinspires.ftc.teamcode.subsystems;

import com.pedropathing.math.Pose;
import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.teamcode.pedro.Constants;

import dev.easyfamily.EasyStack.hardware.Servo.EasyServo;
import dev.easyfamily.EasyStack.hardware.Servo.EasyServoGroup;
import org.firstinspires.ftc.teamcode.utils.Point;

public class Turret {

    public EasyServo lft;
    public EasyServo rght;
    EasyServoGroup tureti;

    public final double ppd = (0.8 - 0.5) / (90 - 0);

    public Turret(HardwareMap hardwareMap) {
        lft = new EasyServo(hardwareMap, "rght", 360.0);
        rght = new EasyServo(hardwareMap, "lft", 360.0);
        tureti = new EasyServoGroup(lft, rght);
    }
    public void INIT() {
        tureti.setPosition(0.5);
    }
    public void setPos(double a) {
        tureti.setPosition(0.5);}
    public void setFinal(double a) {
        a = normalizeAngle(a);
        setPos(0.5 + ppd * a);
    }
    public double normalizeAngle(double angle) {
        if (angle > 180) angle -= 360;
        if (angle < -180) angle += 360;
        return angle;
    }

    public void mirar(Pose robotNow, Point alvo) {
        double robotX = robotNow.x();
        double robotY = robotNow.y();
        double robotH = robotNow.heading();

        double X = alvo.x() - robotX;
        double Y = alvo.y() - robotY;

        double Rad = Math.atan2(Y, X);
        double Ang = Math.toDegrees(Rad - robotH);

        setFinal(-Ang);
    }
}
