package water.client.internal;

import water.client.module.ModuleManager;

public final class TextValueSetting extends SettingValue<Integer> {
  private boolean enabled;
  private static final String c = "\\|";

  public TextValueSetting(
      String name, boolean enabled2, int defaultValue, int minimum, int maximum) {
    super(name, defaultValue, minimum, maximum);
    this.enabled = enabled2;
  }

  public boolean isEnabled() {
    return this.enabled;
  }

  public void resetTertiaryEnabled(boolean enabled2) {
    if (this.enabled != enabled2) {
      this.enabled = enabled2;
      ModuleManager.INSTANCE.write();
    }
  }

  public String getString() {
    return this.enabled + "|" + this.getValue();
  }

  public void setValue(String text) {
    if (text != null && !text.isBlank()) {
      String[] textArray = text.split(c, 2);
      try {
        if (textArray.length == 2) {
          this.enabled = Boolean.parseBoolean(textArray[0]);
          this.setValue(Integer.parseInt(textArray[1]));
          return;
        }
        this.setValue(Integer.parseInt(text));
      } catch (NumberFormatException failure) {
      }
    }
  }
}
