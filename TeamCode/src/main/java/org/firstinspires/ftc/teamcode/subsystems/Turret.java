package org.firstinspires.ftc.teamcode.subsystems;

import com.pedropathing.math.Pose;
import com.qualcomm.robotcore.hardware.HardwareMap;

import dev.easyfamily.EasyStack.hardware.Servo.EasyServo;
import dev.easyfamily.EasyStack.hardware.Servo.EasyServoGroup;
import org.firstinspires.ftc.teamcode.utils.Point;

public class Turret {

    public EasyServo lft;
    public EasyServo rght;
    EasyServoGroup tureti;

    public final double ppdRight = 0.25 / 90.0;
    public final double ppdLeft = 0.27 / 90.0;

    public Turret(HardwareMap hardwareMap) {
        lft = new EasyServo(hardwareMap, "rght", 360.0);
        rght = new EasyServo(hardwareMap, "lft", 360.0);
        tureti = new EasyServoGroup(lft, rght);
    }
    public void INIT() {
        tureti.setPosition(0.5);
    }
    public void configurePosition(double position) {
        tureti.setPosition(position);
    }

    public double normalizeAngle(double angle) {
        if (angle > 180) angle -= 360;
        if (angle < -180) angle += 360;
        return angle;
    }

    public double angleToPosition(double angle) {
        angle = normalizeAngle(angle);

        // Esquerda: -180 até -90
        if (angle < -90) {
            return 0.23 * (angle + 180) / 90.0;
        }

        // Esquerda: -90 até 0
        if (angle < 0) {
            return 0.50 + (0.27 / 90.0) * angle;
        }
        //direita: 0 até 90
        if (angle <= 90) {
            return 0.50 + (0.25 / 90.0) * angle;
        }
        //direita: 90 até 180
        return  0.75 + (0.25 / 90.0) * angle;

    }

    //Envia a posição aos servos
    public void setPos(double angle) {
        double position = angleToPosition(angle);
        tureti.setPosition(position);
    }


    public void setFinal(double angle) {
        setPos(angle);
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
