package water.client.internal;

import java.awt.Color;
import water.client.module.FeatureModule;

public class GuiColorMath {
  public static int clamp(int intValue, float floatValue) {
    int intValue2 =
        intValue & 16777215
            | Math.round((intValue >>> 24 & 0xFF) * Math.clamp(floatValue, 0.0F, 1.0F)) << 24;
    FeatureModule.ensureInitialized();
    return intValue2;
  }

  public static int computeCount(int intValue, int intValue2, float floatValue) {
    int intValue3 = 0;
    for (byte byteValue = 0; byteValue <= 24; byteValue += 8) {
      intValue3 |=
          Math.round(
                  (intValue >>> byteValue & 0xFF) * (1.0F - floatValue)
                      + (intValue2 >>> byteValue & 0xFF) * floatValue)
              << byteValue;
    }
    return intValue3;
  }

  public static int computeCount(int intValue, float floatValue) {
    return computeCount(intValue, intValue & 0xFF000000 | 16777215, floatValue);
  }

  public static float[] RGBtoHSB(int intValue) {
    float[] floatValues =
        Color.RGBtoHSB(intValue >> 16 & 0xFF, intValue >> 8 & 0xFF, intValue & 0xFF, null);
    floatValues[0] *= 360.0F;
    return floatValues;
  }

  public static int HSBtoRGB(float floatValue, float floatValue2, float floatValue3) {
    return Color.HSBtoRGB(floatValue / 360.0F, floatValue2, floatValue3);
  }
}
