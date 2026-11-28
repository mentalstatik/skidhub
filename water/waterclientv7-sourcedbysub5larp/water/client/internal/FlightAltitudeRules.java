package water.client.internal;

public final class FlightAltitudeRules {
  public static boolean matchesEnabled(boolean flag, double doubleValue, double doubleValue2) {
    return doubleValue > 32.0
        || doubleValue + Math.max(0.0, doubleValue2) * 12.0 > 32.0
        || flag && doubleValue > 24.0;
  }

  public static float computeAmount(boolean flag, double doubleValue, double doubleValue2) {
    if (flag) {
      return 12.0F;
    } else {
      return doubleValue < 12.0
          ? -12.0F
          : (float) Math.max(-6.0, Math.min(8.0, (doubleValue - 24.0) * 0.5 + doubleValue2 * 8.0));
    }
  }

  public static boolean matchesEnabled(
      boolean flag,
      boolean flag2,
      int intValue,
      boolean flag3,
      double doubleValue,
      double doubleValue2,
      double doubleValue3,
      boolean flag4,
      float floatValue) {
    return flag
        && !flag2
        && intValue == 0
        && flag3
        && doubleValue >= Math.max(16.0, doubleValue2 * 16.0)
        && (doubleValue2 < doubleValue3 || flag4 && floatValue < 0.0F);
  }
}
