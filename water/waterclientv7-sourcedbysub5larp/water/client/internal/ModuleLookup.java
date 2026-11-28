package water.client.internal;

import java.util.Collections;
import java.util.List;

public final class ModuleLookup {
  public static List<String> emptyList() {
    return Collections.emptyList();
  }

  public static List<String> emptyListForModuleLookup() {
    return emptyList();
  }

  public static boolean matchesState() {
    return false;
  }
}
