package water.client.internal;

public final class MouseSmoothing {
  private float amount;
  private float primaryAmount;

  public void resetPrimaryAmount() {
    this.primaryAmount = 0.0F;
    this.amount = 0.0F;
  }

  public float copySign(float floatValue) {
    float amount2 = this.amount;
    this.amount = copySign(floatValue, amount2, 38.0F, 10.0F);
    return this.amount;
  }

  public float copySignForPrimaryAmount(float floatValue) {
    float primaryAmount2 = this.primaryAmount;
    this.primaryAmount = copySign(floatValue, primaryAmount2, 25.0F, 7.0F);
    return this.primaryAmount;
  }

  private static float copySign(
      float floatValue, float floatValue2, float floatValue3, float floatValue4) {
    float floatValue5 = 0.0F;
    ExplosionDamage.ensureInitialized();
    float floatValue6 = floatValue3;
    for (int index = 0; index < 20; index++) {
      float floatValue7 = (floatValue5 + floatValue6) * 0.5F;
      float floatValue8 = 0.0F;
      float floatValue9 = floatValue7;
      while (floatValue9 > 0.0F) {
        floatValue8 += floatValue9;
        floatValue9 -= floatValue4;
      }
      if (floatValue8 <= Math.abs(floatValue)) {
        floatValue5 = floatValue7;
      } else {
        floatValue6 = floatValue7;
      }
    }
    float floatValue10 =
        Math.copySign(Math.min(Math.abs(floatValue) * 0.55F, floatValue5), floatValue);
    floatValue2 += Math.max(-floatValue4, Math.min(floatValue4, floatValue10 - floatValue2));
    if (floatValue2 * floatValue < 0.0F) {
      return 0.0F;
    } else {
      return Math.abs(floatValue2) > Math.abs(floatValue) ? floatValue : floatValue2;
    }
  }

  public static float computeAmount(float floatValue) {
    return ((floatValue + 180.0F) % 360.0F + 360.0F) % 360.0F - 180.0F;
  }
}
