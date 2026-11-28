package water.client.internal;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;
import net.minecraft.text.MutableText;
import net.minecraft.text.PlainTextContent.Literal;
import net.minecraft.text.Style;
import net.minecraft.text.Text;

public final class ServerRanks {
  private static final Map<Character, String> STRINGS_BY_CHARACTER = new LinkedHashMap<>();
  private static final Map<String, String> STRINGS_BY_STRING = new LinkedHashMap<>();
  private static final Map<String, Character> CHARACTERS_BY_STRING = new LinkedHashMap<>();
  private static final Set<Character> CHARACTERS = new HashSet<>();
  private static final List<String> STRINGS = new ArrayList<>();

  private ServerRanks() {}

  private static MutableText getContent(Text text, String text2) {
    MutableText mutableText;
    if (text.getContent() instanceof Literal literal) {
      String text3 = literal.string();
      Style style = text.getStyle();
      mutableText = setStyle(text3, style, text2);
    } else {
      mutableText = text.copyContentOnly();
    }
    for (Text text4 : text.getSiblings()) {
      mutableText.append(getContent(text4, text2));
    }
    return mutableText;
  }

  private static void applyServerRanks(char character, String text) {
    STRINGS_BY_CHARACTER.put(character, text);
  }

  private static void applyServerRanks(String val$block, String text) {
    STRINGS_BY_STRING.put(val$block, text);
  }

  public static Text matchesState(Text text, String text2) {
    if (text != null && text2 != null && PlayerHealth.canNetworkHandlerForPlayerHealth()) {
      Character character = CHARACTERS_BY_STRING.get(text2);
      if (character != null) {
        String string = text.getString();
        if (matchesString(string)) {
          String text3 = String.valueOf(character.charValue());
          return getContent(text, text3);
        }
      }
      return text;
    } else {
      return text;
    }
  }

  public static boolean isWhitespace(String text, String text2) {
    if (text != null && text2 != null && !text2.isEmpty() && !CHARACTERS.isEmpty()) {
      int index = 0;
      while (true) {
        if (index >= text.length()) {
          return false;
        }
        if (CHARACTERS.contains(text.charAt(index))) {
          int index2 = index + 1;
          while (index2 < text.length() && Character.isWhitespace(text.charAt(index2))) {
            index2++;
          }
          if (text.regionMatches(true, index2, text2, 0, text2.length())) {
            int intValue;
            if ((intValue = index2 + text2.length()) >= text.length()) {
              break;
            }
            char character = text.charAt(intValue);
            if (!isLetterOrDigit(character)) {
              break;
            }
          }
        }
        index++;
      }
      return true;
    } else {
      return false;
    }
  }

  private static MutableText setStyle(String text, Style style, String text2) {
    StringBuilder builder = new StringBuilder(text.length());
    for (int index = 0; index < text.length(); index++) {
      char character = text.charAt(index);
      if (CHARACTERS.contains(character)) {
        builder.append(text2);
      } else {
        builder.append(character);
      }
    }
    return Text.literal(builder.toString()).setStyle(style);
  }

  private static boolean matchesString(String text) {
    for (int index = 0; index < text.length(); index++) {
      if (CHARACTERS.contains(text.charAt(index))) {
        return true;
      }
    }
    return false;
  }

  public static Text getString(Text text) {
    if (text != null && !CHARACTERS.isEmpty()) {
      String string = text.getString();
      if (matchesString(string)) {
        MutableText mutableText = getContent(text, "");
        Text text2 = mutableText;
        return getContent(text2);
      }
    }
    return text;
  }

  private static MutableText getContent(Text text) {
    boolean[] flags = new boolean[] {true};
    return getContent(text, flags);
  }

  public static List<String> getSTRINGS() {
    return STRINGS;
  }

  private static boolean isLetterOrDigit(char character) {
    return Character.isLetterOrDigit(character) || character == '_';
  }

  private static MutableText getContent(Text text, boolean[] flags) {
    MutableText mutableText;
    if (text.getContent() instanceof Literal literal) {
      String string = literal.string();
      if (flags[0] && !string.isEmpty()) {
        int index = 0;
        while (index < string.length() && Character.isWhitespace(string.charAt(index))) {
          index++;
        }
        if (!(string = string.substring(index)).isEmpty()) {
          flags[0] = false;
        }
      }
      mutableText = Text.literal(string).setStyle(text.getStyle());
    } else {
      mutableText = text.copyContentOnly();
      flags[0] = false;
    }
    for (Text text2 : text.getSiblings()) {
      mutableText.append(getContent(text2, flags));
    }
    return mutableText;
  }

