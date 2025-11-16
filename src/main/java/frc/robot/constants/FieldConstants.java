package frc.robot.constants;

import edu.wpi.first.math.geometry.Translation3d;
import edu.wpi.first.math.util.Units;

public class FieldConstants {
    public static final double FIELD_LENGTH = Units.feetToMeters(54);

    public static final class Goal {
        public static Translation3d topRightGoal =
                new Translation3d(
                        Units.feetToMeters(8.23),
                        Units.feetToMeters(25.33),
                        Units.inchesToMeters(104));

        public static Translation3d bottomLeftGoal =
                new Translation3d(
                        Units.feetToMeters(-8.23),
                        Units.feetToMeters(25.33),
                        Units.inchesToMeters(104));

        public static Translation3d centerGoalOpening =
                bottomLeftGoal.interpolate(topRightGoal, 0.5);
    }
}
