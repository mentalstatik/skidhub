package water.client.internal;

import java.util.function.Supplier;
import water.client.module.FeatureModule;

public class NumberSetting extends LegacySetting {
  private float floatValue;
  private float rainGradient;
  private float amount;
  private float primaryAmount;
  private boolean enabled;
  private boolean primaryEnabled;
  private float secondaryAmount;
  private boolean secondaryEnabled;

  public NumberSetting(String name, String text) {
    super(name, text);
  }

  public int getInt() {
    return Math.round(this.floatValue);
  }

  public float getFloat() {
    return this.floatValue;
  }

  public float getValue() {
    return this.floatValue;
  }

  private float computeAmountWithAmount(float floatValue2) {
    BooleanSetting.ensureInitialized();
    float floatValue3 = floatValue2;
    if (this.primaryEnabled) {
      float floatValue4 = Math.min(this.rainGradient, this.amount);
      float floatValue5 = Math.max(this.rainGradient, this.amount);
      floatValue3 = Math.max(floatValue4, Math.min(floatValue5, floatValue3));
    }
    if (this.primaryAmount > 0.0F) {
      float floatValue6;
      if (this.primaryEnabled) {
        floatValue6 = this.rainGradient;
      } else {
        floatValue6 = 0.0F;
      }
      float floatValue8 = floatValue3 - floatValue6;
      floatValue8 = Math.round(floatValue8 / this.primaryAmount);
      floatValue3 = floatValue6 + floatValue8 * this.primaryAmount;
    }
    if (this.enabled) {
      floatValue3 = Math.round(floatValue3);
    }
    if (this.primaryEnabled) {
      float floatValue9 = Math.min(this.rainGradient, this.amount);
      float floatValue10 = Math.max(this.rainGradient, this.amount);
      floatValue3 = Math.max(floatValue9, Math.min(floatValue10, floatValue3));
    }
    return floatValue3;
  }

  public NumberSetting computeAmount(float floatValue2) {
    this.primaryAmount = Math.max(0.0F, floatValue2);
    float floatValue3 = this.floatValue;
    this.floatValue = this.computeAmountWithAmount(floatValue3);
    return this;
  }

  public NumberSetting computeAmount(int intValue) {
    return this.computeAmount((float) intValue);
  }

  public NumberSetting setValue(float value) {
    BooleanSetting.ensureInitialized();
    float amountWithAmount = this.computeAmountWithAmount(value);
    boolean flag = Float.compare(this.floatValue, amountWithAmount) != 0;
    this.floatValue = amountWithAmount;
    if (!this.secondaryEnabled) {
      this.secondaryAmount = this.floatValue;
      this.secondaryEnabled = true;
    }
    if (flag) {
      this.applyLegacySetting();
    }
    return this;
  }

  public float getSecondaryAmount() {
    return this.secondaryAmount;
  }

  public NumberSetting computeAmount(int intValue, int intValue2) {
    this.enabled = true;
    BooleanSetting.ensureInitialized();
    float rainGradient2 = intValue;
    this.rainGradient = rainGradient2;
    float amount2 = intValue2;
    this.amount = amount2;
    this.primaryEnabled = true;
    if (this.primaryAmount <= 0.0F) {
      this.primaryAmount = 1.0F;
    }
    float floatValue2 = this.floatValue;
    this.floatValue = this.computeAmountWithAmount(floatValue2);
    FeatureModule.ensureInitialized();
    return this;
  }

  public NumberSetting computeAmount(float rainGradient2, float amount2) {
    this.rainGradient = rainGradient2;
    this.amount = amount2;
    this.primaryEnabled = true;
    float floatValue2 = this.floatValue;
    this.floatValue = this.computeAmountWithAmount(floatValue2);
    return this;
  }

  public boolean isEnabled() {
    return this.enabled;
  }

  public NumberSetting computeNumberSetting(Supplier<Boolean> supplier) {
    this.setBooleanValues(supplier);
    return this;
  }

  public float getAmount() {
    return this.amount;
  }

  public float getRainGradient() {
    return this.rainGradient;
  }

  public float getAmountForNumberSetting() {
    BooleanSetting.ensureInitialized();
    if (this.primaryEnabled) {
      if (this.amount != this.rainGradient) {
        float floatValue2 = this.floatValue - this.rainGradient;
        return floatValue2 / (this.amount - this.rainGradient);
      }
    }
    return 0.0F;
  }

  public float getPrimaryAmount() {
    return this.primaryAmount;
  }
}
