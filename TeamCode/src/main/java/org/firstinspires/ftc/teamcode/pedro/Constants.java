package org.firstinspires.ftc.teamcode.pedro;

import com.pedropathing.algorithm.Foresight;
import com.pedropathing.algorithm.ForesightConfig;
import com.pedropathing.controllers.Controller;
import com.pedropathing.follower.Follower;
import com.pedropathing.math.Matrix;
import com.pedropathing.math.Vector2D;
import com.pedropathing.revhub.drivetrains.CoaxialPod;
import com.pedropathing.revhub.drivetrains.CoaxialPodConfig;
import com.pedropathing.revhub.drivetrains.Mecanum;
import com.pedropathing.revhub.drivetrains.MecanumConfig;
import com.pedropathing.revhub.localizers.PinpointConfig;
import com.pedropathing.revhub.localizers.PinpointLocalizer;
import com.qualcomm.hardware.gobilda.GoBildaPinpointDriver;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;

public class Constants {

    public static double kPLF = 0.2;
    public static double kILF = 0;
    public static double kDLF = 0.0008;

    public static double kPLB = 0.2;
    public static double kILB = 0;
    public static double kDLB = 0.0008;

    public static double kPRF = 0.2;
    public static double kIRF = 0;
    public static double kDRF = 0.0008;

    public static double kPRB = 0.2;
    public static double kIRB = 0;
    public static double kDRB = 0.0008;

    public static double kV = 0.063;
    public static double offsetPod = 4.866;
    public static MecanumConfig drivetrainConfig = new MecanumConfig(c -> {
        c.frontLeftName.set("m1");
        c.frontRightName.set("m2");
        c.backLeftName.set("m0");
        c.backRightName.set("m3");
        c.frontLeftDirection.set(DcMotorSimple.Direction.REVERSE);
        c.frontRightDirection.set(DcMotorSimple.Direction.FORWARD);
        c.backLeftDirection.set(DcMotorSimple.Direction.REVERSE);
        c.backRightDirection.set(DcMotorSimple.Direction.FORWARD);
    });

    // CONFIGURAÇÃO DO PINPOINT eba
    public static PinpointConfig localizerConfig = new PinpointConfig(c -> {
        c.name.set("pinpoint");
        c.podType.set(GoBildaPinpointDriver.GoBildaOdometryPods.goBILDA_4_BAR_POD);
        c.xPodOffset.set(-5.2201422743909935);
        c.yPodOffset.set(5.626140804741326);
        c.xPodDirection.set(GoBildaPinpointDriver.EncoderDirection.FORWARD);
        c.yPodDirection.set(GoBildaPinpointDriver.EncoderDirection.FORWARD);
        c.globalDistanceUnit.set(DistanceUnit.INCH);
        c.offsetUnits.set(DistanceUnit.INCH);
    });
    // CONFIGURAÇÃO DO FORESIGHT
    public static ForesightConfig foresightConfig = new ForesightConfig(
            c -> {
                Controller primaryTranslationalForward = Controller.proportional(0.4336197353636083);
                Controller secondaryTranslationalForward = Controller.proportional(0.16021090568413215);
                Controller primaryTranslationalLateral = Controller.proportional(0.7796492582569704);
                Controller secondaryTranslationalLateral = Controller.proportional(0.28805956831409024);

                c.forwardTranslational.set(Controller.piecewise(secondaryTranslationalForward).put(2.5, primaryTranslationalForward));
                c.strafeTranslational.set(Controller.piecewise(secondaryTranslationalLateral).put(2.5, primaryTranslationalLateral));

                c.coast.set(Controller.proportionalFeedforward(0.013371635693041862));
                c.brake.set(Controller.proportionalFeedforward(0.011365890339085583));

                c.headingFeedback.set(Controller.proportional(6.172687242187508));
                c.headingBrakeCoefficients.set(Vector2D.cartesian(0.053625381654342705, 0.0064827001041327294));

                c.linearBrakeCoefficients.set(Matrix.diag(0.10561328183303502, 0.0793520799091049));
                c.quadraticBrakeCoefficients.set(Matrix.diag(0.001728103136848248, 0.001851278423547696));

                c.maxAchievableForwardVelocity.set(74.09907269669482);
                c.maxAchievableStrafeVelocity.set(62.56135784644259);
                c.naturalForwardDeceleration.set(36.84054423412826);
                c.naturalStrafeDeceleration.set(76.86942747054341);
            }
    );

    // CRIAÇÃO DO FOLLOWER
    public static Follower create(HardwareMap h) {
        return new Follower(
                new PinpointLocalizer(h, localizerConfig),
                new Mecanum(h, drivetrainConfig),
                new Foresight(foresightConfig)
        );
    }
}