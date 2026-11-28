package water.client.internal;

import java.util.Objects;
import java.util.function.Supplier;
import water.client.module.FeatureModule;
import water.client.module.ModuleManager;

public class SettingValue<T> {
  private final String name;
  private final T defaultValue;
  private T value;
  private T minimum;
  private T maximum;
  private Supplier<Boolean> visibility;

  public SettingValue(String name2, T value2) {
    this.visibility = (() -> true);
    this.name = name2;
    Object value3 = value2;
    this.value = (T) value3;
    this.defaultValue = value2;
  }

  public SettingValue(String name2, T defaultValue2, T minimum2, T maximum2) {
    this.visibility = (() -> true);
    this.name = name2;
    Object value2 = defaultValue2;
    this.value = (T) value2;
    this.defaultValue = defaultValue2;
    Object value3 = minimum2;
    this.minimum = (T) value3;
    Object value4 = maximum2;
    this.maximum = (T) value4;
    FeatureModule.ensureInitialized();
  }

  public String getName() {
    return this.name;
  }

  public T getValue() {
    return this.value;
  }

  public T getDefaultValue() {
    return this.defaultValue;
  }

  public boolean matchesName(String headAccessory) {
    return this.name.equalsIgnoreCase(headAccessory);
  }

  public SettingValue<T> visibleWhen(Supplier<Boolean> visibility2) {
    this.visibility = (visibility2 == null ? () -> true : visibility2);
    return this;
  }

  public boolean isVisible() {
    try {
      if (this.visibility != null) {
        if (!this.visibility.get()) {
          return false;
        }
      }
      return true;
    } catch (Exception failure) {
      return true;
    }
  }

  public void setValue(T value2) {
    if (!Objects.equals(this.value, value2)) {
      Object value3 = value2;
      this.value = (T) value3;
      ModuleManager.INSTANCE.write();
    }
  }

  public T getMinimum() {
    return this.minimum;
  }

  public T getMaximum() {
    return this.maximum;
  }
}
