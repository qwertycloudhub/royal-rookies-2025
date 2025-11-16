package frc.robot.util.sim;

import edu.wpi.first.math.geometry.Pose3d;
import edu.wpi.first.math.geometry.Rotation3d;
import edu.wpi.first.math.util.Units;
import edu.wpi.first.networktables.NetworkTableInstance;
import edu.wpi.first.networktables.StructArrayPublisher;
import edu.wpi.first.wpilibj.smartdashboard.Mechanism2d;
import edu.wpi.first.wpilibj.smartdashboard.MechanismLigament2d;
import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;
import edu.wpi.first.wpilibj.util.Color;
import edu.wpi.first.wpilibj.util.Color8Bit;

public class Mechanisms {

    private static final Mechanisms instance = new Mechanisms();

    public static Mechanisms getInstance() {
        return instance;
    }

    public Mechanism2d mech;

    private final MechanismLigament2d intakePivot;

    private final MechanismLigament2d climberStage;

    private final StructArrayPublisher<Pose3d> posePublisher =
            NetworkTableInstance.getDefault()
                    .getStructArrayTopic("Sim/ComponentPoses", Pose3d.struct)
                    .publish();

    private double intakePivotDeg = 0;
    private double climberExt = 0;

    private static final String DASHBOARD_WIDGET_NAME = "Mechanism/Robot";

    private Mechanisms() {
        mech = new Mechanism2d(1, 1);

        intakePivot =
                mech.getRoot("intakeBase", 0.5, 0.1)
                        .append(
                                new MechanismLigament2d(
                                        "intakeArm", 0.3, 0, 4, new Color8Bit(Color.kGreen)));

        climberStage =
                mech.getRoot("climberBase", 0.2, 0.2)
                        .append(
                                new MechanismLigament2d(
                                        "climber", 0.1, 90, 6, new Color8Bit(Color.kPurple)));

        SmartDashboard.putData(DASHBOARD_WIDGET_NAME, mech);
    }

    public void updateArm(double rotations) {
        intakePivotDeg = rotations * 360.0;
        intakePivot.setAngle(intakePivotDeg);
        SmartDashboard.putData(DASHBOARD_WIDGET_NAME, mech);
    }

    public void updateClimber(double extensionRotations) {
        climberExt = extensionRotations;
        climberStage.setLength(Units.inchesToMeters(5 + climberExt));
        SmartDashboard.putData(DASHBOARD_WIDGET_NAME, mech);
    }

    public void publish() {
        posePublisher.set(
                new Pose3d[] {
                    new Pose3d(0.5, 0.1, 0, new Rotation3d(0, 0, Math.toRadians(intakePivotDeg))),
                    new Pose3d(0.2, 0.2, Units.inchesToMeters(5 + climberExt), new Rotation3d())
                });
    }
}
