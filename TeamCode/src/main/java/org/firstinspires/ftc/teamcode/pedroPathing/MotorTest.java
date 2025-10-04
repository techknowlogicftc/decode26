package org.firstinspires.ftc.teamcode.pedroPathing;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorSimple;

/**
 * Simple motor test to identify correct motor directions
 * Use this to test each motor individually and find the correct configuration
 */
@TeleOp(name = "Motor Test", group = "Test")
public class MotorTest extends OpMode {
    
    private DcMotor leftFront, leftRear, rightFront, rightRear;
    
    @Override
    public void init() {
        // Initialize motors
        leftFront = hardwareMap.get(DcMotor.class, "leftfront");
        leftRear = hardwareMap.get(DcMotor.class, "leftrear");
        rightFront = hardwareMap.get(DcMotor.class, "rightfront");
        rightRear = hardwareMap.get(DcMotor.class, "rightrear");
        
        // Set motor directions (fixed to match Constants.java)
        leftFront.setDirection(DcMotorSimple.Direction.REVERSE);  // Fixed: was FORWARD
        leftRear.setDirection(DcMotorSimple.Direction.REVERSE);   // Fixed: was FORWARD
        rightFront.setDirection(DcMotorSimple.Direction.FORWARD); // Fixed: was REVERSE
        rightRear.setDirection(DcMotorSimple.Direction.FORWARD);  // Fixed: was REVERSE
        
        // Set motor modes
        leftFront.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        leftRear.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        rightFront.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        rightRear.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        
        telemetry.addData("Status", "Motor Test Initialized");
        telemetry.addData("Instructions", "Use gamepad buttons to test individual motors");
        telemetry.addData("A", "Left Front Motor");
        telemetry.addData("B", "Left Rear Motor");
        telemetry.addData("X", "Right Front Motor");
        telemetry.addData("Y", "Right Rear Motor");
        telemetry.addData("Left Bumper", "All Motors Forward");
        telemetry.addData("Right Bumper", "All Motors Backward");
        telemetry.addData("Back", "Stop All Motors");
        telemetry.update();
    }
    
    @Override
    public void loop() {
        // Test individual motors
        if (gamepad1.a) {
            leftFront.setPower(0.3);
            telemetry.addData("Testing", "Left Front Motor - Should rotate FORWARD");
        } else {
            leftFront.setPower(0);
        }
        
        if (gamepad1.b) {
            leftRear.setPower(0.3);
            telemetry.addData("Testing", "Left Rear Motor - Should rotate FORWARD");
        } else {
            leftRear.setPower(0);
        }
        
        if (gamepad1.x) {
            rightFront.setPower(0.3);
            telemetry.addData("Testing", "Right Front Motor - Should rotate FORWARD");
        } else {
            rightFront.setPower(0);
        }
        
        if (gamepad1.y) {
            rightRear.setPower(0.3);
            telemetry.addData("Testing", "Right Rear Motor - Should rotate FORWARD");
        } else {
            rightRear.setPower(0);
        }
        
        // Test all motors together
        if (gamepad1.left_bumper) {
            leftFront.setPower(0.3);
            leftRear.setPower(0.3);
            rightFront.setPower(0.3);
            rightRear.setPower(0.3);
            telemetry.addData("Testing", "All Motors Forward - Robot should move FORWARD");
        }
        
        if (gamepad1.right_bumper) {
            leftFront.setPower(-0.3);
            leftRear.setPower(-0.3);
            rightFront.setPower(-0.3);
            rightRear.setPower(-0.3);
            telemetry.addData("Testing", "All Motors Backward - Robot should move BACKWARD");
        }
        
        // Stop all motors
        if (gamepad1.back) {
            leftFront.setPower(0);
            leftRear.setPower(0);
            rightFront.setPower(0);
            rightRear.setPower(0);
            telemetry.addData("Status", "All Motors Stopped");
        }
        
        // Display current motor powers
        telemetry.addData("Left Front Power", leftFront.getPower());
        telemetry.addData("Left Rear Power", leftRear.getPower());
        telemetry.addData("Right Front Power", rightFront.getPower());
        telemetry.addData("Right Rear Power", rightRear.getPower());
        
        telemetry.update();
    }
}
