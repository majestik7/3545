// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot;

import frc.robot.Constants.OperatorConstants;
import frc.robot.commands.AutoAimCommand;
// import frc.robot.commands.AutoAimCommand;
import frc.robot.commands.Autos;
import frc.robot.commands.ExampleCommand;
import frc.robot.commands.ShootAndIndexCommand;
import frc.robot.subsystems.ExampleSubsystem;
import frc.robot.subsystems.ShooterSubsystem;
import frc.robot.subsystems.SwerveSubsystem;
import swervelib.SwerveInputStream;
import edu.wpi.first.math.geometry.Rotation2d;
import edu.wpi.first.wpilibj.DigitalInput;
import edu.wpi.first.wpilibj.DriverStation;
import edu.wpi.first.wpilibj.RobotBase;
import edu.wpi.first.wpilibj.smartdashboard.SendableChooser;
import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.CommandScheduler;
import edu.wpi.first.wpilibj2.command.button.CommandXboxController;
import edu.wpi.first.wpilibj2.command.button.Trigger;
import com.pathplanner.lib.auto.NamedCommands;
import com.pathplanner.lib.auto.AutoBuilder;
import static edu.wpi.first.units.Units.RPM;
import edu.wpi.first.wpilibj.DriverStation;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.Commands;
import edu.wpi.first.wpilibj2.command.button.CommandXboxController;
import static edu.wpi.first.wpilibj2.command.Commands.run;
import frc.robot.subsystems.ShooterSubsystem;
import frc.robot.subsystems.IntakeSubsystem;
import frc.robot.subsystems.ClimbSubsystem;
import frc.robot.LimelightHelpers;
import frc.robot.subsystems.IOStatusSubsystem;

/**
 * This class is where the bulk of the robot should be declared. Since Command-based is a
 * "declarative" paradigm, very little robot logic should actually be handled in the {@link Robot}
 * periodic methods (other than the scheduler calls). Instead, the structure of the robot (including
 * subsystems, commands, and trigger mappings) should be declared here.
 */
public class RobotContainer {
  private final SendableChooser<Command> autoChooser;

  private final IOStatusSubsystem ioStatus = new IOStatusSubsystem();
  //private final SendableChooser<String> m_chooser = new SendableChooser<>(); 

  // The robot's subsystems and commands are defined here...
  private final ExampleSubsystem m_exampleSubsystem = new ExampleSubsystem();
  private final SwerveSubsystem drivebase = new SwerveSubsystem();
  // Replace with CommandPS4Controller or CommandJoystick if needed
  private final CommandXboxController m_driverController =
      new CommandXboxController(OperatorConstants.kDriverControllerPort);
  private ShooterSubsystem shooter = new ShooterSubsystem();
  private IntakeSubsystem intake = new IntakeSubsystem();
    private ClimbSubsystem climb = new ClimbSubsystem();
  public CommandXboxController xboxController = new CommandXboxController(0);
  /** The container for the robot. Contains subsystems, OI devices, and commands. */
  public RobotContainer() {
  

  autoChooser = AutoBuilder.buildAutoChooser();
  SmartDashboard.putData("Auto Chooser", autoChooser);
  

//  NamedCommands.registerCommand("SpinUpShooter", shooter.setDutyCycle(1));
//  NamedCommands.registerCommand("StopShooter", shooter.setDutyCycle(0));
  // NamedCommands.registerCommand("ShootAndIntake", 
  //   Commands.parallel(
  //     shooter.setDutyCycle(1),
  //     intake.setDutyCycle(-1)
  //   ).withTimeout(2.0) // Stops after 2 seconds
  // );
  

  // NamedCommands.registerCommand("lockOn",
  //   Commands.runOnce(() -> drivebase.setAimingMode(true)));
  // NamedCommands.registerCommand("lockOff",
  //   Commands.runOnce(() -> drivebase.setAimingMode(false)));

  // m_chooser.setDefaultOption("1", "1");
  // m_chooser.addOption("Top Blue", "Top Blue");
  // m_chooser.addOption("1", "1");

  // ioStatus.setupDashboard();  // Puts helpful labels
  // SmartDashboard.putData("Auto choices", m_chooser);
  // SmartDashboard.putData("IO & DIO Status", ioStatus);
  // CommandScheduler.getInstance().registerSubsystem(ioStatus);

  
  Trigger safeToActuate0 = new Trigger(() -> !ioStatus.dio0.get());
  Trigger safeToActuate1 = new Trigger(() -> !ioStatus.dio1.get());

 // NameCommands.registerCommand("AutoShoot", new Autos());

    // Configure the trigger bindings
    configureBindings();
    drivebase.setDefaultCommand(!RobotBase.isSimulation() ? driveFieldOrientedAngularVelocity : driveFieldOrientedDirectAngleKeyboard);
       DriverStation.silenceJoystickConnectionWarning(true);
    shooter.setDefaultCommand(shooter.setDutyCycle(0));
    configureBindings();
  }

