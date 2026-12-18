package frc.robot.subsystems;

import edu.wpi.first.wpilibj.Encoder;
import edu.wpi.first.wpilibj.motorcontrol.PWMSparkMax;
import edu.wpi.first.wpilibj.simulation.EncoderSim;
import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;
import edu.wpi.first.wpilibj2.command.SubsystemBase;

public class MotorSubsystem extends SubsystemBase {
  // The one motor this subsystem controls, plugged into PWM port 0 on the roboRIO
  private final PWMSparkMax motor = new PWMSparkMax(0);
  // Encoder wired to DIO ports 0 and 1 on the roboRIO
  private final Encoder encoder = new Encoder(0, 1);
  // Lets the simulator set what the encoder reads
  private final EncoderSim encoderSim = new EncoderSim(encoder);
  private double simPosition = 0;

  public void forward() {
    motor.set(0.5);
  }

  public void reverse() {
    motor.set(-0.5);
  }

  public void stop() {
    motor.stopMotor();
  }

  public void periodic() {
    SmartDashboard.putNumber("Position", encoder.getDistance());
  }

  public void simulationPeriodic() {
    // Pretend the motor moves the mechanism
    simPosition += motor.get() * 0.1;
    encoderSim.setDistance(simPosition);
  }
}
