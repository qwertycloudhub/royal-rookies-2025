package frc.robot.subsystems.climber;

import com.ctre.phoenix6.controls.Follower;
import com.ctre.phoenix6.controls.MotionMagicVoltage;
import com.ctre.phoenix6.hardware.TalonFX;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.subsystems.intake.arm.ArmConfig;

public class ClimberSubsystem extends SubsystemBase {

    private final TalonFX primaryMotor;
    private final TalonFX secondaryMotor;

    private final MotionMagicVoltage mmRequest = new MotionMagicVoltage(0);

    public ClimberSubsystem() {
        primaryMotor = new TalonFX(ClimberConfig.PRIMARY_MOTOR_ID);
        secondaryMotor = new TalonFX(ClimberConfig.SECONDARY_MOTOR_ID);

        secondaryMotor.setControl(new Follower(primaryMotor.getDeviceID(), true));
    }

    private void motionMagicTo(double pos) {
        primaryMotor.setControl(mmRequest.withPosition(pos));
    }

    private void manual(double speed) {
        primaryMotor.set(speed);
    }

    private void stop() {
        primaryMotor.stopMotor();
    }

    public Command goTo(ClimberConfig.ClimberSetpoints position) {
        return startEnd(() -> motionMagicTo(position.getPosition()), this::stop);
    }

    public Command manualMove(ClimberConfig.ClimberSpeeds speed) {
        return startEnd(() -> manual(speed.getSpeed()), this::stop);
    }
}