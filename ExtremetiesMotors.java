package org.firstinspires.ftc.teamcode.mechanisms;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.HardwareMap;

public class ExtremetiesMotors {

    private DcMotor intake;
//    private DcMotor shooter;

    public void init(HardwareMap hwMap) {
//        intake = hwMap.get(DcMotor.class, "intake");
//        shooter = hwMap.get(DcMotor.class, "shooter");

//        intake.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
//        shooter.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
    }

    public void spinIntake(float rightTrigger) {
        intake.setPower(rightTrigger);
    }

//    public void spinShooter(float leftTrigger) {
//        intake.setPower(leftTrigger);
//    }
}

//leftT >= 0.7