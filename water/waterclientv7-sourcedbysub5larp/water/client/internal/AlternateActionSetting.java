package water.client.internal;

import java.util.function.Supplier;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;

@Environment(EnvType.CLIENT)
public class AlternateActionSetting extends AlternateSetting {
  public int count;
  public String string;
  private final Runnable runnable;

  public AlternateActionSetting(String name, int intValue) {
    this(name, intValue, null);
  }

  public AlternateActionSetting(String name, int count2, Runnable runnable2) {
    this.name = name;
    this.count = count2;
    this.runnable = runnable2;
  }

  public int getCount() {
    return this.count;
  }

  public void setCount(int count2) {
    this.count = count2;
  }

  public void applyAlternateActionSetting() {
    AlternateBooleanSetting.ensureInitialized();
    if (this.runnable != null) {
      this.runnable.run();
    }
  }

  public AlternateActionSetting setBooleanValues(Supplier<Boolean> booleanValues) {
    this.booleanValues = booleanValues;
    return this;
  }
}
