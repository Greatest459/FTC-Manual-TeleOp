package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.IMU;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.hardware.rev.RevHubOrientationOnRobot;
import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
import org.firstinspires.ftc.teamcode.DriveMotors;
import org.firstinspires.ftc.teamcode.ExtremitiesMotors;

@TeleOp
public class MainManual extends LinearOpMode {
    public DriveMotors driveMotors = new DriveMotors();
    public ExtremitiesMotors extremitiesMotors = new ExtremitiesMotors();

    boolean testVersion = false; // controls the controls for live testing

    @Override
    public void runOpMode() throws InterruptedException {

        driveMotors.init(hardwareMap);
        extremitiesMotors.init(hardwareMap);

        // Retrieve the IMU from the hardware map
        IMU imu = hardwareMap.get(IMU.class, "imu");
        IMU.Parameters parameters = new IMU.Parameters(new RevHubOrientationOnRobot( // IMPORTANT: EDIT THESE CONFIGS
                RevHubOrientationOnRobot.LogoFacingDirection.RIGHT,
                RevHubOrientationOnRobot.UsbFacingDirection.BACKWARD));
        imu.initialize(parameters);

        waitForStart();

        if (isStopRequested()) return;

        while (opModeIsActive()) {
            telemetry.addData("Test version is ", testVersion);

            if (gamepad1.dpad_left) { // edit control variation
                testVersion = !testVersion;
            }

            if (gamepad1.a) { // transfer control
                extremitiesMotors.setTransferSpeed(1);
            }

            if (testVersion) { // intake control
                extremitiesMotors.setIntakeSpeed(gamepad1.left_trigger);
            }
            else {
                extremitiesMotors.setIntakeSpeed(1);
            }

            if (testVersion) { // shooter control
                extremitiesMotors.setShooterSpeed(gamepad1.right_trigger);
            }
            else {
                if (gamepad1.right_trigger_pressed) {
                    extremitiesMotors.setShooterSpeed(1);
                }
                else if (gamepad1.b) {
                    extremitiesMotors.setShooterSpeed(0.75);
                }
            }

            double y = -gamepad1.left_stick_y; // Remember, Y stick value is reversed
            double x = gamepad1.left_stick_x;
            double rx = gamepad1.right_stick_x;

            // The equivalent button is start on Xbox-style controllers.
            if (gamepad1.options) {
                imu.resetYaw();
            }

            double botHeading = imu.getRobotYawPitchRollAngles().getYaw(AngleUnit.RADIANS);

            telemetry.addData("Botheading: ", botHeading);

            // Rotate the movement direction counter to the bot's rotation
                double rotX = x * Math.cos(-botHeading) - y * Math.sin(-botHeading);
                double rotY = x * Math.sin(-botHeading) + y * Math.cos(-botHeading);

                rotX = rotX * 1.1;  // Counteract imperfect strafing

                // Denominator is the largest motor power (absolute value) or 1
                // This ensures all the powers maintain the same ratio,
                // but only if at least one is out of the range [-1, 1]
                double frontLeftPower = (rotY + rotX + rx);
                double backLeftPower = (rotY - rotX + rx);
                double frontRightPower = (rotY - rotX - rx);
                double backRightPower = (rotY + rotX - rx);

                if (frontLeftPower > 1 || backLeftPower > 1 || frontRightPower > 1 || backRightPower > 1) {
                    double denominator = Math.max(Math.abs(rotY) + Math.abs(rotX) + Math.abs(rx), 1);
                    frontLeftPower = (rotY + rotX + rx) / denominator;
                    backLeftPower = (rotY - rotX + rx) / denominator;
                    frontRightPower = (rotY - rotX - rx) / denominator;
                    backRightPower = (rotY + rotX - rx) / denominator;
                }

                driveMotors.tl.setPower(frontLeftPower);
                driveMotors.bl.setPower(backLeftPower);
                driveMotors.tr.setPower(frontRightPower);
                driveMotors.br.setPower(backRightPower);

                telemetry.addData("fl ", frontLeftPower);
                telemetry.addData("bl ", frontLeftPower);
                telemetry.addData("fr ", frontLeftPower);
                telemetry.addData("br ", frontLeftPower);

        }
    }
}