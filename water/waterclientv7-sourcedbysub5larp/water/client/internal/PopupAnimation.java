package water.client.internal;

import water.client.module.FeatureModule;

public final class PopupAnimation {
  public static final PopupAnimation.Easing EASING = floatValue -> floatValue;
  private long updatedAtNanos;
  private float amount;
  private float primaryAmount;
  private float secondaryAmount;
  private PopupAnimation.Easing easing;

  public static void initialize() {}

  public PopupAnimation() {
    this(0.0F, 0.0F, 0.1F, EASING);
  }

  public PopupAnimation(float floatValue, float floatValue2, float floatValue3) {
    this(floatValue, floatValue2, floatValue3, EASING);
  }

  public PopupAnimation(
      float floatValue, float floatValue2, float floatValue3, PopupAnimation.Easing easing2) {
    this.amount = isNaN(floatValue);
    this.primaryAmount = isNaN(floatValue2);
    this.secondaryAmount = Math.max(0.0F, isNaN(floatValue3));
    this.easing = (easing2 == null ? EASING : easing2);
    this.updatedAtNanos = System.nanoTime();
    FeatureModule.ensureInitialized();
  }

  public void resetUpdatedAtNanos() {
    this.updatedAtNanos = System.nanoTime();
  }

  private void computeAmount() {
    long updatedAtNanos2 = System.nanoTime();
    float floatValue =
        Math.min((float) (updatedAtNanos2 - this.updatedAtNanos) / 1.6666667E7F, 12.0F);
    this.updatedAtNanos = updatedAtNanos2;
    if (!(floatValue <= 0.0F)) {
      float floatValue2 = this.primaryAmount - this.amount;
      if (Math.abs(floatValue2) < 1.0E-4F) {
        this.amount = this.primaryAmount;
      } else {
        float floatValue3 = 1.0F - (float) Math.exp(-this.secondaryAmount * floatValue);
        if (this.easing != null) {
          if (this.easing != EASING) {
            floatValue3 = this.easing.computeAmount(Math.min(1.0F, floatValue3));
          }
        }
        this.amount = (this.amount + floatValue2 * floatValue3);
        if (Math.abs(this.primaryAmount - this.amount) < 1.0E-4F) {
          this.amount = this.primaryAmount;
        }
      }
    }
  }

  private static float isNaN(float floatValue) {
    return !Float.isNaN(floatValue) && !Float.isInfinite(floatValue) ? floatValue : 0.0F;
  }

  public float getResetUpdatedAtNanos() {
    this.computeAmount();
    return this.amount;
  }

  public void isNaNWithAmount(float floatValue) {
    float amount2 = isNaN(floatValue);
    this.amount = amount2;
    this.primaryAmount = amount2;
    this.updatedAtNanos = System.nanoTime();
  }

  public void isNaNAndCompare(float floatValue) {
    float primaryAmount2 = isNaN(floatValue);
    if (Float.compare(this.primaryAmount, primaryAmount2) != 0) {
      this.computeAmount();
      this.primaryAmount = primaryAmount2;
    }
  }

  public void isNaNAndMax(float floatValue) {
    this.secondaryAmount = Math.max(0.0F, isNaN(floatValue));
  }

  public void updateEasing(PopupAnimation.Easing easing2) {
    this.easing = (easing2 == null ? EASING : easing2);
  }

  public void isNaN(boolean flag) {
    this.isNaNAndCompare(flag ? 1.0F : 0.0F);
  }

  public float getResetUpdatedAtNanosAndComputeAmount() {
    this.computeAmount();
    float floatValue = this.amount % 360.0F;
    if (floatValue >= 180.0F) {
      floatValue -= 360.0F;
    } else if (floatValue < -180.0F) {
      floatValue += 360.0F;
    }
    return floatValue;
  }

  public float getPrimaryAmount() {
    return this.primaryAmount;
  }

  @FunctionalInterface
  public interface Easing {
    float computeAmount(float floatValue);
  }
}
