package water.client.internal;

import java.awt.Color;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.DelayQueue;
import java.util.concurrent.Delayed;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.util.math.MathHelper;
import org.lwjgl.opengl.GL11;
import water.client.module.FeatureModule;

@Environment(EnvType.CLIENT)
public final class AlternateColorUtils {
  private static final ConcurrentHashMap<
          AlternateColorUtils.ColorKey, AlternateColorUtils.CachedColor>
      CACHED_COLORS_BY_COLOR_KEY = new ConcurrentHashMap<>();
  private static ScheduledExecutorService scheduledExecutorService;
  private static final DelayQueue<AlternateColorUtils.CachedColor> CACHED_COLORS =
      new DelayQueue<>();
  private static final String elementCodec = "This is a utility class and cannot be instantiated";

  private static synchronized ScheduledExecutorService getCacheCleaner() {
    if (scheduledExecutorService == null) {
      scheduledExecutorService = Executors.newScheduledThreadPool(1);
      scheduledExecutorService.scheduleWithFixedDelay(
          () -> {
            for (AlternateColorUtils.CachedColor cachedColor = CACHED_COLORS.poll();
                cachedColor != null;
                cachedColor = CACHED_COLORS.poll()) {
              if (cachedColor.isExpired()) {
                CACHED_COLORS_BY_COLOR_KEY.remove(cachedColor.getKey());
              }
            }
          },
          0L,
          1L,
          TimeUnit.SECONDS);
    }
    return scheduledExecutorService;
  }

  public static int getColor(int intValue, int intValue2, float floatValue) {
    int count =
        AlternateMathUtils.computeCount(intValue >> 16 & 0xFF, intValue2 >> 16 & 0xFF, floatValue);
    int count2 =
        AlternateMathUtils.computeCount(intValue >> 8 & 0xFF, intValue2 >> 8 & 0xFF, floatValue);
    int count3 = AlternateMathUtils.computeCount(intValue & 0xFF, intValue2 & 0xFF, floatValue);
    int count4 =
        AlternateMathUtils.computeCount(intValue >> 24 & 0xFF, intValue2 >> 24 & 0xFF, floatValue);
    return getColor(count, count2, count3, count4);
  }

  public static int clamp(int intValue, int value2) {
    return MathHelper.clamp(value2, 0, 255) << 24 | intValue & 16777215;
  }

  public static int computeDoubleValue(int intValue, int intValue2, double doubleValue) {
    return getColor(intValue, intValue2, (float) doubleValue);
  }

  public static Double computeDoubleValue(
      double doubleValue, double doubleValue2, double doubleValue3) {
    return doubleValue + (doubleValue2 - doubleValue) * doubleValue3;
  }

  public static int computeCountForAlternateColorUtils(int intValue) {
    return intValue >>> 24;
  }

  public static int red(int intValue) {
    return intValue >> 16 & 0xFF;
  }

  public static int green(int intValue) {
    return intValue >> 8 & 0xFF;
  }

  public static int blue(int intValue) {
    return intValue & 0xFF;
  }

  public static int computeCount(int intValue, int intValue2) {
    int intValue3 = red(intValue);
    int intValue4 = green(intValue);
    int intValue5 = blue(intValue);
    intValue3 = Math.max(0, intValue3 - intValue2);
    intValue4 = Math.max(0, intValue4 - intValue2);
    intValue5 = Math.max(0, intValue5 - intValue2);
    return 0xFF000000 | intValue3 << 16 | intValue4 << 8 | intValue5;
  }

  public static int computeCountAndGlColor4f(int intValue) {
    float floatValue = (intValue >> 24 & 0xFF) / 255.0F;
    float floatValue2 = (intValue >> 16 & 0xFF) / 255.0F;
    float floatValue3 = (intValue >> 8 & 0xFF) / 255.0F;
    float floatValue4 = (intValue & 0xFF) / 255.0F;
    GL11.glColor4f(floatValue2, floatValue3, floatValue4, floatValue);
    return intValue;
  }

