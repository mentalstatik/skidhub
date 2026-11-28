package water.client.internal;

import java.awt.Color;
import net.minecraft.util.math.ColorHelper;
import net.minecraft.util.math.MathHelper;
import water.client.module.FeatureModule;

public final class ColorUtils {
  public static final int rGB = new Color(64, 255, 64).getRGB();
  public static final int rGBCount = new Color(255, 255, 64).getRGB();
  public static final int primaryRGB = new Color(255, 128, 32).getRGB();
  public static final int secondaryRGB = new Color(255, 64, 64).getRGB();
  private static final long e = 360L;

  private ColorUtils() {}

  public static int red(int intValue) {
    return intValue >> 16 & 0xFF;
  }

  public static int alpha(int intValue) {
    return intValue >> 24 & 0xFF;
  }

  public static int clamp(int intValue) {
    float floatValue = computeCountAndCurrentTimeMillis(intValue);
    float floatValue2 = (floatValue + intValue * 90.0F) % 360.0F;
    int intValue2 =
        Color.HSBtoRGB(
            floatValue2 / 360.0F,
            MathHelper.clamp(0.7F, 0.0F, 1.0F),
            MathHelper.clamp(0.7F, 0.0F, 1.0F));
    return clamp(intValue2, MathHelper.clamp(255, 0, 255));
  }

  public static float computeCountWithCount(int intValue) {
    return green(intValue) / 255.0F;
  }

  public static float computeCountAndBlueWithCount(int intValue) {
    return blueWithCount(intValue) / 255.0F;
  }

  public static float computeCountAndRed(int intValue) {
    return red(intValue) / 255.0F;
  }

  public static int clamp(int intValue, int value) {
    return MathHelper.clamp(value, 0, 255) << 24 | intValue & 16777215;
  }

  public static float computeCountAndAlpha(int intValue) {
    return alpha(intValue) / 255.0F;
  }

  public static int getArgb(int intValue, int intValue2, float value) {
    float delta = MathHelper.clamp(value, 0.0F, 1.0F);
    return getArgbWithCountCountCount(
        MathHelper.lerp(delta, red(intValue), red(intValue2)),
        MathHelper.lerp(delta, green(intValue), green(intValue2)),
        MathHelper.lerp(delta, blueWithCount(intValue), blueWithCount(intValue2)),
        MathHelper.lerp(delta, alpha(intValue), alpha(intValue2)));
  }

  public static int getArgbWithCountCountAmount(int intValue, int intValue2, float floatValue) {
    return getArgbAndClamp(intValue, intValue2, floatValue);
  }

  public static int getArgb(int intValue, int intValue2, int intValue3, int intValue4) {
    return getArgbWithCountCountCount(intValue, intValue2, intValue3, intValue4);
  }

  public static float[] computeAmountArray(int intValue) {
    float[] floatValues =
        new float[] {
          (intValue >> 16 & 0xFF) / 255.0F,
          (intValue >> 8 & 0xFF) / 255.0F,
          (intValue & 0xFF) / 255.0F,
          (intValue >> 24 & 0xFF) / 255.0F
        };
    FeatureModule.ensureInitialized();
    return floatValues;
  }

  public static int alphaWithCount(int intValue) {
    return intValue >> 24 & 0xFF;
  }

  public static int[] computeCountAndGreen(int intValue) {
    return new int[] {red(intValue), green(intValue), blueWithCount(intValue)};
  }

  public static int clampWithCount(int intValue) {
    return intValue & 16777215 | MathHelper.clamp(255, 0, 255) << 24;
  }

  public static int blueWithCount(int intValue) {
    return intValue & 0xFF;
  }

  public static int green(int intValue) {
    return intValue >> 8 & 0xFF;
  }

  public static int getStartsWith(String text) {
    if (!text.startsWith("#")) {
      return getRGB();
    }
    int intValue = Integer.parseInt(text.substring(1), 16);
    return clampWithCount(intValue);
  }

