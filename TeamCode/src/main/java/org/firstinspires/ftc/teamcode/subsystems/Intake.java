package org.firstinspires.ftc.teamcode.subsystems;

import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.robotcore.external.Telemetry;

import dev.easyfamily.EasyStack.hardware.Motors.EasyMotor;
import dev.easyfamily.EasyStack.hardware.Motors.EasyMotorGroup;
import dev.easyfamily.EasyStack.hardware.Servo.EasyServo;


//commit
public class Intake{
    /**DcMotorEx INT1; //apagamos o dcmotorex e declaramos os easy motors
    DcMotorEx INT2;
     **/

    EasyMotor motorIntake1, motorIntake2;
    EasyMotorGroup Intake; //Declaramos o agrupamento desses motores.
    EasyServo feeder; //Igualmente declaramos servos da nossa lib, porém sem agrupamento, já que são subsistemas totalmente diferentes e independentes.
    EasyServo Ramp;
    public Intake(HardwareMap hardwareMap) {
        motorIntake1 = new EasyMotor(hardwareMap, "INT1").reverse(); //declaramos os motores individuais
        motorIntake2 = new EasyMotor(hardwareMap, "INT2");
        Intake = new EasyMotorGroup(motorIntake1, motorIntake2); //vi que estavam -1, então declaramos todos como reverso.
        Ramp = new EasyServo(hardwareMap, "ramp_servo")
                .addState("Cima", 0.15) //adicionamos estados abertos e fechados
                .addState("Baixo", 0.93);
        feeder = new EasyServo(hardwareMap, "INTtrava")
                .addState("Aberto", 0.51)
                .addState("Fechado", 0);
    }
    //retirei TODAS funções que utilizavam o gamepad. Sim, eu usava na decode mas descobri que é uma má prática.
    //colocamos funções com nomes literais (setters e getters) e sem entradas.
    public void setAllPower(double velfront, double veltransfer) {
        motorIntake1.setPower(velfront);
        motorIntake2.setPower(veltransfer);
    }
    public void setInPower(double vel) {motorIntake1.setPower(vel);}
    public void setBackPower(double vel) {motorIntake2.setPower(vel);}

    public void setFeederZero(double position) {
        feeder.setPosition(position);
    }

    public void setFeederOpen(boolean est) {
        feeder.setState(est ? "Aberto" : "Fechado");
    }
    public void setRampZero(double position) {
        Ramp.setPosition(position);
    }

    public void setRampUp(boolean est) {
        Ramp.setState(est ? "Cima" : "Baixo");
    }
    public double getAmp(){
        return Intake.getCurrentAmps();
    }
    public void getTelemetry(Telemetry telemetry){
        telemetry.addData("Intake amp", Intake.getCurrentAmps());
        telemetry.update();
    }
}