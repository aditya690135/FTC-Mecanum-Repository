package org.firstinspires.ftc.teamcode.TeleOps.configuringTeleOps;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.Servo;

@TeleOp
public class servoTester extends OpMode {
    private Servo CH0, CH1, CH2, CH3, CH4, CH5, EH0, EH1, EH2, EH3, EH4, EH5;


    public void init() {

        //CH = Control Hub   &   EH = Expansion Hub
        CH0 = hardwareMap.get(Servo.class, "CH0");
        CH1 = hardwareMap.get(Servo.class, "CH1");
        CH2 = hardwareMap.get(Servo.class, "CH2");
        CH3 = hardwareMap.get(Servo.class, "CH3");
        CH4 = hardwareMap.get(Servo.class, "CH4");
        CH5 = hardwareMap.get(Servo.class, "CH5");
        EH0 = hardwareMap.get(Servo.class, "EH0");
        EH1 = hardwareMap.get(Servo.class, "EH1");
        EH2 = hardwareMap.get(Servo.class, "EH2");
        EH3 = hardwareMap.get(Servo.class, "EH3");
        EH4 = hardwareMap.get(Servo.class, "EH4");
        EH5 = hardwareMap.get(Servo.class, "EH5");

    }

    @Override
    public void loop() {
        //Control Hub Motors
        if (gamepad1.a) {
            CH0.setPosition(0.7);
        } else {
            CH0.setPosition(0.5);
        }

        if (gamepad1.b) {
            CH1.setPosition(0.7);
        } else {
            CH1.setPosition(0.5);
        }

        if (gamepad1.x) {
            CH2.setPosition(0.7);
        } else {
            CH2.setPosition(0.5);
        }

        if (gamepad1.y) {
            CH3.setPosition(0.7);
        } else {
            CH3.setPosition(0.5);
        }

        if (gamepad2.a) {
            CH4.setPosition(0.7);
        } else {
            CH4.setPosition(0.5);
        }

        if (gamepad2.b) {
            CH5.setPosition(0.7);
        } else {
            CH5.setPosition(0.5);
        }

        //Expansion Hub Motors
        if (gamepad1.dpad_up) {
            EH0.setPosition(0.7);
        } else {
            EH0.setPosition(0);
        }

        if (gamepad1.dpad_down) {
            EH1.setPosition(0.7);
        } else {
            EH1.setPosition(0.5);
        }

        if (gamepad1.dpad_left) {
            EH2.setPosition(0.7);
        } else {
            EH2.setPosition(0.5);
        }

        if (gamepad1.dpad_right) {
            EH3.setPosition(0.7);
        } else {
            EH3.setPosition(0.5);
        }

        if (gamepad2.x) {
            EH4.setPosition(0.7);
        } else {
            EH4.setPosition(0.5);
        }

        if (gamepad2.y) {
            EH5.setPosition(0.7);
        } else {
            EH5.setPosition(0.5);
        }
    }
}