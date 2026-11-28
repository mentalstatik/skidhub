package water.client.internal;

import java.util.function.Supplier;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;

@Environment(EnvType.CLIENT)
public class AlternateBooleanSetting extends AlternateSetting {
  private boolean enabled;
  public String string;
  public TweenAnimation tweenAnimation = new TweenAnimation();

  public AlternateBooleanSetting(String name, boolean enabled2) {
    this.name = name;
    this.enabled = enabled2;
    this.string = this.string;
  }

  public boolean isEnabled() {
    return this.enabled;
  }

  public void setEnabled(boolean enabled2) {
    this.enabled = enabled2;
  }

  public AlternateBooleanSetting setBooleanValues(Supplier<Boolean> booleanValues) {
    this.booleanValues = booleanValues;
    return this;
  }

  public static void ensureInitialized() {}
}
