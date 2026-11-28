package water.client.internal;

import java.math.BigDecimal;
import java.util.Locale;

public final class CombatNumberSetting extends CombatSetting {
  private final float amount;
  private final float rainGradient;
  private final float primaryAmount;
  private float secondaryAmount;
  private CombatNumberSettingValue combatNumberSettingValue;
  private static final String f = "%.";

  public CombatNumberSetting(
      String text, float amount2, float rainGradient2, float primaryAmount2) {
    super(text);
    this.amount = amount2;
    this.rainGradient = rainGradient2;
    this.primaryAmount = primaryAmount2;
  }

  public CombatNumberSetting isInfinite(float secondaryAmount2) {
    if (secondaryAmount2 >= 0.0F && !Float.isInfinite(secondaryAmount2)) {
      this.secondaryAmount = secondaryAmount2;
    }
    return this;
  }

  public float getSecondaryAmount() {
    return this.secondaryAmount;
  }

  public CombatNumberSettingValue krispy() {
    if (this.combatNumberSettingValue == null) {
      double doubleValue;
      if (this.secondaryAmount > 0.0F) {
        doubleValue = this.secondaryAmount;
      } else {
        doubleValue = 0.01;
      }
      String string = CombatText.computeString(this.getString());
      double rainGradient2 = this.rainGradient;
      double primaryAmount2 = this.primaryAmount;
      this.combatNumberSettingValue =
          new CombatNumberSettingValue(
              string, rainGradient2, primaryAmount2, this.amount, doubleValue);
    }
    return this.combatNumberSettingValue;
  }

  public float getSecondaryDistance() {
    return (float) this.krispy().getSecondaryDistance();
  }

  public int round() {
    return Math.round(this.getSecondaryDistance());
  }

  public void getAmount(float floatValue) {
    float fly = this.max(floatValue);
    if (fly != this.getSecondaryDistance()) {
      this.krispy().updateSecondaryDistance(fly);
      this.applyCombatSetting();
    }
  }

  public float max(float floatValue) {
    float floatValue2 = Math.max(this.rainGradient, Math.min(this.primaryAmount, floatValue));
    float floatValue3;
    if (this.secondaryAmount > 0.0F) {
      floatValue3 = this.rainGradient;
      float floatValue4 = floatValue2 - this.rainGradient;
      floatValue4 = Math.round(floatValue4 / this.secondaryAmount);
      floatValue3 += floatValue4 * this.secondaryAmount;
    } else {
      floatValue3 = floatValue2;
    }
    return floatValue3;
  }

  public int getScale() {
    int intValue;
    if (this.secondaryAmount > 0.0F) {
      intValue =
          Math.max(
              0, new BigDecimal(Float.toString(this.secondaryAmount)).stripTrailingZeros().scale());
    } else {
      intValue = 2;
    }
    return intValue;
  }

  public String format() {
    return String.format(Locale.ROOT, f + this.getScale() + "f", this.getSecondaryDistance());
  }

  public float getRainGradient() {
    return this.rainGradient;
  }

  public float getPrimaryAmount() {
    return this.primaryAmount;
  }

  @Override
  protected Object snapshot() {
    return this.krispy().getSecondaryDistance();
  }
}
