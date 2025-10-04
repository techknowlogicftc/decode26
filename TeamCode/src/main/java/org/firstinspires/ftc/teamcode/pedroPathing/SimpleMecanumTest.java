package org.firstinspires.ftc.teamcode.pedroPathing;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorSimple;

/**
 * Simple mecanum drive test without PedroPathing
 * This will help isolate if the issue is with PedroPathing or the basic motor setup
 */
@TeleOp(name = "Simple Mecanum Test", group = "Test")
public class SimpleMecanumTest extends OpMode {
    
    private DcMotor leftFront, leftRear, rightFront, rightRear;
    
    @Override
    public void init() {
        // Initialize motors
        leftFront = hardwareMap.get(DcMotor.class, "leftfront");
        leftRear = hardwareMap.get(DcMotor.class, "leftrear");
        rightFront = hardwareMap.get(DcMotor.class, "rightfront");
        rightRear = hardwareMap.get(DcMotor.class, "rightrear");
        
        // Set motor directions (same as working MotorTest)
        leftFront.setDirection(DcMotorSimple.Direction.REVERSE);
        leftRear.setDirection(DcMotorSimple.Direction.REVERSE);
        rightFront.setDirection(DcMotorSimple.Direction.FORWARD);
        rightRear.setDirection(DcMotorSimple.Direction.FORWARD);
        
        // Set motor modes - use RUN_WITHOUT_ENCODER to avoid encoder conflicts
        leftFront.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        leftRear.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        rightFront.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        rightRear.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        
        // Set zero power behavior
        leftFront.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        leftRear.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        rightFront.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        rightRear.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        
        telemetry.addData("Status", "Simple Mecanum Test Initialized");
        telemetry.addData("Instructions", "Use left stick for movement, right stick for rotation");
        telemetry.update();
    }
    
    @Override
    public void loop() {
        // Get gamepad inputs
        double forward = -gamepad1.left_stick_y;  // Forward/backward
        double strafe = -gamepad1.left_stick_x;   // Left/right strafe
        double rotate = -gamepad1.right_stick_x;  // Rotation
        
        // Calculate mecanum wheel powers
        double leftFrontPower = forward + strafe + rotate;
        double leftRearPower = forward - strafe + rotate;
        double rightFrontPower = forward - strafe - rotate;
        double rightRearPower = forward + strafe - rotate;
        
        // Normalize powers to prevent motor from exceeding 1.0
        double maxPower = Math.max(Math.max(Math.abs(leftFrontPower), Math.abs(leftRearPower)),
                                  Math.max(Math.abs(rightFrontPower), Math.abs(rightRearPower)));
        
        if (maxPower > 1.0) {
            leftFrontPower /= maxPower;
            leftRearPower /= maxPower;
            rightFrontPower /= maxPower;
            rightRearPower /= maxPower;
        }
        
        // Apply powers to motors
        leftFront.setPower(leftFrontPower);
        leftRear.setPower(leftRearPower);
        rightFront.setPower(rightFrontPower);
        rightRear.setPower(rightRearPower);
        
        // Display telemetry
        telemetry.addData("Forward", forward);
        telemetry.addData("Strafe", strafe);
        telemetry.addData("Rotate", rotate);
        telemetry.addData("Left Front Power", leftFrontPower);
        telemetry.addData("Left Rear Power", leftRearPower);
        telemetry.addData("Right Front Power", rightFrontPower);
        telemetry.addData("Right Rear Power", rightRearPower);
        telemetry.update();
    }
}
