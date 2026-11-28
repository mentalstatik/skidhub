package water.client.internal;

import java.awt.Color;

public final class RenderThreadChecks {
  public static int HSBtoRGB(int intValue, float floatValue, float floatValue2) {
    float floatValue3 = (intValue % 360 + 360) % 360 / 360.0F;
    return Color.HSBtoRGB(floatValue3, floatValue, floatValue2);
  }

  public static int[] computeCountArray(float floatValue, float floatValue2) {
    int[] intValues = new int[360];
    for (int index = 0; index < 360; index++) {
      intValues[index] = HSBtoRGB(index, floatValue, floatValue2);
    }
    return intValues;
  }
}
