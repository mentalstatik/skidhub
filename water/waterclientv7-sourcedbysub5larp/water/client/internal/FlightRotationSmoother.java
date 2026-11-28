package water.client.internal;

public final class FlightRotationSmoother {
  private float amount;
  private float primaryAmount;

  public void resetPrimaryAmount() {
    this.primaryAmount = 0.0F;
    this.amount = 0.0F;
  }

  private static float max(float floatValue, float floatValue2) {
    return Math.max(-floatValue2, Math.min(floatValue2, floatValue));
  }

  private static float computeAmount(float floatValue) {
    floatValue %= 360.0F;
    if (floatValue >= 180.0F) {
      floatValue -= 360.0F;
    }
    if (floatValue < -180.0F) {
      floatValue += 360.0F;
    }
    return floatValue;
  }

  private static float copySign(
      float floatValue, float floatValue2, float floatValue3, float floatValue4) {
    float floatValue5 = max((floatValue * 0.35F), floatValue3);
    float floatValue6 = floatValue2 + max((floatValue5 - floatValue2), floatValue4);
    return floatValue6 * floatValue <= 0.0F
        ? 0.0F
        : Math.copySign(Math.min(Math.abs(floatValue6), Math.abs(floatValue)), floatValue);
  }

  public float[] copySignWithAmountAmountAmount(
      float floatValue, float floatValue2, float yaw, float floatValue3) {
    float floatValue4 = computeAmount((yaw - floatValue));
    float floatValue5 = Math.max(-90.0F, Math.min(90.0F, floatValue3)) - floatValue2;
    float amount2 = this.amount;
    this.amount = copySign(floatValue4, amount2, 10.0F, 2.0F);
    float primaryAmount2 = this.primaryAmount;
    this.primaryAmount = copySign(floatValue5, primaryAmount2, 7.0F, 1.5F);
    float[] floatValues = new float[2];
    floatValues[0] = floatValue + this.amount;
    floatValues[1] = Math.max(-90.0F, Math.min(90.0F, floatValue2 + this.primaryAmount));
    return floatValues;
  }
}
