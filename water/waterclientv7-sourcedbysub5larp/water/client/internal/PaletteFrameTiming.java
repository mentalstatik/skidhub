package water.client.internal;

public final class PaletteFrameTiming {
  private static long updatedAtMillis = -4611686018427387904L;

  private PaletteFrameTiming() {}

  public static void resetUpdatedAtMillis() {
    updatedAtMillis = System.currentTimeMillis();
  }

  public static float getAmount() {
    float floatValue = (float) (System.currentTimeMillis() - updatedAtMillis) / 700.0F;
    return !(floatValue < 0.0F) && !(floatValue > 1.0F) ? floatValue : -1.0F;
  }
}
