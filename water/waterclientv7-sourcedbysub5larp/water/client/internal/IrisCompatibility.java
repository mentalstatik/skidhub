package water.client.internal;

import dev.wateroffline.OfflineReflection;
import net.fabricmc.loader.api.FabricLoader;

public final class IrisCompatibility {
  private static Boolean booleanValue;
  private static boolean enabled;
  private static long updatedAtMillis;
  private static final String elementCodec = "iris";
  private static final long c = 1000L;

  private IrisCompatibility() {}

  public static void getFramebuffer() {
    if (isModLoaded()) {
      FlameHandRenderer.getFramebuffer();
    }
  }

  public static boolean isModLoaded() {
    if (!isModLoadedForBooleanValue()) {
      return false;
    }
    long updatedAtMillis2 = System.currentTimeMillis();
    if (updatedAtMillis2 - updatedAtMillis < c) {
      return enabled;
    }
    updatedAtMillis = updatedAtMillis2;
    enabled = IrisCompatibility.ShaderState.canMethod();
    return enabled;
  }

  public static void isEnabled() {
    if (isModLoaded()) {
      FlameHandRenderer.canMainHandStackAndCanDevice();
    }
  }

  private static boolean isModLoadedForBooleanValue() {
    if (booleanValue == null) {
      Boolean modLoaded = FabricLoader.getInstance().isModLoaded(elementCodec);
      booleanValue = modLoaded;
    }
    return booleanValue;
  }

  public static void isEnabledAndModLoaded() {
    if (isModLoaded()) {
      FlameHandRenderer.getFramebufferAndCanColorAttachment();
    }
  }

  public static void ensureInitialized() {}

  private static class ShaderState {
    static boolean canMethod() {
      try {
        Class type = OfflineReflection.forName("net.irisshaders.iris.api.v0.IrisApi");
        Object value = OfflineReflection.invoke(type.getMethod("getInstance"), null, new Object[0]);
        return (Boolean)
            OfflineReflection.invoke(type.getMethod("isShaderPackInUse"), value, new Object[0]);
      } catch (Throwable failure) {
        return false;
      }
    }
  }
}
