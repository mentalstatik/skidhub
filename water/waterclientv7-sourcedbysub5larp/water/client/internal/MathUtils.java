package water.client.internal;

import java.math.BigDecimal;
import java.math.MathContext;
import java.math.RoundingMode;
import java.security.SecureRandom;
import java.util.Random;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.util.Window;
import net.minecraft.entity.Entity;
import org.joml.Vector3d;
import water.client.module.FeatureModule;

@Environment(EnvType.CLIENT)
public class MathUtils {
  private static MinecraftClient instance;
  private static final Random RANDOM = new Random();
  public static int count = 2;
  private static final double DISTANCE = Double.longBitsToDouble(4805340802404319232L);
  private static final double[] DISTANCE_ARRAY = new double[257];
  private static final double[] DISTANCE_ARRAYDistanceArray = new double[257];

  private static MinecraftClient getMinecraftClientForInstance() {
    if (instance == null) {
      instance = MinecraftClient.getInstance();
    }
    return instance;
  }

  public static double computeDistance(
      double doubleValue, double doubleValue2, double doubleValue3) {
    return doubleValue2 + doubleValue * (doubleValue3 - doubleValue2);
  }

  public static double getScale(double doubleValue, int intValue) {
    return new BigDecimal(doubleValue).setScale(intValue, RoundingMode.HALF_EVEN).doubleValue();
  }

  public static float primaryComputeAmount(float floatValue, float floatValue2, float floatValue3) {
    return (floatValue - floatValue2) / (floatValue3 - floatValue2);
  }

  public static double computeDistance(double doubleValue, double doubleValue2) {
    return Math.random() * (doubleValue2 - doubleValue) + doubleValue;
  }

  public static float computeAmount(float floatValue, float floatValue2) {
    return (float) (Math.random() * (floatValue2 - floatValue) + floatValue);
  }

  public static boolean matchesAmount(
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      float floatValue5,
      float floatValue6) {
    return floatValue >= floatValue3
        && floatValue2 >= floatValue4
        && floatValue < floatValue3 + floatValue5
        && floatValue2 < floatValue4 + floatValue6;
  }

  public static double getScale(double doubleValue) {
    return new BigDecimal(doubleValue).setScale(2, RoundingMode.HALF_EVEN).doubleValue();
  }

  public static double computeDistanceWithDistanceDistanceDistance(
      double doubleValue, double doubleValue2, double doubleValue3) {
    return doubleValue + (doubleValue2 - doubleValue) * doubleValue3;
  }

  public static float computeAmount(float floatValue) {
    if ((floatValue = floatValue % 360.0F) >= 180.0F) {
      floatValue -= 360.0F;
    }
    if (floatValue < -180.0F) {
      floatValue += 360.0F;
    }
    return floatValue;
  }

  public static float computeAmountWithAmountAmount(float floatValue, float floatValue2) {
    return (float) (floatValue + Math.random() * (floatValue2 - floatValue));
  }

  public static double computeDistance(double doubleValue) {
    return doubleValue * doubleValue;
  }

  public static double sqrt(double doubleValue, double doubleValue2) {
    return Math.sqrt(computeDistance(doubleValue) - computeDistance(doubleValue2));
  }

  public static float computeAmountWithAmount(float floatValue) {
    return floatValue * 9.0F / 16.0F;
  }

  public static float computeAmountForMathUtils(float floatValue) {
    return floatValue * 16.0F / 9.0F;
  }

  public static int getWindow(int intValue) {
    Window window = MinecraftClient.getInstance().getWindow();
    return (int) ((double) intValue * window.getScaleFactor() / count);
  }

