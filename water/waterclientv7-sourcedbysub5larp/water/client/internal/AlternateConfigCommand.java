package water.client.internal;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.stream.Collectors;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.text.MutableText;
import net.minecraft.text.Style;
import net.minecraft.text.Text;
import net.minecraft.text.TextColor;

@Environment(EnvType.CLIENT)
public final class AlternateConfigCommand implements AlternateCommand {
  private static final AlternateConfigCommand INSTANCE = new AlternateConfigCommand();
  private static final List<String> aliases = List.of(".cfg", ".c", ".config", ".cgf", ".fig");
  private static final Map<String, AlternateConfigCommand.Usage> USAGES_BY_STRING;
  private static final List<String> STRINGS;

  private AlternateConfigCommand() {}

  public static AlternateConfigCommand getINSTANCE() {
    return INSTANCE;
  }

  public List<String> getAliases() {
    return aliases;
  }

  public List<String> getSTRINGS() {
    return STRINGS;
  }

  public Map<String, AlternateConfigCommand.Usage> getUSAGES_BY_STRING() {
    return USAGES_BY_STRING;
  }

  @Override
  public String name() {
    return "config";
  }

  @Override
  public List<String> aliases() {
    return aliases;
  }

  @Override
  public String usage() {
    return aliases.get(0) + " <save/load/list/delete>";
  }

  @Override
  public String description() {
    return "Manage client configuration profiles";
  }

  @Override
  public void execute(AlternateCommandOutput alternateCommandOutput, String text)
      throws CommandException {
    if (ClientBootstrap.INSTANCE.configManager == null) {
      throw new CommandException("Configuration system is not ready yet");
    }
    if (text != null && !text.isBlank()) {
      String[] textArray = text.split("\\s+", 2);
      String text2 = textArray[0].toLowerCase(Locale.ROOT);
      String headAccessory = textArray.length > 1 ? textArray[1].trim() : "";
      switch (text2) {
        case "save":
          AlternateCommandOutput alternateCommandOutput2 = alternateCommandOutput;
          this.isBlank(alternateCommandOutput2, headAccessory);
          break;
        case "load":
          AlternateCommandOutput alternateCommandOutput3 = alternateCommandOutput;
          this.isBlankForConfigManager(alternateCommandOutput3, headAccessory);
          break;
        case "list":
          AlternateCommandOutput alternateCommandOutput4 = alternateCommandOutput;
          this.applyAlternateCommandOutput(alternateCommandOutput4);
          break;
        case "delete":
          AlternateCommandOutput alternateCommandOutput5 = alternateCommandOutput;
          this.isBlankForManager(alternateCommandOutput5, headAccessory);
          break;
        default:
          throw new CommandException("Unknown command. Use save/load/list/delete");
      }
    } else {
      alternateCommandOutput.appendAndLiteral(
          "Usage: "
              + USAGES_BY_STRING.values().stream()
                  .map(usage2 -> aliases.get(0) + " " + usage2.usage())
                  .collect(Collectors.joining(", ")));
    }
  }

  private void isBlank(AlternateCommandOutput alternateCommandOutput, String headAccessory)
      throws CommandException {
    if (headAccessory != null && !headAccessory.isBlank()) {
      AlternateConfigManager configManager = ClientBootstrap.INSTANCE.configManager;
      if (configManager.canPrettyPrinting(headAccessory)) {
        ClientBootstrap.INSTANCE
            .manager
            .get(water.client.internal.alternate.HudModule.class)
            .applyHudModule(
                "cfg", "Saved config " + headAccessory, 6000L, Renderer2D.Drawing.getRGBAndText2());
        alternateCommandOutput.append("Config '" + headAccessory + "' saved");
      } else {
        throw new CommandException("Failed to save config '" + headAccessory + "'");
      }
    } else {
      throw new CommandException("Specify config name");
    }
  }

