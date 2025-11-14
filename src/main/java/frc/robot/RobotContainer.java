// Copyright (c) FIRST and other WPILib contributors.

// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot;

import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.button.CommandXboxController;
import edu.wpi.first.wpilibj2.command.button.Trigger;
import frc.robot.constants.Constants;
import frc.robot.subsystems.indexer.IndexerSubsystem;
import frc.robot.subsystems.intake.arm.ArmConfig;
import frc.robot.subsystems.intake.arm.ArmSubsystem;
import frc.robot.subsystems.intake.grabber.IntakeConfig;
import frc.robot.subsystems.intake.grabber.IntakeSubsystem;

/**
 * This class is where the bulk of the robot should be declared. Since Command-based is a
 * "declarative" paradigm, very little robot logic should actually be handled in the {@link Robot}
 * periodic methods (other than the scheduler calls). Instead, the structure of the robot (including
 * subsystems, commands, and trigger mappings) should be declared here.
 */
public class RobotContainer {

    CommandXboxController primary;
    final ArmSubsystem arm;
    final IntakeSubsystem intake;
    final IndexerSubsystem indexer;

    /** The container for the robot. Contains subsystems, OI devices, and commands. */
    public RobotContainer() {
        primary = new CommandXboxController(Constants.PRIMARY_CONTROLLER_PORT);
        arm = new ArmSubsystem();
        intake = new IntakeSubsystem();
        configureBindings();
        indexer = new IndexerSubsystem();
    }


    private void configureBindings() {
        primary.leftBumper().onTrue(arm.moveTo(ArmConfig.ArmSetpoints.DOWN));
        primary.b().onTrue(arm.moveTo(ArmConfig.ArmSetpoints.STOWED));

        primary.rightBumper().whileTrue(intake.roll(IntakeConfig.rollInSpeed));
        primary.x().whileTrue(intake.roll(IntakeConfig.rollOutSpeed));

        //guh add the indexer part here
    }


    public Command getAutonomousCommand() {
        return null;
    }
}
