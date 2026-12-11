package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.robotcontroller.internal.FtcRobotControllerActivity;

public class ExtremitiesMotors {

    //flywheel
    private DcMotor shooterOne;
    private DcMotor shooterTwo;
    private DcMotor transfer;
    private DcMotor intake;

    public void init(HardwareMap hwMap) { //you can set up different motors
        shooterOne = hwMap.get(DcMotor.class, "shooter1");
        shooterOne.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);

        shooterTwo = hwMap.get(DcMotor.class, "shooter2");
        shooterTwo.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        shooterTwo.setDirection(DcMotorSimple.Direction.REVERSE);

        transfer = hwMap.get(DcMotor.class, "transfer");
        transfer.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);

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

    public void setTransferSpeed(double speed) {
        transfer.setPower(speed);
    }
}