  public static int getArgb(int intValue, int intValue2) {
    return getArgbWithCountCountCount(intValue, intValue, intValue, intValue2);
  }

  public static int computeCount(int intValue) {
    return getArgb(intValue, intValue, intValue);
  }

  public static int getArgb(int intValue, int intValue2, int intValue3) {
    return getArgbWithCountCountCount(intValue, intValue2, intValue3, 255);
  }

  public static int getArgbWithCountCountCount(int value, int value2, int value3, int value4) {
    return ColorHelper.getArgb(
        MathHelper.clamp(value4, 0, 255),
        MathHelper.clamp(value, 0, 255),
        MathHelper.clamp(value2, 0, 255),
        MathHelper.clamp(value3, 0, 255));
  }

  public static int computeCount(int intValue, float floatValue) {
    return getArgb(intValue, Math.round(floatValue * 255.0F));
  }

  public static int getArgbAndClamp(int intValue, int intValue2, float value) {
    float floatValue = MathHelper.clamp(value, 0.0F, 1.0F);
    int intValue3 = computeDoubleValue(redWithCount(intValue), redWithCount(intValue2), floatValue);
    int intValue4 =
        computeDoubleValue(greenWithCount(intValue), greenWithCount(intValue2), floatValue);
    int intValue5 = computeDoubleValue(blue(intValue), blue(intValue2), floatValue);
    int intValue6 =
        computeDoubleValue(alphaWithCount(intValue), alphaWithCount(intValue2), floatValue);
    return getArgbWithCountCountCount(intValue3, intValue4, intValue5, intValue6);
  }

  public static int getRGB() {
    return new Color(255, 255, 255, 255).getRGB();
  }

  public static int getRGBForColorUtils() {
    return new Color(130, 100, 210, 255).getRGB();
  }

  public static int primaryGetRGB() {
    return new Color(91, 63, 212, 255).getRGB();
  }

  public static int secondaryGetRGB() {
    return new Color(26, 26, 26, 255).getRGB();
  }

  public static int getArgb(int argb, float floatValue) {
    return ColorHelper.getArgb(
        (int) (ColorHelper.getAlpha(argb) * (floatValue / 255.0F)),
        ColorHelper.getRed(argb),
        ColorHelper.getGreen(argb),
        ColorHelper.getBlue(argb));
  }

  public static int computeCountAndCurrentTimeMillis(int intValue) {
    long longValue = System.currentTimeMillis();
    return (int) ((longValue / Math.max(1, 10) + intValue) % e);
  }

  public static Double computeDoubleValue(
      double doubleValue, double doubleValue2, double doubleValue3) {
    return doubleValue + (doubleValue2 - doubleValue) * doubleValue3;
  }

  public static int[] computeCount(int intValue, int intValue2, int intValue3) {
    int intValue4 = Math.max(0, intValue3);
    int[] intValues = new int[intValue4];
    if (intValue4 == 0) {
      return intValues;
    }
    if (intValue4 == 1) {
      intValues[0] = intValue;
      return intValues;
    }
    for (int index = 0; index < intValue4; index++) {
      intValues[index] = getArgb(intValue, intValue2, (float) index / (intValue4 - 1));
    }
    return intValues;
  }

  public static int computeDoubleValue(int intValue, int intValue2, double doubleValue) {
    return computeDoubleValue((double) intValue, (double) intValue2, doubleValue).intValue();
  }

  public static int getArgb(int intValue, float floatValue, float floatValue2) {
    return getArgbWithCountCountCount(
        red(intValue),
        Math.min(255, Math.round(green(intValue) / floatValue)),
        Math.min(255, Math.round(blueWithCount(intValue) / floatValue)),
        Math.round(alpha(intValue) * floatValue2));
  }

  public static int redWithCount(int intValue) {
    return intValue >> 16 & 0xFF;
  }

  public static int greenWithCount(int intValue) {
    return intValue >> 8 & 0xFF;
  }

  public static int blue(int intValue) {
    return intValue & 0xFF;
  }
}
