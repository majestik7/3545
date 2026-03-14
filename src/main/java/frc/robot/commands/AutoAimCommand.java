package frc.robot.commands;

import static edu.wpi.first.units.Units.Inches;
import static edu.wpi.first.units.Units.Meters;

import edu.wpi.first.math.geometry.Pose2d;
import edu.wpi.first.math.geometry.Rotation2d;
import edu.wpi.first.math.geometry.Translation2d;
import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.AllianceFlipUtil;
import frc.robot.subsystems.SwerveSubsystem;
import swervelib.SwerveInputStream;


public class AutoAimCommand extends Command
{

    public static final Translation2d BLUE_HUB_POSITION = new Translation2d(Inches.of(182.11).in(Meters),
    Inches.of(158.84).in(Meters));
/** Red alliance hub/speaker position (x, y) in inches. */
public static final Translation2d RED_HUB_POSITION = new Translation2d(Inches.of(469.11).in(Meters),
    Inches.of(158.84).in(Meters));


public static final Pose2d Hub = new Pose2d((BLUE_HUB_POSITION), Rotation2d.kZero);


  private final SwerveSubsystem   swerveSubsystem;
  private final SwerveInputStream swerveInputStream;

  public AutoAimCommand(SwerveSubsystem swerveSubsystem, SwerveInputStream swerveInputStream)
  {
    this.swerveSubsystem = swerveSubsystem;
    this.swerveInputStream = swerveInputStream.copy();
    // each subsystem used by the command must be passed into the
    // addRequirements() method (which takes a vararg of Subsystem)
    addRequirements(this.swerveSubsystem);
  }

  @Override
  public void initialize()
  {
    swerveInputStream.aim(AllianceFlipUtil.apply(new Pose2d(BLUE_HUB_POSITION, Rotation2d.kZero)))
                     .aimWhile(true)
                     .scaleTranslation(0.3);

  }

  @Override
  public void execute()
  {
    swerveSubsystem.driveFieldOrientedSetpoint(swerveInputStream.get());
  }

  @Override
  public boolean isFinished()
  {
    // TODO: Make this return true when this Command no longer needs to run execute()
    return false;
  }

  @Override
  public void end(boolean interrupted)
  {
    swerveInputStream.aimWhile(false)
                     .scaleTranslation(1);
  }

  
}