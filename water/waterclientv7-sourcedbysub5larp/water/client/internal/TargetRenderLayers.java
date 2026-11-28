package water.client.internal;

import water.client.module.FeatureModule;

public class TargetRenderLayers {
  public static float computeAmount(float floatValue) {
    FeatureModule.ensureInitialized();
    return (floatValue < 0.5F
        ? 2.0F * floatValue * floatValue
        : -1.0F + (4.0F - 2.0F * floatValue) * floatValue);
  }

  public static float computeAmount(float floatValue, float floatValue2, float floatValue3) {
    return Math.abs((floatValue2 - floatValue)) <= floatValue3
        ? floatValue2
        : floatValue + Math.signum((floatValue2 - floatValue)) * floatValue3;
  }
}
