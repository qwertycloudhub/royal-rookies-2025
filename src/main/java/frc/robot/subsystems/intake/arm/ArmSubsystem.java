// ArmSubsystem.java
package frc.robot.subsystems.intake.arm;

import com.ctre.phoenix6.StatusSignal;
import com.ctre.phoenix6.controls.MotionMagicTorqueCurrentFOC;
import com.ctre.phoenix6.controls.NeutralOut;
import com.ctre.phoenix6.hardware.CANcoder;
import com.ctre.phoenix6.hardware.TalonFX;
import edu.wpi.first.math.util.Units;
import edu.wpi.first.units.measure.Angle;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.Commands;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.Robot;
import frc.robot.constants.Constants;
import frc.robot.util.sim.PhysicsSim;

public class ArmSubsystem extends SubsystemBase {
    private final TalonFX armMotor = new TalonFX(ArmConfig.ARM_MOTOR_ID, Constants.TalonFXConstants.CANIVORE_NAME);
    private final CANcoder armEncoder = new CANcoder(ArmConfig.ARM_CANCODER_ID, Constants.TalonFXConstants.CANIVORE_NAME);

    private final NeutralOut neutralOut = new NeutralOut();
    private final MotionMagicTorqueCurrentFOC mmRequest = new MotionMagicTorqueCurrentFOC(0).withSlot(0);

    private final StatusSignal<Angle> currentPos = armMotor.getPosition();

    public ArmSubsystem() {
        armEncoder.getConfigurator().apply(ArmConfig.cancoderConfiguration);
        armMotor.getConfigurator().apply(ArmConfig.talonFXConfiguration);

        if (Robot.isSimulation()) {
            PhysicsSim.getInstance().addTalonFX(armMotor, armEncoder);
        }
    }

    public Command moveTo(ArmConfig.ArmSetpoints targetPosition){
        double rotations = Units.degreesToRotations(targetPosition.getAngle());
        return Commands.runOnce(() -> armMotor.setControl(mmRequest.withPosition(rotations)), this);
    }

    public Angle getCurrentPosition() {
        return currentPos.getValue();
    }
}