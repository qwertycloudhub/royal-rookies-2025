package frc.robot.subsystems.indexer;

import com.ctre.phoenix6.controls.MotionMagicVelocityVoltage;
import com.ctre.phoenix6.hardware.TalonFX;
import edu.wpi.first.wpilibj.DigitalInput;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import edu.wpi.first.wpilibj2.command.button.Trigger;
import frc.robot.constants.Constants;

public class IndexerSubsystem extends SubsystemBase {

    private final TalonFX indexerMotor;
    private final TalonFX indexerMotorHigh;

    private final DigitalInput beamBreak;
    public final Trigger ballPresentTrigger;

    public IndexerSubsystem() {
        indexerMotor = new TalonFX(IndexerConfig.INDEXER_MOTOR_ID, Constants.TalonFXConstants.CANIVORE_NAME);
        indexerMotorHigh = new TalonFX(IndexerConfig.INDEXER_MOTOR_ID, Constants.TalonFXConstants.CANIVORE_NAME);

        beamBreak = new DigitalInput(6);
        ballPresentTrigger = new Trigger(this::getBeamBreak);
    }

    public boolean getBeamBreak() {
        return beamBreak.get();
    }

    private void setVelocity(double velocity) {
        indexerMotor.setControl(new MotionMagicVelocityVoltage(velocity));
    }

    private void setVelocityHigh(double velocity) {
        indexerMotorHigh.setControl(new MotionMagicVelocityVoltage(velocity));
    }

    private void stopMotor() {
        indexerMotor.stopMotor();
    }

    private void stopMotorHigh() {
        indexerMotorHigh.stopMotor();
    }

    public Command roll(double velocity) {
        return startEnd(
                () -> setVelocity(velocity),
                this::stopMotor
        );
    }

    public Command rollHigh(double velocity) {
        return startEnd(
                () -> setVelocity(velocity),
                this::stopMotorHigh
        );
    }

    public Command stop() {
        return runOnce(this::stopMotor);
    }

    public Command stopHigh() {
        return runOnce(this::stopMotorHigh);
    }
}
