package water.client.internal;

public final class ThemeColors {
  private static ThemePreset WATERCLIENT;
  private static int[] countArray;
  private static float[] amountArray;
  private static int[] primaryCountArray;
  private static long updatedAtMillis;

  private ThemeColors() {}

  public static void resetTertiaryEnabled(ThemePreset WATERCLIENT2) {
    ThemeSettings.ensureInitialized();
    if (WATERCLIENT2 != null && WATERCLIENT2 != WATERCLIENT) {
      amountArray = getAmount();
      primaryCountArray = palette();
      WATERCLIENT = WATERCLIENT2;
      countArray = WATERCLIENT2.shades();
      updatedAtMillis = System.currentTimeMillis();
      ConfigManager.createDirectories();
    }
  }

  public static ThemePreset getWATERCLIENT() {
    return WATERCLIENT;
  }

  public static int computeCount(float floatValue) {
    return getAmount(4, floatValue);
  }

  private static int computeCount(int intValue, int intValue2, float floatValue) {
    ThemeSettings.ensureInitialized();
    float floatValue2 = floatValue < 0.0F ? 0.0F : (floatValue > 1.0F ? 1.0F : floatValue);
    int intValue3 =
        Math.round(
            (intValue >> 16 & 0xFF)
                + ((intValue2 >> 16 & 0xFF) - (intValue >> 16 & 0xFF)) * floatValue2);
    int intValue4 =
        Math.round(
            (intValue >> 8 & 0xFF)
                + ((intValue2 >> 8 & 0xFF) - (intValue >> 8 & 0xFF)) * floatValue2);
    int intValue5 =
        Math.round((intValue & 0xFF) + ((intValue2 & 0xFF) - (intValue & 0xFF)) * floatValue2);
    return intValue3 << 16 | intValue4 << 8 | intValue5;
  }

  private static int getAmount(int index, float floatValue) {
    ThemeSettings.ensureInitialized();
    int intValue = Math.max(0, Math.min(255, Math.round(floatValue)));
    if (intValue <= 0) {
      return 0;
    }
    int intValue2 = countArray[index];
    float floatValue2 = getAmountAndCurrentTimeMillis();
    if (floatValue2 >= 1.0F) {
      return intValue << 24 | intValue2 & 16777215;
    }
    int index2 = index * 3;
    int intValue3 =
        Math.round(
            amountArray[index2] + ((intValue2 >>> 16 & 0xFF) - amountArray[index2]) * floatValue2);
    int intValue4 =
        Math.round(
            amountArray[index2 + 1]
                + ((intValue2 >>> 8 & 0xFF) - amountArray[index2 + 1]) * floatValue2);
    int intValue5 =
        Math.round(
            amountArray[index2 + 2] + ((intValue2 & 0xFF) - amountArray[index2 + 2]) * floatValue2);
    return intValue << 24 | intValue3 << 16 | intValue4 << 8 | intValue5;
  }

  public static int computeCountWithAmount(float floatValue) {
    return getAmount(5, floatValue);
  }

  public static int computeCountAndAmount(float floatValue) {
    return getAmount(6, floatValue);
  }

  public static int computeCount(int intValue, float floatValue) {
    ThemeSettings.ensureInitialized();
    int intValue2 = Math.max(0, Math.min(255, Math.round(floatValue)));
    return intValue2 <= 0 ? 0 : intValue2 << 24 | intValue & 16777215;
  }

  private static float[] computeAmountArray(int[] intValues) {
    float[] floatValues = new float[21];
    for (int index = 0; index < 7; index++) {
      floatValues[index * 3] = intValues[index] >>> 16 & 0xFF;
      floatValues[index * 3 + 1] = intValues[index] >>> 8 & 0xFF;
      floatValues[index * 3 + 2] = intValues[index] & 0xFF;
    }
    return floatValues;
  }

