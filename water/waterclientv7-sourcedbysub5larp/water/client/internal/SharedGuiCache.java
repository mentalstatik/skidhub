package water.client.internal;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public final class SharedGuiCache {
  private static final Map<String, String> STRINGS_BY_STRING = new ConcurrentHashMap<>();

  public static String texture(String text) {
    WorldGuiRenderer.ensureInitialized();
    return text != null && !text.isBlank()
        ? STRINGS_BY_STRING.computeIfAbsent(text, text2 -> text2)
        : "";
  }
}