  public static int computeHashCode(int intValue, int intValue2) {
    double doubleValue = (int) ((System.currentTimeMillis() / intValue + intValue2) % 360L);
    double doubleValue2;
    return Color.getHSBColor(
            (doubleValue2 = doubleValue % 360.0) / 360.0 < 0.5
                ? -((float) (doubleValue2 / 360.0))
                : (float) (doubleValue2 / 360.0),
            0.5F,
            1.0F)
        .hashCode();
  }

  public static int computeCount(float floatValue, int intValue, int intValue2, int intValue3) {
    long longValue = System.currentTimeMillis() + intValue;
    double doubleValue = (Math.sin(longValue * 0.001 * floatValue) + 1.0) / 2.0;
    int intValue4 =
        (int)
            ((intValue2 >> 16 & 0xFF)
                + ((intValue3 >> 16 & 0xFF) - (intValue2 >> 16 & 0xFF)) * doubleValue);
    int intValue5 =
        (int)
            ((intValue2 >> 8 & 0xFF)
                + ((intValue3 >> 8 & 0xFF) - (intValue2 >> 8 & 0xFF)) * doubleValue);
    int intValue6 =
        (int) ((intValue2 & 0xFF) + ((intValue3 & 0xFF) - (intValue2 & 0xFF)) * doubleValue);
    FeatureModule.ensureInitialized();
    return (intValue4 << 16 | intValue5 << 8 | intValue6);
  }

  public static int computeAmount(int intValue, int intValue2, float floatValue) {
    floatValue = computeAmount(floatValue);
    int intValue3 =
        (int)
            ((intValue >> 24 & 0xFF)
                + ((intValue2 >> 24 & 0xFF) - (intValue >> 24 & 0xFF)) * floatValue);
    int intValue4 =
        (int)
            ((intValue >> 16 & 0xFF)
                + ((intValue2 >> 16 & 0xFF) - (intValue >> 16 & 0xFF)) * floatValue);
    int intValue5 =
        (int)
            ((intValue >> 8 & 0xFF)
                + ((intValue2 >> 8 & 0xFF) - (intValue >> 8 & 0xFF)) * floatValue);
    int intValue6 =
        (int) ((intValue & 0xFF) + ((intValue2 & 0xFF) - (intValue & 0xFF)) * floatValue);
    return (intValue3 & 0xFF) << 24
        | (intValue4 & 0xFF) << 16
        | (intValue5 & 0xFF) << 8
        | intValue6 & 0xFF;
  }

  private static float computeAmount(float floatValue) {
    if (floatValue < 0.0F) {
      return 0.0F;
    } else {
      return floatValue > 1.0F ? 1.0F : floatValue;
    }
  }

  public static float[] computeAmountArray(int intValue) {
    return new float[] {
      (intValue >> 16 & 0xFF) / 255.0F,
      (intValue >> 8 & 0xFF) / 255.0F,
      (intValue & 0xFF) / 255.0F,
      (intValue >> 24 & 0xFF) / 255.0F
    };
  }

  public static int[] computeCountArray(int intValue) {
    return new int[] {
      (int) ((intValue >> 16 & 0xFF) / 255.0F),
      (int) ((intValue >> 8 & 0xFF) / 255.0F),
      (int) ((intValue & 0xFF) / 255.0F),
      (int) ((intValue >> 24 & 0xFF) / 255.0F)
    };
  }

  public static int redWithCount(int intValue) {
    return intValue >> 16 & 0xFF;
  }

  public static int greenWithCount(int intValue) {
    return intValue >> 8 & 0xFF;
  }

  public static int blueWithCount(int intValue) {
    return intValue & 0xFF;
  }

  public static int alpha(int intValue) {
    return intValue >> 24 & 0xFF;
  }

  public static float computeCount(int intValue) {
    return redWithCount(intValue) / 255.0F;
  }

  public static float computeCountWithCount(int intValue) {
    return greenWithCount(intValue) / 255.0F;
  }

  public static float computeCountAndBlueWithCount(int intValue) {
    return blueWithCount(intValue) / 255.0F;
  }

  public static float computeCountAndAlpha(int intValue) {
    return alpha(intValue) / 255.0F;
  }

  public static int[] computeCountAndRedWithCount(int intValue) {
    return new int[] {
      redWithCount(intValue), greenWithCount(intValue), blueWithCount(intValue), alpha(intValue)
    };
  }

