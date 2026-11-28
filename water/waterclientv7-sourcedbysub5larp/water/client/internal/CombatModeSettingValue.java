package water.client.internal;

import java.util.List;

public final class CombatModeSettingValue extends CombatSettingValue {
  private List<String> strings;
  private int count;
  private final String settings;

  public CombatModeSettingValue(CharSequence text, String settings2, List<String> list) {
    super(text);
    this.strings = List.copyOf(list);
    this.settings = settings2;
    this.count = Math.max(0, this.strings.indexOf(settings2));
  }

  public String getString() {
    String text;
    if (this.strings.isEmpty()) {
      text = "";
    } else {
      text = this.strings.get(Math.min(this.count, this.strings.size() - 1));
    }
    return text;
  }

  public int getCount() {
    return this.count;
  }

  public void updateCount(int intValue) {
    if (!this.strings.isEmpty()) {
      this.count = Math.floorMod(intValue, this.strings.size());
    }
  }

  public boolean matchesString(String settings2) {
    int count2 = this.strings.indexOf(settings2);
    if (count2 >= 0) {
      this.count = count2;
      return true;
    } else {
      return false;
    }
  }

  public List<String> getStrings() {
    return this.strings;
  }

  public void getString(List<String> list) {
    if (!list.isEmpty()) {
      if (!list.equals(this.strings)) {
        String string = this.getString();
        this.strings = List.copyOf(list);
        int intValue = this.strings.indexOf(string);
        this.count = Math.max(0, intValue);
      }
    }
  }

  public void updateCount() {
    this.updateCount(this.count + 1);
  }

  public void updateCountForCombatModeSettingValue() {
    this.updateCount(this.count - 1);
  }

  public String getSettings() {
    return this.settings;
  }
}
