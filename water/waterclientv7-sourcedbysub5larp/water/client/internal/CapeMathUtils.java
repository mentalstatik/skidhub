package water.client.internal;

import java.util.function.IntPredicate;
import water.client.module.FeatureModule;

public final class CapeMathUtils {
  private static final int[] COUNT_ARRAY =
      new int[] {
        0, 1, 28, 2, 29, 14, 24, 3, 30, 22, 20, 15, 25, 17, 4, 8, 31, 27, 13, 23, 21, 19, 16, 7, 26,
        12, 18, 6, 11, 5, 10, 9
      };
  private static final double DISTANCE = Double.longBitsToDouble(4805340802404319232L);
  private static final double[] DISTANCE_ARRAY = new double[257];
  private static final double[] DISTANCE_ARRAYDistanceArray = new double[257];

  private CapeMathUtils(long longValue) {
    throw new UnsupportedOperationException("Utility class cannot be instantiated.");
  }

  public static double sqrt(double doubleValue, double doubleValue2) {
    return Math.sqrt(computeDistance(doubleValue, doubleValue2));
  }

  public static double sqrt(double doubleValue, double doubleValue2, double doubleValue3) {
    return Math.sqrt(computeDistanceForCapeMathUtils(doubleValue, doubleValue2, doubleValue3));
  }

  public static float abs(float floatValue) {
    return Math.abs(floatValue);
  }

  public static int abs(int intValue) {
    return Math.abs(intValue);
  }

  public static float computeAmount(float floatValue) {
    return (float) Math.sin(floatValue);
  }

  public static float computeAmountWithAmount(float floatValue) {
    return (float) Math.cos(floatValue);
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
    double doubleValue5 = computeDistanceAndDoubleToRawLongBits(doubleValue3);
    doubleValue2 *= doubleValue5;
    double doubleValue6;
    double doubleValue7 = DISTANCE + (doubleValue6 = doubleValue * doubleValue5);
    int index = (int) Double.doubleToRawLongBits(doubleValue7);
    double doubleValue8 = DISTANCE_ARRAY[index];
    double doubleValue9 = DISTANCE_ARRAYDistanceArray[index];
    double doubleValue10 = doubleValue7 - DISTANCE;
    double doubleValue11 = doubleValue6 * doubleValue9 - doubleValue2 * doubleValue10;
    double doubleValue12 =
        doubleValue8
            + ((6.0 + doubleValue11 * doubleValue11) * doubleValue11 * 0.16666666666666666);
    if (flag3) {
      doubleValue12 = 1.5707963267948966 - doubleValue12;
    }
    if (flag2) {
      doubleValue12 = Math.PI - doubleValue12;
    }
    if (flag) {
      doubleValue12 = -doubleValue12;
    }
    return doubleValue12;
  }

  public static float computeAmountAndSqrt(float floatValue) {
    return (float) Math.sqrt(floatValue);
  }

  public static int computeCount(double doubleValue) {
    int intValue = (int) doubleValue;
    return doubleValue < intValue ? intValue - 1 : intValue;
  }

  public static int computeCountWithAmount(float floatValue) {
    int intValue = (int) floatValue;
    return floatValue < intValue ? intValue - 1 : intValue;
  }

  public static int computeCountWithDistance(double doubleValue) {
    int intValue = (int) doubleValue;
    return doubleValue > intValue ? intValue + 1 : intValue;
  }

  public static int computeCountForCapeMathUtils(float floatValue) {
    int intValue = (int) floatValue;
    return floatValue > intValue ? intValue + 1 : intValue;
  }

  public static double computeDistance(String text, double doubleValue) {
    try {
      return Double.parseDouble(text);
    } catch (Throwable failure) {
      return doubleValue;
    }
  }

  public static double max(String text, double doubleValue, double doubleValue2) {
    return Math.max(doubleValue2, computeDistance(text, doubleValue));
  }

  public static byte computeByteValue(byte byteValue, byte byteValue2, byte byteValue3) {
    if (byteValue < byteValue2) {
      return byteValue2;
    } else {
      return byteValue > byteValue3 ? byteValue3 : byteValue;
    }
  }

