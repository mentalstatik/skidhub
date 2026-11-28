package water.client.internal;

import java.awt.Color;
import water.client.legacy.module.InterfaceModule;
import water.client.module.FeatureModule;

public final class ThemeSettings {
  private static ThemeSettings.Mode mode;
  private static boolean enabled;
  private static float[] amountArray;
  private static int[] countArray;
  private static ThemeSettings.Mode primaryMode;
  private static float amount;
  private static long updatedAtMillis;
  private static int color;
  private static int colorCount;
  private static boolean value;
  private static final int[] COUNT_ARRAY = new int[6];
  private static final int[][] COUNT_ARRAY_ARRAY = new int[10][];
  private static final int[] COUNT_ARRAYCountArray = new int[] {16777215};
  private static int[] primaryCountArray;
  private static int count = 1;
  private static int primaryCount = 1;
  private static boolean primaryEnabled;
  private static long timestamp;
  private static long primaryTimestamp = Long.MIN_VALUE;
  private static int[] secondaryCountArray;
  private static final int[] primaryCOUNT_ARRAY = new int[7];
  private static double distance = 0.0;
  private static long updatedAtMillisTimestamp = 0L;
  private static float primaryAmount;
  private static float secondaryAmount = Float.NaN;
  private static float tertiaryAmount = Float.NaN;
  private static float quaternaryAmount = Float.NaN;

  private ThemeSettings() {}

  private static float computeAmount(float floatValue) {
    return floatValue - (float) Math.floor(floatValue);
  }

  public static int computeCount(float floatValue) {
    return computeAmount(4, floatValue);
  }

  private static int computeAmount(int index, float floatValue) {
    computeAmountForColorSetting();
    if (mode == ThemeSettings.Mode.THEMES) {
      return computeCountAndComputeCountForThemeColors(index, floatValue);
    }
    int intValue = Math.max(0, Math.min(255, Math.round(floatValue)));
    if (intValue <= 0) {
      return 0;
    }
    if (mode == ThemeSettings.Mode.RAINBOW) {
      return intValue << 24 | computeAmount()[index] & 16777215;
    }
    float floatValue2 = getAmountAndCurrentTimeMillis();
    int intValue2 = (enabled ? computeAmount() : countArray)[index];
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
    return computeAmount(5, floatValue);
  }

  public static int computeCountAndComputeAmount(float floatValue) {
    return computeAmount(6, floatValue);
  }

  private static float computeAmountWithAmount(float floatValue) {
    return floatValue < 0.0F ? 0.0F : (floatValue > 1.0F ? 1.0F : floatValue);
  }

  private static int computeAmount(int intValue, float floatValue, float floatValue2) {
    float[] floatValues = new float[3];
    Color.RGBtoHSB(intValue >> 16 & 0xFF, intValue >> 8 & 0xFF, intValue & 0xFF, floatValues);
    float floatValue3 = floatValues[0];
    float floatValue4 = floatValues[1] * floatValue;
    return Color.HSBtoRGB(
            floatValue3, computeAmountWithAmount(floatValue4), floatValues[2] * floatValue2)
        & 16777215;
  }

  public static int computeCount(int intValue, float floatValue) {
    return ThemeColors.computeCount(intValue, floatValue);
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
    return ThemeColors.computeCountWithCountAmount(intValue, floatValue);
  }

  public static void getFloat() {
    InterfaceModule instanceForINSTANCE = InterfaceModule.getINSTANCEForINSTANCE();
    float floatValue =
        instanceForINSTANCE == null
            ? 1.0F
            : Math.max(0.1F, instanceForINSTANCE.rainbowSpeedSetting.getFloat());
    long updatedAtMillisTimestamp2 = System.currentTimeMillis();
    if (updatedAtMillisTimestamp != 0L) {
      long longValue = updatedAtMillisTimestamp2 - updatedAtMillisTimestamp;
      if (longValue < 0L) {
        longValue = 0L;
      } else if (longValue > 200L) {
        longValue = 200L;
      }
      distance = (distance + (float) longValue * floatValue / 6000.0);
      distance = (distance - Math.floor(distance));
    }
    updatedAtMillisTimestamp = updatedAtMillisTimestamp2;
    primaryAmount = ((float) distance);
    timestamp = (timestamp + 1L);
    primaryTimestamp = Long.MIN_VALUE;
  }

