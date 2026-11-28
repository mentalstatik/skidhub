package water.client.module.features;

import dev.wateroffline.OfflineReflection;
import water.client.module.FeatureCategory;
import water.client.module.FeatureModule;

public final class SprintModule extends FeatureModule {
  private boolean enabled;

  public SprintModule() {
    super("Sprint", FeatureCategory.MISC);
    this.enabled = false;
  }

  @Override
  public void onEnable() {
    if (instance != null && instance.options != null) {
      this.enabled = this.canClass();
      this.computeGetClass(false);
    }
  }

  @Override
  public void onDisable() {
    if (instance != null && instance.options != null) {
      boolean enabled2 = this.enabled;
      this.computeGetClass(enabled2);
      try {
        instance.options.sprintKey.setPressed(false);
      } catch (Throwable failure) {
      }
    }
  }

  @Override
  public void onTick() {
    if (instance != null && instance.player != null && instance.options != null) {
      this.computeGetClass(false);
      try {
        instance.options.sprintKey.setPressed(true);
      } catch (Throwable failure) {
      }
    }
  }

  private boolean canClass() {
    try {
      Object value =
          OfflineReflection.invoke(
              instance.options.getClass().getMethod("getSprintToggled"),
              instance.options,
              new Object[0]);
      return value == null
          ? false
          : OfflineReflection.invoke(value.getClass().getMethod("getValue"), value, new Object[0])
                  instanceof Boolean flag
              && flag;
    } catch (Throwable failure) {
      return false;
    }
  }

  private void computeGetClass(boolean flag) {
    try {
      Object value =
          OfflineReflection.invoke(
              instance.options.getClass().getMethod("getSprintToggled"),
              instance.options,
              new Object[0]);
      if (value == null) {
        return;
      }
      OfflineReflection.invoke(
          value.getClass().getMethod("setValue", Object.class), value, new Object[] {flag});
    } catch (Throwable failure) {
    }
  }
}
