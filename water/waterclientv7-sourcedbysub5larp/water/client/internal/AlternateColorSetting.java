package water.client.internal;

import java.awt.Color;
import java.util.function.Supplier;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import water.client.module.FeatureModule;

@Environment(EnvType.CLIENT)
public class AlternateColorSetting extends AlternateSetting {
  public float asFloat;
  public float amount;
  public float primaryAmount;
  public float secondaryAmount;
  public float tertiaryAmount;
  public boolean enabled;
  public String string;
  public LegacyAnimation legacyAnimation = new LegacySmoothStepAnimation(300);
  public float saturation = 1.0F;
  public float brightness;

  public AlternateColorSetting(String name) {
    this.brightness = 1.0F;
    this.name = name;
    this.amount = 0.0F;
    this.asFloat = 5.0F;
    this.primaryAmount = 106.0F;
    this.secondaryAmount = 1.0F;
    this.saturation = 1.0F;
    this.brightness = 1.0F;
  }

  public AlternateColorSetting(String name, float asFloat2, float saturation2, float brightness2) {
    AlternateBooleanSetting.ensureInitialized();
    this.brightness = 1.0F;
    this.name = name;
    this.amount = 0.0F;
    this.asFloat = asFloat2;
    this.primaryAmount = 106.0F;
    this.secondaryAmount = 1.0F;
    this.saturation = saturation2;
    this.brightness = brightness2;
  }

  public AlternateColorSetting setBooleanValues(Supplier<Boolean> booleanValues) {
    this.booleanValues = booleanValues;
    return this;
  }

  public Color getHSBColor() {
    float floatValue = this.asFloat / this.primaryAmount;
    return Color.getHSBColor(floatValue, this.saturation, this.brightness);
  }

  public void getRed(Color color) {
    float[] floatValues = Color.RGBtoHSB(color.getRed(), color.getGreen(), color.getBlue(), null);
    AlternateBooleanSetting.ensureInitialized();
    this.asFloat = floatValues[0] * this.primaryAmount;
    this.saturation = floatValues[1];
    this.brightness = floatValues[2];
    FeatureModule.ensureInitialized();
  }

  public float getAmount() {
    return this.asFloat / this.primaryAmount;
  }

  public int getRGB() {
    return this.getHSBColor().getRGB();
  }

  public int getHSBColor(int intValue) {
    Color hsbColor = this.getHSBColor();
    return intValue << 24 | hsbColor.getRed() << 16 | hsbColor.getGreen() << 8 | hsbColor.getBlue();
  }
}
