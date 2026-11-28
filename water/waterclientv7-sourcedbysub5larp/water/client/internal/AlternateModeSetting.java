package water.client.internal;

import java.util.Arrays;
import java.util.List;
import java.util.function.Supplier;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;

@Environment(EnvType.CLIENT)
public class AlternateModeSetting extends AlternateSetting {
  public final List<String> strings;
  public String settings;
  public String string;
  public LegacyAnimation legacyAnimation;
  public int commandSuggestionScroll;
  public boolean enabled;

  public AlternateModeSetting(String name, String settings2, String... textArray) {
    int intValue = 300;
    this.legacyAnimation = new LegacySmoothStepAnimation(intValue);
    this.name = name;
    this.strings = Arrays.asList(textArray);
    this.commandSuggestionScroll = this.strings.indexOf(settings2);
    this.settings = this.strings.get(this.commandSuggestionScroll);
  }

  public String getSettings() {
    return this.settings;
  }

  public boolean equalsIgnoreCase(String headAccessory) {
    return this.settings.equalsIgnoreCase(headAccessory);
  }

  public AlternateModeSetting setBooleanValues(Supplier<Boolean> booleanValues) {
    this.booleanValues = booleanValues;
    return this;
  }
}
