package dev.errin.revRobotics.DSDcodeExample;
//TODO: change package name

import com.qualcomm.robotcore.eventloop.opmode.Disabled;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.Servo;
import com.qualcomm.robotcore.hardware.CRServo;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;

@TeleOp(name = "Template_OpMode")
@Disabled
public class DSDCodeExample extends LinearOpMode {

  private DcMotor drive_left;
  private DcMotor motor_launcher;
  private DcMotor drive_right;
  private DcMotor motor_collector;
  private CRServo servo_pollenFeeder;

  /**
   * This sample contains the basics needed to test your hardware, and drive the robot.
   * Anything that should be changed is marked with a TODO comment, which is highlighted in most IDEs
   */
  @Override
  public void runOpMode() {
    drive_left = hardwareMap.get(DcMotor.class, "motor_left");
    drive_right = hardwareMap.get(DcMotor.class, "motor_right");
    motor_collector = hardwareMap.get(DcMotor.class, "motor_collector");
    motor_launcher = hardwareMap.get(DcMotor.class, "motor_launcher");
    servo_pollenFeeder = hardwareMap.get(CRServo.class, "servo_pollen");

    drive_left.setDirection(DcMotor.Direction.REVERSE); // fix L drive motor turning wrong way.

    waitForStart();
    // waitForStart pauses code until the driver presses Play, anything before this runs when "init" is pressed.

    if (opModeIsActive()) {
      while (opModeIsActive()) {
        //TODO comment out when control guide not needed.
        listControls();

        //control functions, each physical action is separated for simplicity.
        launch();
        shoot();
        collect();
        splitStickArcadeDrive();

        telemetry.update();
        // telemetry.update() refreshes screen to show the newest data on driver hub.
      }
    }
  }

  private void listControls() {
    telemetry.addLine("L stick - forward/back");
    telemetry.addLine("R stick - left/right");
    telemetry.addLine("L bumper - collect");
    telemetry.addLine("R bumper - feed pollen");
    telemetry.addLine("R trigger - launcher power");
  }

  private void shoot() {
    if (gamepad1.right_bumper) {
      motor_collector.setPower(1);
    }
    else {
      motor_collector.setPower(0);
    }
  }

  private void collect() {
    if (gamepad1.left_bumper) {
      servo_pollenFeeder.setPower(1.0);
    } else {
      servo_pollenFeeder.setPower(0);
    }
  }

  // controls speed of launcher motor, sets power to right trigger value. gamepad1.right_trigger returns float 0-1.
  private void launch() {
    double launcher_power = gamepad1.right_trigger;
    motor_launcher.setPower(launcher_power);
    telemetry.addData("Launcher Power", motor_launcher.getPower());
  }

  //controls movement and turning, could be moved onto one stick if preferred.
  private void splitStickArcadeDrive() {
    float X;
    float Y;

    X = -gamepad1.right_stick_x;
    Y = -gamepad1.left_stick_y;

    drive_left.setPower(Y - X);
    drive_right.setPower(Y + X);
  }
}
