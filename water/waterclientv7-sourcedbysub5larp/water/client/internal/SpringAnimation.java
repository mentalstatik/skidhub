package water.client.internal;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import water.client.module.FeatureModule;

@Environment(EnvType.CLIENT)
public final class SpringAnimation implements AnimationSystem.Tickable {
  private final AnimationSystem animationSystem;
  private final SpringConfig springConfig;
  private final float amount;
  private final float primaryAmount;
  private final float secondaryAmount;
  private final float tertiaryAmount;
  private float quaternaryAmount;
  private float quinaryAmount;
  private float senaryAmount;
  private AnimationCurves animationCurves;

  public SpringAnimation(
      AnimationSystem animationSystem2,
      SpringConfig springConfig2,
      float amount2,
      float primaryAmount2,
      float secondaryAmount2,
      float tertiaryAmount2) {
    AnimationSystem.ensureInitialized();
    this.animationCurves = AnimationCurves.identity();
    if (animationSystem2 == null) {
      throw new IllegalArgumentException("animationSystem must not be null");
    }
    if (springConfig2 == null) {
      throw new IllegalArgumentException("config must not be null");
    }
    if (amount2 > primaryAmount2) {
      throw new IllegalArgumentException("minValue must be <= maxValue");
    }
    if (!(secondaryAmount2 <= 0.0F) && !(tertiaryAmount2 <= 0.0F)) {
      this.animationSystem = animationSystem2;
      this.springConfig = springConfig2;
      this.amount = amount2;
      this.primaryAmount = primaryAmount2;
      this.secondaryAmount = secondaryAmount2;
      this.tertiaryAmount = tertiaryAmount2;
      float amount3 = this.computeAmount(1.0F);
      this.quaternaryAmount = amount3;
      this.quinaryAmount = amount3;
      this.senaryAmount = 0.0F;
      FeatureModule.ensureInitialized();
    } else {
      throw new IllegalArgumentException("tolerances must be > 0");
    }
  }

  public void updateAnimationCurves(AnimationCurves animationCurves2) {
    AnimationSystem.ensureInitialized();
    this.animationCurves = animationCurves2 == null ? AnimationCurves.identity() : animationCurves2;
  }

  public void remove(float floatValue) {
    float amount2 = this.computeAmount(floatValue);
    this.quaternaryAmount = amount2;
    this.quinaryAmount = amount2;
    this.senaryAmount = 0.0F;
    this.animationSystem.remove(this);
  }

  public void removeForAnimationSystem(float floatValue) {
    AnimationSystem.ensureInitialized();
    float amount2 = this.computeAmount(floatValue);
    if (Math.abs(amount2 - this.quinaryAmount) <= this.secondaryAmount * 0.25F) {
      this.quinaryAmount = amount2;
      if (this.matchesState()) {
        this.remove(amount2);
      }
    } else {
      this.quinaryAmount = amount2;
      this.animationSystem.applyAnimationSystem(this);
    }
  }

  public float computeAmount() {
    float floatValue = 0.0F;
    AnimationSystem.ensureInitialized();
    float floatValue2 = this.primaryAmount - this.amount;
    if (floatValue2 > 0.0F) {
      floatValue = (this.quaternaryAmount - this.amount) / floatValue2;
    }
    float amount2 = this.animationCurves.computeAmount(computeAmountWithAmount(floatValue));
    return this.amount + amount2 * floatValue2;
  }

  public float getQuaternaryAmount() {
    return this.quaternaryAmount;
  }

  public float getQuinaryAmount() {
    return this.quinaryAmount;
  }

  public boolean matchesState() {
    AnimationSystem.ensureInitialized();
    float floatValue = Math.abs(this.quinaryAmount - this.quaternaryAmount);
    return floatValue <= this.secondaryAmount && Math.abs(this.senaryAmount) <= this.tertiaryAmount;
  }

  @Override
  public boolean update(float floatValue) {
    AnimationSystem.ensureInitialized();
    float floatValue2 = floatValue;
    if (floatValue < 1.0E-4F) {
      floatValue2 = 1.0E-4F;
    } else if (floatValue > 0.016666668F) {
      floatValue2 = 0.016666668F;
    }
    float floatValue3 = (float) (6.283185307179586 * this.springConfig.getAmount());
    float floatValue4 = 2.0F * this.springConfig.getPrimaryAmount() * floatValue3;
    float floatValue5 = this.quaternaryAmount - this.quinaryAmount;
    float floatValue6 =
        -(floatValue3 * floatValue3) * floatValue5 - floatValue4 * this.senaryAmount;
    this.senaryAmount += floatValue6 * floatValue2;
    this.quaternaryAmount = this.quaternaryAmount + this.senaryAmount * floatValue2;
    if (this.quaternaryAmount < this.amount) {
      this.quaternaryAmount = this.amount;
      this.senaryAmount = 0.0F;
      return false;
    }
    if (this.quaternaryAmount > this.primaryAmount) {
      this.quaternaryAmount = this.primaryAmount;
      this.senaryAmount = 0.0F;
      return false;
    }
    float floatValue7 = this.quaternaryAmount - this.quinaryAmount;
    if ((!(floatValue5 > 0.0F) || !(floatValue7 < 0.0F))
        && (!(floatValue5 < 0.0F) || !(floatValue7 > 0.0F))) {
      if (this.matchesState()) {
        this.quaternaryAmount = this.quinaryAmount;
        this.senaryAmount = 0.0F;
        return false;
      } else {
        return true;
      }
    } else {
      this.quaternaryAmount = this.quinaryAmount;
      this.senaryAmount = 0.0F;
      return false;
    }
  }

  private float computeAmount(float floatValue) {
    AnimationSystem.ensureInitialized();
    if (floatValue <= this.amount) {
      return this.amount;
    } else {
      return floatValue >= this.primaryAmount ? this.primaryAmount : floatValue;
    }
  }

  private static float computeAmountWithAmount(float floatValue) {
    AnimationSystem.ensureInitialized();
    if (floatValue <= 0.0F) {
      return 0.0F;
    } else {
      return floatValue >= 1.0F ? 1.0F : floatValue;
    }
  }
}