  public static int computeCountForThemeSettings(float floatValue) {
    return computeAmount(0, floatValue);
  }

  public static int primaryComputeCount(float floatValue) {
    return computeAmount(2, floatValue);
  }

  public static int secondaryComputeCount(float floatValue) {
    return computeAmount(1, floatValue);
  }

  public static int tertiaryComputeCount(float floatValue) {
    return computeAmount(3, floatValue);
  }

  private static int computeAmount(
      int intValue, float floatValue, float floatValue2, float floatValue3) {
    float[] floatValues = new float[3];
    Color.RGBtoHSB(intValue >> 16 & 0xFF, intValue >> 8 & 0xFF, intValue & 0xFF, floatValues);
    float floatValue4 = floatValues[0];
    float floatValue5 = floatValues[1] * floatValue;
    float floatValue6 = computeAmountWithAmount(floatValue5);
    float floatValue7 = floatValues[2] * floatValue2 + floatValue3;
    return Color.HSBtoRGB(floatValue4, floatValue6, computeAmountWithAmount(floatValue7))
        & 16777215;
  }

  public static int[] computeCountForCOUNT_ARRAYCountArray() {
    int[] intValues = computeAmountForSecondaryCountArray();
    if (intValues != null && intValues.length != 0) {
      return intValues;
    }
    COUNT_ARRAYCountArray[0] = computeCountForThemeSettings(255.0F) & 16777215;
    return COUNT_ARRAYCountArray;
  }

  private static float[] computeAmountArray() {
    if (mode == ThemeSettings.Mode.THEMES) {
      int[] intValues = computeCountAndComputeCountForThemeColors();
      return computeAmountArray(intValues);
    }
    float floatValue = getAmountAndCurrentTimeMillis();
    int[] intValues2 = enabled ? computeAmount() : countArray;
    float[] floatValues = new float[21];
    for (int index = 0; index < 7; index++) {
      int index2 = index * 3;
      int intValue = intValues2[index];
      floatValues[index2] =
          amountArray[index2] + ((intValue >>> 16 & 0xFF) - amountArray[index2]) * floatValue;
      floatValues[index2 + 1] =
          amountArray[index2 + 1]
              + ((intValue >>> 8 & 0xFF) - amountArray[index2 + 1]) * floatValue;
      floatValues[index2 + 2] =
          amountArray[index2 + 2] + ((intValue & 0xFF) - amountArray[index2 + 2]) * floatValue;
    }
    return floatValues;
  }

  private static int computeAmount(int[] intValues, float floatValue) {
    if (intValues != null && intValues.length != 0) {
      if (intValues.length == 1) {
        return intValues[0] & 16777215;
      }
      float floatValue2 = computeAmountWithAmount(floatValue) * (intValues.length - 1);
      int index = (int) floatValue2;
      if (index > intValues.length - 2) {
        index = intValues.length - 2;
      }
      int intValue = intValues[index];
      int intValue2 = intValues[index + 1];
      float floatValue3 = floatValue2 - index;
      return computeAmount(intValue, intValue2, floatValue3);
    } else {
      return 0;
    }
  }

  public static int computeCount() {
    InterfaceModule instanceForINSTANCE = InterfaceModule.getINSTANCEForINSTANCE();
    float floatValue;
    if (instanceForINSTANCE == null) {
      floatValue = 0.85F;
    } else {
      float value2 = instanceForINSTANCE.rainbowSaturationSetting.getFloat();
      floatValue = computeAmountWithAmount(value2);
    }
    float floatValue3 = primaryAmount + 0.0F;
    float floatValue4 = computeAmount(floatValue3);
    return computeCount(Color.HSBtoRGB(floatValue4, floatValue, 1.0F) & 16777215, 255.0F);
  }

  public static float getPrimaryAmount() {
    return primaryAmount;
  }

