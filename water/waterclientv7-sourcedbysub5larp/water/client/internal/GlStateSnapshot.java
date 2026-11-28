package water.client.internal;

public final class GlStateSnapshot {
  private GlStateSnapshot() {}

  private static int computeCount(int intValue) {
    return intValue >>> 16 & 0xFF;
  }

  private static int computeCountWithCount(int intValue) {
    return (intValue & 0xFF000000) == 0 && (intValue & 16777215) != 0
        ? intValue | 0xFF000000
        : intValue;
  }

  public static int computeCountForGlStateSnapshot(int intValue) {
    return intValue >>> 24 & 0xFF;
  }

  public static int computeCount(int intValue, int rGB, float floatValue) {
    float floatValue2 = Float.isFinite(floatValue) ? Math.clamp(floatValue, 0.0F, 1.0F) : 0.0F;
    float floatValue3 = computeCountForGlStateSnapshot(computeCountWithCount(intValue));
    int intValue2 = computeCountForGlStateSnapshot(computeCountWithCount(rGB));
    int intValue3 =
        Math.round(
            floatValue3
                + (intValue2 - computeCountForGlStateSnapshot(computeCountWithCount(intValue)))
                    * floatValue2);
    floatValue3 = computeCount(intValue);
    intValue2 = computeCount(rGB);
    int intValue4 = Math.round(floatValue3 + (intValue2 - computeCount(intValue)) * floatValue2);
    floatValue3 = secondaryComputeCount(intValue);
    intValue2 = secondaryComputeCount(rGB);
    int intValue5 =
        Math.round(floatValue3 + (intValue2 - secondaryComputeCount(intValue)) * floatValue2);
    floatValue3 = primaryComputeCount(intValue);
    intValue2 = primaryComputeCount(rGB);
    int intValue6 =
        Math.round(floatValue3 + (intValue2 - primaryComputeCount(intValue)) * floatValue2);
    return computeCount(intValue4, intValue5, intValue6, intValue3);
  }

  public static int computeCount(int intValue, int intValue2) {
    return intValue & 16777215 | (intValue2 & 0xFF) << 24;
  }

  public static int computeCount(int color, float floatValue) {
    if (!Float.isFinite(floatValue)) {
      floatValue = 1.0F;
    }
    return computeCount(
        color,
        Math.clamp(
            Math.round(computeCountForGlStateSnapshot(computeCountWithCount(color)) * floatValue),
            0,
            255));
  }

  public static int computeCount(int intValue, int intValue2, int intValue3, int intValue4) {
    return (intValue4 & 0xFF) << 24
        | (intValue & 0xFF) << 16
        | (intValue2 & 0xFF) << 8
        | intValue3 & 0xFF;
  }

  private static int primaryComputeCount(int intValue) {
    return intValue & 0xFF;
  }

  private static int secondaryComputeCount(int intValue) {
    return intValue >>> 8 & 0xFF;
  }

  public static int computeCount(int intValue, int intValue2, int intValue3) {
    return computeCount(intValue, intValue2, intValue3, 255);
  }
}
