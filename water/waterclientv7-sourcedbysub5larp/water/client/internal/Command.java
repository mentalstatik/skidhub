package water.client.internal;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;
import net.minecraft.client.MinecraftClient;
import net.minecraft.text.MutableText;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;
import water.client.module.FeatureModule;

public abstract class Command {
  protected final MinecraftClient instance = MinecraftClient.getInstance();
  private final String string;
  private final String primaryString;
  private final List<String> strings;

  protected Command(String text, String primaryString2, String... textArray) {
    this.string = text.toLowerCase();
    this.primaryString = primaryString2;
    this.strings = Arrays.asList(textArray);
  }

  public String getString() {
    return this.string;
  }

  public boolean matches(String headAccessory) {
    if (this.string.equalsIgnoreCase(headAccessory)) {
      return true;
    }
    return this.strings.stream().anyMatch(text -> text.equalsIgnoreCase(headAccessory));
  }

  public abstract void execute(String text, String[] textArray);

  public String getPrimaryString() {
    return this.primaryString;
  }

  public String getPrimaryStringForPrimaryString() {
    return this.primaryString;
  }

  public List<String> getAddAll() {
    ArrayList arrayList = new ArrayList();
    arrayList.add(this.string);
    arrayList.addAll(this.strings);
    return arrayList;
  }

  protected void getINSTANCE(Text message) {
    CommandManager.getINSTANCEForCommandManager().sendMessage(message);
  }

  protected void getINSTANCE(MutableText message) {
    CommandManager.getINSTANCEForCommandManager().sendMessage(message);
  }

  public List<String> getLongDesc() {
    String[] textArray = new String[4];
    textArray[0] = this.primaryString;
    textArray[1] = "";
    textArray[2] = "Usage:";
    textArray[3] = "> " + this.string + " - " + this.primaryString;
    return Arrays.asList(textArray);
  }

  public Stream<String> tabComplete(String text, String[] textArray) {
    return Stream.empty();
  }

  public boolean matchesState() {
    return false;
  }

  public List<String> getStrings() {
    return this.strings;
  }

  protected void applyChatUtils(String string2) {
    ChatUtils.append(string2);
  }

  protected void append(MutableText text) {
    ChatUtils.append(text);
  }

  protected void append(Text text) {
    ChatUtils.append(text);
  }

  protected void applyChatUtils(String string2, Formatting formatting) {
    CommandManager instanceForCommandManager = CommandManager.getINSTANCEForCommandManager();
    if (instanceForCommandManager == null) {
      ChatUtils.append(string2);
    } else {
      if (formatting == Formatting.RED) {
        instanceForCommandManager.appendWithString(string2);
      } else if (formatting == Formatting.GREEN) {
        instanceForCommandManager.append(string2);
      } else {
        instanceForCommandManager.applyChatUtils(string2);
      }
    }
  }

  protected void append() {
    GuiSounds.getSoundManager("command_error");
    CommandManager instanceForCommandManager = CommandManager.getINSTANCEForCommandManager();
    String text = instanceForCommandManager != null ? instanceForCommandManager.getPrefix() : ".";
    String string2 = text + "help " + this.string;
    MutableText text2 =
        Text.literal("Команда " + this.string + " использована некорректно. Используйте ")
            .formatted(Formatting.RED)
            .append(Text.literal(string2).formatted(Formatting.RED, Formatting.BOLD))
            .append(Text.literal(" чтобы посмотреть список команд.").formatted(Formatting.RED));
    if (instanceForCommandManager == null) {
      ChatUtils.append(text2);
    } else {
      instanceForCommandManager.sendMessage(
          ChatUtils.formatted()
              .copy()
              .append(Text.literal("→ ").formatted(Formatting.DARK_GRAY))
              .append(text2));
      FeatureModule.ensureInitialized();
    }
  }
}
