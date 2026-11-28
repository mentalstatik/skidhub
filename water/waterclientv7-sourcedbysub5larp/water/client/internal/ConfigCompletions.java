package water.client.internal;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import java.util.Map.Entry;
import java.util.stream.Stream;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;

@Environment(EnvType.CLIENT)
public final class ConfigCompletions implements CommandCompletionProvider {
  private static final ConfigCompletions INSTANCE = new ConfigCompletions();

  private ConfigCompletions() {}

  public static ConfigCompletions getINSTANCE() {
    return INSTANCE;
  }

  @Override
  public List<String> aliases() {
    return AlternateConfigCommand.getINSTANCE().getAliases();
  }

  @Override
  public boolean supportsInput(String msdfFont) {
    AlternateConfigCommand.ensureInitialized();
    return getINSTANCEWithString(msdfFont) != null
        || ".".equals(msdfFont)
        || this.matchesAliasPrefix(msdfFont);
  }

  @Override
  public CompletionEntries.Suggestions collect(String text) {
    AlternateConfigCommand.ensureInitialized();
    ConfigCompletions.AliasRange aliasRange = getINSTANCEWithString(text);
    if (aliasRange == null) {
      return null;
    }
    String text2 = text.substring(aliasRange.aliasEnd());
    if (text2.isEmpty()) {
      return CompletionEntries.copyOf(getINSTANCE("", 0));
    }
    int intValue = isWhitespace(text2);
    String text3 = text2.substring(intValue);
    if (text3.isEmpty()) {
      return CompletionEntries.copyOf(getINSTANCE("", intValue));
    }
    String headAccessory = substring(text3);
    boolean flag = text3.length() > headAccessory.length();
    if (!flag) {
      return CompletionEntries.copyOf(getINSTANCE(headAccessory, intValue));
    }
    String text4 = text3.substring(headAccessory.length());
    int intValue2 = isWhitespace(text4);
    if (intValue2 == 0) {
      return CompletionEntries.copyOf(getINSTANCE(headAccessory, intValue));
    }
    String text5 = text4.substring(intValue2);
    if (text5.isEmpty()) {
      return CompletionEntries.copyOf(getINSTANCE(headAccessory, ""));
    }
    String text6 = substring(text5);
    CompletionEntries.Suggestions suggestions;
    if (text5.length() > text6.length()) {
      suggestions = null;
    } else {
      suggestions = CompletionEntries.copyOf(getINSTANCE(headAccessory, text6));
    }
    return suggestions;
  }

  @Override
  public List<CompletionEntries.Entry> collectAliasSuggestions(String msdfFont) {
    AlternateConfigCommand.ensureInitialized();
    if (msdfFont == null) {
      return List.of();
    }
    if (".".equals(msdfFont)) {
      return getINSTANCEAndAliases();
    }
    List list;
    if (!msdfFont.startsWith(".")) {
      list = List.of();
    } else {
      list = getINSTANCE(msdfFont);
    }
    return list;
  }

  private static List getINSTANCE(String text, int intValue) {
    String text2 = text.toLowerCase(Locale.ROOT);
    var usageS_BY_STRING = AlternateConfigCommand.getINSTANCE().getUSAGES_BY_STRING();
    AlternateConfigCommand.ensureInitialized();
    ArrayList arrayList = new ArrayList();
    for (Entry entry :
        (java.lang.Iterable<Entry>) (java.lang.Iterable<?>) usageS_BY_STRING.entrySet()) {
      String text3 = (String) entry.getKey();
      if (text2.isEmpty() || text3.startsWith(text2)) {
        Object value2 = entry.getValue();
        AlternateConfigCommand.Usage usage = (AlternateConfigCommand.Usage) value2;
        arrayList.add(getAppend(text, intValue, text3, usage));
      }
    }
    return arrayList;
  }

  private static List getINSTANCEAndAliases() {
    var aliases2 = AlternateConfigCommand.getINSTANCE().getAliases();
    AlternateConfigCommand.ensureInitialized();
    ArrayList arrayList = new ArrayList();
    for (String primaryText : (java.lang.Iterable<String>) (java.lang.Iterable<?>) aliases2) {
      arrayList.add(
          new CompletionEntries.Entry(
              primaryText, "Config command alias", primaryText.substring(1), false));
    }
    return arrayList;
  }

  private static List getINSTANCE(String prefix) {
    var aliases2 = AlternateConfigCommand.getINSTANCE().getAliases();
    AlternateConfigCommand.ensureInitialized();
    ArrayList arrayList = new ArrayList();
    for (String primaryText : (java.lang.Iterable<String>) (java.lang.Iterable<?>) aliases2) {
      if (primaryText.startsWith(prefix)) {
        String completionSuffix = primaryText.substring(prefix.length());
        arrayList.add(
            new CompletionEntries.Entry(
                primaryText, "Config command alias", completionSuffix, false));
      }
    }
    return arrayList;
  }

