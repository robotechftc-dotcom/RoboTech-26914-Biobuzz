package org.firstinspires.ftc.teamcode.subsystems;

import static org.firstinspires.ftc.teamcode.subsystems.Constantes.ShooterCostants.kD;
import static org.firstinspires.ftc.teamcode.subsystems.Constantes.ShooterCostants.kF;
import static org.firstinspires.ftc.teamcode.subsystems.Constantes.ShooterCostants.kI;
import static org.firstinspires.ftc.teamcode.subsystems.Constantes.ShooterCostants.kP;
import static org.firstinspires.ftc.teamcode.subsystems.Constantes.ShooterCostants.kS;
import static org.firstinspires.ftc.teamcode.subsystems.Constantes.ShooterCostants.kV;


import com.pedropathing.follower.Follower;
import com.pedropathing.math.Pose;
import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.teamcode.utils.Point;

import dev.easyfamily.EasyStack.control.EasyPIDFCoefficients;
import dev.easyfamily.EasyStack.control.EasyPIDFController;
import dev.easyfamily.EasyStack.feedforward.EasyFFCoefficients;
import dev.easyfamily.EasyStack.feedforward.EasyFFController;
import dev.easyfamily.EasyStack.hardware.Motors.EasyMotor;
import dev.easyfamily.EasyStack.hardware.Motors.EasyMotorGroup;
import dev.easyfamily.EasyStack.hardware.Motors.EasyMotorType;
import dev.easyfamily.EasyStack.hardware.Servo.EasyServo;
import dev.easyfamily.EasyStack.util.EasyInterpLUT;


public class Shooter {
    public EasyMotor shooter_UP, shooter2_DOWN;
    public EasyMotorGroup shooterGroup;
    public EasyServo hood_servo;

    public EasyPIDFController controller;
    public EasyPIDFCoefficients pidfCoefficients;
    public EasyFFCoefficients ffCoefficients;
    public EasyFFController ffController;
    private EasyInterpLUT shooterTable;
    private EasyInterpLUT Hood_Table;

    public Shooter(HardwareMap hardwareMap) {
        ffCoefficients = new EasyFFCoefficients(kS, kV);
        pidfCoefficients = new EasyPIDFCoefficients(kP, kI, kD, kF);
        ffController = new EasyFFController(ffCoefficients);
        controller = new EasyPIDFController(pidfCoefficients);

        shooter_UP = new EasyMotor(hardwareMap, "Shooter", EasyMotorType.GOBILDA_6000).reverse();
        shooter2_DOWN = new EasyMotor(hardwareMap, "Shooter2", EasyMotorType.GOBILDA_6000).reverse();
        hood_servo = new EasyServo(hardwareMap, "ang");
        Hood_Table = new EasyInterpLUT();
        shooterTable = new EasyInterpLUT();

        shooterGroup = new EasyMotorGroup(shooter_UP, shooter2_DOWN)
                .setEncoderStrategy(EasyMotorGroup.EncoderStrategy.LEADER_ONLY)
                .reverse()
                .setEncoderReversed(false) //talvez o pid esteja invertido: target rpm 3500 e o rpm sendo negativo. Resultado: rpm indo ao infinito. EncoderReverse inverte a leitura de - para +.
                .setLeaderMotor(1)
                .setVelocityPIDF(pidfCoefficients)
                .setVelocityFF(ffController)
                .stopAndResetEncoder();
    }

    public void createLUT() {
        Hood_Lut(); RPM_Lut();
    }

    private void Hood_Lut(){
        Hood_Table.add(90.0, 0);
        Hood_Table.add(80.0, 0);
        Hood_Table.add(70.0, 0);
        Hood_Table.add(60.0, 0);
        Hood_Table.add(55.0, 0);
        Hood_Table.add(50.0, 0.15);
        Hood_Table.add(45.0, 0.3);
        Hood_Table.add(40.0, 0.45);
        Hood_Table.add(35.0, 0.5);
        Hood_Table.add(30.0, 0.65);
        Hood_Table.createLUT();

    }
    private void RPM_Lut(){
        shooterTable.add(90.0, 3950);
        shooterTable.add(80.0, 3850);
        shooterTable.add(70.0, 3700);
        shooterTable.add(60.0, 3375);
        shooterTable.add(55.0, 3350);
        shooterTable.add(50.0, 3350);
        shooterTable.add(45.0, 3300);
        shooterTable.add(40.0, 3230);
        shooterTable.add(35.0, 3220);
        shooterTable.add(30.0, 3220);
        shooterTable.createLUT();
    }
    public void shoot(double distance) {
        setRPM(shooterTable.get(distance));
        configurePos(Hood_Table.get(distance));
    }

    public void configurePos(double position) {
        hood_servo.setPosition(position);
    }

    public void setRPM(double rpm) { shooterGroup.setRPM(rpm); }
    //public double getRPM() { return shooterGroup.getRPM(); }
    public double getRPM() { return shooterGroup.getRPM(); }
    //public double getPower() { return shooterGroup.getPower(); }
    public double getPower() { return shooterGroup.getPower(); }

    public double getTargetRPM() {
        return shooterGroup.getTargetRPM();
    }
}


//por fim terminamos. mas recomendo fortemente implementar outras funções se necessário aqui.



/**
 * Por fim, lembrem-se uma coisa importante que fiquei sabendo: PID SEMPRE DEVE SER TUNADO INDIVIDUALMENTE,
 * INDEPENDENTE DO SISTEMA, TUNEM. Cada sistema tem um valor único para cada pid. Pesquisem como tunar um pid e um feedforward, qualquer
 * dúvida. me mandem mensagem.
 * **/