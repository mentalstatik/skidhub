package water.client.internal;

public interface CapePlayerState {
  float getYRot();

  double getX();

  double getY();

  double getZCloak();

  double getXo();

  double getZo();

  double getYo();

  double getZ();

  double getXCloak();

  float getXRot();

  boolean isVisuallySwimming();

  float getYBodyRotO();

  float getYBodyRot();

  boolean isCrouching();

  boolean isUnderWater();
}