  public static int computeCountForCapeMathUtils(int intValue) {
    if (intValue < 0) {
      return 0;
    } else {
      return intValue > 255 ? 255 : intValue;
    }
  }

  public static double computeDistance(double doubleValue) {
    if (doubleValue < 0.0) {
      return 0.0;
    } else {
      return doubleValue > 1.0 ? 1.0 : doubleValue;
    }
  }

  public static long computeTimestamp(long longValue, long longValue2, long longValue3) {
    if (longValue < longValue2) {
      return longValue2;
    } else {
      return longValue > longValue3 ? longValue3 : longValue;
    }
  }

  public static float tertiaryComputeAmount(
      float floatValue, float floatValue2, float floatValue3) {
    if (floatValue < floatValue2) {
      return floatValue2;
    } else {
      return floatValue > floatValue3 ? floatValue3 : floatValue;
    }
  }

  public static float computeAmount(
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      float floatValue5) {
    return quaternaryComputeAmount(
        quinaryComputeAmount(floatValue, floatValue2, floatValue3), floatValue4, floatValue5);
  }

  public static double computeDistance(
      double doubleValue,
      double doubleValue2,
      double doubleValue3,
      double doubleValue4,
      double doubleValue5) {
    return computeDistanceWithDistanceDistanceDistance(
        primaryComputeDistance(doubleValue, doubleValue2, doubleValue3),
        doubleValue4,
        doubleValue5);
  }

  public static int computeCountForCapeMathUtils(double doubleValue) {
    if (doubleValue == 0.0) {
      return 0;
    } else {
      return doubleValue > 0.0 ? 1 : -1;
    }
  }

  public static boolean matchesDistance(double doubleValue, double doubleValue2) {
    return Math.abs(doubleValue2 - doubleValue) < 1.0E-5F;
  }

  public static boolean matchesAmount(float floatValue, float floatValue2) {
    return Math.abs(floatValue2 - floatValue) < 1.0E-5F;
  }

  public static int computeCount(float floatValue, float floatValue2, float floatValue3) {
    return computeCount(
        computeCountWithAmount(floatValue * 255.0F),
        computeCountWithAmount(floatValue2 * 255.0F),
        computeCountWithAmount(floatValue3 * 255.0F));
  }

  public static int computeCount(int intValue, int intValue2, int intValue3) {
    int intValue4 = intValue;
    intValue4 = (intValue << 8) + intValue2;
    return (intValue4 << 8) + intValue3;
  }

  public static int computeCount(int intValue, int intValue2, IntPredicate intPredicate) {
    int intValue3 = intValue2 - intValue;
    while (intValue3 > 0) {
      int intValue4 = intValue3 / 2;
      int intValue5 = intValue + intValue4;
      if (intPredicate.test(intValue5)) {
        intValue3 = intValue4;
      } else {
        intValue = intValue5 + 1;
        intValue3 -= intValue4 + 1;
      }
    }
    return intValue;
  }

  public static float computeAmountWithAmountAmount(float floatValue, float floatValue2) {
    float floatValue3 = (float) Math.pow(10.0, floatValue2);
    return (int) (floatValue * floatValue3) / floatValue3;
  }

  public static int primaryComputeCount(int intValue) {
    return intValue * intValue;
  }

  public static long computeTimestamp(long longValue) {
    return longValue * longValue;
  }

  public static float computeAmountForCapeMathUtils(float floatValue) {
    return floatValue * floatValue;
  }

  public static double computeDistanceWithDistance(double doubleValue) {
    return doubleValue * doubleValue;
  }

  public static int secondaryComputeCount(int intValue) {
    int intValue2 = intValue - 1;
    intValue2 |= intValue2 >> 1;
    intValue2 |= intValue2 >> 2;
    intValue2 |= intValue2 >> 4;
    intValue2 |= intValue2 >> 8;
    intValue2 |= intValue2 >> 16;
    return intValue2 + 1;
  }

  public static int computeCount(int intValue) {
    return computeCountWithCount(intValue) - (matchesCount(intValue) ? 0 : 1);
  }

  public static double computeTimestamp(double doubleValue) {
    return doubleValue - computeTimestampWithDistance(doubleValue);
  }

