package water.client.internal;

import java.util.List;
import java.util.Objects;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import water.client.module.FeatureModule;

@Environment(EnvType.CLIENT)
public final class CompletionEntries {
  private CompletionEntries() {}

  public static CompletionEntries.Suggestions copyOf(List<CompletionEntries.Entry> list) {
    CompletionEntries.Entry.ensureInitialized();
    if (list != null && !list.isEmpty()) {
      var entries2 = List.copyOf(list);
      String suggestionSuffix2 = entries2.get(0).completionSuffix();
      return new CompletionEntries.Suggestions(suggestionSuffix2, entries2);
    } else {
      return null;
    }
  }

  @Environment(EnvType.CLIENT)
  public record Entry(
      String primaryText, String description, String completionSuffix, boolean accent) {
    private static final String elementCodec = "primaryText";

    public Entry(String primaryText, String description, String completionSuffix, boolean accent) {
      primaryText = Objects.requireNonNull(primaryText, elementCodec);
      description = description == null ? "" : description;
      this.primaryText = primaryText;
      this.description = description;
      this.completionSuffix = completionSuffix;
      this.accent = accent;
    }

    public String primaryText() {
      return this.primaryText;
    }

    public String description() {
      return this.description;
    }

    public String completionSuffix() {
      return this.completionSuffix;
    }

    public boolean accent() {
      return this.accent;
    }

    public static void ensureInitialized() {}
  }

  @Environment(EnvType.CLIENT)
  public record Suggestions(String suggestionSuffix, List<CompletionEntries.Entry> entries) {
    private static final String elementCodec = "entries";

    public Suggestions(String suggestionSuffix, List<CompletionEntries.Entry> entries) {
      CompletionEntries.Entry.ensureInitialized();
      Objects.requireNonNull(entries, elementCodec);
      this.suggestionSuffix = suggestionSuffix;
      this.entries = entries;
      FeatureModule.ensureInitialized();
    }

    public boolean isEmpty() {
      return this.entries.isEmpty();
    }

    public String suggestionSuffix() {
      return this.suggestionSuffix;
    }

    public List<CompletionEntries.Entry> entries() {
      return this.entries;
    }
  }
}
