package frc.robot.subsystems.vision.apriltag.impl.limelight;

import edu.wpi.first.epilogue.Logged;
import edu.wpi.first.epilogue.Epilogue;
import edu.wpi.first.epilogue.logging.ClassSpecificLogger;
import edu.wpi.first.epilogue.logging.EpilogueBackend;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.VarHandle;

public class LimelightAprilTagSystemLogger extends ClassSpecificLogger<LimelightAprilTagSystem> {
  private static final VarHandle $commandSwerveDrivetrain;
  private static final VarHandle $limelightName;
  private static final VarHandle $currentBestDetectionDistance;

  static {
    try {
      var lookup = MethodHandles.privateLookupIn(LimelightAprilTagSystem.class, MethodHandles.lookup());
      $commandSwerveDrivetrain = lookup.findVarHandle(LimelightAprilTagSystem.class, "commandSwerveDrivetrain", frc.robot.subsystems.drivetrain.CommandSwerveDrivetrain.class);
      $limelightName = lookup.findVarHandle(LimelightAprilTagSystem.class, "limelightName", java.lang.String.class);
      $currentBestDetectionDistance = lookup.findVarHandle(LimelightAprilTagSystem.class, "currentBestDetectionDistance", double.class);
    } catch (ReflectiveOperationException e) {
      throw new RuntimeException("[EPILOGUE] Could not load private fields for logging!", e);
    }
  }

  public LimelightAprilTagSystemLogger() {
    super(LimelightAprilTagSystem.class);
  }

  @Override
  public void update(EpilogueBackend backend, LimelightAprilTagSystem object) {
    if (Epilogue.shouldLog(Logged.Importance.DEBUG)) {
      Epilogue.commandSwerveDrivetrainLogger.tryUpdate(backend.getNested("commandSwerveDrivetrain"), ((frc.robot.subsystems.drivetrain.CommandSwerveDrivetrain) $commandSwerveDrivetrain.get(object)), Epilogue.getConfig().errorHandler);
      backend.log("limelightName", ((java.lang.String) $limelightName.get(object)));
      backend.log("currentBestDetectionDistance", ((double) $currentBestDetectionDistance.get(object)));
      backend.log("Detection translation", object.bestDetectionTranslatedPosePose(), edu.wpi.first.math.geometry.Translation2d.struct);
    }
  }
}
