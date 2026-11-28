package water.client.internal;

import java.util.function.Supplier;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;

@Environment(EnvType.CLIENT)
public class AlternateTextSetting extends AlternateSetting {
  public String settings;
  public String string;
  public boolean enabled;

  public AlternateTextSetting(String name, String settings2) {
    this.name = name;
    this.settings = settings2;
  }

  public String getSettings() {
    return this.settings;
  }

  public void setSettings(String settings2) {
    this.settings = settings2;
  }

  public AlternateTextSetting setBooleanValues(Supplier<Boolean> booleanValues) {
    this.booleanValues = booleanValues;
    return this;
  }
}
