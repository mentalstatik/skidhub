package water.client.internal;

public final class CombatBooleanSetting extends CombatSetting {
  private final CombatBooleanSettingValue krispy;

  public CombatBooleanSetting(String d, boolean flag) {
    super(d);
    this.krispy = new CombatBooleanSettingValue(CombatText.computeString(d), flag);
  }

  public boolean isKrispy() {
    return this.krispy.isEnabled();
  }

  public void isEnabled(boolean flag) {
    if (this.krispy.isEnabled() != flag) {
      this.krispy.setEnabled(flag);
      this.applyCombatSetting();
    }
  }

  @Override
  public CombatSettingValue krispy() {
    return this.krispy;
  }

  @Override
  protected Object snapshot() {
    return this.krispy.isEnabled();
  }
}
