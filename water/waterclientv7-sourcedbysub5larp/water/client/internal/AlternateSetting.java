package water.client.internal;

import java.util.function.Supplier;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;

@Environment(EnvType.CLIENT)
public class AlternateSetting extends AlternateSettingContainer {
  public String name;
  public Supplier<Boolean> booleanValues = () -> false;
}