  public static double isNaN(double doubleValue, double doubleValue2) {
    double doubleValue3 = doubleValue2 * doubleValue2 + doubleValue * doubleValue;
    if (Double.isNaN(doubleValue3)) {
      return Double.NaN;
    }
    boolean flag = doubleValue < 0.0;
    if (flag) {
      doubleValue = -doubleValue;
    }
    boolean flag2 = doubleValue2 < 0.0;
    if (flag2) {
      doubleValue2 = -doubleValue2;
    }
    boolean flag3 = doubleValue > doubleValue2;
    if (flag3) {
      double doubleValue4 = doubleValue2;
      doubleValue2 = doubleValue;
      doubleValue = doubleValue4;
    }
    double doubleValue5 = computeDistanceWithDistance(doubleValue3);
    doubleValue2 *= doubleValue5;
    doubleValue *= doubleValue5;
    double doubleValue6 = DISTANCE + doubleValue;
    int index = (int) Double.doubleToRawLongBits(doubleValue6);
    double doubleValue7 = DISTANCE_ARRAY[index];
    double doubleValue8 = DISTANCE_ARRAYDistanceArray[index];
    double doubleValue9 = doubleValue6 - DISTANCE;
    double doubleValue10 = doubleValue * doubleValue8 - doubleValue2 * doubleValue9;
    double doubleValue11 =
        doubleValue7
            + ((6.0 + doubleValue10 * doubleValue10) * doubleValue10 * 0.16666666666666666);
    if (flag3) {
      doubleValue11 = 1.5707963267948966 - doubleValue11;
    }
    if (flag2) {
      doubleValue11 = Math.PI - doubleValue11;
    }
    if (flag) {
      doubleValue11 = -doubleValue11;
    }
    return doubleValue11;
  }

  public static double computeDistanceWithDistance(double doubleValue) {
    double doubleValue2 = 0.5 * doubleValue;
    long longValue = Double.doubleToRawLongBits(doubleValue);
    longValue = 6910469410427058090L - (longValue >> 1);
    doubleValue = Double.longBitsToDouble(longValue);
    return doubleValue * (1.5 - doubleValue2 * doubleValue * doubleValue);
  }

  public static double computeDistanceWithDistanceDistance(
      double doubleValue, double doubleValue2) {
    return Math.abs(doubleValue2 - doubleValue) > Math.abs(doubleValue - doubleValue2)
        ? Math.abs(doubleValue - doubleValue2)
        : Math.abs(doubleValue2 - doubleValue);
  }

  public static double computeDistance(double doubleValue, int intValue) {
    return doubleValue < 0.5
        ? 2.0 * doubleValue * doubleValue
        : 1.0 - Math.pow(-2.0 * doubleValue + 2.0, intValue) / 2.0;
  }

  public static float computeAmount(float floatValue, int intValue) {
    if (intValue < 0) {
      throw new IllegalArgumentException("Decimal places must be non-negative");
    }
    double doubleValue = Math.pow(10.0, intValue);
    return (float) (Math.round(floatValue * doubleValue) / doubleValue);
  }

  public static double sqrt(Vector3d vector3d, Vector3d vector3d2) {
    double doubleValue = vector3d2.x - vector3d.x;
    double doubleValue2 = vector3d2.z - vector3d.z;
    return Math.sqrt(doubleValue * doubleValue + doubleValue2 * doubleValue2);
  }

  public float getWindow(float floatValue) {
    Window window = MinecraftClient.getInstance().getWindow();
    return floatValue * (int) ((double) floatValue * window.getScaleFactor() / count);
  }

  public static int computeCount(double doubleValue) {
    int intValue = (int) doubleValue;
    return doubleValue > intValue ? intValue + 1 : intValue;
  }

  public double getWindow(double doubleValue) {
    Window window = MinecraftClient.getInstance().getWindow();
    return doubleValue * (int) (doubleValue * window.getScaleFactor() / count);
  }

  public static float getAmount(float floatValue) {
    return getAmountWithAmount(floatValue) * getMinecraftClient();
  }

  public static float getMinecraftClient() {
    return (float) (getMinecraftClientForOptions() * 0.15);
  }

  public static float getMinecraftClientForOptions() {
    float floatValue;
    return (floatValue =
            (float)
                (getMinecraftClientForInstance().options.getMouseSensitivity().getValue() * 0.6
                    + 0.2))
        * floatValue
        * floatValue
        * 8.0F;
  }

  public static float getAmountWithAmount(float floatValue) {
    return Math.round(floatValue / getMinecraftClient());
  }

