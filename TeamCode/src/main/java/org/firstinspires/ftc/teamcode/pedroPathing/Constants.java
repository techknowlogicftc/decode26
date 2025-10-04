package org.firstinspires.ftc.teamcode.pedroPathing;

import com.pedropathing.follower.Follower;
import com.pedropathing.follower.FollowerConstants;
import com.pedropathing.ftc.FollowerBuilder;
import com.pedropathing.ftc.drivetrains.MecanumConstants;
import com.pedropathing.ftc.localization.Encoder;
import com.pedropathing.ftc.localization.constants.DriveEncoderConstants;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.pedropathing.paths.PathConstraints;

public class Constants {
    public static FollowerConstants followerConstants = new FollowerConstants()
            .mass(5.5)   // leave as tuned or retune later
            .forwardZeroPowerAcceleration(-49.22)
            .lateralZeroPowerAcceleration(-59.87);

    public static MecanumConstants driveConstants = new MecanumConstants()
            .maxPower(1)
            .xVelocity(60.68)   // retune with Pedro's tuning routine
            .yVelocity(51.10)   // retune with Pedro's tuning routine
            // Use correct hardware motor names (same as MotorTest)
            .rightFrontMotorName("rightfront")
            .rightRearMotorName("rightrear")
            .leftRearMotorName("leftrear")
            .leftFrontMotorName("leftfront")
            // Fixed: All motors were rotating in opposite direction
            .leftFrontMotorDirection(DcMotorSimple.Direction.REVERSE)  // Was FORWARD
            .leftRearMotorDirection(DcMotorSimple.Direction.REVERSE)   // Was FORWARD
            .rightFrontMotorDirection(DcMotorSimple.Direction.FORWARD) // Was REVERSE
            .rightRearMotorDirection(DcMotorSimple.Direction.FORWARD) // Was REVERSE
            .useBrakeModeInTeleOp(true);  // Use brake mode for smoother control

    public static DriveEncoderConstants encoderConstants = new DriveEncoderConstants()
            // Use correct hardware motor names (same as MotorTest)
            .leftFrontMotorName("leftfront")
            .leftRearMotorName("leftrear")
            .rightRearMotorName("rightrear")
            .rightFrontMotorName("rightfront")
            // Fixed: All encoders were rotating in opposite direction (same as driveConstants)
            .leftFrontEncoderDirection(Encoder.REVERSE)  // Was FORWARD
            .leftRearEncoderDirection(Encoder.REVERSE)   // Was FORWARD
            .rightFrontEncoderDirection(Encoder.FORWARD)  // Was REVERSE
            .rightRearEncoderDirection(Encoder.FORWARD);  // Was REVERSE

    public static PathConstraints pathConstraints =
            new PathConstraints(0.99, 100, 1, 1);

    public static Follower createFollower(HardwareMap hardwareMap) {
        return new FollowerBuilder(followerConstants, hardwareMap)
                .mecanumDrivetrain(driveConstants)
                .driveEncoderLocalizer(encoderConstants)
                .pathConstraints(pathConstraints)
                .build();
    }
}