  public static int[] computeCountAndGreenWithCount(int intValue) {
    return new int[] {redWithCount(intValue), greenWithCount(intValue), blueWithCount(intValue)};
  }

  public static float[] computeCountAndComputeCountWithCount(int intValue) {
    return new float[] {
      computeCount(intValue),
      computeCountWithCount(intValue),
      computeCountAndBlueWithCount(intValue),
      computeCountAndAlpha(intValue)
    };
  }

  public static float[] computeCountAndComputeCountAndBlueWithCount(int intValue) {
    return new float[] {
      computeCount(intValue),
      computeCountWithCount(intValue),
      computeCountAndBlueWithCount(intValue)
    };
  }

  public static int getColor(float floatValue, float floatValue2, float floatValue3) {
    return getColor(
        Math.round(floatValue * 255.0F),
        Math.round(floatValue2 * 255.0F),
        Math.round(floatValue3 * 255.0F),
        Math.round(255.0F));
  }

  public static int getColor(int red2, int green2, int blue2, float floatValue) {
    return getColor(red2, green2, blue2, Math.round(floatValue * 255.0F));
  }

  public static int getColorWithAmountAmountAmount(
      float floatValue, float floatValue2, float floatValue3) {
    return getColor(floatValue, floatValue2, floatValue3);
  }

  public static int getColor(int alpha2) {
    return getColor(0, 0, 0, alpha2);
  }

  public static int getColor(float floatValue) {
    int alpha2 = Math.round(floatValue * 255.0F);
    return getColor(alpha2);
  }

  public static int getColorWithCount(int red2) {
    return getColorWithCountCountCount(red2, red2, red2);
  }

  public static int getColor(int intValue, int alpha2) {
    return getColor(
        redWithCount(intValue), greenWithCount(intValue), blueWithCount(intValue), alpha2);
  }

  public static int getColor(int iconColor, float floatValue) {
    return getColor(
        redWithCount(iconColor), greenWithCount(iconColor), blueWithCount(iconColor), floatValue);
  }

  public static int getColorWithCountAmount(int intValue, float floatValue) {
    return getColor(
        redWithCount(intValue),
        greenWithCount(intValue),
        blueWithCount(intValue),
        Math.round(alpha(intValue) * floatValue));
  }

  public static int getColorAndRedWithCount(int intValue, float floatValue) {
    int red2 = redWithCount(intValue);
    int green2 = greenWithCount(intValue);
    int blue2 = blueWithCount(intValue);
    int alpha2 = alpha(intValue);
    red2 = Math.round(red2 + (128 - red2) * floatValue);
    green2 = Math.round(green2 + (128 - green2) * floatValue);
    blue2 = Math.round(blue2 + (128 - blue2) * floatValue);
    float floatValue2 = floatValue / 2.0F;
    red2 = Math.round(red2 * floatValue2);
    green2 = Math.round(green2 * floatValue2);
    blue2 = Math.round(blue2 * floatValue2);
    return getColor(red2, green2, blue2, alpha2);
  }

  public static int getColorAndRedWithCount(int intValue) {
    return getColor(
        Math.round(redWithCount(intValue) * 0.5F),
        Math.round(greenWithCount(intValue) * 0.5F),
        Math.round(blueWithCount(intValue) * 0.5F),
        alpha(intValue));
  }

  public static int getColorAndRound(int intValue, float floatValue) {
    return getColor(
        Math.min(255, Math.round(redWithCount(intValue) / floatValue)),
        Math.min(255, Math.round(greenWithCount(intValue) / floatValue)),
        Math.min(255, Math.round(blueWithCount(intValue) / floatValue)),
        alpha(intValue));
  }

  public static int getColorWithCountCountAmount(int intValue, int intValue2, float value2) {
    float floatValue = MathHelper.clamp(value2, 0.0F, 1.0F);
    return getColor(
        PrimitiveBufferWriter.computeGetClass(
            redWithCount(intValue), redWithCount(intValue2), floatValue),
        PrimitiveBufferWriter.computeGetClass(
            greenWithCount(intValue), greenWithCount(intValue2), floatValue),
        PrimitiveBufferWriter.computeGetClass(
            blueWithCount(intValue), blueWithCount(intValue2), floatValue),
        PrimitiveBufferWriter.computeGetClass(alpha(intValue), alpha(intValue2), floatValue));
  }