  public static double getZ(Entity entity) {
    double doubleValue = entity.getZ() - entity.lastZ;
    double doubleValue2 = entity.getX() - entity.lastX;
    double doubleValue3 = entity.getY() - entity.lastY;
    double doubleValue4 =
        Math.sqrt(
            doubleValue2 * doubleValue2 + doubleValue * doubleValue + doubleValue3 * doubleValue3);
    return doubleValue4 * 15.3571428571;
  }

  public static float primaryComputeAmount(float floatValue) {
    if ((floatValue = (float) (floatValue % 360.0)) >= 180.0F) {
      floatValue -= 360.0F;
    }
    if (floatValue < -180.0F) {
      floatValue += 360.0F;
    }
    return floatValue;
  }

  public static float max(
      float floatValue,
      float floatValue2,
      float floatValue3,
      float rainGradient,
      float floatValue4) {
    if (floatValue3 - floatValue2 == 0.0F) {
      throw new IllegalArgumentException("Input range cannot be zero.");
    }
    float floatValue5 =
        (floatValue3 - floatValue) / (floatValue3 - floatValue2) * (floatValue4 - rainGradient)
            + rainGradient;
    return Math.max(rainGradient, Math.min(floatValue4, floatValue5));
  }

  public static float maxWithAmountAmountAmount(
      float floatValue,
      float floatValue2,
      float floatValue3,
      float rainGradient,
      float floatValue4) {
    if (floatValue3 - floatValue2 == 0.0F) {
      throw new IllegalArgumentException("Input range cannot be zero.");
    }
    float floatValue5 =
        (floatValue - floatValue2) / (floatValue3 - floatValue2) * (floatValue4 - rainGradient)
            + rainGradient;
    return Math.max(rainGradient, Math.min(floatValue4, floatValue5));
  }

  public static float secondaryComputeAmount(
      float floatValue, float floatValue2, float floatValue3) {
    if (!(floatValue < floatValue2) && !(floatValue > floatValue3)) {
      return (floatValue - floatValue2) / (floatValue3 - floatValue2) * 100.0F;
    } else {
      return 0.0F;
    }
  }

  public static float tertiaryComputeAmount(
      float floatValue, float floatValue2, float floatValue3) {
    if (!(floatValue < floatValue2) && !(floatValue > floatValue3)) {
      return (floatValue - floatValue2) / (floatValue3 - floatValue2) * 101.0F;
    } else {
      return 0.0F;
    }
  }

  public static float quaternaryComputeAmount(
      float floatValue, float floatValue2, float floatValue3) {
    if (!(floatValue < floatValue2) && !(floatValue > floatValue3)) {
      return (floatValue - floatValue2) / (floatValue3 - floatValue2) * 191.0F;
    } else {
      return 0.0F;
    }
  }

  public static float computeAmountForMathUtils(float floatValue, float floatValue2) {
    if (!(floatValue < 0.0F) && !(floatValue > 100.0F)) {
      return floatValue / 100.0F * (floatValue2 - 0.0F) + 0.0F;
    } else {
      return 0.0F;
    }
  }

  public static double computeDistanceForRANDOM(double doubleValue, double doubleValue2) {
    return doubleValue2 + (doubleValue - doubleValue2) * RANDOM.nextDouble();
  }

  public static BigDecimal setScale(float floatValue, int intValue) {
    BigDecimal bigDecimal = new BigDecimal(Float.toString(floatValue));
    return bigDecimal.setScale(intValue, 4);
  }

  public static int computeCount(int intValue, int intValue2) {
    return (int) (intValue2 + (intValue - intValue2) * RANDOM.nextDouble());
  }

  public static boolean matchesCount(int intValue) {
    return intValue % 2 == 0;
  }

  public static double getScaleWithDistanceCount(double doubleValue, int intValue) {
    if (intValue < 0) {
      throw new IllegalArgumentException();
    }
    BigDecimal bigDecimal = new BigDecimal(doubleValue);
    bigDecimal = bigDecimal.setScale(intValue, RoundingMode.HALF_UP);
    return bigDecimal.doubleValue();
  }

  public static double computeDistanceAndPow(double doubleValue, double doubleValue2) {
    double doubleValue3 = Math.pow(10.0, doubleValue2);
    return Math.round(doubleValue * doubleValue3) / doubleValue3;
  }

