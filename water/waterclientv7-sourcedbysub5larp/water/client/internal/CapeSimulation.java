package water.client.internal;

import java.util.List;

public interface CapeSimulation {
  boolean empty();

  boolean init(int intValue);

  float getGravity();

  List<CapeSimulationPoint> getPoints();

  boolean isSneaking();

  void setGravity(float gravity);

  void simulate();

  void applyMovement(CapeVector capeVector);

  void setSneaking(boolean sneaking);

  void setGravityDirection(CapeVector gravityDirection);
}
