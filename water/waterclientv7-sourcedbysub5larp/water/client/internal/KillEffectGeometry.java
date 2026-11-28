package water.client.internal;

import water.client.module.FeatureModule;

public final class KillEffectGeometry {
  private KillEffectGeometry() {}

  public static float computeAmount(float floatValue) {
    return 1.0F - (float) Math.pow(1.0F - floatValue, 5.0);
  }

  public static float computeAmountWithAmount(float floatValue) {
    EntityPoseStack.ensureInitialized();
    float floatValue2 = -((float) (Math.cos(Math.PI * floatValue) - 1.0)) / 2.0F;
    FeatureModule.ensureInitialized();
    return floatValue2;
  }

  public static float computeAmountAndSin(float floatValue) {
    return (float) Math.sin(floatValue * Math.PI / 2.0);
  }
}