  public static double computeDistanceAndRandom(double doubleValue, double doubleValue2) {
    return Math.random() * (doubleValue - doubleValue2) + doubleValue2;
  }

  public static int computeCountWithCountCount(int intValue, int intValue2) {
    return -intValue2 + (int) (Math.random() * (intValue - -intValue2 + 1));
  }

  public static float computeAmountAndRandom(float floatValue, float floatValue2) {
    return floatValue != floatValue2 && !(floatValue2 - floatValue <= 0.0F)
        ? (float) (floatValue + (floatValue2 - floatValue) * Math.random())
        : floatValue;
  }

  public static int computeCountForRANDOM(int intValue, int intValue2) {
    return RANDOM.nextInt(intValue2 - intValue) + intValue;
  }

  public static double computeDistanceAndRound(double doubleValue, double doubleValue2) {
    double doubleValue3 = 1.0 / doubleValue2;
    return Math.round(doubleValue * doubleValue3) / doubleValue3;
  }

  public static boolean isInfinite(Double doubleValue) {
    return doubleValue == Math.floor(doubleValue) && !Double.isInfinite(doubleValue);
  }

  public static float[] computeAmountArray(float[] floatValues) {
    floatValues[0] %= 360.0F;
    floatValues[1] %= 360.0F;
    while (floatValues[0] <= -180.0F) {
      floatValues[0] += 360.0F;
    }
    while (floatValues[1] <= -180.0F) {
      floatValues[1] += 360.0F;
    }
    while (floatValues[0] > 180.0F) {
      floatValues[0] -= 360.0F;
    }
    while (floatValues[1] > 180.0F) {
      floatValues[1] -= 360.0F;
    }
    return floatValues;
  }

  public static double computeDistanceAndNextDouble(double doubleValue, double doubleValue2) {
    Random random = new Random();
    double doubleValue3 = random.nextDouble() * (doubleValue2 - doubleValue);
    if (doubleValue3 > doubleValue2) {
      doubleValue3 = doubleValue2;
    }
    double doubleValue4;
    if ((doubleValue4 = doubleValue3 + doubleValue) > doubleValue2) {
      doubleValue4 = doubleValue2;
    }
    return doubleValue4;
  }

  public static float computeAmount(
      float floatValue, float floatValue2, float floatValue3, float floatValue4) {
    float floatValue5 = computeAmountForMathUtils(floatValue4, floatValue3);
    return senaryComputeAmount(floatValue, floatValue2, floatValue5);
  }

  public static float quinaryComputeAmount(float floatValue, float floatValue2, float floatValue3) {
    float floatValue4 = floatValue + floatValue3 / 2.0F;
    if (floatValue4 > floatValue2) {
      floatValue4 = floatValue2;
    }
    return floatValue4;
  }

  public static float senaryComputeAmount(float floatValue, float floatValue2, float floatValue3) {
    return floatValue + floatValue3 * (floatValue2 - floatValue);
  }

  public static float computeAmountWithAmountAmountAmount(
      float floatValue, float floatValue2, float floatValue3, float rainGradient) {
    float floatValue4 =
        (floatValue2 - floatValue) * (rainGradient / 2.0F) > 0.0F
            ? Math.max(
                rainGradient,
                Math.min(
                    floatValue2 - floatValue, (floatValue2 - floatValue) * (rainGradient / 2.0F)))
            : Math.max(
                floatValue2 - floatValue,
                Math.min(
                    -(rainGradient / 2.0F), (floatValue2 - floatValue) * (rainGradient / 2.0F)));
    return floatValue3 + floatValue4;
  }

  public static float computeAmountAndMin(float floatValue, float floatValue2, float rainGradient) {
    float floatValue3 =
        (floatValue2 - floatValue) * (rainGradient / 2.0F) > 0.0F
            ? Math.max(
                rainGradient,
                Math.min(
                    floatValue2 - floatValue, (floatValue2 - floatValue) * (rainGradient / 2.0F)))
            : Math.max(
                floatValue2 - floatValue,
                Math.min(
                    -(rainGradient / 2.0F), (floatValue2 - floatValue) * (rainGradient / 2.0F)));
    return floatValue + floatValue3;
  }

