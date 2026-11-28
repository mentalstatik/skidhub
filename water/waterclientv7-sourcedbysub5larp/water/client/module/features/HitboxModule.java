package water.client.module.features;

import water.client.internal.SettingValue;
import water.client.module.FeatureCategory;
import water.client.module.FeatureModule;

public final class HitboxModule extends FeatureModule {
  public static HitboxModule INSTANCE;
  public final SettingValue<Float> expandSetting = new SettingValue<>("Expand", 1.0F, 0.5F, 2.0F);

  public HitboxModule() {
    super("Hitbox", FeatureCategory.COMBAT);
    this.addSetting(this.expandSetting);
    INSTANCE = this;
  }
}
