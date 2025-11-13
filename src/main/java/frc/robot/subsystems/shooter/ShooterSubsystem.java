package frc.robot.subsystems.shooter;


import com.ctre.phoenix6.hardware.TalonFX;
import edu.wpi.first.wpilibj2.command.SubsystemBase;

public class ShooterSubsystem extends SubsystemBase {

    private final TalonFX kraken1;
    private final TalonFX kraken2;

    public ShooterSubsystem() {
        kraken1 = new TalonFX(ShooterConfig.SHOOTER_MOTOR_ID_1);
        kraken2 = new TalonFX(ShooterConfig.SHOOTER_MOTOR_ID_2);
    }
}

