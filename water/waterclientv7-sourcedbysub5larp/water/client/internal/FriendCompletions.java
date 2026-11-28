package water.client.internal;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import java.util.stream.Stream;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;

@Environment(EnvType.CLIENT)
public final class FriendCompletions implements CommandCompletionProvider {
  private static final FriendCompletions INSTANCE = new FriendCompletions();
  private static final List<String> STRINGS = List.of("add", "remove", "list", "clear");

  private FriendCompletions() {}

  public static FriendCompletions getINSTANCE() {
    return INSTANCE;
  }

  @Override
  public List<String> aliases() {
    return FriendCommand.getINSTANCE().aliases();
  }

  @Override
  public boolean supportsInput(String text) {
    FriendManager.ensureInitialized();
    return this.isWhitespace(text) != null || this.matchesAliasPrefix(text);
  }

  @Override
  public CompletionEntries.Suggestions collect(String text) {
    FriendManager.ensureInitialized();
    FriendCompletions friendCompletions = this;
    FriendCompletions.AliasRange whitespace = this.isWhitespace(text);
    if (whitespace == null) {
      return null;
    }
    String text2 = text.substring(whitespace.aliasEnd());
    if (text2.isEmpty()) {
      friendCompletions = this;
      return CompletionEntries.copyOf(this.getStartsWith("", true));
    }
    friendCompletions = this;
    int whitespaceWithString = this.isWhitespaceWithString(text2);
    String text3 = text2.substring(whitespaceWithString);
    if (text3.isEmpty()) {
      friendCompletions = this;
      return CompletionEntries.copyOf(this.getStartsWith("", false));
    }
    friendCompletions = this;
    String text4 = this.substring(text3);
    if (text3.length() == text4.length()) {
      friendCompletions = this;
      return CompletionEntries.copyOf(this.getStartsWith(text4, false));
    }
    String text5 = text3.substring(text4.length());
    friendCompletions = this;
    int whitespaceWithString2 = this.isWhitespaceWithString(text5);
    if (whitespaceWithString2 == 0) {
      friendCompletions = this;
      return CompletionEntries.copyOf(this.getStartsWith(text4, false));
    }
    String text6 = text5.substring(whitespaceWithString2);
    friendCompletions = this;
    String text7 = this.substring(text6);
    if (text6.length() > text7.length()) {
      return null;
    }
    CompletionEntries.Suggestions suggestions;
    switch (text4.toLowerCase(Locale.ROOT)) {
      case "add":
        friendCompletions = this;
        suggestions =
            CompletionEntries.copyOf(friendCompletions.buildOnlinePlayerEntries(text7, false));
        break;
      case "remove":
      case "delete":
      case "del":
        friendCompletions = this;
        suggestions = CompletionEntries.copyOf(friendCompletions.buildFriendEntries(text7));
        break;
      default:
        suggestions = null;
    }
    return suggestions;
  }

  @Override
  public List<CompletionEntries.Entry> collectAliasSuggestions(String prefix) {
    FriendManager.ensureInitialized();
    if (prefix != null && prefix.startsWith(".")) {
      ArrayList arrayList = new ArrayList();
      for (String primaryText : this.aliases()) {
        if (primaryText.startsWith(prefix)) {
          arrayList.add(
              new CompletionEntries.Entry(
                  primaryText,
                  "Manage the friends list",
                  primaryText.substring(prefix.length()),
                  false));
        }
      }
      return arrayList;
    } else {
      return List.of();
    }
  }

  private List getStartsWith(String text, boolean flag) {
    String text2 = text.toLowerCase(Locale.ROOT);
    ArrayList arrayList = new ArrayList();
    FriendManager.ensureInitialized();
    for (String text3 : STRINGS) {
      if (text3.startsWith(text2)) {
        boolean flag2 = text3.equals("add") || text3.equals("remove");
        String append = this.getAppend(text3, text, flag, flag2);
        String primaryText = flag2 ? text3 + " <player>" : text3;
        arrayList.add(
            new CompletionEntries.Entry(primaryText, this.computeHashCode(text3), append, false));
      }
    }
    arrayList.addAll(this.buildOnlinePlayerEntries(text, flag));
    return arrayList;
  }

