// Copyright (c) FIRST and other WPILib contributors.

// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot;

import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.button.CommandXboxController;
import frc.robot.constants.Constants;
import frc.robot.subsystems.climber.ClimberConfig;
import frc.robot.subsystems.climber.ClimberSubsystem;
import frc.robot.subsystems.commands.AutoAimCommand;
import frc.robot.subsystems.indexer.IndexerConfig;
import frc.robot.subsystems.indexer.IndexerSubsystem;
import frc.robot.subsystems.intake.arm.ArmConfig;
import frc.robot.subsystems.intake.arm.ArmSubsystem;
import frc.robot.subsystems.intake.grabber.IntakeConfig;
import frc.robot.subsystems.intake.grabber.IntakeSubsystem;
import frc.robot.subsystems.shooter.ShooterConfig;
import frc.robot.subsystems.shooter.ShooterSubsystem;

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
    final ShooterSubsystem shooter;
    final ClimberSubsystem climber;
    Command AutoAimCommand;

    /** The container for the robot. Contains subsystems, OI devices, and commands. */
    public RobotContainer() {
        primary = new CommandXboxController(Constants.PRIMARY_CONTROLLER_PORT);
        arm = new ArmSubsystem();
        intake = new IntakeSubsystem();
        indexer = new IndexerSubsystem();
        shooter = new ShooterSubsystem();
        climber = new ClimberSubsystem();
        configureBindings();
    }

    private void configureBindings() {
        primary.leftBumper().onTrue(arm.moveTo(ArmConfig.ArmSetpoints.DOWN));

        primary.rightBumper()
                .whileTrue(
                        intake.roll(IntakeConfig.ROLL_IN)
                                .alongWith(
                                        !intake.getBeamBreak()
                                                ? indexer.roll(IndexerConfig.STORE_SPEED)
                                                : indexer.stop())
                                .alongWith(
                                        !indexer.getBeamBreak()
                                                ? indexer.rollHigh(IndexerConfig.STORE_SPEED)
                                                        .until(shooter.ballPresentTrigger)
                                                : indexer.stopHigh()));

        primary.leftTrigger()
                .whileTrue(
                        shooter.roll(ShooterConfig.SHOOT_SPEED).alongWith(AutoAimCommand)); // TODO: add auto align mr dumdum

        primary.rightTrigger()
                .whileTrue(
                        indexer.roll(IndexerConfig.INDEX_SPEED)
                                .alongWith(indexer.rollHigh(IndexerConfig.INDEX_SPEED)));

        primary.x()
                .whileTrue(
                        indexer.roll(IndexerConfig.INDEX_EJECT) // eject button for hams
                                .alongWith(intake.roll(IntakeConfig.EJECT_SPEED))
                                .alongWith(shooter.roll(ShooterConfig.ROLL_BACK_SPEED))
                                .alongWith(indexer.rollHigh(IndexerConfig.INDEX_EJECT)));

        primary.b().onTrue(arm.moveTo(ArmConfig.ArmSetpoints.STOWED));

        primary.y().onTrue(climber.goTo(ClimberConfig.ClimberSetpoints.STOWED));
        primary.a().whileTrue(climber.manualMove(ClimberConfig.ClimberSpeeds.MANUAL_CLIMB_SPEED));
    }

    public Command getAutonomousCommand() {
        return null;
    }
}
