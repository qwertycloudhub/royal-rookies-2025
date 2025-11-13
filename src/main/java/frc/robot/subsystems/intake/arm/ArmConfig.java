package frc.robot.subsystems.intake.arm;

import com.ctre.phoenix6.configs.*;
import com.ctre.phoenix6.signals.*;
import frc.robot.Robot;

public class ArmConfig {
    static final int ARM_MOTOR_ID = 0;
    static final int ARM_CANCODER_ID = 1;

    static final double MAGNET_OFFSET = -0.574219;
    static final double GEAR_RATIO = 75.6055;

    static final double ANGLE_TOLERANCE = 0.05;

    private static final Slot0Configs SLOT_0_CONFIGS =
            new Slot0Configs()
                    .withKP(0.1)
                    .withKI(0)
                    .withKD(0)
                    .withKG(0)
                    .withKV(0)
                    .withKA(0)
                    .withGravityType(GravityTypeValue.Arm_Cosine);

    static final CANcoderConfiguration cancoderConfiguration =
            new CANcoderConfiguration()
                    .withMagnetSensor(
                            new MagnetSensorConfigs()
                                    .withSensorDirection(
                                            SensorDirectionValue.CounterClockwise_Positive)
                                    .withMagnetOffset(MAGNET_OFFSET)
                                    .withAbsoluteSensorDiscontinuityPoint(0.625));

    static final MotionMagicConfigs motionMagicConfigs =
            new MotionMagicConfigs()
                    .withMotionMagicCruiseVelocity(4)
                    .withMotionMagicAcceleration(3)
                    .withMotionMagicJerk(0);

    static final TalonFXConfiguration talonFXConfiguration =
            new TalonFXConfiguration()
                    .withFeedback(
                            new FeedbackConfigs()
                                    .withFeedbackRemoteSensorID(ARM_CANCODER_ID)
                                    .withFeedbackSensorSource(
                                            FeedbackSensorSourceValue.FusedCANcoder)
                                    .withRotorToSensorRatio(Robot.isReal() ? GEAR_RATIO : 1)
                                    .withSensorToMechanismRatio(Robot.isReal() ? 1 : GEAR_RATIO))
                    .withMotorOutput(
                            new MotorOutputConfigs()
                                    .withInverted(
                                            Robot.isReal()
                                                    ? InvertedValue.Clockwise_Positive
                                                    : InvertedValue.CounterClockwise_Positive)
                                    .withNeutralMode(NeutralModeValue.Brake))
                    .withSlot0(SLOT_0_CONFIGS)
                    .withMotionMagic(motionMagicConfigs);

    public enum ArmSetpoints {
        STOWED(0.0),
        DOWN(0.0);

        private final double angle;

        ArmSetpoints(double angle) {
            this.angle = angle;
        }

        public double getAngle() {
            return angle;
        }
    }
}
