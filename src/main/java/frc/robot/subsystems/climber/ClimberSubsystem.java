package frc.robot.subsystems.climber;


import com.ctre.phoenix6.hardware.TalonFX;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.subsystems.shooter.ShooterConfig;

public class ClimberSubsystem extends SubsystemBase {

    private final TalonFX primaryMotor;
    private final TalonFX secondaryMotor;

    public ClimberSubsystem() {
        primaryMotor = new TalonFX(ClimberConfig.PRIMARY_MOTOR_ID);
        secondaryMotor = new TalonFX(ClimberConfig.SECONDARY_MOTOR_ID);
    }
}