  private List buildOnlinePlayerEntries(String text, boolean flag) {
    FriendManager.ensureInitialized();
    MinecraftClient instance = MinecraftClient.getInstance();
    if (instance.world == null) {
      return List.of();
    }
    String text2 = instance.player == null ? "" : instance.player.getName().getString();
    String text3 = text.toLowerCase(Locale.ROOT);
    Stream stream =
        instance.world.getPlayers().stream()
            .map(abstractClientPlayerEntity -> abstractClientPlayerEntity.getName().getString());
    stream =
        stream.filter(
            value2 -> {
              FriendManager.ensureInitialized();
              return !((java.lang.String) value2).equalsIgnoreCase(text2);
            });
    stream =
        stream.filter(
            value3 -> {
              FriendManager.ensureInitialized();
              String text4 = (java.lang.String) value3;
              return !this.isFriend(text4);
            });
    stream =
        stream
            .filter(
                value4 -> {
                  FriendManager.ensureInitialized();
                  return text3.isEmpty()
                      || ((java.lang.String) value4).toLowerCase(Locale.ROOT).startsWith(text3);
                })
            .sorted(String.CASE_INSENSITIVE_ORDER);
    boolean flag2 = flag;
    String text5 = text;
    return stream
        .map(
            value5 -> {
              return new CompletionEntries.Entry(
                  (java.lang.String) value5,
                  "Add player to friends",
                  this.getAppend((java.lang.String) value5, text5, flag2, false),
                  false);
            })
        .toList();
  }

  private List buildFriendEntries(String text) {
    String text2 = text.toLowerCase(Locale.ROOT);
    Stream stream = FriendManager.getFRIEND_ENTRYS().stream().map(FriendEntry::getString);
    stream =
        stream
            .filter(
                value2 -> {
                  FriendManager.ensureInitialized();
                  return text2.isEmpty()
                      || ((java.lang.String) value2).toLowerCase(Locale.ROOT).startsWith(text2);
                })
            .sorted(
                Comparator.comparing(
                    value3 -> ((java.lang.String) value3).toLowerCase(Locale.ROOT)));
    String text3 = text;
    return stream
        .map(
            value4 -> {
              String text4 = (java.lang.String) value4;
              return new CompletionEntries.Entry(
                  (java.lang.String) value4,
                  "Remove player from friends",
                  this.getAppend(text4, text3, false, false),
                  false);
            })
        .toList();
  }

  private boolean isFriend(String text) {
    return FriendManager.getFRIEND_ENTRYS().stream()
        .anyMatch(friendEntry -> friendEntry.getString().equalsIgnoreCase(text));
  }

  private String getAppend(String text, String text2, boolean flag, boolean flag2) {
    FriendManager.ensureInitialized();
    StringBuilder builder = new StringBuilder();
    if (flag) {
      builder.append(' ');
    }
    builder.append(text.substring(Math.min(text2.length(), text.length())));
    if (flag2) {
      builder.append(' ');
    }
    return builder.isEmpty() ? null : builder.toString();
  }

  private String computeHashCode(String text) {
    FriendManager.ensureInitialized();
    String text2;
    switch (text) {
      case "add":
        text2 = "Add player to friends";
        break;
      case "remove":
        text2 = "Remove player from friends";
        break;
      case "list":
        text2 = "Show friends list";
        break;
      case "clear":
        text2 = "Clear friends list";
        break;
      default:
        text2 = "";
    }
    return text2;
  }

  private FriendCompletions.AliasRange isWhitespace(String text) {
    FriendManager.ensureInitialized();
    if (text == null) {
      return null;
    }
    for (String text2 : this.aliases()) {
      if (text.length() >= text2.length()
          && text.regionMatches(true, 0, text2, 0, text2.length())
          && (text.length() == text2.length()
              || Character.isWhitespace(text.charAt(text2.length())))) {
        return new FriendCompletions.AliasRange(text2.length());
      }
    }
    return null;
  }

  private int isWhitespaceWithString(String text) {
    FriendManager.ensureInitialized();
    int index = 0;
    while (index < text.length() && Character.isWhitespace(text.charAt(index))) {
      index++;
    }
    return index;
  }

  private String substring(String text) {
    FriendManager.ensureInitialized();
    int index = 0;
    while (index < text.length() && !Character.isWhitespace(text.charAt(index))) {
      index++;
    }
    return text.substring(0, index);
  }

  @Override
  public boolean matchesAliasPrefix(String text) {
    FriendManager.ensureInitialized();
    return text != null && text.startsWith(".")
        ? this.aliases().stream().anyMatch(text2 -> text2.startsWith(text))
        : false;
  }

  private record AliasRange(int aliasEnd) {
    public int aliasEnd() {
      return this.aliasEnd;
    }
  }
}