  public static int computeCount(float floatValue, float floatValue2) {
    int[] intValues = computeCountForCOUNT_ARRAYCountArray();
    if (intValues.length <= 1) {
      return computeCount(intValues[0] & 16777215, floatValue2);
    }
    float floatValue3 = computeAmountWithAmount(floatValue) * (intValues.length - 1);
    int index = (int) Math.floor(floatValue3);
    if (index > intValues.length - 2) {
      index = intValues.length - 2;
    }
    int intValue = intValues[index];
    int intValue2 = intValues[index + 1];
    float floatValue4 = floatValue3 - index;
    return computeCount(computeAmount(intValue, intValue2, floatValue4), floatValue2);
  }

  public static int[] computeAmount(int intValue, int intValue2, boolean flag) {
    int intValue3 = intValue & 16777215;
    int[] intValues = new int[] {intValue3, 0, 0, 0, 0, 0, 0};
    intValues[1] = computeAmount(intValue3, 0.65F, 1.15F, 0.1F);
    intValues[2] = computeAmount(intValue3, 0.45F, 1.25F, 0.15F);
    intValues[3] = computeAmount(intValue3, 1.05F, 0.78F);
    intValues[4] = computeAmount(intValue3, 1.1F, 0.55F);
    intValues[5] = intValue3;
    intValues[6] = (flag ? intValue2 & 16777215 : intValue3);
    FeatureModule.ensureInitialized();
    return intValues;
  }

  private static int[] computeAmount() {
    InterfaceModule instanceForINSTANCE = InterfaceModule.getINSTANCEForINSTANCE();
    float tertiaryAmount2 =
        instanceForINSTANCE == null ? 0.18F : instanceForINSTANCE.rainbowSpreadSetting.getFloat();
    float quaternaryAmount2 =
        instanceForINSTANCE == null
            ? 0.85F
            : instanceForINSTANCE.rainbowSaturationSetting.getFloat();
    float secondaryAmount2 = primaryAmount;
    if (secondaryAmount2 == secondaryAmount
        && tertiaryAmount2 == tertiaryAmount
        && quaternaryAmount2 == quaternaryAmount) {
      return primaryCOUNT_ARRAY;
    }
    int intValue = Color.HSBtoRGB(secondaryAmount2, quaternaryAmount2, 1.0F) & 16777215;
    int intValue2 =
        Color.HSBtoRGB(computeAmount((secondaryAmount2 + tertiaryAmount2)), quaternaryAmount2, 1.0F)
            & 16777215;
    primaryCOUNT_ARRAY[0] = intValue;
    float floatValue = quaternaryAmount2 * 0.7F;
    primaryCOUNT_ARRAY[1] =
        Color.HSBtoRGB(secondaryAmount2, computeAmountWithAmount(floatValue), 1.0F) & 16777215;
    floatValue = quaternaryAmount2 * 0.5F;
    primaryCOUNT_ARRAY[2] =
        Color.HSBtoRGB(secondaryAmount2, computeAmountWithAmount(floatValue), 1.0F) & 16777215;
    primaryCOUNT_ARRAY[3] = Color.HSBtoRGB(secondaryAmount2, quaternaryAmount2, 0.8F) & 16777215;
    primaryCOUNT_ARRAY[4] = Color.HSBtoRGB(secondaryAmount2, quaternaryAmount2, 0.6F) & 16777215;
    primaryCOUNT_ARRAY[5] = intValue;
    primaryCOUNT_ARRAY[6] = intValue2;
    secondaryAmount = secondaryAmount2;
    tertiaryAmount = tertiaryAmount2;
    quaternaryAmount = quaternaryAmount2;
    return primaryCOUNT_ARRAY;
  }

  public static int max() {
    return Math.max(1, computeCountForCOUNT_ARRAYCountArray().length);
  }

  private static float getAmountForThemeSettings() {
    if (mode == ThemeSettings.Mode.RAINBOW) {
      return 1.0F;
    }
    if (mode != ThemeSettings.Mode.TRANSITION) {
      return 0.0F;
    }
    float floatValue = primaryMode == ThemeSettings.Mode.RAINBOW ? 1.0F : 0.0F;
    return amount + (floatValue - amount) * getAmountAndCurrentTimeMillis();
  }

