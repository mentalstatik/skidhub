package water.client.internal;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;

public final class EnglishGuiLabels {
  private static final Map<String, String> STRINGS_BY_STRING = getResourceAsStream();
  private static final List<Entry<String, String>> STRINGS =
      STRINGS_BY_STRING.entrySet().stream()
          .sorted(
              (entry, entry2) -> Integer.compare(entry2.getKey().length(), entry.getKey().length()))
          .toList();

  private static Map getResourceAsStream() {
    try (InputStream inputStream =
        ProtectedResources.decode(
            EnglishGuiLabels.class.getResourceAsStream("/assets/water/lang/gui_en.json"))) {
      return inputStream == null
          ? Map.of()
          : new Gson()
              .fromJson(
                  new InputStreamReader(inputStream, StandardCharsets.UTF_8),
                  new TypeToken<Map<String, String>>() {}.getType());
    } catch (Exception failure) {
      throw new IllegalStateException("Cannot load English GUI labels", failure);
    }
  }

  public static String text(String text2) {
    if (text2 == null) {
      return "";
    }
    if (text2.codePoints().noneMatch(intValue -> intValue >= 1024 && intValue <= 1279)) {
      return text2;
    }
    String text3 = STRINGS_BY_STRING.get(text2);
    if (text3 != null) {
      return text3;
    }
    String text4 = text2;
    for (Entry entry : STRINGS) {
      if (text4.contains((CharSequence) entry.getKey())) {
        text4 = text4.replace((CharSequence) entry.getKey(), (CharSequence) entry.getValue());
      }
    }
    return text4;
  }
}
