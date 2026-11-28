package water.client.internal;

import java.awt.Color;
import java.util.function.Supplier;

public class ColorSetting extends LegacySetting {
  private float amount;
  private float primaryAmount;
  private float secondaryAmount;
  private float tertiaryAmount;
  private int color;
  private boolean enabled;
  private int count;
  private boolean primaryEnabled;

  public ColorSetting(String text, String text2) {
    super(text, text2);
    this.amount = 0.0F;
    this.primaryAmount = 1.0F;
    this.secondaryAmount = 1.0F;
    this.tertiaryAmount = 1.0F;
    this.color = -1;
  }

  public ColorSetting(String name, String text, Color color2) {
    this(name, text);
    if (color2 != null) {
      this.setColor(color2.getRGB());
    }
  }

  public ColorSetting getColor(int color2) {
    this.setColor(color2);
    return this;
  }

  public int getColorForColorSetting() {
    return this.getColor();
  }

  public ColorSetting computeColorSettingWithSupplier(Supplier<Boolean> supplier) {
    this.setBooleanValues(supplier);
    return this;
  }

  public float getAmount() {
    return this.amount;
  }

  public float getTertiaryAmount() {
    return this.tertiaryAmount;
  }

  public ColorSetting getColor(float amount2, float primaryAmount2, float secondaryAmount2) {
    int color2 = this.getColor();
    BooleanSetting.ensureInitialized();
    this.amount = amount2;
    this.primaryAmount = primaryAmount2;
    this.secondaryAmount = secondaryAmount2;
    this.primaryEnabled = false;
    if (color2 != this.getColor()) {
      this.applyLegacySetting();
    }
    return this;
  }

  public ColorSetting getColor(float floatValue) {
    BooleanSetting.ensureInitialized();
    int color2 = this.getColor();
    this.tertiaryAmount = Math.max(0.0F, Math.min(1.0F, floatValue));
    if (color2 != this.getColor()) {
      this.applyLegacySetting();
    }
    return this;
  }

  public ColorSetting computeColorSetting(Supplier<Boolean> supplier) {
    return this.computeColorSettingWithSupplier(supplier);
  }

  public int getColorForColor() {
    return this.color;
  }

  private int getCountForCount() {
    BooleanSetting.ensureInitialized();
    if (!this.primaryEnabled) {
      this.count =
          (Color.HSBtoRGB(this.amount, this.primaryAmount, this.secondaryAmount) & 16777215);
      this.primaryEnabled = true;
    }
    return this.count;
  }

  public ColorSetting setColor(int color2) {
    int color3 = this.getColor();
    BooleanSetting.ensureInitialized();
    float[] floatValues =
        Color.RGBtoHSB((color2 >>> 16 & 0xFF), (color2 >>> 8 & 0xFF), (color2 & 0xFF), null);
    this.amount = floatValues[0];
    this.primaryAmount = floatValues[1];
    this.secondaryAmount = floatValues[2];
    this.tertiaryAmount = ((color2 >>> 24 & 0xFF) / 255.0F);
    this.primaryEnabled = false;
    if (!this.enabled) {
      this.color = color2;
      this.enabled = true;
    }
    if (color3 != this.getColor()) {
      this.applyLegacySetting();
    }
    return this;
  }

  public int getColor() {
    int intValue = Math.round(this.tertiaryAmount * 255.0F) << 24;
    return intValue | this.getCountForCount();
  }

  public float getPrimaryAmount() {
    return this.primaryAmount;
  }

  public float getSecondaryAmount() {
    return this.secondaryAmount;
  }

  public int getCount() {
    return this.getCountForCount() | 0xFF000000;
  }
}
