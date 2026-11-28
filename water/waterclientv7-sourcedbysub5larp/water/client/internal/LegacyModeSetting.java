package water.client.internal;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.function.Supplier;

public class LegacyModeSetting extends LegacySetting {
  private List<String> aliases;
  private String value;
  private String string;
  private boolean enabled;

  public LegacyModeSetting(String text, String text2) {
    super(text, text2);
    this.aliases = Collections.emptyList();
    this.value = "";
    this.string = "";
  }

  public LegacyModeSetting computeLegacyModeSetting(String... textArray) {
    BooleanSetting.ensureInitialized();
    this.aliases = Arrays.asList(textArray);
    String text;
    if (this.aliases.isEmpty()) {
      text = "";
    } else {
      text = this.aliases.get(0);
    }
    this.value = text;
    if (!this.enabled) {
      this.string = this.value;
    }
    return this;
  }

  public String getValue() {
    return this.value;
  }

  public boolean is(String msdfFont) {
    return this.value.equals(msdfFont);
  }

  public LegacyModeSetting computeLegacyModeSetting(Supplier<Boolean> supplier) {
    this.setBooleanValues(supplier);
    return this;
  }

  private void resetString() {
    BooleanSetting.ensureInitialized();
    if (!this.enabled) {
      this.string = this.value;
      this.enabled = true;
    }
  }

  public LegacyModeSetting setSelected(String selected2) {
    return this.selected(selected2);
  }

  public String getSelected() {
    return this.value;
  }

  public String getStringForString() {
    return this.string;
  }

  public List<String> unmodifiableList() {
    return Collections.unmodifiableList(this.aliases);
  }

  public boolean isWithString(String msdfFont) {
    return this.is(msdfFont);
  }

  public LegacyModeSetting selected(String value2) {
    BooleanSetting.ensureInitialized();
    if (this.aliases.contains(value2)) {
      boolean flag = !this.value.equals(value2);
      this.value = value2;
      this.resetString();
      if (flag) {
        this.applyLegacySetting();
      }
    }
    return this;
  }
}
