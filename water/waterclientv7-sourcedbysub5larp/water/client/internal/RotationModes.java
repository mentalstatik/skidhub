package water.client.internal;

import java.util.HashMap;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import water.client.module.FeatureModule;

@Environment(EnvType.CLIENT)
public final class RotationModes extends HashMap<Class<? extends RotationMode>, RotationMode> {
  public void init() {
    RotationMode.ensureInitialized();
    this.add(new InstantRotation(), new SmoothRotation(), new AdaptiveRotation());
    this.values().forEach(rotationMode -> AlternateEventManager.computeGetClass(rotationMode));
  }

  public void add(RotationMode... rotationModeArray) {
    RotationMode.ensureInitialized();
    for (RotationMode rotationMode : rotationModeArray) {
      this.put((Class<? extends RotationMode>) rotationMode.getClass(), rotationMode);
    }
  }

  public void unregister(RotationMode... rotationModeArray) {
    RotationMode.ensureInitialized();
    for (RotationMode rotationMode : rotationModeArray) {
      AlternateEventManager.unregister(rotationMode);
      this.remove(rotationMode.getClass());
    }
  }

  public <T extends RotationMode> T get(Class<T> type) {
    RotationMode.ensureInitialized();
    var stream = this.values().stream();
    var type2 = type;
    RotationMode rotationMode =
        (water.client.internal.RotationMode)
            stream
                .filter(rotationMode2 -> rotationMode2.getClass() == type2)
                .map(type::cast)
                .findFirst()
                .orElse(null);
    FeatureModule.ensureInitialized();
    return (T) rotationMode;
  }
}
