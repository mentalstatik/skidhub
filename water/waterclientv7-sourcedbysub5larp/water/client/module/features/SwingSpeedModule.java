package water.client.module.features;

import water.client.internal.SettingValue;
import water.client.module.FeatureCategory;
import water.client.module.FeatureModule;

public final class SwingSpeedModule extends FeatureModule {
  public static SwingSpeedModule INSTANCE;
  private final SettingValue<Float> swingSpeedSetting =
      new SettingValue<>("Swing Speed", 1.0F, 0.1F, 2.0F);

  public SwingSpeedModule() {
    super("SwingSpeed", FeatureCategory.MISC);
    INSTANCE = this;
    this.addSetting(this.swingSpeedSetting);
  }

  public float getAmount() {
    float floatValue;
    if (this.swingSpeedSetting.getValue() == null) {
      floatValue = 1.0F;
    } else {
      floatValue = this.swingSpeedSetting.getValue();
    }
    return floatValue < 0.1F ? 0.1F : Math.min(floatValue, 2.0F);
  }
}
