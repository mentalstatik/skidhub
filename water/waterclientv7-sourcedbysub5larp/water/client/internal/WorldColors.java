package water.client.internal;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import water.client.module.FeatureModule;

@Environment(EnvType.CLIENT)
public class WorldColors {
  public int computeCount(int intValue, int intValue2, double doubleValue) {
    if (doubleValue < 0.0) {
      doubleValue = 0.0;
    }
    if (doubleValue > 1.0) {
      doubleValue = 1.0;
    }
    int intValue3 = intValue >> 24 & 0xFF;
    int intValue4 = intValue2 >> 24 & 0xFF;
    if (intValue3 == 0) {
      intValue3 = 255;
    }
    if (intValue4 == 0) {
      intValue4 = 255;
    }
    int intValue5 =
        (int)
            Math.round(
                (intValue >> 16 & 0xFF)
                    + ((intValue2 >> 16 & 0xFF) - (intValue >> 16 & 0xFF)) * doubleValue);
    int intValue6 =
        (int)
            Math.round(
                (intValue >> 8 & 0xFF)
                    + ((intValue2 >> 8 & 0xFF) - (intValue >> 8 & 0xFF)) * doubleValue);
    int intValue7 =
        (int)
            Math.round((intValue & 0xFF) + ((intValue2 & 0xFF) - (intValue & 0xFF)) * doubleValue);
    int intValue8 = (int) Math.round(intValue3 + (intValue4 - intValue3) * doubleValue);
    return this.computeCountWithCountCountCount(intValue5, intValue6, intValue7, intValue8);
  }

  public int computeCount(int intValue, int intValue2, int intValue3) {
    return this.computeCountWithCountCountCount(intValue, intValue2, intValue3, 255);
  }

  public static int computeCount(int intValue, double doubleValue) {
    int intValue2 = (int) Math.round(doubleValue * 255.0);
    return intValue2 << 24 | (intValue & 16777215);
  }

  public int computeCountWithCountCountCount(
      int intValue, int intValue2, int intValue3, int intValue4) {
    FeatureModule.ensureInitialized();
    return ((intValue4 & 0xFF) << 24
        | (intValue & 0xFF) << 16
        | (intValue2 & 0xFF) << 8
        | intValue3 & 0xFF);
  }

  public static int computeCount(int intValue, int intValue2, int intValue3, int intValue4) {
    return new WorldColors()
        .computeCountWithCountCountCount(intValue, intValue2, intValue3, intValue4);
  }

  public static int alpha(int intValue) {
    return intValue >>> 24 & 0xFF;
  }

  public static int red(int intValue) {
    return intValue >>> 16 & 0xFF;
  }

  public static int green(int intValue) {
    return intValue >>> 8 & 0xFF;
  }

  public static int blue(int intValue) {
    return intValue & 0xFF;
  }

  public static int computeCount(int intValue, int intValue2, float floatValue) {
    if (floatValue <= 0.0F) {
      return intValue;
    }
    if (floatValue >= 1.0F) {
      return intValue2;
    }
    int intValue3 =
        Math.round(
            (intValue >>> 24 & 0xFF)
                + ((intValue2 >>> 24 & 0xFF) - (intValue >>> 24 & 0xFF)) * floatValue);
    int intValue4 =
        Math.round(
            (intValue >>> 16 & 0xFF)
                + ((intValue2 >>> 16 & 0xFF) - (intValue >>> 16 & 0xFF)) * floatValue);
    int intValue5 =
        Math.round(
            (intValue >>> 8 & 0xFF)
                + ((intValue2 >>> 8 & 0xFF) - (intValue >>> 8 & 0xFF)) * floatValue);
    int intValue6 =
        Math.round((intValue & 0xFF) + ((intValue2 & 0xFF) - (intValue & 0xFF)) * floatValue);
    return (intValue3 & 0xFF) << 24
        | (intValue4 & 0xFF) << 16
        | (intValue5 & 0xFF) << 8
        | intValue6 & 0xFF;
  }
}
