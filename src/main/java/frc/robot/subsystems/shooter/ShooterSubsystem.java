package frc.robot.subsystems.shooter;

import com.ctre.phoenix6.configs.TalonFXConfiguration;
import com.ctre.phoenix6.controls.Follower;
import com.ctre.phoenix6.controls.MotionMagicVelocityVoltage;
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

    private final MotionMagicVelocityVoltage mmRequest = new MotionMagicVelocityVoltage(0);

    public ShooterSubsystem() {
        kraken1 = new TalonFX(ShooterConfig.SHOOTER_MOTOR_ID_1);
        kraken2 = new TalonFX(ShooterConfig.SHOOTER_MOTOR_ID_2);

        TalonFXConfiguration motor1Configuration = new TalonFXConfiguration();
        motor1Configuration.Slot0 = ShooterConfig.SLOT_0_CONFIGS;
        motor1Configuration.MotionMagic.MotionMagicCruiseVelocity = ShooterConfig.SHOOT_SPEED;
        motor1Configuration.MotionMagic.MotionMagicAcceleration = ShooterConfig.MOTION_MAGIC_ACCELERATION;

        kraken1.getConfigurator().apply(motor1Configuration);
        kraken2.getConfigurator().apply(motor1Configuration);

        kraken2.setControl(new Follower(kraken1.getDeviceID(), true));

        beamBreak = new DigitalInput(3);
        ballPresentTrigger = new Trigger(this::getBeamBreak);
    }

    public boolean getBeamBreak() {
        return beamBreak.get();
    }

    private void setVel(double vel) {
        kraken1.setControl(mmRequest.withVelocity(vel));
    }

    private void stop() {
        kraken1.stopMotor();
        kraken2.stopMotor();
    }

    public Command roll(double vel) {
        return startEnd(() -> setVel(vel), this::stop);
    }
}