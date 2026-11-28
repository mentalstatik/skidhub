package water.client.internal;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;

@Environment(EnvType.CLIENT)
public final class SpringPresets {
  public static final AnimationCurves CUBIC_OUT =
      input -> {
        float floatValue = clampProgress(input);
        float floatValue2 = 1.0F - floatValue;
        return 1.0F - floatValue2 * floatValue2 * floatValue2;
      };
  public static final AnimationCurves QUINT_IN_OUT =
      input -> {
        AnimationSystem.ensureInitialized();
        float floatValue = clampProgress(input);
        if (floatValue < 0.5F) {
          float floatValue2 = floatValue * 2.0F;
          return 0.5F * floatValue2 * floatValue2 * floatValue2 * floatValue2 * floatValue2;
        } else {
          float floatValue3 = 1.0F - ((floatValue - 0.5F) * 2.0F);
          return 1.0F - 0.5F * floatValue3 * floatValue3 * floatValue3 * floatValue3 * floatValue3;
        }
      };
  public static final AnimationCurves SMOOTHSTEP =
      input -> {
        float floatValue = clampProgress(input);
        return floatValue * floatValue * (3.0F - 2.0F * floatValue);
      };

  private SpringPresets() {}

  private static float clampProgress(float floatValue) {
    AnimationSystem.ensureInitialized();
    if (floatValue <= 0.0F) {
      return 0.0F;
    } else {
      return floatValue >= 1.0F ? 1.0F : floatValue;
    }
  }
}