  private static int[] computeCountAndINSTANCEForINSTANCE() {
    InterfaceModule instanceForINSTANCE = InterfaceModule.getINSTANCEForINSTANCE();
    int[] intValues = instanceForINSTANCE == null ? null : instanceForINSTANCE.getColor();
    if (intValues != null && intValues.length != 0) {
      return intValues;
    }
    COUNT_ARRAYCountArray[0] = computeCountForThemeSettings(255.0F) & 16777215;
    return COUNT_ARRAYCountArray;
  }

  private static void computeAmountArray(int[] countArray2, boolean enabled2) {
    amountArray = computeAmountArray();
    amount = getAmountForThemeSettings();
    if (primaryEnabled) {
      primaryCountArray = COUNT_ARRAY.clone();
    } else {
      primaryCountArray = (new int[6]);
      int[] intValues = computeCountAndINSTANCEForINSTANCE();
      int[] intValues2 = primaryCountArray;
      computeAmount(intValues, intValues2);
    }
    count = primaryCount;
    countArray = countArray2;
    enabled = enabled2;
    updatedAtMillis = System.currentTimeMillis();
    mode = ThemeSettings.Mode.TRANSITION;
  }

  private static int[] computeCountAndComputeCountForThemeColors() {
    return new int[] {
      ThemeColors.computeCountForThemeColors(255.0F) & 16777215,
      ThemeColors.secondaryComputeCount(255.0F) & 16777215,
      ThemeColors.primaryComputeCount(255.0F) & 16777215,
      ThemeColors.tertiaryComputeCount(255.0F) & 16777215,
      ThemeColors.computeCount(255.0F) & 16777215,
      ThemeColors.computeCountWithAmount(255.0F) & 16777215,
      ThemeColors.computeCountAndAmount(255.0F) & 16777215
    };
  }

  private static void computeAmountForColorSetting() {
    InterfaceModule instanceForINSTANCE = InterfaceModule.getINSTANCEForINSTANCE();
    boolean flag = instanceForINSTANCE == null || instanceForINSTANCE.isClientColor();
    boolean flag2 =
        instanceForINSTANCE != null && instanceForINSTANCE.isClientColorForClientColorSetting();
    ThemeSettings.Mode primaryMode2 =
        flag
            ? ThemeSettings.Mode.THEMES
            : (flag2 ? ThemeSettings.Mode.RAINBOW : ThemeSettings.Mode.CUSTOM);
    boolean flag3 = false;
    boolean flag4 = false;
    int[] intValues;
    if (primaryMode2 == ThemeSettings.Mode.THEMES) {
      intValues = computeCountAndComputeCountForThemeColors();
    } else if (primaryMode2 == ThemeSettings.Mode.RAINBOW) {
      intValues = computeAmount();
      flag3 = true;
    } else {
      int color2 = instanceForINSTANCE.colorSetting.getColor();
      int color3 = instanceForINSTANCE.color2Setting.getColor();
      boolean value2 = instanceForINSTANCE.secondColorSetting.getValue();
      intValues = computeAmount(color2, color3, value2);
      flag4 = color2 != color || color3 != colorCount || value2 != value;
      color = color2;
      colorCount = color3;
      value = value2;
    }
    if (primaryMode2 == primaryMode2) {
      if (primaryMode2 == ThemeSettings.Mode.CUSTOM && flag4) {
        computeAmountArray(intValues, false);
        primaryMode = ThemeSettings.Mode.CUSTOM;
      }
    } else if (primaryMode2 == ThemeSettings.Mode.TRANSITION && primaryMode == primaryMode2) {
      countArray = intValues;
      enabled = flag3;
      if (getAmountAndCurrentTimeMillis() >= 1.0F) {}
    } else {
      computeAmountArray(intValues, flag3);
      primaryMode = primaryMode2;
    }
  }

