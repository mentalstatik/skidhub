package water.client.internal;

import dev.wateroffline.OfflineReflection;
import java.lang.reflect.Method;
import java.util.UUID;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.text.Text;

public final class TierTagCompatibility {
  private static final boolean modLoaded = FabricLoader.getInstance().isModLoaded("tier-tagger");
  private static final boolean modLoadedEnabled = FabricLoader.getInstance().isModLoaded("tiers");
  private static Method method;
  private static Method primaryMethod;
  private static Method secondaryMethod;

  private TierTagCompatibility() {}

  public static boolean matchesState() {
    return modLoaded || modLoadedEnabled;
  }

  public static Text isBlank(String text, UUID uuid, Text text2) {
    if (text != null && !text.isBlank()) {
      Text text3 = getMethod(uuid, text2);
      return getMethod(text, text3);
    } else {
      return text2;
    }
  }

  private static Text getMethod(UUID uuid, Text text) {
    if (modLoaded && uuid != null) {
      try {
        if (method == null) {
          Class type = OfflineReflection.forName("com.kevin.tiertagger.TierTagger");
          method = type.getMethod("appendTier", UUID.class, Text.class);
        }
        return OfflineReflection.invoke(method, null, new Object[] {uuid, text})
                instanceof Text text2
            ? text2
            : text;
      } catch (LinkageError | ReflectiveOperationException failure) {
        return text;
      }
    } else {
      return text;
    }
  }

  private static Text getMethod(String text, Text text2) {
    if (!modLoadedEnabled) {
      return text2;
    }
    try {
      if (primaryMethod == null) {
        Class type = OfflineReflection.forName("com.tiers.TiersClient");
        primaryMethod = type.getMethod("addGetPlayer", String.class, boolean.class);
      }
      Object value = OfflineReflection.invoke(primaryMethod, null, new Object[] {text, false});
      if (value == null) {
        return text2;
      }
      if (secondaryMethod == null) {
        secondaryMethod = value.getClass().getMethod("getFullName", Text.class);
      }
      return OfflineReflection.invoke(secondaryMethod, value, new Object[] {text2})
              instanceof Text text3
          ? text3
          : text2;
    } catch (LinkageError | ReflectiveOperationException failure) {
      return text2;
    }
  }
}