  public static float computeCount(float floatValue) {
    return floatValue - computeCountWithAmount(floatValue);
  }

  public static double computeDistance(long[] longValues) {
    long longValue = 0L;
    for (long longValue2 : longValues) {
      longValue += longValue2;
    }
    return longValue / longValues.length;
  }

  public static int computeCountWithCount(int intValue) {
    intValue = matchesCount(intValue) ? intValue : secondaryComputeCount(intValue);
    return COUNT_ARRAY[(int) (intValue * 125613361L >> 27) & 31];
  }

  public static float primaryComputeAmount(float floatValue) {
    return floatValue * floatValue * floatValue;
  }

  public static long computeTimestamp(int intValue, int intValue2, int intValue3) {
    long longValue = intValue * 3129871 ^ intValue3 * 116129781L ^ intValue2;
    longValue = longValue * longValue * 42317861L + longValue * 11L;
    return longValue >> 16;
  }

  public static double computeDistanceWithDistanceDistanceDistance(
      double doubleValue, double doubleValue2, double doubleValue3) {
    return doubleValue2 + doubleValue * (doubleValue3 - doubleValue2);
  }

  public static float quaternaryComputeAmount(
      float floatValue, float floatValue2, float floatValue3) {
    return floatValue2 + floatValue * (floatValue3 - floatValue2);
  }

  public static float computeAmountWithAmountAmountAmount(
      float floatValue, float floatValue2, float floatValue3) {
    floatValue3 = abs(floatValue3);
    return floatValue < floatValue2
        ? tertiaryComputeAmount(floatValue + floatValue3, floatValue, floatValue2)
        : tertiaryComputeAmount(floatValue - floatValue3, floatValue2, floatValue);
  }

  public static boolean matchesCount(int intValue) {
    return intValue != 0 && (intValue & intValue - 1) == 0;
  }

  public static double[] computeDistanceArray(
      double doubleValue,
      double doubleValue2,
      double doubleValue3,
      double doubleValue4,
      double doubleValue5,
      double doubleValue6,
      int intValue,
      int intValue2) {
    double[] doubleValues = new double[intValue2 - intValue + 1];
    int index = 0;
    for (int index2 = intValue; index2 <= intValue2; index2++) {
      doubleValues[index] =
          Math.max(
              0.0,
              doubleValue
                      * StrictMath.exp(
                          -(index2 - doubleValue3)
                              * (index2 - doubleValue3)
                              / 2.0
                              * doubleValue2
                              * doubleValue2)
                  + doubleValue4
                      * StrictMath.exp(
                          -(index2 - doubleValue6)
                              * (index2 - doubleValue6)
                              / 2.0
                              * doubleValue5
                              * doubleValue5));
      index++;
    }
    return doubleValues;
  }

  public static double computeDistanceForCapeMathUtils(
      double doubleValue, double doubleValue2, double doubleValue3) {
    return doubleValue * doubleValue + doubleValue2 * doubleValue2 + doubleValue3 * doubleValue3;
  }

  public static double computeDistance(double doubleValue, double doubleValue2) {
    return doubleValue * doubleValue + doubleValue2 * doubleValue2;
  }

  public static double computeDistanceForCapeMathUtils(double doubleValue) {
    return doubleValue
        * doubleValue
        * doubleValue
        * (doubleValue * (doubleValue * 6.0 - 15.0) + 10.0);
  }

  public static double primaryComputeDistance(double doubleValue) {
    double doubleValue2 = doubleValue % 360.0;
    if (doubleValue2 >= 180.0) {
      doubleValue2 -= 360.0;
    }
    if (doubleValue2 < -180.0) {
      doubleValue2 += 360.0;
    }
    return doubleValue2;
  }

  public static float secondaryComputeAmount(float floatValue) {
    float floatValue2 = floatValue % 360.0F;
    if (floatValue2 >= 180.0F) {
      floatValue2 -= 360.0F;
    }
    if (floatValue2 < -180.0F) {
      floatValue2 += 360.0F;
    }
    return floatValue2;
  }

  public static int tertiaryComputeCount(int intValue) {
    int intValue2 = intValue % 360;
    if (intValue2 >= 180) {
      intValue2 -= 360;
    }
    if (intValue2 < -180) {
      intValue2 += 360;
    }
    return intValue2;
  }

