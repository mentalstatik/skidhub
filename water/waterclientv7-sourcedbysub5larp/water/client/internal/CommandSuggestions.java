package water.client.internal;

import java.util.ArrayList;
import java.util.List;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;

@Environment(EnvType.CLIENT)
public final class CommandSuggestions {
  private static final List<CommandCompletionProvider> COMMAND_COMPLETION_PROVIDERS =
      List.of(ConfigCompletions.getINSTANCE());

  private CommandSuggestions() {}

  public static boolean matchesAliasPrefix(String msdfFont) {
    CompletionEntries.Entry.ensureInitialized();
    if (".".equals(msdfFont)) {
      return true;
    }
    for (CommandCompletionProvider commandCompletionProvider : COMMAND_COMPLETION_PROVIDERS) {
      if (commandCompletionProvider.supportsInput(msdfFont)
          || commandCompletionProvider.matchesAliasPrefix(msdfFont)) {
        return true;
      }
    }
    return false;
  }

  public static CompletionEntries.Suggestions getStartsWith(String msdfFont) {
    CompletionEntries.Entry.ensureInitialized();
    if (msdfFont == null) {
      return null;
    }
    if (".".equals(msdfFont)) {
      return CompletionEntries.copyOf(getAddAll(msdfFont));
    }
    for (CommandCompletionProvider commandCompletionProvider : COMMAND_COMPLETION_PROVIDERS) {
      if (commandCompletionProvider.supportsInput(msdfFont)) {
        CompletionEntries.Suggestions suggestions = commandCompletionProvider.collect(msdfFont);
        if (suggestions != null && !suggestions.isEmpty()) {
          return suggestions;
        }
      }
    }
    CompletionEntries.Suggestions suggestions2;
    if (msdfFont.startsWith(".")) {
      suggestions2 = CompletionEntries.copyOf(getAddAll(msdfFont));
    } else {
      suggestions2 = null;
    }
    return suggestions2;
  }

  private static List getAddAll(String text) {
    ArrayList arrayList = new ArrayList();
    CompletionEntries.Entry.ensureInitialized();
    for (CommandCompletionProvider commandCompletionProvider : COMMAND_COMPLETION_PROVIDERS) {
      var list = commandCompletionProvider.collectAliasSuggestions(text);
      if (list != null && !list.isEmpty()) {
        arrayList.addAll(list);
      }
    }
    return arrayList.isEmpty() ? List.of() : List.copyOf(arrayList);
  }
}
