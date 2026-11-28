package water.client.internal;

import java.util.HashSet;
import java.util.Set;
import java.util.function.Supplier;

public class CapeExtensionRegistry {
  public static Set<CapePlayerExtension> capePlayerExtensions = new HashSet<>();
  public static Set<CapeRenderExtension> capeRenderExtensions = new HashSet<>();
  public static Supplier<Float> floatValues = () -> 1.0F;

  public static Supplier<Float> getFloatValues() {
    return floatValues;
  }

  public static Set<CapePlayerExtension> getCapePlayerExtensions() {
    return capePlayerExtensions;
  }

  public static void setFloatValues(Supplier<Float> floatValues2) {
    floatValues = floatValues2;
  }
}