  public static int floorDiv(int intValue, int intValue2) {
    return Math.floorDiv(intValue, intValue2);
  }

  public static boolean matchesCount(int intValue, int intValue2) {
    return intValue / intValue2 * intValue2 == intValue;
  }

  public static float abs(float floatValue, float floatValue2) {
    return abs(computeAmount(floatValue, floatValue2));
  }

  public static float computeAmountForCapeMathUtils(
      float floatValue, float floatValue2, float floatValue3) {
    float floatValue4 = computeAmount(floatValue, floatValue2);
    float floatValue5 = tertiaryComputeAmount(floatValue4, -floatValue3, floatValue3);
    return floatValue2 - floatValue5;
  }

  public static float computeAmount(float floatValue, float floatValue2, float floatValue3) {
    float floatValue4 = computeAmount(floatValue, floatValue2);
    return computeAmountWithAmountAmountAmount(floatValue, floatValue + floatValue4, floatValue3);
  }

  public static int computeCount(
      int intValue, float floatValue, float floatValue2, float floatValue3) {
    int intValue2 = (int) (((intValue & 0xFF0000) >> 16) * floatValue);
    int intValue3 = (int) (((intValue & 0xFF00) >> 8) * floatValue2);
    int intValue4 = (int) (((intValue & 0xFF) >> 0) * floatValue3);
    return intValue & 0xFF000000 | intValue2 << 16 | intValue3 << 8 | intValue4;
  }

  public static int computeCountWithCountCount(int intValue, int intValue2) {
    int intValue3 = (int) (((intValue & 0xFF0000) >> 16) * ((intValue2 & 0xFF0000) >> 16) / 255.0F);
    int intValue4 = (int) (((intValue & 0xFF00) >> 8) * ((intValue2 & 0xFF00) >> 8) / 255.0F);
    int intValue5 = (int) (((intValue & 0xFF) >> 0) * ((intValue2 & 0xFF) >> 0) / 255.0F);
    FeatureModule.ensureInitialized();
    return (intValue & 0xFF000000 | intValue3 << 16 | intValue4 << 8 | intValue5);
  }

  public static double primaryComputeDistance(
      double doubleValue, double doubleValue2, double doubleValue3) {
    return (doubleValue - doubleValue2) / (doubleValue3 - doubleValue2);
  }

  public static float quinaryComputeAmount(float floatValue, float floatValue2, float floatValue3) {
    return (floatValue - floatValue2) / (floatValue3 - floatValue2);
  }

  public static double computeDistanceAndDoubleToRawLongBits(double doubleValue) {
    double doubleValue2 = 0.5 * doubleValue;
    long longValue = Double.doubleToRawLongBits(doubleValue);
    longValue = 6910469410427058090L - (longValue >> 1);
    doubleValue = Double.longBitsToDouble(longValue);
    return doubleValue * (1.5 - doubleValue2 * doubleValue * doubleValue);
  }

  public static float computeAmountAndFloatToIntBits(float floatValue) {
    float floatValue2 = 0.5F * floatValue;
    int intValue = Float.floatToIntBits(floatValue);
    intValue = 1597463007 - (intValue >> 1);
    floatValue = Float.intBitsToFloat(intValue);
    return floatValue * (1.5F - floatValue2 * floatValue * floatValue);
  }

  public static long computeTimestampWithTimestamp(long longValue) {
    longValue ^= longValue >>> 33;
    longValue *= -49064778989728563L;
    longValue ^= longValue >>> 33;
    longValue *= -4265267296055464877L;
    return longValue ^ longValue >>> 33;
  }

  public static int quaternaryComputeCount(int intValue) {
    intValue ^= intValue >>> 16;
    intValue *= -2048144789;
    intValue ^= intValue >>> 13;
    intValue *= -1028477387;
    return intValue ^ intValue >>> 16;
  }

  public static double[] computeDistanceArray(
      double doubleValue, double doubleValue2, int intValue, int intValue2) {
    double[] doubleValues = new double[intValue2 - intValue + 1];
    int index = 0;
    for (int index2 = intValue; index2 <= intValue2; index2++) {
      doubleValues[index] = Math.max(doubleValue * StrictMath.log(index2) + doubleValue2, 0.0);
      index++;
    }
    return doubleValues;
  }

