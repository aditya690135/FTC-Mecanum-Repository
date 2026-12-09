package org.firstinspires.ftc.teamcode.TeleOps.compTeleOps;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import org.firstinspires.ftc.teamcode.Subsystems.Drivebase;

@TeleOp(name = "Main TeleOp")
public class mainTeleOp extends OpMode {

    private Drivebase drivebase = new Drivebase();

    @Override
    public void init() {
        drivebase.init(hardwareMap);
    }

    @Override
    public void loop() {
        drivebase.update(gamepad1);
    }
}
