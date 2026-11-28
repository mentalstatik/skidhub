package water.client.internal;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;

@Environment(EnvType.CLIENT)
public final class AnimationState {
  private float amount = 0.0F;
  private float primaryAmount = 0.0F;

  public void computeAmount(float floatValue, float floatValue2) {
    this.amount = this.computeAmount(0.0F, this.amount, floatValue2);
    this.primaryAmount = this.computeAmount(floatValue, this.primaryAmount, floatValue2);
  }

  public void computeAmountWithAmountAmount(float floatValue, float floatValue2) {
    this.amount = this.computeAmount(this.amount, floatValue, 1.0F);
    this.primaryAmount = this.computeAmount(this.primaryAmount, floatValue2, 1.0F);
  }

  public float computeAmount(float floatValue, float floatValue2, float floatValue3) {
    LegacyAnimation.ensureInitialized();
    if (floatValue3 < 0.0F) {
      floatValue3 = 0.0F;
    }
    if (floatValue3 > 1.0F) {
      floatValue3 = 1.0F;
    }
    float floatValue4 = Math.abs((floatValue - floatValue2)) * floatValue3;
    return floatValue4 < 0.1F
        ? floatValue
        : floatValue2 + ((floatValue - floatValue2) > 0.0F ? floatValue4 : -floatValue4);
  }

  public float getAmount() {
    return this.amount;
  }

  public void setAmount(float amount2) {
    this.amount = amount2;
  }

  public float getPrimaryAmount() {
    return this.primaryAmount;
  }

  public void setPrimaryAmount(float primaryAmount2) {
    this.primaryAmount = primaryAmount2;
  }
}
