package water.client.internal;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import java.util.stream.Stream;
import net.minecraft.util.Formatting;
import water.client.legacy.LegacyModule;
import water.client.legacy.LegacyModuleManager;
import water.client.legacy.module.ClickGuiModule;

public final class BindCommand extends Command {
  public BindCommand() {
    super("bind", "Manage module binds", "b");
  }

  @Override
  public void execute(String text, String[] textArray) {
    LegacyModuleManager instance = LegacyModuleManager.getINSTANCE();
    if (textArray.length == 0) {
      this.append();
    } else {
      switch (textArray[0].toLowerCase(Locale.ROOT)) {
        case "add":
        case "set":
          String[] textArray2 = textArray;
          this.getString(instance, textArray2);
          break;
        case "remove":
        case "del":
        case "delete":
          String[] textArray3 = textArray;
          this.copyOfRange(instance, textArray3);
          break;
        case "clear":
          this.resetTertiaryEnabled(instance);
          break;
        case "list":
          this.listBinds(instance);
          break;
        default:
          this.append();
      }
    }
  }

  @Override
  public List<String> getLongDesc() {
    return Arrays.asList(
        "Manages module key binds.",
        "Usage:",
        "> bind add <module> <key>",
        "> bind remove <module>",
        "> bind list",
        "> bind clear");
  }

  @Override
  public Stream<String> tabComplete(String text, String[] textArray) {
    if (textArray.length == 1) {
      return new CompletionBuilder()
          .getAddAll("add", "remove", "list", "clear")
          .getCompletionBuilder()
          .filterPrefix(textArray[0])
          .getStream();
    }
    if (textArray.length >= 2) {
      String headAccessory = textArray[0];
      if (matchesString(headAccessory)) {
        int intValue = textArray.length - 1;
        String[] textArray2 = textArray;
        String headAccessory2 = copyOfRange(textArray, intValue);
        if (textArray.length >= 3
            && LegacyModuleManager.getINSTANCE().getString(headAccessory2) != null) {
          return new CompletionBuilder()
              .getAddAll(KeyNames.getList().toArray(new String[0]))
              .filterPrefix(textArray[textArray.length - 1])
              .getStream();
        }
        int length = textArray.length;
        textArray2 = textArray;
        String text2 = copyOfRange(textArray, length);
        return new CompletionBuilder()
            .getAddAll(
                LegacyModuleManager.getINSTANCE().unmodifiableList().stream()
                    .map(LegacyModule::getString)
                    .toArray(String[]::new))
            .filterPrefix(text2)
            .getStream();
      }
    }
    if (textArray.length >= 2) {
      String headAccessory3 = textArray[0];
      if (matchesStringWithString(headAccessory3)) {
        int length2 = textArray.length;
        String text3 = copyOfRange(textArray, length2);
        return new CompletionBuilder()
            .getAddAll(
                LegacyModuleManager.getINSTANCE().unmodifiableList().stream()
                    .filter(
                        legacyModule ->
                            legacyModule.getINSTANCE().matchesStateForKeyBind()
                                && !(legacyModule instanceof ClickGuiModule))
                    .map(LegacyModule::getString)
                    .toArray(String[]::new))
            .filterPrefix(text3)
            .getStream();
      }
    }
    return Stream.empty();
  }

  private static boolean matchesString(String headAccessory) {
    return "add".equalsIgnoreCase(headAccessory) || "set".equalsIgnoreCase(headAccessory);
  }

  private static boolean matchesStringWithString(String headAccessory) {
    return "remove".equalsIgnoreCase(headAccessory)
        || "del".equalsIgnoreCase(headAccessory)
        || "delete".equalsIgnoreCase(headAccessory);
  }

  private void getString(LegacyModuleManager legacyModuleManager, String[] textArray) {
    if (textArray.length < 3) {
      this.applyChatUtils("Usage: bind add <module> <key>", Formatting.RED);
    } else {
      String text = textArray[textArray.length - 1];
      int intValue = textArray.length - 1;
      String headAccessory = copyOfRange(textArray, intValue);
      LegacyModule string = legacyModuleManager.getString(headAccessory);
      if (string == null) {
        this.applyChatUtils("Module not found: " + headAccessory, Formatting.RED);
      } else {
        int blank = KeyNames.isBlank(text);
        if (blank != -1 && blank >= 0) {
          string.resetTertiaryEnabled(
              KeyNames.matchesCount(blank)
                  ? KeyBind.computeCount(blank)
                  : KeyBind.computeKeyBind(blank));
          this.applyChatUtils(
              ChatUtils.computeString(
                  string.getString() + " bound to " + string.getINSTANCE().computeString()));
        } else {
          this.applyChatUtils("Unknown key: " + text, Formatting.RED);
        }
      }
    }
  }

  private void listBinds(LegacyModuleManager legacyModuleManager) {
    var list =
        legacyModuleManager.unmodifiableList().stream()
            .filter(legacyModule -> legacyModule.getINSTANCE().matchesStateForKeyBind())
            .filter(legacyModule2 -> !(legacyModule2 instanceof ClickGuiModule))
            .sorted(Comparator.comparing(LegacyModule::getString, String.CASE_INSENSITIVE_ORDER))
            .toList();
    if (list.isEmpty()) {
      this.applyChatUtils("No module binds.", Formatting.RED);
    } else {
      var list2 =
          list.stream()
              .map(
                  legacyModule3 ->
                      legacyModule3.getString()
                          + " -> "
                          + legacyModule3.getINSTANCE().computeString())
              .toList();
      ChatSeparator.computeCount(list2);
      this.getINSTANCE(ChatSeparator.formatted("BINDS"));
      for (LegacyModule legacyModule4 :
          (java.lang.Iterable<LegacyModule>) (java.lang.Iterable<?>) list) {
        this.applyChatUtils(
            legacyModule4.getString() + " -> " + legacyModule4.getINSTANCE().computeString());
      }
      this.getINSTANCE(ChatSeparator.formatted());
    }
  }

  private static String copyOfRange(String[] textArray, int intValue) {
    return 1 >= intValue ? "" : String.join(" ", Arrays.copyOfRange(textArray, 1, intValue));
  }

  private void copyOfRange(LegacyModuleManager legacyModuleManager, String[] textArray) {
    if (textArray.length < 2) {
      this.applyChatUtils("Usage: bind remove <module>", Formatting.RED);
    } else {
      int length = textArray.length;
      String headAccessory = copyOfRange(textArray, length);
      LegacyModule string = legacyModuleManager.getString(headAccessory);
      if (string == null) {
        this.applyChatUtils("Module not found: " + headAccessory, Formatting.RED);
      } else if (string instanceof ClickGuiModule) {
        this.applyChatUtils("ClickGui bind is protected and cannot be removed.", Formatting.RED);
      } else {
        string.resetTertiaryEnabled(KeyBind.INSTANCE);
        this.applyChatUtils(ChatUtils.computeString(string.getString() + " bind removed."));
      }
    }
  }

  private void resetTertiaryEnabled(LegacyModuleManager legacyModuleManager) {
    for (LegacyModule legacyModule : legacyModuleManager.unmodifiableList()) {
      if (!(legacyModule instanceof ClickGuiModule)) {
        legacyModule.resetTertiaryEnabled(KeyBind.INSTANCE);
      }
    }
    this.applyChatUtils("All binds removed.");
  }
}
