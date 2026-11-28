package water.client.internal;

public final class PearlSupportTask {
  private float amount;
  private float primaryAmount;

  public void resetPrimaryAmount() {
    this.amount = this.primaryAmount = 0.0F;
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
    float floatValue5 = max(floatValue * 0.2F, floatValue3);
    float floatValue6 = floatValue2 + max(floatValue5 - floatValue2, floatValue4);
    return floatValue6 * floatValue <= 0.0F
        ? 0.0F
        : Math.copySign(Math.min(Math.abs(floatValue6), Math.abs(floatValue)), floatValue);
  }

  public float[] copySignWithAmountAmountAmount(
      float floatValue, float floatValue2, float floatValue3, float floatValue4) {
    float floatValue5 = computeAmount((floatValue3 - floatValue));
    float floatValue6 = Math.max(-90.0F, Math.min(90.0F, floatValue4)) - floatValue2;
    float amount2 = this.amount;
    this.amount = copySign(floatValue5, amount2, 6.0F, 1.2F);
    float primaryAmount2 = this.primaryAmount;
    this.primaryAmount = copySign(floatValue6, primaryAmount2, 4.0F, 0.8F);
    return new float[] {
      floatValue + this.amount, Math.max(-90.0F, Math.min(90.0F, floatValue2 + this.primaryAmount))
    };
  }
}
