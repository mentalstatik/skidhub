package water.client.internal;

import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Set;
import water.client.legacy.LegacyModule;
import water.client.legacy.LegacyModuleManager;

public final class ServerFeatureBlocklist {
  private static volatile Set<String> strings;

  private ServerFeatureBlocklist() {}

  public static void resetStrings() {
    strings = Collections.emptySet();
  }

  public static boolean matchesState() {
    return !strings.isEmpty();
  }

  public static boolean canClass(LegacyModule legacyModule) {
    if (legacyModule == null) {
      return false;
    }
    var set = strings;
    if (set.isEmpty()) {
      return false;
    }
    InventoryGroup annotation = legacyModule.getClass().getAnnotation(InventoryGroup.class);
    if (annotation == null) {
      return false;
    }
    for (String text : annotation.value()) {
      if (text != null && set.contains(text.toLowerCase().trim())) {
        return true;
      }
    }
    return false;
  }

  public static void isBlank(Collection<String> collection) {
    if (collection.isEmpty()) {
      strings = Collections.emptySet();
    } else {
      HashSet strings3 = new HashSet();
      for (String text : collection) {
        if (text != null && !text.isBlank()) {
          strings3.add(text.toLowerCase().trim());
        }
      }
      strings = strings3;
    }
  }

  public static Set<String> computeGetClass() {
    LinkedHashSet linkedHashSet = new LinkedHashSet();
    for (LegacyModule legacyModule : LegacyModuleManager.getINSTANCE().unmodifiableList()) {
      InventoryGroup annotation = legacyModule.getClass().getAnnotation(InventoryGroup.class);
      if (annotation != null) {
        Collections.addAll(linkedHashSet, annotation.value());
      }
    }
    return linkedHashSet;
  }

  static {
    strings = Collections.emptySet();
  }
}