  public static int getColorWithCountCount(int intValue, int intValue2) {
    return getColorWithCountCountAmount(intValue, intValue2, 0.5F);
  }

  public static int[] getColorAndColorWithCountCountAmount(
      int intValue, int intValue2, int intValue3) {
    int[] intValues = new int[intValue3];
    for (int index = 0; index < intValue3; index++) {
      float floatValue = (float) index / (intValue3 - 1);
      intValues[index] = getColorWithCountCountAmount(intValue, intValue2, floatValue);
    }
    return intValues;
  }

  public static int getColor(int intValue, int intValue2, double value2) {
    value2 = (float) MathHelper.clamp(value2, 0.0, 1.0);
    return getColor(
        PrimitiveBufferWriter.computeGetClass(
            redWithCount(intValue), redWithCount(intValue2), value2),
        PrimitiveBufferWriter.computeGetClass(
            greenWithCount(intValue), greenWithCount(intValue2), value2),
        PrimitiveBufferWriter.computeGetClass(
            blueWithCount(intValue), blueWithCount(intValue2), value2),
        PrimitiveBufferWriter.computeGetClass(alpha(intValue), alpha(intValue2), value2));
  }

  public static int getColor(
      int intValue, int intValue2, float floatValue, float floatValue2, float floatValue3) {
    int intValue3 = (int) ((System.currentTimeMillis() / intValue + intValue2) % 360L);
    float floatValue4 = intValue3 / 360.0F;
    int intValue4 = Color.HSBtoRGB(floatValue4, floatValue, floatValue2);
    return getColor(
        redWithCount(intValue4),
        greenWithCount(intValue4),
        blueWithCount(intValue4),
        Math.round(floatValue3 * 255.0F));
  }

  public static int getColor(int intValue, int intValue2, int intValue3) {
    int intValue4 = (int) ((System.currentTimeMillis() / 10L + intValue) % 360L);
    intValue4 = intValue4 >= 180 ? 360 - intValue4 : intValue4;
    return getColorWithCountCountAmount(intValue2, intValue3, intValue4 / 180.0F);
  }

  public static int getColorAndCount(int intValue) {
    int intValue2;
    int intValue3 = intValue2 = getCount();
    int intValue4 = getColorAndRedWithCount(intValue2);
    return getColor(intValue, intValue3, intValue4);
  }

  public static int getCount() {
    return Renderer2D.Drawing.getMain();
  }

  public static int HSBtoRGB(int intValue, int intValue2, int intValue3, int intValue4) {
    int intValue5 = (int) ((System.currentTimeMillis() / intValue4 + intValue3) % 360L);
    intValue5 = (intValue5 > 180 ? 360 - intValue5 : intValue5) + 180;
    int intValue6 =
        getColor(
            intValue, intValue2, (double) MathHelper.clamp(intValue5 / 180.0F - 1.0F, 0.0F, 1.0F));
    float[] floatValues = computeAmountArray(intValue6);
    float[] floatValues2 =
        Color.RGBtoHSB(
            (int) (floatValues[0] * 255.0F),
            (int) (floatValues[1] * 255.0F),
            (int) (floatValues[2] * 255.0F),
            null);
    floatValues2[1] *= 1.5F;
    floatValues2[1] = Math.min(floatValues2[1], 1.0F);
    return Color.HSBtoRGB(floatValues2[0], floatValues2[1], floatValues2[2]);
  }

  public static int getColor(int red2, int green2, int blue2, int alpha2) {
    getCacheCleaner();
    AlternateColorUtils.ColorKey colorKey =
        new AlternateColorUtils.ColorKey(red2, green2, blue2, alpha2);
    int intValue = alpha2;
    int intValue2 = blue2;
    int intValue3 = green2;
    int intValue4 = red2;
    AlternateColorUtils.CachedColor ifAbsent =
        CACHED_COLORS_BY_COLOR_KEY.computeIfAbsent(
            colorKey,
            colorKey2 -> {
              int color2 = clamp(intValue4, intValue3, intValue2, intValue);
              AlternateColorUtils.CachedColor cachedColor =
                  new AlternateColorUtils.CachedColor(colorKey2, color2);
              CACHED_COLORS.offer(cachedColor);
              return cachedColor;
            });
    return ifAbsent.getColor();
  }

