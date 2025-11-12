package frc.robot.subsystems.intake.arm;

public class ArmConfig {
    static final int ARM_MOTOR_ID = 0;
    static final int ARM_CANCODER_ID = 1;

    static final double MAGNET_OFFSET = -0.574219;
    static final double GEAR_RATIO = 75.6055;

    public enum ArmSetpoints {
        STOWED(0.0),
        DOWN(0.0);

        private final double angle;

        ArmSetpoints(double angle){
            this.angle = angle;
        }

        public double getAngle(){
            return angle;
        }
    }
}
