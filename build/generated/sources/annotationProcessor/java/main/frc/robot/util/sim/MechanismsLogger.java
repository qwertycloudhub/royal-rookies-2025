package frc.robot.util.sim;

import edu.wpi.first.epilogue.Logged;
import edu.wpi.first.epilogue.Epilogue;
import edu.wpi.first.epilogue.logging.ClassSpecificLogger;
import edu.wpi.first.epilogue.logging.EpilogueBackend;

public class MechanismsLogger extends ClassSpecificLogger<Mechanisms> {
  public MechanismsLogger() {
    super(Mechanisms.class);
  }

  @Override
  public void update(EpilogueBackend backend, Mechanisms object) {
    if (Epilogue.shouldLog(Logged.Importance.DEBUG)) {
      logSendable(backend.getNested("elevatorArmMech"), object.elevatorArmMech);
    }
  }
}
