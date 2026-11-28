package water.client.internal;

import java.util.function.Supplier;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;

@Environment(EnvType.CLIENT)
public class AlternateNumberSetting extends AlternateSetting {
  public float settings;
  public float rainGradient;
  public float amount;
  public float primaryAmount;
  public float secondaryAmount;
  public boolean enabled;
  public boolean primaryEnabled;
  public String string;

  public AlternateNumberSetting(
      String name,
      float settings2,
      float rainGradient2,
      float amount2,
      float primaryAmount2,
      boolean primaryEnabled2) {
    this.name = name;
    this.rainGradient = rainGradient2;
    this.settings = settings2;
    this.amount = amount2;
    this.primaryAmount = primaryAmount2;
    this.string = this.string;
    this.primaryEnabled = primaryEnabled2;
  }

  public float getSettings() {
    return this.settings;
  }

  public AlternateNumberSetting setBooleanValues(Supplier<Boolean> booleanValues) {
    this.booleanValues = booleanValues;
    return this;
  }
}
