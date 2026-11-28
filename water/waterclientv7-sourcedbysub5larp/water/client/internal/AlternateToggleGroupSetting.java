package water.client.internal;

import java.util.Arrays;
import java.util.List;
import java.util.function.Supplier;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;

@Environment(EnvType.CLIENT)
public class AlternateToggleGroupSetting extends AlternateSetting {
  public List<AlternateBooleanSetting> alternateBooleanSettings;

  public AlternateToggleGroupSetting(
      String name, AlternateBooleanSetting... alternateBooleanSettingArray) {
    this.name = name;
    this.alternateBooleanSettings = Arrays.asList(alternateBooleanSettingArray);
  }

  public boolean isEnabled(String msdfFont) {
    AlternateBooleanSetting.ensureInitialized();
    for (AlternateBooleanSetting alternateBooleanSetting : this.alternateBooleanSettings) {
      if (alternateBooleanSetting.name.equals(msdfFont)) {
        return alternateBooleanSetting.isEnabled();
      }
    }
    return false;
  }

  public AlternateToggleGroupSetting setBooleanValues(Supplier<Boolean> booleanValues) {
    this.booleanValues = booleanValues;
    return this;
  }
}
