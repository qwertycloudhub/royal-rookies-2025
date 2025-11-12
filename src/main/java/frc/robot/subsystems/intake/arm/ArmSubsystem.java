package frc.robot.subsystems.intake.arm;

import com.ctre.phoenix6.hardware.CANcoder;
import com.ctre.phoenix6.hardware.TalonFX;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.constants.Constants;

public class ArmSubsystem extends SubsystemBase {
    private final TalonFX armMotor;
    private final CANcoder armEncoder;

    public ArmSubsystem() {
        armMotor = new TalonFX(ArmConfig.ARM_MOTOR_ID, Constants.TalonFXConstants.CANIVORE_NAME);
        armEncoder = new CANcoder(ArmConfig.ARM_CANCODER_ID, Constants.TalonFXConstants.CANIVORE_NAME);
    }
}

