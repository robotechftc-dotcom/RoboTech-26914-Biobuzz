package org.firstinspires.ftc.teamcode.opModes;

import com.pedropathing.follower.Follower;

import org.firstinspires.ftc.teamcode.subsystems.Robot;

import dev.easyfamily.EasyStack.gamepad.EasyGamepad;
import dev.easyfamily.EasyStack.opmode.EasyOpMode;

public class teleOPP extends EasyOpMode {

    public Follower follower;

    EasyGamepad driver;

    @Override
    public void initialize() {
        Robot.setAlliance(Robot.Alliance.RED);
        driver = new EasyGamepad(gamepad1);
    }

    @Override
    public void onUpdate() {
        driver.update();
        follower.update();
        double x = follower.pose().x();
        double y = follower.pose().y();
        double heading = follower.pose().heading();

        double distance = Robot.distanceToCell(x, y);
        follower.manual(driver.leftStickY(), driver.leftStickX(), driver.rightStickX());

    }
}
