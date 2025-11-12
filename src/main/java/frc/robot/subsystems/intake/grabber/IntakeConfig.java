package frc.robot.subsystems.intake.grabber;

public class IntakeConfig {
    static final int GRABBER_MOTOR_ID = 2;

    public enum GrabberSpeeds {
        STOP(0.0),
        INTAKE(0.0),
        EJECT(0.0); //for unjamming

        private final double speed;

        GrabberSpeeds(double speed){
            this.speed = speed;
        }

        public double getSpeed(){
            return speed;
        }
    }
}
