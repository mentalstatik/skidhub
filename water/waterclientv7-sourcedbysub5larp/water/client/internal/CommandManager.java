package water.client.internal;

import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.stream.Stream;
import net.minecraft.client.MinecraftClient;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;
import org.slf4j.Logger;

public final class CommandManager {
  private static CommandManager INSTANCE;
  private final List<Command> aliases = new CopyOnWriteArrayList<>();
  private String prefix;
  private Runnable runnable;

  private CommandManager() {
    this.prefix = ".";
    INSTANCE = this;
  }

  public static CommandManager getINSTANCE() {
    if (INSTANCE == null) {
      new CommandManager();
    }
    return INSTANCE;
  }

  public static CommandManager getINSTANCEForCommandManager() {
    return getINSTANCE();
  }

  public void applyCommandManager(Command command) {
    this.aliases.add(command);
  }

  public Command getCommandWithString(String text) {
    return this.getCommand(text);
  }

  public void applyCommandManager() {
    JsonObject asJsonObject = RepositoryStorage.getAsJsonObject("prefix");
    this.prefix = (asJsonObject.has("prefix") ? asJsonObject.get("prefix").getAsString() : ".");
    this.applyCommandManager(new HelpCommand());
    this.applyCommandManager(new ConfigCommand());
    this.applyCommandManager(new MacroCommand());
    this.applyCommandManager(new BindCommand());
    this.applyCommandManager(new PrefixCommand());
    this.applyCommandManager(new IrcCommand());
    this.applyCommandManager(new PartyCommand());
    this.applyCommandManager(new PartyChatCommand());
    this.applyCommandManager(new ViewModelCommand());
    Logger logger = ClientLog.logger;
    Integer size = this.aliases.size();
    logger.info("[CommandManager] Initialized with {} commands, prefix '{}'", size, this.prefix);
  }

  public String getPrefix() {
    return this.prefix;
  }

  public void applyCommandManagerForRunnable() {
    if (this.runnable != null) {
      this.runnable.run();
    }
  }

  public boolean canStartsWith(String text) {
    if (text != null) {
      if (text.startsWith(this.prefix)) {
        return true;
      }
    }
    return false;
  }

  public void append(String string) {
    this.sendMessage(
        ChatUtils.formatted()
            .copy()
            .append(Text.literal("→ ").formatted(Formatting.DARK_GRAY))
            .append(Text.literal(string).formatted(Formatting.WHITE)));
  }

  public Stream<String> getCommandAndSplit(String text) {
    if (text == null) {
      text = "";
    }
    String[] textArray;
    if ((textArray = text.split("\\s+", -1)).length <= 1) {
      String prefix2 = textArray.length == 0 ? "" : textArray[0].toLowerCase();
      return this.sorted(prefix2);
    } else {
      Command command = this.getCommand(textArray[0]);
      return command != null
          ? command.tabComplete(textArray[0], Arrays.copyOfRange(textArray, 1, textArray.length))
          : Stream.empty();
    }
  }

  private Stream sorted(String prefix2) {
    LinkedHashSet linkedHashSet = new LinkedHashSet();
    for (Command command : this.aliases) {
      if (command.getString().toLowerCase().startsWith(prefix2)) {
        linkedHashSet.add(command.getString());
      }
      for (String text : command.getStrings()) {
        if (text.toLowerCase().startsWith(prefix2)) {
          linkedHashSet.add(text);
        }
      }
    }
    return linkedHashSet.stream().sorted();
  }

  public void setRunnable(Runnable runnable2) {
    this.runnable = runnable2;
  }

  public List<Command> getList() {
    return new ArrayList<>(this.aliases);
  }

  public List<Command> unmodifiableList() {
    return Collections.unmodifiableList(this.aliases);
  }

  public Command getCommand(String headAccessory) {
    return this.aliases.stream()
        .filter(command -> command.matches(headAccessory))
        .findFirst()
        .orElse(null);
  }

  public void applyChatUtils(String string) {
    ChatUtils.append(string);
  }

  public void isBlank(String text) {
    if (text != null && !text.isBlank()) {
      String[] textArray = text.trim().split("\\s+", 2);
      String text2 = textArray[0];
      String[] textArray2 = textArray.length > 1 ? textArray[1].split("\\s+") : new String[0];
      Command command = this.getCommand(text2);
      if (command == null) {
        this.appendWithString("Unknown command. Use " + this.prefix + "help.");
      } else {
        try {
          command.execute(text2, textArray2);
        } catch (Exception failure) {
          this.appendWithString("Command error: " + failure.getMessage());
          ClientLog.logger.error("[CommandManager] Error executing command '{}'", text2, failure);
        }
      }
    } else {
      this.isBlank("help");
    }
  }

  public void appendWithString(String string) {
    GuiSounds.getSoundManager("command_error");
    this.sendMessage(
        ChatUtils.formatted()
            .copy()
            .append(Text.literal("→ ").formatted(Formatting.DARK_GRAY))
            .append(Text.literal(string).formatted(Formatting.RED)));
  }

  public void sendMessage(Text message) {
    if (MinecraftClient.getInstance().player != null) {
      MinecraftClient.getInstance().player.sendMessage(message, false);
    }
  }

  public void isBlankWithString(String prefix2) {
    this.prefix = (prefix2 != null && !prefix2.isBlank() ? prefix2 : ".");
    JsonObject jsonElement = new JsonObject();
    jsonElement.addProperty("prefix", this.prefix);
    RepositoryStorage.createDirectories("prefix", jsonElement);
  }
}
