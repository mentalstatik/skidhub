package water.client.internal;

import java.util.function.Supplier;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;

@Environment(EnvType.CLIENT)
public class AlternateBindSetting extends AlternateSetting {
  public int settings;
  public String string;
  public boolean enabled;

  public AlternateBindSetting(String name, int settings2) {
    this.name = name;
    this.settings = settings2;
    this.string = this.string;
  }

  public int getSettings() {
    return this.settings;
  }

  public void setSettings(int settings2) {
    this.settings = settings2;
  }

  public AlternateBindSetting setBooleanValues(Supplier<Boolean> booleanValues) {
    this.booleanValues = booleanValues;
    return this;
  }

  public boolean canWindow(int code) {
    return KeyDisplayNames.canWindow(code);
  }
}