  public static int getColorWithCountCountCount(int red2, int green2, int blue2) {
    return getColor(red2, green2, blue2, 255);
  }

  private static int clamp(int value2, int value3, int value4, int value5) {
    return MathHelper.clamp(value5, 0, 255) << 24
        | MathHelper.clamp(value2, 0, 255) << 16
        | MathHelper.clamp(value3, 0, 255) << 8
        | MathHelper.clamp(value4, 0, 255);
  }

  public static void applyAlternateColorUtils() {
    if (scheduledExecutorService != null) {
      scheduledExecutorService.shutdown();
    }
  }

  private AlternateColorUtils() {
    throw new UnsupportedOperationException(elementCodec);
  }

  static {
    getColorWithCountCountCount(255, 0, 0);
    getColorWithCountCountCount(0, 255, 0);
    getColorWithCountCountCount(0, 0, 255);
    getColorWithCountCountCount(255, 255, 0);
    getColorWithCount(255);
    getColorWithCount(0);
  }

  public static void ensureInitialized() {}

  @Environment(EnvType.CLIENT)
  private static class CachedColor implements Delayed {
    private final AlternateColorUtils.ColorKey key;
    private final int color;
    private final long expirationTime;

    CachedColor(AlternateColorUtils.ColorKey key2, int color2) {
      this.key = key2;
      this.color = color2;
      this.expirationTime = System.currentTimeMillis() + 60000L;
    }

    @Override
    public long getDelay(TimeUnit timeUnit) {
      long longValue = this.expirationTime - System.currentTimeMillis();
      return timeUnit.convert(longValue, TimeUnit.MILLISECONDS);
    }

    public int compareTo(Delayed delayed) {
      AlternateColorUtils.ensureInitialized();
      int intValue;
      if (delayed instanceof AlternateColorUtils.CachedColor) {
        AlternateColorUtils.CachedColor cachedColor = (AlternateColorUtils.CachedColor) delayed;
        intValue = Long.compare(this.expirationTime, cachedColor.expirationTime);
      } else {
        intValue = 0;
      }
      return intValue;
    }

    public boolean isExpired() {
      AlternateColorUtils.ensureInitialized();
      long longValue = System.currentTimeMillis();
      return longValue > this.expirationTime;
    }

    public AlternateColorUtils.ColorKey getKey() {
      return this.key;
    }

    public int getColor() {
      return this.color;
    }

    public long getExpirationTime() {
      return this.expirationTime;
    }
  }

  @Environment(EnvType.CLIENT)
  private static class ColorKey {
    final int red;
    final int green;
    final int blue;
    final int alpha;

    public int getRed() {
      return this.red;
    }

    public int getGreen() {
      return this.green;
    }

    public int getBlue() {
      return this.blue;
    }

    public int getAlpha() {
      return this.alpha;
    }

    public ColorKey(int red2, int green2, int blue2, int alpha2) {
      this.red = red2;
      this.green = green2;
      this.blue = blue2;
      this.alpha = alpha2;
    }

    @Override
    public boolean equals(Object value2) {
      AlternateColorUtils.ensureInitialized();
      if (value2 == this) {
        return true;
      }
      if (value2 instanceof AlternateColorUtils.ColorKey colorKey) {
        if (!colorKey.canEqual(this)) {
          return false;
        } else if (this.getRed() != colorKey.getRed()) {
          return false;
        } else if (this.getGreen() != colorKey.getGreen()) {
          return false;
        } else {
          return this.getBlue() != colorKey.getBlue()
              ? false
              : this.getAlpha() == colorKey.getAlpha();
        }
      } else {
        return false;
      }
    }

    protected boolean canEqual(Object value2) {
      return value2 instanceof AlternateColorUtils.ColorKey;
    }

    @Override
    public int hashCode() {
      int intValue = 59 + this.getRed();
      intValue = intValue * 59 + this.getGreen();
      intValue = intValue * 59 + this.getBlue();
      return intValue * 59 + this.getAlpha();
    }
  }
}