  public static double computeDistanceAndFloor(double doubleValue, double doubleValue2) {
    double doubleValue3 = doubleValue2 / 2.0;
    double doubleValue4 = Math.floor(doubleValue / doubleValue2) * doubleValue2;
    return doubleValue >= doubleValue4 + doubleValue3
        ? new BigDecimal(
                Math.ceil(doubleValue / doubleValue2) * doubleValue2, MathContext.DECIMAL64)
            .stripTrailingZeros()
            .doubleValue()
        : new BigDecimal(doubleValue4, MathContext.DECIMAL64).stripTrailingZeros().doubleValue();
  }

  public static float computeAmountAndNextFloat(
      float floatValue, float floatValue2, float floatValue3, float floatValue4) {
    Random random = new Random();
    float floatValue5 = random.nextFloat() * floatValue4;
    return floatValue + floatValue3 * floatValue5 * (floatValue2 - floatValue);
  }

  public static int computeCount(int intValue, int intValue2, int intValue3) {
    if (intValue <= intValue2) {
      intValue = intValue2;
    }
    if (intValue >= intValue3) {
      intValue = intValue3;
    }
    return intValue;
  }

  public static float septenaryComputeAmount(
      float floatValue, float floatValue2, float floatValue3) {
    if (floatValue <= floatValue2) {
      floatValue = floatValue2;
    }
    if (floatValue >= floatValue3) {
      floatValue = floatValue3;
    }
    return floatValue;
  }

  public static String format(long longValue) {
    long longValue2 = longValue / 3600000L;
    long longValue3 = longValue % 3600000L / 60000L;
    long longValue4 = longValue % 360000L % 60000L / 1000L;
    String text = String.format("%02d:%02d:%02d", longValue2, longValue3, longValue4);
    FeatureModule.ensureInitialized();
    return text;
  }

  public static float octonaryComputeAmount(
      float floatValue, float floatValue2, float floatValue3) {
    if (floatValue < floatValue2) {
      return floatValue2;
    } else {
      return floatValue > floatValue3 ? floatValue3 : floatValue;
    }
  }

  public static double computeDistanceForMathUtils(
      double doubleValue, double doubleValue2, double doubleValue3) {
    return doubleValue2 + (doubleValue - doubleValue2) * doubleValue3;
  }

  public static float computeDistance(float floatValue, float floatValue2, double doubleValue) {
    return (float) computeDistanceForMathUtils(floatValue, floatValue2, doubleValue);
  }

  public static int computeDistance(int intValue, int intValue2, double doubleValue) {
    return (int) computeDistanceForMathUtils(intValue, intValue2, doubleValue);
  }

  public static Vector3d computeDistance(Vector3d vector3d, Vector3d vector3d2, float floatValue) {
    return new Vector3d(
        computeDistanceForMathUtils(vector3d.x, vector3d2.x, floatValue),
        computeDistanceForMathUtils(vector3d.y, vector3d2.y, floatValue),
        computeDistanceForMathUtils(vector3d.z, vector3d2.z, floatValue));
  }

  public static double getScale(double doubleValue, double doubleValue2) {
    double doubleValue3 = Math.round(doubleValue / doubleValue2) * doubleValue2;
    BigDecimal bigDecimal = new BigDecimal(doubleValue3);
    bigDecimal = bigDecimal.setScale(2, RoundingMode.HALF_UP);
    return bigDecimal.doubleValue();
  }

  public static int computeCountAndRandom(int intValue, int intValue2) {
    return (int) (Math.random() * (intValue2 - intValue + 1) + intValue);
  }

  public static double computeDistanceForMathUtils(double doubleValue, double doubleValue2) {
    return Math.random() * (doubleValue2 - doubleValue) + doubleValue;
  }

  public static Vector3d computeAmount(Vector3d vector3d, Vector3d vector3d2, float floatValue) {
    return new Vector3d(
        computeAmount((float) vector3d.x, (float) vector3d2.x, floatValue),
        computeAmount((float) vector3d.y, (float) vector3d2.y, floatValue),
        computeAmount((float) vector3d.z, (float) vector3d2.z, floatValue));
  }

