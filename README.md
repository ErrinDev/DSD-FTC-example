This repository contains an example teleOp OpMode configured for your robot.

This is intended to be imported into Intellij or a similar IDE (like android studio), but can also be built with OnBotJava, through the robot's web interface (192.168.43.1:8080)
To build this opmode in OnBotJava, re-install the Bot Controller app onto the robot (from the Rev hardware client), take the file /TeamCode/src/main/java/dev/errin/revRobotics/DSDCodeExample.java and paste it's contents into onbot java, changing the package ID to what OnBotJava's compiler expects (org.firstinspires.teamcode). 
## Control Map

| Control                     | Function               |
| --------------------------- | ---------------------- |
| Left Joystick Forwards/Back | Move bot Forwards/Back |
| Right Joystick Right/Left   | Turn bot Right/Left    |
| Left Bumper                 | Collect Pollen         |
| Right Bumper                | Feed Pollen            |
| Right Trigger               | Spin launcher          |

## Hardware Map

| Name Configured | Function           | Notes                 | Ticks/rev (inc gearbox) |
| --------------- | ------------------ | --------------------- | ----------------------- |
| motor_left      | turn left wheels   |                       |                         |
| motor_right     | turn right wheels  |                       |                         |
| motor_launcher  | spin launcher      |                       |                         |
| motor_collector | turn intake        |                       |                         |
| servo_pollen    | turn pollen feeder | CRServo               | No encoder              |
| servo_arm       | move arm           | Servo                 | No encoder              |
| camera_front    | front camera       | configured, not used. | N/A                     |
## IntelliJ
If using this from IntelliJ Idea, you can build and upload to the robot without leaving the app. 
Using the gradle panel, as long as the robot is connected via ADB (having the rev hardware client open will maintain this connection, and you wont need to directly use ADB), you can use the tasks>install>installDebug build to build, upload and restart the robot. If you get errors installing for no apparent reason, try using UninstallDebug, the try again.

<img width="1920" height="1200" alt="builds" src="https://github.com/user-attachments/assets/d7867e18-9e0e-411b-9399-423bea1ff46f" />

If you just want to check the code builds, run tasks>build>build

<img width="1920" height="1200" alt="build-only" src="https://github.com/user-attachments/assets/079ed42a-c13a-46f7-98f6-966ecc226446" />

If you get an error like this:
```bash
FAILURE: Build failed with an exception.

* What went wrong:
Execution failed for task ':TeamCode:installDebug'.
> com.android.builder.testing.api.DeviceException: No connected devices!
```
Make sure the robot is connected with `adb devices`, or by checking the rev hardware client 

<img width="573" height="213" alt="adb" src="https://github.com/user-attachments/assets/179825ec-1518-4346-b71e-5cbb84e9f56b" />

<img width="1920" height="1199" alt="rev-hardware-client" src="https://github.com/user-attachments/assets/7bb8a85a-ee98-4218-bd49-14dd4901b50c" />

Good luck!
