package water.client.internal;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.attribute.FileAttribute;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.stream.Stream;
import net.minecraft.text.ClickEvent.RunCommand;
import net.minecraft.text.HoverEvent.ShowText;
import net.minecraft.text.MutableText;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;

public final class ConfigCommand extends Command {
  public ConfigCommand() {
    super("config", "Configuration management", "cfg");
  }

  private void resetSetting() {
    ConfigManager.resetSetting();
    this.applyChatUtils("Client reset to factory defaults.", Formatting.GREEN);
  }

  private void matchesString(String[] textArray) {
    if (textArray.length < 2) {
      this.applyChatUtils("Usage: config load <name>", Formatting.RED);
    } else {
      String text = trim(textArray);
      if (!ConfigManager.matchesString(text)) {
        this.applyChatUtils("Config '" + text + "' not found. Use config list.", Formatting.RED);
      } else {
        ConfigManager.isJsonObjectForLogger(text);
        this.applyChatUtils("Config '" + text + "' loaded.", Formatting.GREEN);
      }
    }
  }

  private void list(String text) {
    var list2 = ConfigManager.listProfiles();
    if (list2.isEmpty()) {
      this.applyChatUtils("No saved configs. Use config save <name>.", Formatting.RED);
    } else {
      ChatSeparator.computeCount(list2);
      this.getINSTANCE(ChatSeparator.formatted("CONFIGS"));
      CommandManager instanceForCommandManager = CommandManager.getINSTANCEForCommandManager();
      String text2 =
          instanceForCommandManager == null ? "." : instanceForCommandManager.getPrefix();
      for (String text3 : (java.lang.Iterable<String>) (java.lang.Iterable<?>) list2) {
        String command = text2 + text + " load " + text3;
        MutableText mutableText = Text.literal("> " + text3);
        MutableText mutableText2 =
            mutableText
                .styled(
                    style ->
                        style
                            .withColor(Formatting.GREEN)
                            .withClickEvent(new RunCommand(command))
                            .withHoverEvent(
                                new ShowText(
                                    Text.literal("Загрузить конфиг '" + text3 + "'")
                                        .formatted(Formatting.GRAY))))
                .append(
                    Text.literal(" [" + ConfigManager.isJsonObjectWithString(text3) + " enabled]")
                        .formatted(Formatting.DARK_GRAY));
        this.append((Text) mutableText2);
      }
      this.getINSTANCE(ChatSeparator.formatted());
    }
  }

  @Override
  public void execute(String text, String[] textArray) {
    switch (textArray.length > 0 ? textArray[0].toLowerCase(Locale.ROOT) : "") {
      case "save":
        String[] textArray2 = textArray;
        this.createDirectories(textArray2);
        break;
      case "load":
        String[] textArray3 = textArray;
        this.matchesString(textArray3);
        break;
      case "reset":
        this.resetSetting();
        break;
      case "list":
        String text2 = text;
        this.list(text2);
        break;
      case "dir":
        this.createDirectories();
        break;
      default:
        this.append();
    }
  }

  private void createDirectories(String[] textArray) {
    if (textArray.length < 2) {
      this.applyChatUtils("Usage: config save <name>", Formatting.RED);
    } else {
      String text = trim(textArray);
      ConfigManager.createDirectories(text);
      this.applyChatUtils("Config '" + text + "' saved.", Formatting.GREEN);
    }
  }

  @Override
  public List<String> getLongDesc() {
    return Arrays.asList(
        "Saves, loads or resets the client configuration.",
        "Usage:",
        "> config save <name>",
        "> config load <name>",
        "> config list",
        "> config reset",
        "> config dir");
  }

  @Override
  public Stream<String> tabComplete(String text, String[] textArray) {
    if (textArray.length == 1) {
      return new CompletionBuilder()
          .getAddAll("save", "load", "list", "reset", "dir")
          .getCompletionBuilder()
          .filterPrefix(textArray[0])
          .getStream();
    } else {
      return textArray.length == 2 && textArray[0].equalsIgnoreCase("load")
          ? new CompletionBuilder()
              .getAddAll(ConfigManager.listProfiles().toArray(new String[0]))
              .filterPrefix(textArray[1])
              .getStream()
          : Stream.empty();
    }
  }

  private void initialize() throws IOException {}

  private static String trim(String[] textArray) {
    return String.join(" ", Arrays.copyOfRange(textArray, 1, textArray.length)).trim();
  }

  private void createDirectories() {
    try {
      Path path = ConfigManager.resolveAndPATH();
      FileAttribute[] fileAttributeArray = new FileAttribute[0];
      Files.createDirectories(path, fileAttributeArray);
      this.initialize();
      this.applyChatUtils("Config folder opened.", Formatting.GREEN);
    } catch (IOException failure) {
      this.applyChatUtils("Failed to open config folder: " + failure.getMessage(), Formatting.RED);
    }
  }
}
