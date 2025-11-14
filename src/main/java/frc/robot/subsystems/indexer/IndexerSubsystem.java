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

    public double getBeamBreak(){
        return indexerMotor.get();
    }

    private void setVal(double val){
        indexerMotor.set(val);
    }

    private void stop(){

        indexerMotor.stopMotor();
    }

    public Command rollmotor(double val){
        return startEnd(() -> setVal(val), this::stop);
    }

    }


