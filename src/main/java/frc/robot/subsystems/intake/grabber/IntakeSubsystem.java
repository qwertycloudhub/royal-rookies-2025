package frc.robot.subsystems.intake.grabber;

import com.ctre.phoenix6.hardware.TalonFX;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.constants.Constants;

public class IntakeSubsystem extends SubsystemBase {
    private final TalonFX grabberMotor;

    public IntakeSubsystem() {
        grabberMotor = new TalonFX(IntakeConfig.GRABBER_MOTOR_ID, Constants.TalonFXConstants.CANIVORE_NAME);
    }
}

