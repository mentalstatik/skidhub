package water.client.internal;

import java.util.Locale;
import net.minecraft.text.Text;

public enum IrcPrefixStyle {
  NONE("none", "", "", false),
  PRISM("prism", "Призма", "astolfo", false),
  VECTOR("vector", "Вектор", "red_blue", false),
  SUNSET("sunset", "Закат", "orange_magenta", false),
  MAGMA("magma", "Магма", "red_orange", false),
  GARNET("garnet", "Гранат", "purple_bright_pink", false),
  RIME("rime", "Иней", "turquoise_blue", false),
  PHOENIX("phoenix", "Феникс", "bright_red", false),
  MALACHITE("malachite", "Малахит", "dark_green_bright_green", false),
  NOCTURNE("nocturne", "Ноктюрн", "black_light_purple", false),
  GRIN("grin", "(｡◕‿‿◕｡)", "yellow_cyan", true),
  QUARTZ("quartz", "Кварц", "cyan_orange_fade", false),
  AMBER("amber", "Янтарь", "orange_white", false),
  ETHER("ether", "Эфир", "blue_green_fade", false),
  NEBULA("nebula", "Небула", "purple_red_fade", false),
  CHIMERA("chimera", "Химера", "green_purple", false),
  ECLIPSE("eclipse", "Затмение", "white_black", false),
  EMBER("ember", "Уголёк", "dark_red_bright_red", false),
  CARDINAL("cardinal", "Кардинал", "dark_red", false),
  SAKURA("sakura", "Сакура", "pink_dark_pink", false),
  BLAZE("blaze", "Пламя", "red_white", false);

  private final String id;
  private final String display;
  private final String string;
  private final boolean enabled;

  IrcPrefixStyle(String id2, String display2, String string2, boolean enabled2) {
    this.id = id2;
    this.display = display2;
    this.string = string2;
    this.enabled = enabled2;
  }

  public Text component() {
    if (this.isNone()) {
      return Text.empty();
    }
    String string2 = this.display + " ";
    return PaletteColors.applyPredefinedGradient(string2, this.string, this.enabled);
  }

  public String id() {
    return this.id;
  }

  public String display() {
    return this.display;
  }

  public boolean isNone() {
    return this == NONE;
  }

  public static IrcPrefixStyle isBlank(String text) {
    if (text != null && !text.isBlank()) {
      String text2 = text.trim().toLowerCase(Locale.ROOT);
      IrcPrefixStyle[] ircPrefixStyleArray = values();
      int length = ircPrefixStyleArray.length;
      int index = 0;
      IrcPrefixStyle ircPrefixStyle;
      while (true) {
        if (index >= length) {
          return NONE;
        }
        ircPrefixStyle = ircPrefixStyleArray[index];
        IrcPrefixStyle ircPrefixStyle2 = ircPrefixStyle;
        if (ircPrefixStyle2.id.equals(text2)) {
          break;
        }
        IrcPrefixStyle ircPrefixStyle3 = ircPrefixStyle;
        if (ircPrefixStyle3.display.toLowerCase(Locale.ROOT).equals(text2)) {
          break;
        }
        index++;
      }
      return ircPrefixStyle;
    } else {
      return NONE;
    }
  }

  public static String[] getStringArray() {
    IrcPrefixStyle[] ircPrefixStyleArray = values();
    String[] textArray = new String[ircPrefixStyleArray.length];
    for (int index = 0; index < ircPrefixStyleArray.length; index++) {
      IrcPrefixStyle ircPrefixStyle = ircPrefixStyleArray[index];
      textArray[index] = ircPrefixStyle.id;
    }
    return textArray;
  }

  public static void ensureInitialized() {}
}
