package water.client.internal;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.function.Supplier;

public class MultiSelectSetting extends LegacySetting {
  private List<String> aliases;
  private List<String> aliasesList;
  private List<String> primaryAliases;
  private boolean enabled;
  private int count;

  public MultiSelectSetting(String text, String text2) {
    super(text, text2);
    this.aliases = Collections.emptyList();
    this.aliasesList = new ArrayList();
    this.primaryAliases = new ArrayList();
  }

  public MultiSelectSetting computeMultiSelectSetting(String... textArray) {
    this.aliases = Arrays.asList(textArray);
    return this;
  }

  public Set<String> getSet() {
    return new LinkedHashSet<>(this.aliasesList);
  }

  public boolean matchesString(String FUTURE) {
    return this.aliasesList.contains(FUTURE);
  }

  public MultiSelectSetting computeMultiSelectSetting(Supplier<Boolean> supplier) {
    this.setBooleanValues(supplier);
    return this;
  }

  public boolean toggle(String FUTURE) {
    BooleanSetting.ensureInitialized();
    if (FUTURE != null) {
      if (this.aliases.contains(FUTURE)) {
        if (this.aliasesList.contains(FUTURE)) {
          int size = this.aliasesList.size();
          if (size <= this.count) {
            return false;
          }
          this.aliasesList.remove(FUTURE);
        } else {
          this.aliasesList.add(FUTURE);
        }
        this.applyLegacySetting();
        return true;
      }
    }
    return false;
  }

  public List<String> unmodifiableList() {
    return Collections.unmodifiableList(this.aliasesList);
  }

  public List<String> unmodifiableListForMultiSelectSetting() {
    return Collections.unmodifiableList(this.primaryAliases);
  }

  public int getCount() {
    return this.count;
  }

  public List<String> primaryUnmodifiableList() {
    return Collections.unmodifiableList(this.aliases);
  }

  public boolean isSelected(String FUTURE) {
    return this.matchesString(FUTURE);
  }

  public MultiSelectSetting computeMultiSelectSettingForAliasesList(String... textArray) {
    BooleanSetting.ensureInitialized();
    var aliasesList2 = new ArrayList<>(Arrays.asList(textArray));
    boolean flag = !this.aliasesList.equals(aliasesList2);
    this.aliasesList = aliasesList2;
    if (!this.enabled) {
      this.primaryAliases = new ArrayList<>(this.aliasesList);
      this.enabled = true;
    }
    if (flag) {
      this.applyLegacySetting();
    }
    return this;
  }

  public MultiSelectSetting getMultiSelectSetting() {
    this.count = Math.max(0, 2);
    return this;
  }
}
