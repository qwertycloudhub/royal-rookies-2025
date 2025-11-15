package frc.robot.subsystems.intake.arm;

import com.ctre.phoenix6.StatusSignal;
import com.ctre.phoenix6.controls.MotionMagicTorqueCurrentFOC;
import com.ctre.phoenix6.hardware.CANcoder;
import com.ctre.phoenix6.hardware.TalonFX;
import edu.wpi.first.math.util.Units;
import edu.wpi.first.units.measure.Angle;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.Commands;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.constants.Constants;
import frc.robot.util.sim.Mechanisms;

public class ArmSubsystem extends SubsystemBase {

    private final TalonFX armMotor =
            new TalonFX(ArmConfig.ARM_MOTOR_ID, Constants.TalonFXConstants.CANIVORE_NAME);

    private final CANcoder armEncoder =
            new CANcoder(ArmConfig.ARM_CANCODER_ID, Constants.TalonFXConstants.CANIVORE_NAME);

    private final MotionMagicTorqueCurrentFOC mmRequest =
            new MotionMagicTorqueCurrentFOC(0).withSlot(0);

    private final StatusSignal<Angle> currentPos = armMotor.getPosition();

    private final Mechanisms mechanisms = Mechanisms.getInstance();

    public ArmSubsystem() {
        armEncoder.getConfigurator().apply(ArmConfig.cancoderConfiguration);
        armMotor.getConfigurator().apply(ArmConfig.talonFXConfiguration);
    }

    public Command moveTo(ArmConfig.ArmSetpoints target) {
        double rotations = Units.degreesToRotations(target.getAngle());
        return Commands.runOnce(
                () -> armMotor.setControl(mmRequest.withPosition(rotations)),
                this
        );
    }

    public Angle getCurrentPosition() {
        return currentPos.getValue();
    }

    @Override
    public void periodic() {
        mechanisms.updateArm(currentPos.getValueAsDouble());
    }
}
