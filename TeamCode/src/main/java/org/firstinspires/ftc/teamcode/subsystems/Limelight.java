package org.firstinspires.ftc.teamcode.subsystems;

import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;

import dev.easyfamily.EasyStack.Camera.EasyLimelight;
import dev.easyfamily.EasyStack.hardware.Servo.EasyServo;

public class Limelight {
    public EasyLimelight lime;
    public EasyServo limelight_servo;

    public Limelight(HardwareMap hardwareMap) {
        limelight_servo = new EasyServo(hardwareMap, "limelight_servo")
                .addState("Hive", 0.74)
                .addState("Tracking", 0);

        lime = new EasyLimelight(hardwareMap, "limelight")
                .setMount(10, 10, DistanceUnit.INCH)
                .setPipeline(1);
        lime.start();
    }
    public void update() {lime.update();}

    public void setLimelightPosition(double position) {
        limelight_servo.setPosition(position);
    }

    public boolean HasTag(String Alliance) {
        if(Alliance == "Red") {
            for (int i = 30; i < 38; ) {
                i++;
                if (lime.hasTag(i)) {
                    return true;
                }
            }
            return false;
        } else if(Alliance == "Blue") {
            for(int i = 38; i<46;) {
                i++;
                if(lime.hasTag(i)) {
                    return true;
                }
            }
            return false;
        }
    }
}
