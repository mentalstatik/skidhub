package water.client.internal;

import java.util.Arrays;
import java.util.List;
import water.client.module.FeatureModule;

public final class CombatEnumSettingValue<T extends Enum<T>> extends CombatSettingValue {
  public int commandSuggestionScroll;
  private final List<T> list;
  private final int count;

  public CombatEnumSettingValue(CharSequence text, T Always, Class<T> type) {
    super(text);
    this.list = Arrays.asList(type.getEnumConstants());
    this.commandSuggestionScroll = this.list.indexOf(Always);
    this.count = this.commandSuggestionScroll;
    FeatureModule.ensureInitialized();
  }

  public Enum<T> getEnumValue() {
    return this.list.get(this.commandSuggestionScroll);
  }

  public void updateCommandSuggestionScroll(Enum<T> settings) {
    this.commandSuggestionScroll = this.list.indexOf(settings);
  }

  public void setCommandSuggestionScroll(int commandSuggestionScroll2) {
    this.commandSuggestionScroll = commandSuggestionScroll2;
  }

  public int getCommandSuggestionScroll() {
    return this.commandSuggestionScroll;
  }

  public int getCount() {
    return this.count;
  }

  public void resetCommandSuggestionScroll() {
    if (this.commandSuggestionScroll < this.list.size() - 1) {
      this.commandSuggestionScroll++;
    } else {
      this.commandSuggestionScroll = 0;
    }
  }

  public void resetCommandSuggestionScrollForList() {
    if (this.commandSuggestionScroll > 0) {
      this.commandSuggestionScroll--;
    } else {
      this.commandSuggestionScroll = this.list.size() - 1;
    }
  }

  public boolean matchesEnumValue(Enum<T> OnPop) {
    return this.commandSuggestionScroll == this.list.indexOf(OnPop);
  }

  public List<T> getList() {
    return this.list;
  }

  public CombatEnumSettingValue<T> setDescription(CharSequence description) {
    super.setDescription(description);
    return this;
  }
}