  public static float computeAmountAndAbs(float floatValue, float floatValue2) {
    return (Math.abs(floatValue % floatValue2 - floatValue2 * 0.5F) - floatValue2 * 0.25F)
        / floatValue2
        * 0.25F;
  }

  public static float computeAmount(float floatValue, float floatValue2) {
    return secondaryComputeAmount(floatValue2 - floatValue);
  }

  public static float computeAmountForCapeMathUtils(float floatValue, float floatValue2) {
    return (floatValue % floatValue2 + floatValue2) % floatValue2;
  }

  public static double computeDistanceWithDistanceDistance(
      double doubleValue, double doubleValue2) {
    return (doubleValue % doubleValue2 + doubleValue2) % doubleValue2;
  }

  public static int floorMod(int intValue, int intValue2) {
    return Math.floorMod(intValue, intValue2);
  }

  public static double secondaryComputeDistance(double doubleValue) {
    return 30.0 * doubleValue * doubleValue * (doubleValue - 1.0) * (doubleValue - 1.0);
  }

  public static float min(float floatValue, float floatValue2, float floatValue3) {
    return Math.min(
        floatValue * floatValue * 0.6F
            + floatValue2 * floatValue2 * (3.0F + floatValue2) / 4.0F
            + floatValue3 * floatValue3 * 0.8F,
        1.0F);
  }

  public static int computeCountAndFloorDiv(int intValue, int intValue2) {
    return -Math.floorDiv(-intValue, intValue2);
  }

  public static float primaryComputeAmount(float floatValue, float floatValue2, float floatValue3) {
    if (floatValue3 < 0.0F) {
      return floatValue;
    } else {
      return floatValue3 > 1.0F
          ? floatValue2
          : quaternaryComputeAmount(floatValue3, floatValue, floatValue2);
    }
  }

  public static double computeDistance(
      double doubleValue, double doubleValue2, double doubleValue3) {
    if (doubleValue3 < 0.0) {
      return doubleValue;
    } else {
      return doubleValue3 > 1.0
          ? doubleValue2
          : computeDistanceWithDistanceDistanceDistance(doubleValue3, doubleValue, doubleValue2);
    }
  }

  public static double[] computeDistanceArray(double... doubleValues) {
    double doubleValue = 0.0;
    for (double doubleValue2 : doubleValues) {
      doubleValue += doubleValue2;
    }
    for (int index = 0; index < doubleValues.length; index++) {
      doubleValues[index] /= doubleValue;
    }
    for (int index2 = 0; index2 < doubleValues.length; index2++) {
      doubleValues[index2] += index2 == 0 ? 0.0 : doubleValues[index2 - 1];
    }
    return doubleValues;
  }

  public static float computeAmountAndIntBitsToFloat(float floatValue) {
    int intValue = Float.floatToIntBits(floatValue);
    intValue = 1419967116 - intValue / 3;
    float floatValue2 = Float.intBitsToFloat(intValue);
    floatValue2 = 0.6666667F * floatValue2 + 0.33333334F * floatValue2 * floatValue2 * floatValue;
    return 0.6666667F * floatValue2 + 0.33333334F * floatValue2 * floatValue2 * floatValue;
  }

  public static int computeCount(int intValue, int intValue2) {
    return computeCountAndFloorDiv(intValue, intValue2) * intValue2;
  }

  public static double[] computeDistanceArray(
      double doubleValue, double doubleValue2, double doubleValue3, int intValue, int intValue2) {
    double[] doubleValues = new double[intValue2 - intValue + 1];
    int index = 0;
    for (int index2 = intValue; index2 <= intValue2; index2++) {
      doubleValues[index] =
          Math.max(
              0.0,
              doubleValue
                  * StrictMath.exp(
                      -(index2 - doubleValue3)
                          * (index2 - doubleValue3)
                          / 2.0
                          * doubleValue2
                          * doubleValue2));
      index++;
    }
    return doubleValues;
  }

