package frc.robot.subsystems.intake.grabber;

import com.ctre.phoenix6.controls.MotionMagicVelocityVoltage;
import com.ctre.phoenix6.hardware.TalonFX;
import edu.wpi.first.wpilibj.DigitalInput;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import edu.wpi.first.wpilibj2.command.button.Trigger;
import frc.robot.constants.Constants;

public class IntakeSubsystem extends SubsystemBase {

    private final TalonFX grabberMotor;
    private final DigitalInput beamBreak;
    public final Trigger ballPresentTrigger;

    public IntakeSubsystem() {
        grabberMotor = new TalonFX(IntakeConfig.GRABBER_MOTOR_ID, Constants.TalonFXConstants.CANIVORE_NAME);
        beamBreak = new DigitalInput(2);
        ballPresentTrigger = new Trigger(this::getBeamBreak);
    }

    public boolean getBeamBreak() {
        return beamBreak.get();
    }

    private void setVelocity(double velocity) {
        grabberMotor.setControl(new MotionMagicVelocityVoltage(velocity));
    }

    private void stop() {
        grabberMotor.stopMotor();
    }

    public Command roll(double velocity) {
        return startEnd(
                () -> setVelocity(velocity),
                this::stop
        );
    }
}
