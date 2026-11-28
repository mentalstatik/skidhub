package water.client.internal;

public final class CombatStringSetting extends CombatSetting {
  private final CombatTextSettingValue krispy;

  public CombatStringSetting(String text, String text2) {
    super(text);
    this.krispy = new CombatTextSettingValue(text, text2);
  }

  public String getKrispy() {
    return this.krispy.getString();
  }

  public void updateString(String text) {
    this.krispy.updateString(text);
    this.applyCombatSetting();
  }

  public CombatStringSetting getCombatStringSetting() {
    return this;
  }

  public CombatStringSetting getCombatStringSettingForCombatStringSetting() {
    return this;
  }

  public CombatTextSettingValue krispy() {
    return this.krispy;
  }

  @Override
  protected Object snapshot() {
    return this.getKrispy();
  }
}