  public static int primaryComputeCount(double doubleValue) {
    return (int) (doubleValue + 1024.0) - 1024;
  }

  public static float secondaryComputeAmount(
      float floatValue, float floatValue2, float floatValue3) {
    return floatValue2 + floatValue * secondaryComputeAmount(floatValue3 - floatValue2);
  }

  public static float computeAmountForCapeMathUtils(
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      float floatValue5) {
    return 0.5F
        * (2.0F * floatValue3
            + (floatValue4 - floatValue2) * floatValue
            + (2.0F * floatValue2 - 5.0F * floatValue3 + 4.0F * floatValue4 - floatValue5)
                * floatValue
                * floatValue
            + (3.0F * floatValue3 - floatValue2 - 3.0F * floatValue4 + floatValue5)
                * floatValue
                * floatValue
                * floatValue);
  }

  public static int computeCount(double doubleValue, int intValue) {
    return computeCount(doubleValue / intValue) * intValue;
  }

  public static float senaryComputeAmount(float floatValue, float floatValue2, float floatValue3) {
    float floatValue4 = floatValue2 - floatValue;
    while (floatValue4 < -180.0F) {
      floatValue4 += 360.0F;
    }
    while (floatValue4 >= 180.0F) {
      floatValue4 -= 360.0F;
    }
    return floatValue + floatValue3 * floatValue4;
  }

  public static int secondaryComputeCount(double doubleValue) {
    return (int) (doubleValue >= 0.0 ? doubleValue : -doubleValue + 1.0);
  }

  public static float computeAmountWithAmountAmountAmount(
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      float floatValue5) {
    return primaryComputeAmount(
        floatValue4, floatValue5, quinaryComputeAmount(floatValue, floatValue2, floatValue3));
  }

  public static double computeDistanceWithDistanceDistanceDistance(
      double doubleValue,
      double doubleValue2,
      double doubleValue3,
      double doubleValue4,
      double doubleValue5) {
    return computeDistance(
        doubleValue4,
        doubleValue5,
        primaryComputeDistance(doubleValue, doubleValue2, doubleValue3));
  }

  public static long computeTimestampWithDistance(double doubleValue) {
    long longValue = (long) doubleValue;
    return doubleValue < longValue ? longValue - 1L : longValue;
  }

  public static double computeDistance(
      double doubleValue,
      double doubleValue2,
      double doubleValue3,
      double doubleValue4,
      double doubleValue5,
      double doubleValue6,
      double doubleValue7,
      double doubleValue8,
      double doubleValue9,
      double doubleValue10,
      double doubleValue11) {
    return computeDistanceWithDistanceDistanceDistance(
        doubleValue3,
        computeDistance(
            doubleValue, doubleValue2, doubleValue4, doubleValue5, doubleValue6, doubleValue7),
        computeDistance(
            doubleValue, doubleValue2, doubleValue8, doubleValue9, doubleValue10, doubleValue11));
  }

  public static double computeDistanceForCapeMathUtils(double doubleValue, double doubleValue2) {
    if (doubleValue < 0.0) {
      doubleValue = -doubleValue;
    }
    if (doubleValue2 < 0.0) {
      doubleValue2 = -doubleValue2;
    }
    return doubleValue > doubleValue2 ? doubleValue : doubleValue2;
  }

