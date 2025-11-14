package frc.robot.subsystems.shooter;


import com.ctre.phoenix6.hardware.TalonFX;
import edu.wpi.first.wpilibj.DigitalInput;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import edu.wpi.first.wpilibj2.command.button.Trigger;

public class ShooterSubsystem extends SubsystemBase {

    private final TalonFX kraken1;
    private final TalonFX kraken2;
    private final DigitalInput beamBreak;
    public Trigger ballPresentTrigger;

    public ShooterSubsystem() {
        kraken1 = new TalonFX(ShooterConfig.SHOOTER_MOTOR_ID_1);
        kraken2 = new TalonFX(ShooterConfig.SHOOTER_MOTOR_ID_2);

        beamBreak = new DigitalInput(3);
        ballPresentTrigger = new Trigger(this::getBeamBreak);
    }

    public boolean getBeamBreak(){
        return beamBreak.get();
    }

    private void setVel(double vel){
        kraken1.set(vel);
        kraken2.set(vel);
    }

    private void stop(){
        kraken1.stopMotor();
        kraken2.stopMotor();
    }

    public Command roll(double vel){
        return startEnd(() -> setVel(vel), this::stop);
    }
}