  SwerveInputStream driveAngularVelocity = SwerveInputStream.of(drivebase.getSwerveDrive(),
                                                                  () -> m_driverController.getLeftY() * 1,
                                                                  () -> m_driverController.getLeftX() * 1)
                                                                  .withControllerRotationAxis(() -> m_driverController.getRightX() * -1)
                                                                  .deadband(OperatorConstants.DEADBAND)
                                                                  .scaleTranslation(1)
                                                                  .allianceRelativeControl(true);


  SwerveInputStream driveDirectAngle = driveAngularVelocity.copy()
  .withControllerHeadingAxis(() -> m_driverController.getRightX() * -1,
                            m_driverController::getRightY)
  .headingWhile(true);

  Command driveFileOrientedDirectAngle = drivebase.driveFieldOriented(driveDirectAngle);

  Command driveFieldOrientedAngularVelocity = drivebase.driveFieldOriented(driveAngularVelocity);
  
  
    SwerveInputStream driveAngularVelocityKeyboard = SwerveInputStream.of(drivebase.getSwerveDrive(),
                                                                        () -> -m_driverController.getLeftY(),
                                                                        () -> -m_driverController.getLeftX())
                                                                    .withControllerRotationAxis(() -> m_driverController.getRawAxis(
                                                                        2))
                                                                    .deadband(OperatorConstants.DEADBAND)
                                                                    .scaleTranslation(0.8)
                                                                    .allianceRelativeControl(true);
  // Derive the heading axis with math!
  SwerveInputStream driveDirectAngleKeyboard     = driveAngularVelocityKeyboard.copy()
                                                                               .withControllerHeadingAxis(() ->
                                                                                                              Math.sin(
                                                                                                                  m_driverController.getRawAxis(
                                                                                                                      2) *
                                                                                                                  Math.PI) *
                                                                                                              (Math.PI *
                                                                                                               -2),
                                                                                                          () ->
                                                                                                              Math.cos(
                                                                                                                  m_driverController.getRawAxis(
                                                                                                                      2) *
                                                                                                                  Math.PI) *
                                                                                                              (Math.PI *
                                                                                                               -2))
                                                                               .headingWhile(true)
                                                                               .translationHeadingOffset(true)
                                                                               .translationHeadingOffset(Rotation2d.fromDegrees(
                                                                                   0));
  
  Command driveFieldOrientedDirectAngleKeyboard      = drivebase.driveFieldOriented(driveDirectAngleKeyboard);
  
