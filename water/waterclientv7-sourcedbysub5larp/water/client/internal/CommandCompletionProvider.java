package water.client.internal;

import java.util.List;
import java.util.Locale;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;

@Environment(EnvType.CLIENT)
public interface CommandCompletionProvider {
  List<String> aliases();

  boolean supportsInput(String text);

  CompletionEntries.Suggestions collect(String text);

  List<CompletionEntries.Entry> collectAliasSuggestions(String text);

  default boolean matchesAliasPrefix(String text) {
    CompletionEntries.Entry.ensureInitialized();
    if (text != null && !text.isEmpty()) {
      String text2 = text.toLowerCase(Locale.ROOT);
      for (String text3 : this.aliases()) {
        if (text3.toLowerCase(Locale.ROOT).startsWith(text2)) {
          return true;
        }
      }
      return false;
    } else {
      return false;
    }
  }
}
