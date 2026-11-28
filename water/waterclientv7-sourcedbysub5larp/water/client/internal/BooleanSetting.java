package water.client.internal;

import java.util.function.Supplier;

public class BooleanSetting extends LegacySetting {
  private boolean value;
  private boolean defaultValue;
  private boolean defaultCaptured;

  public BooleanSetting(String text, String text2) {
    super(text, text2);
  }

  public BooleanSetting(String name, String text, boolean value2) {
    this(name, text);
    this.setValue(value2);
  }

  public boolean getValue() {
    return this.value;
  }

  public BooleanSetting setValue(boolean value2) {
    boolean flag = this.value != value2;
    this.value = value2;
    if (!this.defaultCaptured) {
      this.defaultValue = value2;
      this.defaultCaptured = true;
    }
    if (flag) {
      this.applyLegacySetting();
    }
    return this;
  }

  public boolean getDefaultValue() {
    return this.defaultValue;
  }

  public BooleanSetting visibleWhen(Supplier<Boolean> supplier) {
    this.setBooleanValues(supplier);
    return this;
  }

  public BooleanSetting setValue() {
    return this.setValue(!this.getValue());
  }

  public boolean matchesState() {
    return this.getValue();
  }

  public BooleanSetting withVisibility(Supplier<Boolean> supplier) {
    return this.visibleWhen(supplier);
  }

  public static void ensureInitialized() {}
}
