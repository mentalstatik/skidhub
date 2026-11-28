package water.client.internal;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import water.client.module.FeatureModule;

@Environment(EnvType.CLIENT)
public final class ModuleActionLock {
  private static Object object;

  private ModuleActionLock() {}

  public static boolean isEnabled(Object object2) {
    if (object instanceof FeatureModule featureModule && !featureModule.isEnabled()) {
      Object object3 = null;
      object = object3;
    }
    if (object != null && object != object2) {
      return false;
    }
    object = object2;
    return true;
  }

  public static void updateObject(Object value2) {
    if (object == value2) {
      Object object2 = null;
      object = object2;
    }
  }

  public static boolean isEnabledForObject(Object value2) {
    if (object instanceof FeatureModule featureModule && !featureModule.isEnabled()) {
      Object object2 = null;
      object = object2;
    }
    return object != null && object != value2;
  }
}
