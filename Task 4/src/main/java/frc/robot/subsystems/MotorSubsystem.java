package frc.robot.subsystems;

import edu.wpi.first.wpilibj.motorcontrol.PWMSparkMax;
import edu.wpi.first.wpilibj2.command.SubsystemBase;

public class MotorSubsystem extends SubsystemBase {
  // The one motor this subsystem controls, plugged into PWM port 0 on the roboRIO
  private final PWMSparkMax motor = new PWMSparkMax(0);

  public void forward() {
    motor.set(0.5);
  }

  public void reverse() {
    motor.set(-0.5);
  }

  public void stop() {
    motor.stopMotor();
  }
}