  public static int computeCountWithAmountAmountAmount(
      float floatValue, float floatValue2, float floatValue3) {
    int intValue = (int) (floatValue * 6.0F) % 6;
    float floatValue4 = floatValue3 * (1.0F - floatValue2);
    float floatValue5 = floatValue3 * (1.0F - (floatValue * 6.0F - intValue) * floatValue2);
    float floatValue6 =
        floatValue3 * (1.0F - (1.0F - (floatValue * 6.0F - intValue)) * floatValue2);
    switch (intValue) {
      case 0:
        float floatValue7 = floatValue3;
        int intValue2 = (int) (floatValue7 * 255.0F);
        int intValue3 = computeCountForCapeMathUtils(intValue2);
        int intValue4 = (int) (floatValue6 * 255.0F);
        int intValue5 = computeCountForCapeMathUtils(intValue4);
        int intValue6 = (int) (floatValue4 * 255.0F);
        int intValue7 = computeCountForCapeMathUtils(intValue6);
        return intValue3 << 16 | intValue5 << 8 | intValue7;
      case 1:
        float floatValue8 = floatValue3;
        int intValue8 = (int) (floatValue5 * 255.0F);
        int intValue9 = computeCountForCapeMathUtils(intValue8);
        int intValue10 = (int) (floatValue8 * 255.0F);
        int intValue11 = computeCountForCapeMathUtils(intValue10);
        int intValue12 = (int) (floatValue4 * 255.0F);
        int intValue13 = computeCountForCapeMathUtils(intValue12);
        return intValue9 << 16 | intValue11 << 8 | intValue13;
      case 2:
        float floatValue9 = floatValue3;
        int intValue14 = (int) (floatValue4 * 255.0F);
        int intValue15 = computeCountForCapeMathUtils(intValue14);
        int intValue16 = (int) (floatValue9 * 255.0F);
        int intValue17 = computeCountForCapeMathUtils(intValue16);
        int intValue18 = (int) (floatValue6 * 255.0F);
        int intValue19 = computeCountForCapeMathUtils(intValue18);
        return intValue15 << 16 | intValue17 << 8 | intValue19;
      case 3:
        float floatValue10 = floatValue3;
        int intValue20 = (int) (floatValue4 * 255.0F);
        int intValue21 = computeCountForCapeMathUtils(intValue20);
        int intValue22 = (int) (floatValue5 * 255.0F);
        int intValue23 = computeCountForCapeMathUtils(intValue22);
        int intValue24 = (int) (floatValue10 * 255.0F);
        int intValue25 = computeCountForCapeMathUtils(intValue24);
        return intValue21 << 16 | intValue23 << 8 | intValue25;
      case 4:
        float floatValue11 = floatValue3;
        int intValue26 = (int) (floatValue6 * 255.0F);
        int intValue27 = computeCountForCapeMathUtils(intValue26);
        int intValue28 = (int) (floatValue4 * 255.0F);
        int intValue29 = computeCountForCapeMathUtils(intValue28);
        int intValue30 = (int) (floatValue11 * 255.0F);
        int intValue31 = computeCountForCapeMathUtils(intValue30);
        return intValue27 << 16 | intValue29 << 8 | intValue31;
      case 5:
        float floatValue12 = floatValue3;
        int intValue32 = (int) (floatValue12 * 255.0F);
        int intValue33 = computeCountForCapeMathUtils(intValue32);
        int intValue34 = (int) (floatValue4 * 255.0F);
        int intValue35 = computeCountForCapeMathUtils(intValue34);
        int intValue36 = (int) (floatValue5 * 255.0F);
        int intValue37 = computeCountForCapeMathUtils(intValue36);
        return intValue33 << 16 | intValue35 << 8 | intValue37;
      default:
        float floatValue13 = floatValue3;
        float floatValue14 = floatValue2;
        float floatValue15 = floatValue;
        throw new RuntimeException(
            "Something went wrong when converting from HSV to RGB. Input was "
                + floatValue15
                + ", "
                + floatValue14
                + ", "
                + floatValue13);
    }
  }

  public static float computeAmount(double doubleValue) {
    while (doubleValue >= 180.0) {
      doubleValue -= 360.0;
    }
    while (doubleValue < -180.0) {
      doubleValue += 360.0;
    }
    return (float) doubleValue;
  }

  public static double computeDistance(
      double doubleValue,
      double doubleValue2,
      double doubleValue3,
      double doubleValue4,
      double doubleValue5,
      double doubleValue6) {
    return computeDistanceWithDistanceDistanceDistance(
        doubleValue2,
        computeDistanceWithDistanceDistanceDistance(doubleValue, doubleValue3, doubleValue4),
        computeDistanceWithDistanceDistanceDistance(doubleValue, doubleValue5, doubleValue6));
  }

  static {
    for (int index = 0; index < 257; index++) {
      double doubleValue = index / 256.0;
      double doubleValue2 = Math.asin(doubleValue);
      DISTANCE_ARRAYDistanceArray[index] = Math.cos(doubleValue2);
      DISTANCE_ARRAY[index] = doubleValue2;
    }
  }
}