  /**
   * Use this method to define your trigger->command mappings. Triggers can be created via the
   * {@link Trigger#Trigger(java.util.function.BooleanSupplier)} constructor with an arbitrary
   * predicate, or via the named factories in {@link
   * edu.wpi.first.wpilibj2.command.button.CommandGenericHID}'s subclasses for {@link
   * CommandXboxController Xbox}/{@link edu.wpi.first.wpilibj2.command.button.CommandPS4Controller
   * PS4} controllers or {@link edu.wpi.first.wpilibj2.command.button.CommandJoystick Flight
   * joysticks}.
   */
  private void configureBindings() {
    // Schedule `ExampleCommand` when `exampleCondition` changes to `true`
    new Trigger(m_exampleSubsystem::exampleCondition)
        .onTrue(new ExampleCommand(m_exampleSubsystem));

    // Schedule `exampleMethodCommand` when the Xbox controller's B button is pressed,
    // cancelling on release.
    //m_driverController.a().whileTrue(intake.setDutyCycle(0));
    
    
    m_driverController.leftBumper().whileTrue(intake.setDutyCycle(0));
    m_driverController.rightBumper().whileTrue(intake.setDutyCycle(-1));
    m_driverController.rightTrigger().whileTrue(intake.setDutyCycle(0.25));

    //This shoot on the move
    //m_driverController.button(1).whileTrue(new AutoAimCommand(drivebase, driveAngularVelocity)); 
    // m_driverController.button(2).whileTrue(new ShootAndIndexCommand(intake, shooter, RPM.of(2000)));
    // m_driverController.button(3).whileTrue(new ShootAndIndexCommand(intake, shooter, drivebase));

    //if (!IOStatusSubsystem.dio0.get()) {
    //  m_driverController.a().whileTrue(climb.setDutyCycle(0));}
    //else {
    //  m_driverController.a().whileTrue(climb.setDutyCycle(-1));
    //}
    //if (!topLimit.get()) {
    //  m_driverController.b().whileTrue(climb.setDutyCycle(0));}
    //else {
    //  m_driverController.b().whileTrue(climb.setDutyCycle(1));
    //}
    
    //m_driverController.a().and(ioStatus.getDio0LowTrigger()).onTrue(climb.setDutyCycle(-1));
    //m_driverController.b().and(ioStatus.getDio1LowTrigger()).onTrue(climb.setDutyCycle(1));

    SmartDashboard.putBoolean("Safety/DIO 0 High (Cancel Trigger)", ioStatus.dio0.get());


    
    m_driverController.a()
    .whileTrue(
      climb.setDutyCycle(-1)  // e.g. new IntakeCommand() or intake.intakeInCommand()
            .until(() -> ioStatus.dio0.get())              // ← key: cancel when DIO low
            .withInterruptBehavior(Command.InterruptionBehavior.kCancelSelf)
    );

    m_driverController.b()
    .whileTrue(
      climb.setDutyCycle(1)  // e.g. new IntakeCommand() or intake.intakeInCommand()
            .until(() -> ioStatus.dio1.get())              // ← key: cancel when DIO low
            .withInterruptBehavior(Command.InterruptionBehavior.kCancelSelf)
    );


    m_driverController.a().onFalse(climb.setDutyCycle(0));
    m_driverController.b().onFalse(climb.setDutyCycle(0));
    m_driverController.x().whileTrue(shooter.setDutyCycle(-1));
    m_driverController.x().onFalse(shooter.setDutyCycle(0));
    m_driverController.y().whileTrue(shooter.setDutyCycle(1));
    m_driverController.y().onFalse(shooter.setDutyCycle(0));

    m_driverController.leftTrigger().whileTrue(
      Commands.startEnd(
        () -> drivebase.setAimingMode(true),
        () -> drivebase.setAimingMode(false),
        drivebase
      )
    );
    //xboxController.button(1).whileTrue(intake.setVelocity(RPM.of(300)));
    //xboxController.button(2).whileTrue(intake.setVelocity(RPM.of(0)));
    //xboxController.button(3).whileTrue(intake.sysId());
    //xboxController.button(4).whileTrue(intake.setDutyCycle(-0.5));

    //xboxController.button(2).whileTrue(shooter.setVelocity(RPM.of(300)));
    //xboxController.button(7).whileTrue(shooter.setVelocity(RPM.of(0)));
    //xboxController.button(6).whileTrue(shooter.sysId());
    //xboxController.button(5).whileTrue(shooter.setDutyCycle(-0.5));
    //xboxController.button(8).whileTrue(shooter.setDutyCycle(0.5));

    //xboxController.button(2).whileTrue(climb.setVelocity(RPM.of(300)));
    //xboxController.button(4).whileTrue(climb.setVelocity(RPM.of(0)));
    //xboxController.button(8).whileTrue(climb.sysId());
    //xboxController.button(7).whileTrue(climb.setDutyCycle(-0.5));
    //xboxController.button(1).whileTrue(climb.setDutyCycle(0.5));
  }

  /**
   * Use this to pass the autonomous command to the main {@link Robot} class.
   *
   * @return the command to run in autonomous
   */


    public Command getAutonomousCommand()
  {
    return autoChooser.getSelected();
  }
}
