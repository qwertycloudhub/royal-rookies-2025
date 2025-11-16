package frc.robot.subsystems.climber;

public class ClimberConfig {
    static final int PRIMARY_MOTOR_ID = 14;
    static final int SECONDARY_MOTOR_ID = 15;

    public enum ClimberSetpoints {
        UP(0.0),
        STOWED(0.0);

        private final double position;

        ClimberSetpoints(double position) {
            this.position = position;
        }

        public double getPosition() {
            return position;
        }
    }

    public enum ClimberSpeeds {
        MANUAL_CLIMB_SPEED(0.0),
        MANUAL_UP_SPEED(0.0);

        private final double speed;

        ClimberSpeeds(double speed) {
            this.speed = speed;
        }

        public double getSpeed() {
            return speed;
        }
    }
}