  public static float computeAmount(float floatValue, float floatValue2, float floatValue3) {
    return (1.0F - octonaryComputeAmount((float) (getCurrentFps() * floatValue3), 0.0F, 1.0F))
            * floatValue
        + octonaryComputeAmount((float) (getCurrentFps() * floatValue3), 0.0F, 1.0F) * floatValue2;
  }

  public static double getCurrentFps() {
    return MinecraftClient.getInstance().getCurrentFps() > 0
        ? 1.0 / MinecraftClient.getInstance().getCurrentFps()
        : 1.0;
  }

  public static int computeCountWithDistance(double doubleValue) {
    int intValue = (int) doubleValue;
    return doubleValue > intValue ? intValue + 1 : intValue;
  }

  public static double max(double fly, double doubleValue, double doubleValue2) {
    return Math.max(doubleValue, Math.min(doubleValue2, fly));
  }

  public static float computeAmount(
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      float floatValue5) {
    return floatValue4
        + (floatValue5 - floatValue4) * (floatValue - floatValue2) / (floatValue3 - floatValue2);
  }

  public static float primaryComputeAmount(float floatValue, float floatValue2) {
    return (float) (Math.random() * (floatValue - floatValue2) + floatValue2);
  }

  public static float computeAmountWithAmountAmountAmount(
      float floatValue, float floatValue2, float floatValue3) {
    return floatValue + (floatValue2 - floatValue) * octonaryComputeAmount(floatValue3, 0.0F, 1.0F);
  }

  public static double computeAmount(double doubleValue, double doubleValue2, double doubleValue3) {
    return doubleValue
        + (doubleValue2 - doubleValue) * octonaryComputeAmount((float) doubleValue3, 0.0F, 1.0F);
  }

  public static double getScaleAndScale(double doubleValue, int intValue) {
    if (intValue < 0) {
      throw new IllegalArgumentException();
    }
    BigDecimal bigDecimal = new BigDecimal(doubleValue);
    bigDecimal = bigDecimal.setScale(intValue, RoundingMode.HALF_UP);
    return bigDecimal.doubleValue();
  }

  public static int computeCountForMathUtils(int intValue, int intValue2) {
    return intValue / 2 - intValue2 / 2;
  }

  public static float computeAmountAndNextFloat(float floatValue, float floatValue2) {
    SecureRandom secureRandom = new SecureRandom();
    return secureRandom.nextFloat() * (floatValue2 - floatValue) + floatValue;
  }

  public static float computeAmount(float floatValue, float floatValue2, double doubleValue) {
    return computeAmountWithAmountAmountAmount(floatValue, floatValue2, (float) doubleValue);
  }

  public static float computeAmountAndSqrt(float floatValue, float floatValue2) {
    double doubleValue = 1.0 / Math.sqrt(6.283185306 * (floatValue2 * floatValue2));
    return (float)
        (doubleValue * Math.exp(-(floatValue * floatValue) / (2.0 * (floatValue2 * floatValue2))));
  }

  public static double computeDistanceAndRound(double doubleValue) {
    return Math.round(doubleValue * 2.0) / 2.0;
  }

  public static float secondaryComputeAmount(float floatValue, float floatValue2) {
    SecureRandom secureRandom = new SecureRandom();
    return secureRandom.nextFloat() * (floatValue - floatValue2) + floatValue2;
  }

  public static int primaryComputeCount(int intValue, int intValue2) {
    return (intValue + intValue2) / 2;
  }

  public static int secondaryComputeCount(int intValue, int intValue2) {
    return (int) (Math.random() * (intValue - intValue2)) + intValue2;
  }

  public static float computeAmountForMathUtils(
      float floatValue, float floatValue2, float floatValue3) {
    float floatValue4 = primaryComputeAmount(floatValue - floatValue2);
    if (floatValue4 < -floatValue3) {
      floatValue4 = -floatValue3;
    }
    if (floatValue4 >= floatValue3) {
      floatValue4 = floatValue3;
    }
    return floatValue - floatValue4;
  }

  public static float computeAmountAndMax(float floatValue) {
    double fly = floatValue;
    return (float) max(fly);
  }

  public static double max(double fly) {
    return Math.max(0.0, Math.min(1.0, fly));
  }

  public static void ensureInitialized() {}
}
