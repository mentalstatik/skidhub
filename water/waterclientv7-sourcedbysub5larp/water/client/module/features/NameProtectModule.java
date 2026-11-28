package water.client.module.features;

import water.client.internal.SettingValue;
import water.client.module.FeatureCategory;
import water.client.module.FeatureModule;

public class NameProtectModule extends FeatureModule {
  public final SettingValue<String> fakeNameSetting = new SettingValue<>("FakeName", "Player");
  public static NameProtectModule instance;

  public NameProtectModule() {
    super("NameProtect", FeatureCategory.MISC);
    instance = this;
    this.addSetting(this.fakeNameSetting);
  }

  public String getFakeName() {
    return this.fakeNameSetting.getValue();
  }
}
