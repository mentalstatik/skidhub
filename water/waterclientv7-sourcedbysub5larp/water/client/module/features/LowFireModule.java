package water.client.module.features;

import java.awt.Color;
import water.client.internal.SettingValue;
import water.client.module.FeatureCategory;
import water.client.module.FeatureModule;

public final class LowFireModule extends FeatureModule {
  private static LowFireModule INSTANCE;
  private final SettingValue<Float> fireHeightSetting =
      new SettingValue<>("Fire Height", 0.35F, 0.0F, 1.0F);
  private final SettingValue<Boolean> customColorSetting = new SettingValue<>("Custom Color", true);
  private final SettingValue<Color> fireColorSetting =
      new SettingValue<>("Fire Color", new Color(70, 200, 255));
  private final SettingValue<Float> fireOpacitySetting =
      new SettingValue<>("Fire Opacity", 0.9F, 0.0F, 1.0F);

  public LowFireModule() {
    super("Low Fire", FeatureCategory.RENDER);
    INSTANCE = this;
    this.addSetting(this.fireHeightSetting);
    this.addSetting(this.customColorSetting);
    this.addSetting(this.fireColorSetting.visibleWhen(this.customColorSetting::getValue));
    this.addSetting(this.fireOpacitySetting);
  }

  public static boolean isEnabledForINSTANCE() {
    return INSTANCE != null && INSTANCE.isEnabled();
  }

  public static float isEnabledForFireHeightSetting() {
    return isEnabledForINSTANCE()
        ? Math.clamp(INSTANCE.fireHeightSetting.getValue(), 0.0F, 1.0F)
        : 1.0F;
  }

  public static boolean isEnabledForCustomColorSetting() {
    return isEnabledForINSTANCE() && INSTANCE.customColorSetting.getValue();
  }

  public static Color isEnabledForColor() {
    return isEnabledForCustomColorSetting() ? INSTANCE.fireColorSetting.getValue() : Color.WHITE;
  }

  public static float isEnabledForFireOpacitySetting() {
    return isEnabledForINSTANCE()
        ? Math.clamp(INSTANCE.fireOpacitySetting.getValue(), 0.0F, 1.0F)
        : 0.9F;
  }
}
