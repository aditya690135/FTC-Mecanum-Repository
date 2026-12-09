package org.firstinspires.ftc.teamcode.Teleops.Autos;
 
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import org.firstinspires.ftc.teamcode.Subsystems.Drivebase;

@Autonomous(name = "Forward")
public class forwardInfinite extends OpMode {

    private Drivebase drivebase = new Drivebase();

    @Override
    public void init() {
        drivebase.init(hardwareMap);
    }

    @Override
    public void loop() {
        drivebase.forward(0.5);
    }
}
