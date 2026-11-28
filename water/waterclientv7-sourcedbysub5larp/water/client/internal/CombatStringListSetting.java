package water.client.internal;

import java.util.Arrays;
import java.util.List;

public final class CombatStringListSetting extends CombatSetting {
  private final CombatTextSettingValue krispy;

  public CombatStringListSetting(String text, String... textArray) {
    super(text);
    this.krispy = new CombatTextSettingValue(text, String.join(", ", textArray));
  }

  public List<String> get() {
    return Arrays.stream(this.krispy.getString().split("[,;\\n]"))
        .map(String::trim)
        .filter(text -> !text.isEmpty())
        .toList();
  }

  public CombatStringListSetting getCombatStringListSetting() {
    return this;
  }

  public CombatStringListSetting getCombatStringListSettingForCombatStringListSetting() {
    return this;
  }

  public CombatTextSettingValue krispy() {
    return this.krispy;
  }

  @Override
  protected Object snapshot() {
    return this.get();
  }
}