  public static int computeCountWithCountAmount(int intValue, float floatValue) {
    ThemeSettings.ensureInitialized();
    float floatValue2 = floatValue < 0.0F ? 0.0F : (floatValue > 1.0F ? 1.0F : floatValue);
    int intValue2 =
        Math.round((intValue >>> 24 & 0xFF) + (255 - (intValue >>> 24 & 0xFF)) * floatValue2);
    int intValue3 =
        Math.round((intValue >>> 16 & 0xFF) + (255 - (intValue >>> 16 & 0xFF)) * floatValue2);
    int intValue4 =
        Math.round((intValue >>> 8 & 0xFF) + (80 - (intValue >>> 8 & 0xFF)) * floatValue2);
    int intValue5 = Math.round((intValue & 0xFF) + (80 - (intValue & 0xFF)) * floatValue2);
    return intValue2 <= 0 ? 0 : intValue2 << 24 | intValue3 << 16 | intValue4 << 8 | intValue5;
  }

  public static int computeCountForThemeColors(float floatValue) {
    return getAmount(0, floatValue);
  }

  public static int primaryComputeCount(float floatValue) {
    return getAmount(2, floatValue);
  }

  public static int secondaryComputeCount(float floatValue) {
    return getAmount(1, floatValue);
  }

  public static int tertiaryComputeCount(float floatValue) {
    return getAmount(3, floatValue);
  }

  private static float[] getAmount() {
    float floatValue = getAmountAndCurrentTimeMillis();
    float[] floatValues = new float[21];
    ThemeSettings.ensureInitialized();
    int[] intValues = countArray;
    for (int index = 0; index < 7; index++) {
      int index2 = index * 3;
      floatValues[index2] =
          amountArray[index2]
              + ((intValues[index] >>> 16 & 0xFF) - amountArray[index2]) * floatValue;
      floatValues[index2 + 1] =
          amountArray[index2 + 1]
              + ((intValues[index] >>> 8 & 0xFF) - amountArray[index2 + 1]) * floatValue;
      floatValues[index2 + 2] =
          amountArray[index2 + 2]
              + ((intValues[index] & 0xFF) - amountArray[index2 + 2]) * floatValue;
    }
    return floatValues;
  }

  private static int computeCount(int[] intValues, float floatValue) {
    ThemeSettings.ensureInitialized();
    if (intValues != null && intValues.length != 0) {
      if (intValues.length == 1) {
        return intValues[0] & 16777215;
      }
      float floatValue2 =
          (floatValue < 0.0F ? 0.0F : (floatValue > 1.0F ? 1.0F : floatValue))
              * (intValues.length - 1);
      int index = (int) Math.floor(floatValue2);
      int index2 = Math.min(index + 1, intValues.length - 1);
      int intValue = intValues[index];
      int intValue2 = intValues[index2];
      return computeCount(intValue, intValue2, (floatValue2 - index));
    } else {
      return 0;
    }
  }

  public static int[] palette() {
    int[] intValues = WATERCLIENT.palette();
    ThemeSettings.ensureInitialized();
    float floatValue = getAmountAndCurrentTimeMillis();
    if (floatValue >= 1.0F) {
      return intValues;
    }
    int intValue = Math.max(intValues.length, primaryCountArray.length);
    int[] intValues2 = new int[intValue];
    for (int index = 0; index < intValue; index++) {
      float floatValue2 = intValue <= 1 ? 0.0F : (float) index / (intValue - 1);
      int[] intValues3 = primaryCountArray;
      int intValue2 = computeCount(intValues3, floatValue2);
      int intValue3 = computeCount(intValues, floatValue2);
      intValues2[index] = computeCount(intValue2, intValue3, floatValue);
    }
    return intValues2;
  }

  public static int computeCount() {
    return 0xFF000000 | getAmount(0, 255.0F) & 16777215;
  }

  private static float getAmountAndCurrentTimeMillis() {
    ThemeSettings.ensureInitialized();
    float floatValue = (float) (System.currentTimeMillis() - updatedAtMillis) / 500.0F;
    if (floatValue <= 0.0F) {
      return 0.0F;
    } else {
      return floatValue >= 1.0F ? 1.0F : floatValue * floatValue * (3.0F - 2.0F * floatValue);
    }
  }

  static {
    WATERCLIENT = ThemePreset.WATER;
    countArray = ThemePreset.WATER.shades();
    int[] intValues = ThemePreset.WATER.shades();
    amountArray = computeAmountArray(intValues);
    primaryCountArray = ThemePreset.WATER.palette();
    updatedAtMillis = (System.currentTimeMillis() - 10000L);
  }
}
