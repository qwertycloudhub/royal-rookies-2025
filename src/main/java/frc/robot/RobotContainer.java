// Copyright (c) FIRST and other WPILib contributors.

// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot;

import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.button.CommandXboxController;
import edu.wpi.first.wpilibj2.command.button.Trigger;
import frc.robot.constants.Constants;
import frc.robot.subsystems.intake.arm.ArmConfig;
import frc.robot.subsystems.intake.arm.ArmSubsystem;

/**
 * This class is where the bulk of the robot should be declared. Since Command-based is a
 * "declarative" paradigm, very little robot logic should actually be handled in the {@link Robot}
 * periodic methods (other than the scheduler calls). Instead, the structure of the robot (including
 * subsystems, commands, and trigger mappings) should be declared here.
 */
public class RobotContainer {

    CommandXboxController primary;
    final ArmSubsystem arm;

    /** The container for the robot. Contains subsystems, OI devices, and commands. */
    public RobotContainer() {
        primary = new CommandXboxController(Constants.PRIMARY_CONTROLLER_PORT);
        arm = new ArmSubsystem();
        configureBindings();
    }


    private void configureBindings() {
        primary.rightBumper().onTrue(arm.moveTo(ArmConfig.ArmSetpoints.DOWN));
        primary.x().onTrue(arm.moveTo(ArmConfig.ArmSetpoints.STOWED));
    }


    public Command getAutonomousCommand() {
        return null;
    }
}
