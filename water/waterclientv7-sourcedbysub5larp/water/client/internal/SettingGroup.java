package water.client.internal;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import water.client.module.FeatureModule;

public final class SettingGroup {
  private final List<LegacySetting> aliases = new ArrayList<>();

  public int getCount() {
    return this.aliases.size();
  }

  public boolean matchesState() {
    return this.aliases.isEmpty();
  }

  public void addAll(LegacySetting... legacySettingArray) {
    this.aliases.addAll(Arrays.asList(legacySettingArray));
  }

  public LegacySetting getString(String headAccessory) {
    for (LegacySetting legacySetting : this.aliases) {
      if (legacySetting.getString().equalsIgnoreCase(headAccessory)) {
        return legacySetting;
      }
    }
    return null;
  }

  public <T extends LegacySetting> T getString(String headAccessory, Class<T> type) {
    LegacySetting string = this.getString(headAccessory);
    LegacySetting legacySetting = type.isInstance(string) ? string : null;
    FeatureModule.ensureInitialized();
    return (T) legacySetting;
  }

  public List<LegacySetting> unmodifiableList() {
    return Collections.unmodifiableList(this.aliases);
  }
}
