package water.client.internal;

import water.client.module.FeatureModule;
import water.client.module.features.WaterModule;

public class GuiAnimation {
  private final float amount;
  private float primaryAmount;
  private float secondaryAmount;
  private long updatedAtNanos;

  public GuiAnimation(float amount2, float secondaryAmount2) {
    this.amount = amount2;
    this.primaryAmount = this.secondaryAmount = secondaryAmount2;
    this.updatedAtNanos = System.nanoTime();
  }

  public float clamp() {
    if (!WaterModule.isAnimationsForAnimSpeedSetting()) {
      return this.secondaryAmount;
    }
    float floatValue =
        Math.clamp(
            (float) (System.nanoTime() - this.updatedAtNanos)
                / 1000000.0F
                * WaterModule.computeHashCodeForAnimSpeedSetting()
                / this.amount,
            0.0F,
            1.0F);
    return this.primaryAmount
        + (this.secondaryAmount - this.primaryAmount)
            * (1.0F - (float) Math.pow(1.0F - floatValue, 3.0));
  }

  public void clamp(float secondaryAmount2) {
    if (secondaryAmount2 != this.secondaryAmount) {
      this.primaryAmount = this.clamp();
      this.secondaryAmount = secondaryAmount2;
      this.updatedAtNanos = System.nanoTime();
    }
  }

  public float getSecondaryAmount() {
    return this.secondaryAmount;
  }

  public void updateSecondaryAmount(float secondaryAmount2) {
    this.primaryAmount = this.secondaryAmount = secondaryAmount2;
  }

  public boolean canClamp() {
    boolean flag = Math.abs(this.clamp() - this.secondaryAmount) < 0.001F;
    FeatureModule.ensureInitialized();
    return flag;
  }
}
