package water.client.internal;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.util.math.MathHelper;
import water.client.module.FeatureModule;

@Environment(EnvType.CLIENT)
public class FrameInterpolation {
  public static double getCurrentFps() {
    return MinecraftClient.getInstance().getCurrentFps() > 0
        ? 1.0 / MinecraftClient.getInstance().getCurrentFps()
        : 1.0;
  }

  public static float getCurrentFps(float floatValue, float floatValue2, float floatValue3) {
    return (1.0F - MathHelper.clamp((float) (getCurrentFps() * floatValue3), 0.0F, 1.0F))
            * floatValue
        + MathHelper.clamp((float) (getCurrentFps() * floatValue3), 0.0F, 1.0F) * floatValue2;
  }

  public static float getCurrentFpsWithAmountAmountAmount(
      float floatValue, float floatValue2, float rainGradient) {
    LegacyAnimation.ensureInitialized();
    float floatValue3 =
        (floatValue2 - floatValue)
            / Math.max(MinecraftClient.getInstance().getCurrentFps(), 5.0F)
            * 15.0F;
    if (floatValue3 > 0.0F) {
      floatValue3 = Math.max(rainGradient, floatValue3);
      floatValue3 = Math.min(floatValue2 - floatValue, floatValue3);
    } else if (floatValue3 < 0.0F) {
      floatValue3 = Math.min(-rainGradient, floatValue3);
      floatValue3 = Math.max(floatValue2 - floatValue, floatValue3);
    }
    return floatValue + floatValue3;
  }

  public static double computeDistance(
      double doubleValue, double doubleValue2, double doubleValue3) {
    return doubleValue2 + (doubleValue - doubleValue2) * doubleValue3;
  }

  public static float computeAmount(
      float floatValue, float floatValue2, float floatValue3, double doubleValue) {
    LegacyAnimation.ensureInitialized();
    float floatValue4 = floatValue2 - floatValue;
    if (floatValue3 < 1.0F) {
      floatValue3 = 1.0F;
    }
    if (floatValue3 > 1000.0F) {
      floatValue3 = 16.0F;
    }
    double doubleValue2 = Math.max(doubleValue * floatValue3 / 16.666666F, 0.5);
    if (floatValue4 > doubleValue) {
      if ((floatValue2 = (float) (floatValue2 - doubleValue2)) < floatValue) {
        floatValue2 = floatValue;
      }
    } else if (floatValue4 < -doubleValue) {
      if ((floatValue2 = (float) (floatValue2 + doubleValue2)) > floatValue) {
        floatValue2 = floatValue;
      }
    } else {
      floatValue2 = floatValue;
    }
    FeatureModule.ensureInitialized();
    return floatValue2;
  }

  public static float clamp(
      float floatValue, float floatValue2, float min, float max, float value2) {
    LegacyAnimation.ensureInitialized();
    float value3 = (floatValue2 - floatValue) * MathHelper.clamp(value2, 0.0F, 1.0F);
    if (value3 < 0.0F) {
      value3 = MathHelper.clamp(value3, -max, -min);
    } else {
      value3 = MathHelper.clamp(value3, min, max);
    }
    return Math.abs(value3) > Math.abs(floatValue2 - floatValue)
        ? floatValue2
        : floatValue + value3;
  }

  public static double computeDistanceWithDistanceDistanceDistance(
      double doubleValue, double fly, double doubleValue2) {
    LegacyAnimation.ensureInitialized();
    boolean flag = doubleValue > fly;
    if (doubleValue2 < 0.0) {
      doubleValue2 = 0.0;
    } else if (doubleValue2 > 1.0) {
      doubleValue2 = 1.0;
    }
    double doubleValue3 = Math.max(doubleValue, fly) - Math.min(doubleValue, fly);
    double doubleValue4 = doubleValue3 * doubleValue2;
    if (doubleValue4 < 0.1) {
      doubleValue4 = 0.1;
    }
    if (flag) {
      fly += doubleValue4;
    } else {
      fly -= doubleValue4;
    }
    return fly;
  }
}
