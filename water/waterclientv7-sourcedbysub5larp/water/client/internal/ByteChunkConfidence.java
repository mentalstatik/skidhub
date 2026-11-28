package water.client.internal;

public final class ByteChunkConfidence {
  private ByteChunkConfidence() {}

  public static double computeDistance(
      double doubleValue,
      double doubleValue2,
      int intValue,
      boolean flag,
      double fly,
      int intValue2,
      int intValue3) {
    double doubleValue3 = Math.max(0.0, doubleValue - doubleValue2);
    boolean flag2 = intValue >= 2 || intValue >= 1 && doubleValue3 >= 1.0 && intValue3 >= 2;
    if (!(intValue >= 2 && fly >= 0.25 || flag2)
        && !(intValue2 >= 2 && fly >= 1.5 && doubleValue3 >= 1.0)) {
      return 0.0;
    }
    double doubleValue4 =
        18.0 * Math.sqrt(Math.min(25, Math.max(0, intValue)))
            + 6.0 * Math.min(6.0, fly)
            + 6.0 * Math.min(4, intValue2)
            + 4.0 * Math.min(3.0, doubleValue3);
    if (intValue2 == 0 && flag2) {
      doubleValue4 += 26.0;
    }
    if (flag) {
      doubleValue4 -= 10.0;
    }
    if (!flag2) {
      doubleValue4 *= Math.min(1.0, 0.65 + intValue3 / 20.0);
    }
    return Math.max(0.0, Math.min(100.0, doubleValue4));
  }

  public static boolean matchesDistance(
      double doubleValue,
      double doubleValue2,
      int intValue,
      boolean flag,
      double fly,
      int intValue2,
      int intValue3,
      int intValue4,
      boolean flag2) {
    if (flag2) {
      return false;
    }
    int intValue5 = Math.max(1, Math.min(30, intValue4));
    if (intValue3 < 4 + intValue5 / 10) {
      return false;
    }
    double doubleValue3 = intValue3 > 0 ? Math.max(0.0, doubleValue - doubleValue2) : 0.0;
    if (!(intValue > 0 && intValue2 >= 1 && fly >= 0.25)
        && !(intValue2 >= 2 && fly >= 3.0 && doubleValue3 >= 1.5 + intValue5 * 0.05)) {
      return false;
    }
    double doubleValue4 = 1.5 * Math.sqrt(Math.max(0, Math.min(64, intValue)));
    doubleValue4 += Math.min(8.0, fly) * 0.75 + Math.min(2.0, doubleValue3 * 0.5);
    if (flag) {
      doubleValue4 *= 0.65;
    }
    return doubleValue4 >= 1.5 + intValue5 * 0.1;
  }
}