  private static CompletionEntries.Entry getAppend(
      String text, int intValue, String text2, AlternateConfigCommand.Usage usage) {
    AlternateConfigCommand.ensureInitialized();
    StringBuilder builder = new StringBuilder();
    if (text.isEmpty() && intValue == 0) {
      builder.append(' ');
    }
    if (text.isEmpty()) {
      builder.append(text2);
    } else {
      builder.append(text2.substring(text.length()));
    }
    if (usage.argumentType() != AlternateConfigCommand.ArgumentType.NONE) {
      if (builder.length() == 0) {
        builder.append(' ');
      } else if (builder.charAt(builder.length() - 1) != ' ') {
        builder.append(' ');
      }
    }
    String primaryText = usage.usage();
    String description = usage.description();
    String text3 = builder.toString();
    return new CompletionEntries.Entry(primaryText, description, computeString(text3), false);
  }

  private static List getINSTANCE(String headAccessory, String text) {
    AlternateConfigCommand.ensureInitialized();
    String text2 = getINSTANCEAndSTRINGS(headAccessory);
    if (text2 == null) {
      return List.of();
    }
    AlternateConfigCommand.Usage usage =
        AlternateConfigCommand.getINSTANCE().getUSAGES_BY_STRING().get(text2);
    if (usage == null) {
      return List.of();
    }
    List list;
    switch (usage.argumentType()) {
      case NONE:
        list = List.of();
        break;
      case NEW_CONFIG_NAME:
        String text3 = text;
        list = computeList(text3);
        break;
      case EXISTING_CONFIG_NAME:
        String text4 = text;
        list = buildExistingConfigEntries(text4);
        break;
      default:
        throw new MatchException(null, null);
    }
    return list;
  }

  private static List computeList(String text) {
    return !text.isEmpty()
        ? List.of()
        : List.of(
            new CompletionEntries.Entry(
                "<name>", "Enter a unique name for the new config", null, false));
  }

  private static List buildExistingConfigEntries(String text) {
    AlternateConfigCommand.ensureInitialized();
    if (ClientBootstrap.INSTANCE.configManager == null) {
      return List.of();
    }
    AlternateConfigManager configManager = ClientBootstrap.INSTANCE.configManager;
    var list = configManager.getList();
    if (list.isEmpty()) {
      return List.of();
    }
    String text2 = text.toLowerCase(Locale.ROOT);
    Stream stream =
        list.stream()
            .sorted(
                Comparator.<AlternateConfig, String>comparing(
                        alternateConfig -> alternateConfig.getString().toLowerCase(Locale.ROOT))
                    .thenComparing(Comparator.comparing(AlternateConfig::getString)))
            .map(AlternateConfig::getString);
    stream =
        stream.filter(
            value2 -> {
              AlternateConfigCommand.ensureInitialized();
              return text2.isEmpty()
                  || ((java.lang.String) value2).toLowerCase(Locale.ROOT).startsWith(text2);
            });
    String text3 = text;
    return stream
        .map(
            value3 -> {
              String text4 = ((java.lang.String) value3).substring(text3.length());
              return new CompletionEntries.Entry(
                  (java.lang.String) value3, "Saved config", computeString(text4), false);
            })
        .toList();
  }

  private static ConfigCompletions.AliasRange getINSTANCEWithString(String text) {
    AlternateConfigCommand.ensureInitialized();
    if (text == null) {
      return null;
    }
    for (String text2 : AlternateConfigCommand.getINSTANCE().getAliases()) {
      if (text.length() >= text2.length()
          && text.regionMatches(true, 0, text2, 0, text2.length())) {
        if (text.length() == text2.length()) {
          return new ConfigCompletions.AliasRange(text2.length());
        }
        char character = text.charAt(text2.length());
        if (Character.isWhitespace(character)) {
          return new ConfigCompletions.AliasRange(text2.length());
        }
      }
    }
    return null;
  }

  private static int isWhitespace(String text) {
    AlternateConfigCommand.ensureInitialized();
    int index = 0;
    while (index < text.length() && Character.isWhitespace(text.charAt(index))) {
      index++;
    }
    return index;
  }

  private static String substring(String text) {
    AlternateConfigCommand.ensureInitialized();
    int index = 0;
    while (index < text.length() && !Character.isWhitespace(text.charAt(index))) {
      index++;
    }
    return text.substring(0, index);
  }

  private static String getINSTANCEAndSTRINGS(String headAccessory) {
    AlternateConfigCommand.ensureInitialized();
    for (String text : AlternateConfigCommand.getINSTANCE().getSTRINGS()) {
      if (text.equalsIgnoreCase(headAccessory)) {
        return text;
      }
    }
    return null;
  }

  private static String computeString(String text) {
    AlternateConfigCommand.ensureInitialized();
    if (text == null) {
      return null;
    } else {
      return text.isEmpty() ? null : text;
    }
  }

  @Override
  public boolean matchesAliasPrefix(String prefix) {
    AlternateConfigCommand.ensureInitialized();
    if (prefix != null && prefix.startsWith(".")) {
      for (String text : AlternateConfigCommand.getINSTANCE().getAliases()) {
        if (text.startsWith(prefix)) {
          return true;
        }
      }
      return false;
    } else {
      return false;
    }
  }

  @Environment(EnvType.CLIENT)
  private record AliasRange(int aliasEnd) {
    public int aliasEnd() {
      return this.aliasEnd;
    }
  }
}
