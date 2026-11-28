package water.client.internal;

import java.util.List;

public final class CombatModeSetting extends CombatSetting {
  private final CombatModeSettingValue krispy;

  public CombatModeSetting(String text, String settings, String... textArray) {
    super(text);
    this.krispy =
        new CombatModeSettingValue(CombatText.computeString(text), settings, List.of(textArray));
  }

  public String getKrispy() {
    return this.krispy.getString();
  }

  public boolean canKrispy(String msdfFont) {
    return this.getKrispy().equals(msdfFont);
  }

  public void getKrispy(String msdfFont) {
    String krispy2 = this.getKrispy();
    if (this.krispy.matchesString(msdfFont) && !krispy2.equals(msdfFont)) {
      this.applyCombatSetting();
    }
  }

  public String getKrispyForCombatModeSetting() {
    return this.getKrispy();
  }

  public List<String> getKrispyForKrispy() {
    return this.krispy.getStrings();
  }

  public void getKrispy(List<String> list) {
    String krispy2 = this.getKrispy();
    this.krispy.getString(list);
    if (!krispy2.equals(this.getKrispy())) {
      this.applyCombatSetting();
    }
  }

  public void updateCount() {
    this.krispy.updateCount();
    this.applyCombatSetting();
  }

  @Override
  public CombatSettingValue krispy() {
    return this.krispy;
  }

  @Override
  protected Object snapshot() {
    return this.getKrispy();
  }
}
