package frc.robot.commands;

import frc.robot.subsystems.Drivetrain;
import edu.wpi.first.wpilibj2.command.Command;
import java.util.function.Supplier;

public class TankDrive extends Command {
    private final Drivetrain m_drivetrain;
    private final Supplier<Double> m_leftSpeedSupplier;
    private final Supplier<Double> m_rightSpeedSupplier;

public TankDrive (
    Drivetrain drivetrain,
    Supplier<Double> leftSpeed,
    Supplier<Double> rightSpeed
) {
    m_drivetrain = drivetrain;
    m_leftSpeedSupplier = leftSpeed;
    m_rightSpeedSupplier = rightSpeed;
    addRequirements(m_drivetrain);
}
 // Called when the command is initially scheduled.
  @Override 
  public void initialize() {
    m_drivetrain.tankDrive(0.0, 0.0);
  }

  // Called every time the scheduler runs while the command is scheduled.
  @Override
  public void execute() {
    m_drivetrain.tankDrive(m_leftSpeedSupplier.get(), m_rightSpeedSupplier.get());
  }

  // Called once the command ends or is interrupted.
  @Override
  public void end(boolean interrupted) {
    m_drivetrain.tankDrive(0.0, 0.0);
  }

  // Returns true when the command should end.
  @Override
  public boolean isFinished() {
    return false;
  }

}
