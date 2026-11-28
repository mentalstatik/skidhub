package water.client.internal;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.stream.Stream;

public class CompletionBuilder {
  private final List<String> strings = new ArrayList<>();

  public CompletionBuilder getAddAll(String... textArray) {
    if (textArray != null) {
      this.strings.addAll(Arrays.asList(textArray));
    }
    return this;
  }

  public CompletionBuilder getAddAll(Collection<String> collection) {
    if (collection != null) {
      this.strings.addAll(collection);
    }
    return this;
  }

  public CompletionBuilder getList(CommandManager commandManager) {
    if (commandManager != null) {
      for (Command command : commandManager.getList()) {
        this.strings.add(command.getString());
      }
    }
    return this;
  }

  public CompletionBuilder getCompletionBuilder() {
    Collections.sort(this.strings, String.CASE_INSENSITIVE_ORDER);
    return this;
  }

  public CompletionBuilder filterPrefix(String text) {
    if (text != null && !text.isEmpty()) {
      String text2 = text.toLowerCase(Locale.ROOT);
      this.strings.removeIf(text3 -> !text3.toLowerCase(Locale.ROOT).startsWith(text2));
      return this;
    } else {
      return this;
    }
  }

  public Stream<String> getStream() {
    return this.strings.stream();
  }
}
