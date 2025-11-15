package frc.robot.subsystems.drivetrain;

import edu.wpi.first.epilogue.Logged;
import edu.wpi.first.epilogue.Epilogue;
import edu.wpi.first.epilogue.logging.ClassSpecificLogger;
import edu.wpi.first.epilogue.logging.EpilogueBackend;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.VarHandle;

public class CommandSwerveDrivetrainLogger extends ClassSpecificLogger<CommandSwerveDrivetrain> {
  private static final VarHandle $m_lastSimTime;
  private static final VarHandle $m_hasAppliedOperatorPerspective;

  static {
    try {
      var lookup = MethodHandles.privateLookupIn(CommandSwerveDrivetrain.class, MethodHandles.lookup());
      $m_lastSimTime = lookup.findVarHandle(CommandSwerveDrivetrain.class, "m_lastSimTime", double.class);
      $m_hasAppliedOperatorPerspective = lookup.findVarHandle(CommandSwerveDrivetrain.class, "m_hasAppliedOperatorPerspective", boolean.class);
    } catch (ReflectiveOperationException e) {
      throw new RuntimeException("[EPILOGUE] Could not load private fields for logging!", e);
    }
  }

  public CommandSwerveDrivetrainLogger() {
    super(CommandSwerveDrivetrain.class);
  }

  @Override
  public void update(EpilogueBackend backend, CommandSwerveDrivetrain object) {
    if (Epilogue.shouldLog(Logged.Importance.DEBUG)) {
      backend.log("m_lastSimTime", ((double) $m_lastSimTime.get(object)));
      backend.log("zeroedWheels", object.zeroedWheels.getAsBoolean());
      backend.log("m_hasAppliedOperatorPerspective", ((boolean) $m_hasAppliedOperatorPerspective.get(object)));
      backend.log("spin", object.getSpin());
      backend.log("isMotionBlur", object.isMotionBlur());
      backend.log("getChassisSpeeds", object.getChassisSpeeds(), edu.wpi.first.math.kinematics.ChassisSpeeds.struct);
    }
  }
}
