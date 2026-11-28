package water.client.module.features;

import dev.wateroffline.OfflineReflection;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import net.minecraft.client.option.SimpleOption;
import water.client.module.FeatureCategory;
import water.client.module.FeatureModule;

public final class FullBrightModule extends FeatureModule {
  private double distance = 1.0;
  private boolean enabled = false;
  private static Field field;

  public FullBrightModule() {
    super("FullBright", FeatureCategory.RENDER);
  }

  @Override
  public void onEnable() {
    if (instance.options != null) {
      this.distance = instance.options.getGamma().getValue();
      this.getGamma(10.0);
      this.enabled = true;
    }
  }

  @Override
  public void onDisable() {
    if (instance.options != null) {
      double doubleValue = this.enabled ? this.distance : 1.0;
      this.getGamma(doubleValue);
      this.enabled = false;
    }
  }

  @Override
  public void onTick() {
    if (instance.options != null) {
      if (!this.enabled) {
        this.distance = instance.options.getGamma().getValue();
        if (Math.abs(this.distance - 10.0) < 1.0E-4) {
          this.distance = 1.0;
        }
        this.getGamma(10.0);
        this.enabled = true;
      } else {
        try {
          double value = instance.options.getGamma().getValue();
          if (Math.abs(value - 10.0) > 1.0E-4) {
            this.getGamma(10.0);
          }
        } catch (Exception failure) {
        }
      }
    }
  }

  private void getGamma(double value) {
    var gamma = instance.options.getGamma();
    Field field2 = field;
    if (field2 == null) {
      field2 = this.getAccessible(gamma);
      field = field2;
    }
    if (field2 != null) {
      try {
        field2.set(gamma, value);
        Double doubleValue = gamma.getValue();
        if (doubleValue != null && Math.abs(doubleValue - value) <= 1.0E-4) {
          return;
        }
        field = null;
      } catch (Exception failure) {
      }
    }
    try {
      gamma.setValue(value);
    } catch (Exception failure2) {
    }
  }

  private Field getAccessible(SimpleOption simpleOption) {
    Object value;
    try {
      value = simpleOption.getValue();
    } catch (Exception failure) {
      value = null;
    }
    Field field2 = null;
    for (Field field3 : SimpleOption.class.getDeclaredFields()) {
      if (!Modifier.isStatic(field3.getModifiers())) {
        if ("value".equals(field3.getName())) {
          field2 = field3;
        }
        field3.setAccessible(true);
        try {
          Object value2 = OfflineReflection.get(field3, simpleOption);
          if (value == null ? value2 == null : value.equals(value2)) {
            return field3;
          }
        } catch (Exception failure2) {
        }
      }
    }
    if (field2 != null) {
      field2.setAccessible(true);
      return field2;
    } else {
      return null;
    }
  }
}