  static {
    applyServerRanks('ꔀ', "player");
    applyServerRanks('ꔄ', "hero");
    applyServerRanks('ꔈ', "titan");
    applyServerRanks('ꔒ', "avenger");
    applyServerRanks('ꔖ', "overlord");
    applyServerRanks('ꔠ', "magister");
    applyServerRanks('ꔤ', "imperator");
    applyServerRanks('ꔨ', "dragon");
    applyServerRanks('ꔲ', "bull");
    applyServerRanks('ꕒ', "rabbit");
    applyServerRanks('ꔶ', "tiger");
    applyServerRanks('ꕄ', "dracula");
    applyServerRanks('ꕖ', "bunny");
    applyServerRanks('ꕀ', "hydra");
    applyServerRanks('ꕁ', "god");
    applyServerRanks('ꕈ', "cobra");
    applyServerRanks('ꕅ', "vampire");
    applyServerRanks('ꕉ', "pegas");
    applyServerRanks('ꔁ', "media");
    applyServerRanks('ꔅ', "yt");
    applyServerRanks('ꕠ', "d.helper");
    applyServerRanks('ꔉ', "helper");
    applyServerRanks('ꔓ', "ml.moder");
    applyServerRanks('ꔗ', "moder");
    applyServerRanks('ꔡ', "moder+");
    applyServerRanks('ꔥ', "st.moder");
    applyServerRanks('ꔩ', "gl.moder");
    applyServerRanks('ꔳ', "ml.admin");
    applyServerRanks('ꔷ', "admin");
    String text = "player";
    applyServerRanks(text, "Player");
    text = "hero";
    applyServerRanks(text, "Hero");
    text = "titan";
    applyServerRanks(text, "Titan");
    text = "avenger";
    applyServerRanks(text, "Avenger");
    text = "overlord";
    applyServerRanks(text, "Overlord");
    text = "magister";
    applyServerRanks(text, "Magister");
    text = "imperator";
    applyServerRanks(text, "Imperator");
    text = "dragon";
    applyServerRanks(text, "Dragon");
    text = "bull";
    applyServerRanks(text, "Bull");
    text = "rabbit";
    applyServerRanks(text, "Rabbit");
    text = "tiger";
    applyServerRanks(text, "Tiger");
    text = "dracula";
    applyServerRanks(text, "Dracula");
    text = "bunny";
    applyServerRanks(text, "Bunny");
    text = "hydra";
    applyServerRanks(text, "Hydra");
    text = "god";
    applyServerRanks(text, "GOD");
    text = "cobra";
    applyServerRanks(text, "Cobra");
    text = "vampire";
    applyServerRanks(text, "Vampire");
    text = "pegas";
    applyServerRanks(text, "Pegas");
    text = "media";
    applyServerRanks(text, "Media");
    text = "yt";
    applyServerRanks(text, "YT");
    text = "d.helper";
    applyServerRanks(text, "D.Helper");
    text = "helper";
    applyServerRanks(text, "Helper");
    text = "ml.moder";
    applyServerRanks(text, "Ml.Moder");
    text = "moder";
    applyServerRanks(text, "Moder");
    text = "moder+";
    applyServerRanks(text, "Moder+");
    text = "st.moder";
    applyServerRanks(text, "St.Moder");
    text = "gl.moder";
    applyServerRanks(text, "Gl.Moder");
    text = "ml.admin";
    applyServerRanks(text, "Ml.Admin");
    text = "admin";
    applyServerRanks(text, "Admin");
    for (Entry entry : STRINGS_BY_CHARACTER.entrySet()) {
      char character = (Character) entry.getKey();
      String text2 = STRINGS_BY_STRING.get(entry.getValue());
      if (text2 != null) {
        CHARACTERS.add(character);
        if (!CHARACTERS_BY_STRING.containsKey(text2)) {
          CHARACTERS_BY_STRING.put(text2, character);
          STRINGS.add(text2);
        }
      }
    }
  }
}
