package water.client.module.features;

import water.client.internal.SettingValue;
import water.client.module.FeatureCategory;
import water.client.module.FeatureModule;

public final class ViewBobbingModule extends FeatureModule {
  private static ViewBobbingModule INSTANCE;
  private final SettingValue<Boolean> stableTracersSetting =
      new SettingValue<>("Stable Tracers", true);

  public ViewBobbingModule() {
    super("View Bobbing", FeatureCategory.RENDER);
    INSTANCE = this;
    this.addSetting(this.stableTracersSetting);
  }

  public static boolean isEnabledForINSTANCE() {
    return INSTANCE != null && INSTANCE.isEnabled();
  }

  public static boolean isEnabledForViewBobbingModule() {
    return INSTANCE != null && !INSTANCE.isEnabled();
  }

  public static boolean isEnabledForStableTracersSetting() {
    return isEnabledForINSTANCE() && INSTANCE.stableTracersSetting.getValue();
  }

  @Override
  public void onEnable() {
    if (instance.options != null) {
      instance.options.getBobView().setValue(true);
    }
  }

  @Override
  public void onTick() {
    if (instance.options != null && !instance.options.getBobView().getValue()) {
      instance.options.getBobView().setValue(true);
    }
  }

  @Override
  public void onDisable() {
    if (instance.options != null) {
      instance.options.getBobView().setValue(false);
    }
  }
}
