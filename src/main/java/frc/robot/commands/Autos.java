// Java
package frc.robot.commands;

import edu.wpi.first.math.kinematics.ChassisSpeeds;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.Commands;
import frc.robot.Constants;
import frc.robot.subsystems.SwerveSubsystem;
import frc.robot.subsystems.ShooterSubsystem;
import frc.robot.subsystems.IntakeSubsystem;

public final class Autos {
  // existing exampleAuto...
  public static Command moveBackAndShoot(
      SwerveSubsystem drive,
      ShooterSubsystem shooter,
      IntakeSubsystem intake,
      double distanceMeters,
      long shootTimeMs,
      double speedFraction // 0..1 of Constants.MAX_SPEED
  ) {
    double rawSpeed = Math.max(0.0, Math.min(1.0, speedFraction)) * Constants.MAX_SPEED;
    double speed = rawSpeed <= 0.0 ? 0.01 : rawSpeed;
    double driveSeconds = distanceMeters / speed;
    double shootSeconds = Math.max(0, shootTimeMs) / 1000.0;

    // drive backward (negative X in field frame). Use drive.driveFieldOriented(Supplier<ChassisSpeeds>)
    Command driveCmd =
        drive
            .driveFieldOriented(() -> new ChassisSpeeds(0.5 * speed, 0, 0.0))
            .withTimeout(driveSeconds);

    // run shooter + intake in parallel for requested time
    Command shootCmd =
        Commands.parallel(
            shooter.setDutyCycle(1.0).withTimeout(shootSeconds),
            intake.setDutyCycle(-1.0).withTimeout(shootSeconds));


    //return drivebase.driveBackwards().withTimeout(0.6);
    return Commands.sequence(driveCmd, shootCmd);
  }

  

  private Autos() {
    throw new UnsupportedOperationException("Utility class");
  }
}