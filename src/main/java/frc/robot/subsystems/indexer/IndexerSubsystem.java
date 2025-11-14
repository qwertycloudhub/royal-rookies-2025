package frc.robot.subsystems.indexer;


import com.ctre.phoenix6.hardware.TalonFX;
import edu.wpi.first.wpilibj.DigitalInput;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.constants.Constants;

public class IndexerSubsystem extends SubsystemBase {
    private final TalonFX indexerMotor;

    public IndexerSubsystem() {
        indexerMotor = new TalonFX(IndexerConfig.INDEXER_MOTOR_ID, Constants.TalonFXConstants.CANIVORE_NAME);
    }

    private void setVal(double val){
        indexerMotor.set(val);
    }

    public Command stop(){
        return runOnce(() -> indexerMotor.stopMotor());
    }

    public Command roll(double val){
        return startEnd(() -> setVal(val), this::stop);
    }

    }


