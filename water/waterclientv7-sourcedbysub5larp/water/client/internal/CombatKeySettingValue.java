package water.client.internal;

public final class CombatKeySettingValue extends CombatSettingValue {
  private final boolean enabled;
  private final int count;
  private boolean primaryEnabled;
  private int primaryCount;

  public CombatKeySettingValue(CharSequence text, int primaryCount2) {
    super(text);
    this.primaryCount = primaryCount2;
    this.count = primaryCount2;
    this.enabled = false;
  }

  public boolean isEnabled() {
    return this.enabled;
  }

  public boolean isPrimaryEnabled() {
    return this.primaryEnabled;
  }

  public int getCount() {
    return this.count;
  }

  public void setPrimaryEnabled(boolean primaryEnabled2) {
    this.primaryEnabled = primaryEnabled2;
  }

  public int getPrimaryCount() {
    return this.primaryCount;
  }

  public void setPrimaryCount(int primaryCount2) {
    this.primaryCount = primaryCount2;
  }

  public void resetPrimaryEnabled() {
    this.primaryEnabled = (!this.primaryEnabled);
  }

  public CombatKeySettingValue setDescription(CharSequence description) {
    super.setDescription(description);
    return this;
  }
}
