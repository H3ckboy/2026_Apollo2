// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot;

import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.Commands;
import edu.wpi.first.wpilibj2.command.button.CommandXboxController;
import frc.robot.Subsystems.Climb;
import frc.robot.Subsystems.Intake;
import frc.robot.Subsystems.Shooter;
import frc.robot.Subsystems.Swerve;

public class RobotContainer {

  private final Climb climbSystem = new Climb();
  private final Shooter shooterSystem = new Shooter();
  private final Swerve swerveSystem = new Swerve();
  private final Intake intakeSystem = new Intake();

  private final CommandXboxController driverController = new CommandXboxController(0);
  private final CommandXboxController operatorController = new CommandXboxController(1);

  public RobotContainer() {
    configureBindings();
  }

  private void configureBindings() {

    operatorController.a().whileTrue(climbSystem.UpCommand());
    operatorController.b().whileTrue(climbSystem.downCommand());
    operatorController.x().whileTrue(shooterSystem.ShooterShoot());
    operatorController.y().whileTrue(intakeSystem.intakeCommand());

  }

  public Command getAutonomousCommand() {
    return Commands.print("No autonomous command configured");
  }
}
