package water.client.internal;

import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.stream.Stream;
import net.minecraft.util.Formatting;

public final class MacroCommand extends Command {
  public MacroCommand() {
    super("macro", "Manage macros");
  }

  @Override
  public void execute(String text, String[] textArray) {
    MacroManager macroManager = MacroManager.getMacroManager();
    if (textArray.length == 0) {
      this.append();
    } else {
      switch (textArray[0].toLowerCase(Locale.ROOT)) {
        case "add":
          if (textArray.length < 4) {
            this.applyChatUtils("Usage: macro add <name> <message> <key>", Formatting.RED);
            return;
          }
          String name = textArray[1];
          String text2 = textArray[textArray.length - 1];
          int blank = KeyNames.isBlank(text2);
          if (blank < 0) {
            this.applyChatUtils("Unknown key: " + text2, Formatting.RED);
            return;
          }
          String message = String.join(" ", Arrays.copyOfRange(textArray, 2, textArray.length - 1));
          macroManager.addMacroAndSave(name, message, blank);
          this.applyChatUtils(
              "Macro "
                  + name
                  + " added ["
                  + KeyNames.computeStringForSTRINGS_BY_INTEGER(blank)
                  + "]",
              Formatting.GREEN);
          break;
        case "remove":
        case "del":
        case "delete":
          if (textArray.length < 2) {
            this.applyChatUtils("Usage: macro remove <name>", Formatting.RED);
            return;
          }
          macroManager.deleteMacroAndSave(textArray[1]);
          this.applyChatUtils("Macro " + textArray[1] + " removed.", Formatting.GREEN);
          break;
        case "clear":
          int count = macroManager.getCount();
          macroManager.clear();
          this.applyChatUtils("Macros cleared. Removed: " + count, Formatting.GREEN);
          break;
        case "list":
          if (macroManager.getListForMacroManager().isEmpty()) {
            this.applyChatUtils("Macro list is empty.", Formatting.RED);
            return;
          }
          List list =
              macroManager.getListForMacroManager().stream()
                  .map(
                      macro ->
                          macro.name()
                              + " ["
                              + KeyNames.computeStringForSTRINGS_BY_INTEGER(macro.key())
                              + "] "
                              + macro.message())
                  .toList();
          ChatSeparator.computeCount(list);
          String text3 = "MACROS";
          this.getINSTANCE(ChatSeparator.formatted(text3));
          for (Macro macro2 : macroManager.getListForMacroManager()) {
            String text4 = macro2.name();
            String stringForSTRINGS_BY_INTEGER =
                KeyNames.computeStringForSTRINGS_BY_INTEGER(macro2.key());
            String text5 = macro2.message();
            this.applyChatUtils(
                "§f" + text4 + " §8[" + stringForSTRINGS_BY_INTEGER + "] §7" + text5);
          }
          this.getINSTANCE(ChatSeparator.formatted());
          break;
        default:
          this.append();
      }
    }
  }

  @Override
  public List<String> getLongDesc() {
    String[] textArray = new String[6];
    textArray[0] = "Manages macros.";
    textArray[1] = "Usage:";
    textArray[2] = "> macro add <name> <message> <key>";
    textArray[3] = "> macro remove <name>";
    textArray[4] = "> macro list";
    textArray[5] = "> macro clear";
    return Arrays.asList(textArray);
  }

  @Override
  public Stream<String> tabComplete(String text, String[] textArray) {
    if (textArray.length == 1) {
      return new CompletionBuilder()
          .getAddAll("add", "remove", "list", "clear")
          .getCompletionBuilder()
          .filterPrefix(textArray[0])
          .getStream();
    } else if (textArray.length >= 4 && textArray[0].equalsIgnoreCase("add")) {
      return new CompletionBuilder()
          .getAddAll(KeyNames.getList().toArray(new String[0]))
          .filterPrefix(textArray[textArray.length - 1])
          .getStream();
    } else {
      return textArray.length == 2 && textArray[0].equalsIgnoreCase("remove")
          ? new CompletionBuilder()
              .getAddAll(MacroManager.getMacroManager().getList().toArray(new String[0]))
              .filterPrefix(textArray[1])
              .getStream()
          : Stream.empty();
    }
  }
}
