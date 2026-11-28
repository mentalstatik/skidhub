package water.client.internal;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;
import net.minecraft.util.Formatting;

public final class PrefixCommand extends Command {
  public PrefixCommand() {
    super("prefix", "Changes command prefix");
  }

  @Override
  public void execute(String text, String[] textArray) {
    CommandManager instanceForCommandManager = CommandManager.getINSTANCEForCommandManager();
    if (textArray.length == 0) {
      this.applyChatUtils("Current prefix: " + instanceForCommandManager.getPrefix());
      this.append();
    } else if (textArray[0].equalsIgnoreCase("set") && textArray.length >= 2) {
      String prefix = textArray[1];
      if (prefix.length() <= 3 && !prefix.contains(" ")) {
        instanceForCommandManager.isBlankWithString(prefix);
        this.applyChatUtils("Prefix changed to: " + prefix, Formatting.GREEN);
      } else {
        this.applyChatUtils("Prefix must be 1-3 chars without spaces.", Formatting.RED);
      }
    } else {
      this.append();
    }
  }

  @Override
  public List<String> getLongDesc() {
    return Arrays.asList("Changes command prefix.", "Usage:", "> prefix", "> prefix set <symbol>");
  }

  @Override
  public Stream<String> tabComplete(String text, String[] textArray) {
    if (textArray.length == 1) {
      return Stream.of("set").filter(text2 -> text2.startsWith(textArray[0].toLowerCase()));
    } else if (textArray.length == 2 && textArray[0].equalsIgnoreCase("set")) {
      String[] textArray2 = new String[6];
      textArray2[0] = ".";
      textArray2[1] = "!";
      textArray2[2] = "$";
      textArray2[3] = "#";
      textArray2[4] = "-";
      textArray2[5] = "/";
      return Stream.of(textArray2).filter(text3 -> text3.startsWith(textArray[1]));
    } else {
      return Stream.empty();
    }
  }
}
