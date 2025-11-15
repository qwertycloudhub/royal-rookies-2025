package frc.robot.subsystems.indexer;

import com.ctre.phoenix6.controls.MotionMagicVelocityVoltage;
import com.ctre.phoenix6.hardware.TalonFX;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.constants.Constants;

public class IndexerSubsystem extends SubsystemBase {

    private final TalonFX indexerMotor;

    public IndexerSubsystem() {
        indexerMotor = new TalonFX(IndexerConfig.INDEXER_MOTOR_ID, Constants.TalonFXConstants.CANIVORE_NAME);
    }

    private void setVelocity(double velocity) {
        indexerMotor.setControl(new MotionMagicVelocityVoltage(velocity));
    }

    private void stopMotor() {
        indexerMotor.stopMotor();
    }

    public Command roll(double velocity) {
        return startEnd(
                () -> setVelocity(velocity),
                this::stopMotor
        );
    }

    public Command stop() {
        return runOnce(this::stopMotor);
    }
}
