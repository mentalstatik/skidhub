package water.client.internal;

public final class CombatBooleanSettingValue extends CombatSettingValue {
  private boolean enabled;
  private final boolean primaryEnabled;

  public CombatBooleanSettingValue(CharSequence text, boolean enabled2) {
    super(text);
    this.enabled = enabled2;
    this.primaryEnabled = enabled2;
  }

  public void setEnabled() {
    this.setEnabled(!this.enabled);
  }

  public void setEnabled(boolean enabled2) {
    this.enabled = enabled2;
  }

  public boolean isPrimaryEnabled() {
    return this.primaryEnabled;
  }

  public boolean isEnabled() {
    return this.enabled;
  }

  public CombatBooleanSettingValue setDescription(CharSequence description) {
    super.setDescription(description);
    return this;
  }
}
