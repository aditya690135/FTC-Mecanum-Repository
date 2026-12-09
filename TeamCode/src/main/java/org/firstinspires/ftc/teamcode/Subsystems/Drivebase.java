package org.firstinspires.ftc.teamcode.Subsystems;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.Gamepad;
import com.qualcomm.robotcore.hardware.HardwareMap;

public class Drivebase {

    private DcMotor FL, BL, FR, BR;

    final private double Deadband = 0.05;

    public void init(HardwareMap hardwareMap) {
        FL = hardwareMap.dcMotor.get("FL");
        BL = hardwareMap.dcMotor.get("BL");
        FR = hardwareMap.dcMotor.get("FR");
        BR = hardwareMap.dcMotor.get("BR");

        FR.setDirection(DcMotorSimple.Direction.REVERSE);
        BR.setDirection(DcMotorSimple.Direction.REVERSE);
        FL.setDirection(DcMotorSimple.Direction.FORWARD);
        BL.setDirection(DcMotorSimple.Direction.FORWARD);

        FL.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        BL.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        FR.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        BR.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
    }

    public void update(Gamepad gamepad1) {
        double gamepad1LeftY = -gamepad1.left_stick_y;
        double gamepad1LeftX = gamepad1.left_stick_x;
        double gamepad1RightX = gamepad1.right_stick_x;

        if (Math.abs(gamepad1LeftY) < Deadband) {
            gamepad1LeftY = 0;
        }
        if (Math.abs(gamepad1LeftX) < Deadband) {
            gamepad1LeftX = 0;
        }
        if (Math.abs(gamepad1RightX) < Deadband) {
            gamepad1RightX = 0;
        }

        move(gamepad1LeftY, gamepad1LeftX, gamepad1RightX);
    }


    //Easy setup for timer or encoder autos
    public void move(double y, double x, double rx) {
        double denominator = Math.max(Math.abs(y) + Math.abs(x) + Math.abs(rx), 1);
        double frontLeftPower = (y + x + rx) / denominator;
        double backLeftPower = (y - x + rx) / denominator;
        double frontRightPower = (y - x - rx) / denominator;
        double backRightPower = (y + x - rx) / denominator;

        FL.setPower(frontLeftPower);
        BL.setPower(backLeftPower);
        FR.setPower(frontRightPower);
        BR.setPower(backRightPower);
    }

    public void forward(double power) {
        move(power, 0, 0);
    }

    public void backward(double power) {
        move(-power, 0, 0);
    }

    public void strafe_right(double power) {
        move(0, power, 0);
    }

    public void strafe_left(double power) {
        move(0, -power, 0);
    }

    public void stop() {
        move(0, 0, 0);
    }
}
