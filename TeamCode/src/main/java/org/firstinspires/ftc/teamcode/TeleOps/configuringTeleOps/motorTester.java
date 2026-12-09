package org.firstinspires.ftc.teamcode.TeleOps.configuringTeleOps;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
@TeleOp
public class motorTester extends OpMode {
    private DcMotor CH0, CH1, CH2, CH3, EH0, EH1, EH2, EH3;


    public void init() {

        //CH = Control Hub   &   EH = Expansion Hub
        CH0 = hardwareMap.get(DcMotor.class, "CH0");
        CH1 = hardwareMap.get(DcMotor.class, "CH1");
        CH2 = hardwareMap.get(DcMotor.class, "CH2");
        CH3 = hardwareMap.get(DcMotor.class, "CH3");
        EH0 = hardwareMap.get(DcMotor.class, "EH0");
        EH1 = hardwareMap.get(DcMotor.class, "EH1");
        EH2 = hardwareMap.get(DcMotor.class, "EH2");
        EH3 = hardwareMap.get(DcMotor.class, "EH3");

    }

    @Override
    public void loop() {
        //Control Hub Motors
        if (gamepad1.a) {
            CH0.setPower(1);
        } else {
            CH0.setPower(0);
        }

        if (gamepad1.b) {
            CH1.setPower(1);
        } else {
            CH1.setPower(0);
        }

        if (gamepad1.x) {
            CH2.setPower(1);
        } else {
            CH2.setPower(0);
        }

        if (gamepad1.y) {
            CH3.setPower(1);
        } else {
            CH3.setPower(0);
        }

        //Expansion Hub Motors
        if (gamepad1.dpad_up) {
            EH0.setPower(1);
        } else {
            EH0.setPower(0);
        }

        if (gamepad1.dpad_down) {
            EH1.setPower(1);
        } else {
            EH1.setPower(0);
        }

        if (gamepad1.dpad_left) {
            EH2.setPower(1);
        } else {
            EH2.setPower(0);
        }

        if (gamepad1.dpad_right) {
            EH3.setPower(1);
        } else {
            EH3.setPower(0);
        }
    }
}