package org.firstinspires.ftc.teamcode.subsystems;

import static org.firstinspires.ftc.teamcode.subsystems.Constantes.ShooterCostants.kD;
import static org.firstinspires.ftc.teamcode.subsystems.Constantes.ShooterCostants.kF;
import static org.firstinspires.ftc.teamcode.subsystems.Constantes.ShooterCostants.kI;
import static org.firstinspires.ftc.teamcode.subsystems.Constantes.ShooterCostants.kP;
import static org.firstinspires.ftc.teamcode.subsystems.Constantes.ShooterCostants.kS;
import static org.firstinspires.ftc.teamcode.subsystems.Constantes.ShooterCostants.kV;


import com.pedropathing.follower.Follower;
import com.qualcomm.robotcore.hardware.HardwareMap;

import dev.easyfamily.EasyStack.control.EasyPIDFCoefficients;
import dev.easyfamily.EasyStack.control.EasyPIDFController;
import dev.easyfamily.EasyStack.feedforward.EasyFFCoefficients;
import dev.easyfamily.EasyStack.feedforward.EasyFFController;
import dev.easyfamily.EasyStack.hardware.Motors.EasyMotor;
import dev.easyfamily.EasyStack.hardware.Motors.EasyMotorGroup;
import dev.easyfamily.EasyStack.hardware.Motors.EasyMotorType;
import dev.easyfamily.EasyStack.util.EasyInterpLUT;


public class Shooter {
    public EasyMotor shooter, shooter2;
    public EasyMotorGroup shooterGroup;

    public EasyPIDFController controller;
    public EasyPIDFCoefficients pidfCoefficients;
    public EasyFFCoefficients ffCoefficients;
    public EasyFFController ffController;
    private EasyInterpLUT shooterTable;

    public Shooter(HardwareMap hardwareMap) {
        ffCoefficients = new EasyFFCoefficients(kS, kV);
        pidfCoefficients = new EasyPIDFCoefficients(kP, kI, kD, kF);
        ffController = new EasyFFController(ffCoefficients);
        controller = new EasyPIDFController(pidfCoefficients);

        shooter = new EasyMotor(hardwareMap, "Shooter", EasyMotorType.GOBILDA_6000).reverse();
        shooter2 = new EasyMotor(hardwareMap, "Shooter2", EasyMotorType.GOBILDA_6000).reverse();

        shooterGroup = new EasyMotorGroup(shooter, shooter2)
                .setEncoderStrategy(EasyMotorGroup.EncoderStrategy.LEADER_ONLY)
                .reverse()
                .setEncoderReversed(false) //talvez o pid esteja invertido: target rpm 3500 e o rpm sendo negativo. Resultado: rpm indo ao infinito. EncoderReverse inverte a leitura de - para +.
                .setLeaderMotor(0)
                .setVelocityPIDF(pidfCoefficients)
                .setVelocityFF(ffController)
                .stopAndResetEncoder();
        interplut();
    }
    public double atirarBlue(Follower follower) {
        double alvoX;
        double alvoY;
        double robotX = follower.pose().x();
        double robotY = follower.pose().y();
        if (robotY > 70.75) {
            alvoX = 77;
            alvoY = 77.1;
        } else {
            alvoX = 77;
            alvoY = 77.1;
        }

        double deltaX = alvoX - robotX;
        double deltaY = alvoY - robotY;
        double distanciaAteAlvo = Math.hypot(deltaX, deltaY);
        return distanciaAteAlvo;
    }
    public double atirarRed(Follower follower) {
        double alvoX;
        double alvoY;
        double robotX = follower.pose().x();
        double robotY = follower.pose().y();
        if (robotY > 70.75) {
            alvoX = 50.7;
            alvoY = 77.1;
        } else {
            alvoX = 50.7;
            alvoY = 48;
        }

        double deltaX = alvoX - robotX;
        double deltaY = alvoY - robotY;
        double distanciaAteAlvo = Math.hypot(deltaX, deltaY);
        return distanciaAteAlvo;
    }
    public void interplut(){
        shooterTable = new EasyInterpLUT();
        shooterTable.add(0, 0);
        shooterTable.add(0, 0);
        shooterTable.add(0, 0);
        shooterTable.createLUT();
    }
    private double distanciaParaRPM(double distancia) {
        return shooterTable.get(distancia);
    }

    public double getRPMRed(Follower follower) {
        return distanciaParaRPM(atirarRed(follower));
    }

    public double getRPMBlue(Follower follower) {
        return distanciaParaRPM(atirarBlue(follower));
    }
    public void setRPM(double rpm) { shooterGroup.setRPM(rpm); }
    //public double getRPM() { return shooterGroup.getRPM(); }
    public double getRPM() { return shooterGroup.getRPM(); }
    //public double getPower() { return shooterGroup.getPower(); }
    public double getPower() { return shooterGroup.getPower(); }
}


//por fim terminamos. mas recomendo fortemente implementar outras funções se necessário aqui.



/**
 * Por fim, lembrem-se uma coisa importante que fiquei sabendo: PID SEMPRE DEVE SER TUNADO INDIVIDUALMENTE,
 * INDEPENDENTE DO SISTEMA, TUNEM. Cada sistema tem um valor único para cada pid. Pesquisem como tunar um pid e um feedforward, qualquer
 * dúvida. me mandem mensagem.
 * **/