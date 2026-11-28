package water.client.internal;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Objects;
import java.util.Optional;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import water.client.module.FeatureModule;

@Environment(EnvType.CLIENT)
public final class AlternateCommandManager {
  private static final AlternateCommandManager INSTANCE = new AlternateCommandManager();
  private final Map<String, AlternateCommandManager.RegisteredCommand> registeredCommandsByString =
      new LinkedHashMap<>();
  private final Map<String, AlternateCommandManager.RegisteredCommand>
      registeredCommandsByStringMap = new LinkedHashMap<>();

  private AlternateCommandManager() {}

  public static AlternateCommandManager getINSTANCE() {
    return INSTANCE;
  }

  public synchronized void containsKey(AlternateCommand command2) {
    Objects.requireNonNull(command2, "command");
    CommandException.ensureInitialized();
    String text = command2.name();
    String text2 = this.toLowerCase(text);
    if (this.registeredCommandsByString.containsKey(text2)) {
      throw new IllegalStateException("Command '" + command2.name() + "' already registered");
    }
    var list = command2.aliases();
    if (list != null && !list.isEmpty()) {
      ArrayList arrayList = new ArrayList(list.size());
      for (String text3 : (java.lang.Iterable<String>) (java.lang.Iterable<?>) list) {
        if (text3 == null || text3.isBlank()) {
          throw new IllegalArgumentException(
              "Command '" + command2.name() + "' contains invalid alias");
        }
        String text4 = this.toLowerCase(text3);
        if (this.registeredCommandsByStringMap.containsKey(text4)) {
          throw new IllegalStateException(
              "Alias '"
                  + text3
                  + "' already bound to command '"
                  + this.registeredCommandsByStringMap.get(text4).command().name()
                  + "'");
        }
        arrayList.add(text3);
      }
      AlternateCommandManager.RegisteredCommand registeredCommand =
          new AlternateCommandManager.RegisteredCommand(command2, List.copyOf(arrayList));
      this.registeredCommandsByString.put(text2, registeredCommand);
      for (String text5 : (java.lang.Iterable<String>) (java.lang.Iterable<?>) arrayList) {
        this.registeredCommandsByStringMap.put(this.toLowerCase(text5), registeredCommand);
      }
    } else {
      throw new IllegalArgumentException(
          "Command '" + command2.name() + "' must declare at least one alias");
    }
  }

  public synchronized Optional<AlternateCommandManager.RegisteredCommand> computeOptional(
      String text) {
    CommandException.ensureInitialized();
    Optional optional;
    if (text == null) {
      optional = Optional.empty();
    } else {
      optional =
          Optional.ofNullable(this.registeredCommandsByStringMap.get(this.toLowerCase(text)));
    }
    return optional;
  }

  public synchronized AlternateCommandManager.RegisteredCommand computeRegisteredCommand(
      String text) {
    CommandException.ensureInitialized();
    AlternateCommandManager.RegisteredCommand registeredCommand;
    if (text == null) {
      registeredCommand = null;
    } else {
      registeredCommand = this.registeredCommandsByString.get(this.toLowerCase(text));
    }
    return registeredCommand;
  }

  public synchronized List<AlternateCommandManager.RegisteredCommand> copyOf() {
    return List.copyOf(this.registeredCommandsByString.values());
  }

  public boolean canMessage(String text) {
    CommandException.ensureInitialized();
    if (text == null) {
      return false;
    }
    String text2 = text.trim();
    if (text2.isEmpty()) {
      return false;
    }
    AlternateCommandManager.RegisteredCommand registeredCommand = null;
    String text3 = null;
    synchronized (this) {
      for (Entry entry : this.registeredCommandsByStringMap.entrySet()) {
        String headAccessory = (String) entry.getKey();
        AlternateCommandManager.RegisteredCommand registeredCommand2 =
            (AlternateCommandManager.RegisteredCommand) entry.getValue();
        String text4 = registeredCommand2.resolveAlias(headAccessory);
        if (text4 != null) {
          if (this.isWhitespace(text2, text4)) {
            registeredCommand = registeredCommand2;
            text3 = text4;
            break;
          }
        }
      }
    }
    if (registeredCommand != null && text3 != null) {
      String text5 = text2.length() > text3.length() ? text2.substring(text3.length()).trim() : "";
      AlternateCommandOutput alternateCommandOutput =
          new AlternateCommandOutput(registeredCommand.command(), text3, text, text5);
      try {
        registeredCommand.command().execute(alternateCommandOutput, text5);
      } catch (CommandException failure) {
        alternateCommandOutput.appendWithString(failure.getMessage());
      }
      return true;
    } else {
      return false;
    }
  }

  private boolean isWhitespace(String text, String text2) {
    CommandException.ensureInitialized();
    if (text.length() < text2.length()) {
      return false;
    } else {
      return !text.regionMatches(true, 0, text2, 0, text2.length())
          ? false
          : text.length() == text2.length() || Character.isWhitespace(text.charAt(text2.length()));
    }
  }

  private String toLowerCase(String text) {
    return text.toLowerCase(Locale.ROOT);
  }

  @Environment(EnvType.CLIENT)
  public record RegisteredCommand(AlternateCommand command, List<String> aliases) {
    private static final String elementCodec = "command";

    public RegisteredCommand(AlternateCommand command, List<String> aliases) {
      CommandException.ensureInitialized();
      command = Objects.requireNonNull(command, elementCodec);
      aliases = aliases == null ? List.of() : List.copyOf(aliases);
      this.command = command;
      this.aliases = aliases;
      FeatureModule.ensureInitialized();
    }

    public List<String> aliases() {
      return Collections.unmodifiableList(this.aliases);
    }

    public String resolveAlias(String headAccessory) {
      CommandException.ensureInitialized();
      for (String text : this.aliases) {
        if (text.equalsIgnoreCase(headAccessory)) {
          return text;
        }
      }
      return null;
    }

    public AlternateCommand command() {
      return this.command;
    }
  }
}
