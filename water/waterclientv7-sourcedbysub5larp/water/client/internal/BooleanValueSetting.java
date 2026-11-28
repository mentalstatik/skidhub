package water.client.internal;

public final class BooleanValueSetting extends SettingValue<String> {
  private final Runnable runnable;

  public BooleanValueSetting(String name, String text, Runnable runnable2) {
    super(name, text);
    this.runnable = runnable2;
  }

  public void applyBooleanValueSetting() {
    if (this.runnable != null) {
      this.runnable.run();
    }
  }
}
