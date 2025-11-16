package frc.robot.subsystems.shooter;

import com.ctre.phoenix6.configs.Slot0Configs;

public class ShooterConfig {
    static final int SHOOTER_MOTOR_ID_1 = 12;
    static final int SHOOTER_MOTOR_ID_2 = 13;

    public static final double SHOOT_SPEED = 0.0;
    public static final double ROLL_BACK_SPEED = 0.0;

    public static final double SHOOTER_P = 0.0;
    public static final double SHOOTER_S = 0.0;
    public static final double SHOOTER_I = 0.0;
    public static final double SHOOTER_D = 0.0;
    public static final double SHOOTER_V = 0.0;

    public static final double MOTION_MAGIC_ACCELERATION = 0.0;

    public static final Slot0Configs SLOT_0_CONFIGS =
            new Slot0Configs()
                    .withKS(SHOOTER_S)
                    .withKP(SHOOTER_P)
                    .withKI(SHOOTER_I)
                    .withKD(SHOOTER_D)
                    .withKV(SHOOTER_V);
}