  private void isBlankForConfigManager(
      AlternateCommandOutput alternateCommandOutput, String headAccessory) throws CommandException {
    if (headAccessory != null && !headAccessory.isBlank()) {
      AlternateConfigManager configManager = ClientBootstrap.INSTANCE.configManager;
      if (configManager.canFile(headAccessory)) {
        ClientBootstrap.INSTANCE
            .manager
            .get(water.client.internal.alternate.HudModule.class)
            .applyHudModule(
                "cfg",
                "Loaded config " + headAccessory,
                6000L,
                Renderer2D.Drawing.getRGBAndText2());
        alternateCommandOutput.append("Config '" + headAccessory + "' loaded");
      } else {
        throw new CommandException("Config '" + headAccessory + "' not found or failed to load");
      }
    } else {
      throw new CommandException("Specify config name to load");
    }
  }

  private void applyAlternateCommandOutput(AlternateCommandOutput alternateCommandOutput) {
    AlternateConfigManager configManager = ClientBootstrap.INSTANCE.configManager;
    var list = configManager.getList();
    if (list.isEmpty()) {
      alternateCommandOutput.appendAndLiteral("No available configs");
    } else {
      MutableText mutableText = Text.literal("Available configs: ");
      for (int index = 0; index < list.size(); index++) {
        String string = list.get(index).getString();
        MutableText text = Text.literal(string);
        text = text.setStyle(Style.EMPTY.withColor(TextColor.fromRgb(-5487034)));
        mutableText = mutableText.append(text);
        if (index < list.size() - 1) {
          mutableText = mutableText.append(Text.literal(" | "));
        }
      }
      alternateCommandOutput.append(mutableText);
    }
  }

  private void isBlankForManager(
      AlternateCommandOutput alternateCommandOutput, String headAccessory) throws CommandException {
    if (headAccessory != null && !headAccessory.isBlank()) {
      AlternateConfigManager configManager = ClientBootstrap.INSTANCE.configManager;
      if (configManager.canString(headAccessory)) {
        ClientBootstrap.INSTANCE
            .manager
            .get(water.client.internal.alternate.HudModule.class)
            .applyHudModule(
                "cfg",
                "Deleted config " + headAccessory,
                6000L,
                Renderer2D.Drawing.getRGBAndText2());
        alternateCommandOutput.append("Config '" + headAccessory + "' deleted");
      } else {
        throw new CommandException("Config '" + headAccessory + "' not found or failed to delete");
      }
    } else {
      throw new CommandException("Specify config name to delete");
    }
  }

  static {
    LinkedHashMap linkedHashMap = new LinkedHashMap();
    linkedHashMap.put(
        "save",
        new AlternateConfigCommand.Usage(
            "save <name>",
            AlternateConfigCommand.ArgumentType.NEW_CONFIG_NAME,
            "Save current config"));
    linkedHashMap.put(
        "load",
        new AlternateConfigCommand.Usage(
            "load <name>",
            AlternateConfigCommand.ArgumentType.EXISTING_CONFIG_NAME,
            "Load a config and apply its settings"));
    linkedHashMap.put(
        "list",
        new AlternateConfigCommand.Usage(
            "list", AlternateConfigCommand.ArgumentType.NONE, "Show all available configs"));
    linkedHashMap.put(
        "delete",
        new AlternateConfigCommand.Usage(
            "delete <name>",
            AlternateConfigCommand.ArgumentType.EXISTING_CONFIG_NAME,
            "Delete a saved config"));
    USAGES_BY_STRING = Collections.unmodifiableMap(linkedHashMap);
    STRINGS = List.copyOf(USAGES_BY_STRING.keySet());
  }

  public static void ensureInitialized() {}

  @Environment(EnvType.CLIENT)
  public enum ArgumentType {
    NONE,
    NEW_CONFIG_NAME,
    EXISTING_CONFIG_NAME;
  }

  @Environment(EnvType.CLIENT)
  public record Usage(
      String usage, AlternateConfigCommand.ArgumentType argumentType, String description) {
    public String usage() {
      return this.usage;
    }

    public AlternateConfigCommand.ArgumentType argumentType() {
      return this.argumentType;
    }

    public String description() {
      return this.description;
    }
  }
}
