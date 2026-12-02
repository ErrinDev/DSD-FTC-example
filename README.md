This repository contains an example teleOp OpMode configured for your robot.

This is intended to be imported into Intellij or a similar IDE (like android studio), but can also be built with OnBotJava, through the robot's web interface (192.168.43.1:8080)
To build this opmode in OnBotJava, re-install the Bot Controller app onto the robot (from the Rev hardware client), take the file /TeamCode/src/main/java/dev/errin/revRobotics/DSDCodeExample.java and paste it's contents into onbot java, changing the package ID to what OnBotJava's compiler expects (org.firstinspires.teamcode). 
## Control Map

| Control                     | Function               |
| --------------------------- | ---------------------- |
| Left Joystick Forwards/Back | Move bot Forwards/Back |
| Right Joystick Right/Left   | Turn bot Right/Left    |
| Right Bumper                | Collect Pollen         |
| Left  Bumper                | Feed Pollen            |
| Right Trigger               | Spin launcher          |

## Hardware Map

| Name Configured | Function           | Notes                 | Ticks/rev (inc gearbox) |
| --------------- | ------------------ | --------------------- | ----------------------- |
| motor_left      | turn left wheels   |                       | 1120                    |
| motor_right     | turn right wheels  |                       | 1120                    |
| motor_launcher  | spin launcher      |                       | 28                      |
| motor_collector | turn intake        |                       | 288                     |
| servo_pollen    | turn pollen feeder | CRServo               | No encoder              |
| servo_arm       | move arm           | Servo, not used       | No encoder              |
| camera_front    | front camera       | configured, not used. | N/A                     |
## IntelliJ
If using this from IntelliJ Idea, you can build and upload to the robot without leaving the app. 
Using the gradle panel, as long as the robot is connected via ADB (having the rev hardware client open will maintain this connection, and you wont need to directly use ADB), you can use the tasks>install>installDebug build to build, upload and restart the robot. If you get errors installing for no apparent reason, try using UninstallDebug, the try again.

![build-options](https://raw.githubusercontent.com/ErrinDev/DSS-FTC-example/refs/heads/main/photos/builds.png)

If you just want to check the code builds, run tasks>build>build

![build-only](https://raw.githubusercontent.com/ErrinDev/DSS-FTC-example/refs/heads/main/photos/build-only.png)

If you get an error like this:
```bash
FAILURE: Build failed with an exception.

* What went wrong:
Execution failed for task ':TeamCode:installDebug'.
> com.android.builder.testing.api.DeviceException: No connected devices!
```
Make sure the robot is connected with `adb devices`, or by checking the rev hardware client 

![adb command line](https://raw.githubusercontent.com/ErrinDev/DSS-FTC-example/refs/heads/main/photos/adb.png)

![rev hardware client](https://raw.githubusercontent.com/ErrinDev/DSS-FTC-example/refs/heads/main/photos/rev-hardware-client.png)

Good luck!
