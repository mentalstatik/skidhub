package water.client.internal;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.function.Supplier;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;

@Environment(EnvType.CLIENT)
public class AlternateMultiSelectSetting extends AlternateSetting {
  public List<String> strings;
  public boolean enabled;
  public String string;
  public List<String> stringsList = new ArrayList<>();

  public AlternateMultiSelectSetting(String name, String... textArray) {
    this.name = name;
    this.strings = Arrays.asList(textArray);
    this.string = this.string;
  }

  public AlternateMultiSelectSetting setBooleanValues(Supplier<Boolean> booleanValues) {
    this.booleanValues = booleanValues;
    return this;
  }

  public String getAppend() {
    StringBuilder builder = new StringBuilder();
    AlternateBooleanSetting.ensureInitialized();
    for (int index = 0; index < this.strings.size(); index++) {
      builder.append(this.strings.get(index));
      if (index == 2 && this.strings.size() > 3) {
        builder.append("...");
        break;
      }
      if (index < this.strings.size() - 1) {
        builder.append(", ");
      }
    }
    return builder.toString();
  }

  public boolean matchesString(String FUTURE) {
    return this.stringsList.contains(FUTURE);
  }
}