  public static int[] computeAmountForSecondaryCountArray() {
    if (primaryTimestamp == timestamp && secondaryCountArray != null) {
      return secondaryCountArray;
    }
    computeAmountForColorSetting();
    int[] secondaryCountArray2 = computeCountAndAmount();
    int[] intValues = COUNT_ARRAY;
    computeAmount(secondaryCountArray2, intValues);
    primaryEnabled = true;
    primaryCount = Math.max(1, secondaryCountArray2.length);
    secondaryCountArray = secondaryCountArray2;
    primaryTimestamp = timestamp;
    return secondaryCountArray2;
  }

  public static float getAmount() {
    computeAmountForColorSetting();
    return getAmountForThemeSettings();
  }

  private static int[] computeCountAndAmount() {
    int[] intValues = computeCountAndINSTANCEForINSTANCE();
    float floatValue;
    if (mode == ThemeSettings.Mode.TRANSITION
        && primaryCountArray != null
        && (floatValue = getAmountAndCurrentTimeMillis()) < 1.0F) {
      int index = Math.max(Math.max(1, count), intValues.length);
      int[] intValues2 = COUNT_ARRAY_ARRAY[index];
      if (intValues2 == null) {
        intValues2 = new int[index];
        COUNT_ARRAY_ARRAY[index] = intValues2;
      }
      for (int index2 = 0; index2 < index; index2++) {
        float floatValue2 = index <= 1 ? 0.0F : (float) index2 / (index - 1);
        int[] intValues3 = primaryCountArray;
        int intValue = computeAmount(intValues3, floatValue2);
        int intValue2 = computeAmount(intValues, floatValue2);
        intValues2[index2] = computeAmount(intValue, intValue2, floatValue);
      }
      return intValues2;
    } else {
      return intValues;
    }
  }

  private static void computeAmount(int[] intValues, int[] intValues2) {
    for (int index = 0; index < intValues2.length; index++) {
      float floatValue = intValues2.length <= 1 ? 0.0F : (float) index / (intValues2.length - 1);
      intValues2[index] = computeAmount(intValues, floatValue);
    }
  }

  public static boolean canComputeAmount() {
    computeAmountForColorSetting();
    return mode == ThemeSettings.Mode.TRANSITION && getAmountAndCurrentTimeMillis() < 1.0F;
  }

  public static int computeCountAndComputeAmount() {
    return 0xFF000000 | computeAmount(0, 255.0F) & 16777215;
  }

  private static int computeCountAndComputeCountForThemeColors(int intValue, float floatValue) {
    int intValue2;
    switch (intValue) {
      case 0:
        intValue2 = ThemeColors.computeCountForThemeColors(floatValue);
        break;
      case 1:
        intValue2 = ThemeColors.secondaryComputeCount(floatValue);
        break;
      case 2:
        intValue2 = ThemeColors.primaryComputeCount(floatValue);
        break;
      case 3:
        intValue2 = ThemeColors.tertiaryComputeCount(floatValue);
        break;
      case 4:
        intValue2 = ThemeColors.computeCount(floatValue);
        break;
      case 5:
        intValue2 = ThemeColors.computeCountWithAmount(floatValue);
        break;
      default:
        intValue2 = ThemeColors.computeCountAndAmount(floatValue);
    }
    return intValue2;
  }

  private static int computeAmount(int intValue, int intValue2, float floatValue) {
    float floatValue2 = computeAmountWithAmount(floatValue);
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

  private static float getAmountAndCurrentTimeMillis() {
    float floatValue = (float) (System.currentTimeMillis() - updatedAtMillis) / 500.0F;
    if (floatValue <= 0.0F) {
      return 0.0F;
    } else {
      return floatValue >= 1.0F ? 1.0F : floatValue * floatValue * (3.0F - 2.0F * floatValue);
    }
  }

  static {
    mode = ThemeSettings.Mode.THEMES;
    int[] intValues = ThemePreset.WATERCLIENT.shades();
    amountArray = computeAmountArray(intValues);
    countArray = ThemePreset.WATERCLIENT.shades();
    primaryMode = ThemeSettings.Mode.THEMES;
    updatedAtMillis = (System.currentTimeMillis() - 10000L);
  }

  public static void ensureInitialized() {}

  public enum Mode {
    THEMES,
    CUSTOM,
    RAINBOW,
    TRANSITION;
  }
}
