package org.firstinspires.ftc.teamcode.Mechanisms;


import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.HardwareMap;

public class ExtremitiesMotors {

    //flywheel
    private DcMotor shooterOne;
    private DcMotor shooterTwo;

    private DcMotor intake;

    public void init(HardwareMap hwMap) { //you can set up different motors
        shooterOne = hwMap.get(DcMotor.class, "shooter 1");
        shooterOne.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);

        shooterTwo = hwMap.get(DcMotor.class, "shooter 2");
        shooterTwo.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);

        intake = hwMap.get(DcMotor.class, "intake");
        intake.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
    }

    public void setIntakeSpeed(double speed) {
        intake.setPower(speed);
    }

    public void setShooterSpeed(double speed) {
        shooterOne.setPower(speed);
        shooterTwo.setPower(speed);
    }
}
