package water.client.internal;

import java.nio.charset.StandardCharsets;
import java.util.Base64;
import java.util.Locale;
import java.util.Set;

public final class ConfigAliases {
  private ConfigAliases() {}

  public static String computeString(String text) {
    String text2 = text == null ? "" : text.toLowerCase(Locale.ROOT).replaceAll("[^a-z0-9]", "");
    if (text2.equals("musikhud") || text2.equals("musichud")) {
      return "spotifyhud";
    } else if (text2.equals("hats")) {
      return "cosmetics";
    } else if (text2.equals("worldparticles")) {
      return "skyparticles";
    } else {
      return text2.equals("futuredebug") ? "futuredebugv2" : text2;
    }
  }

  public static boolean canComputeString(String text, Set<String> set) {
    if (text == null) {
      return true;
    }
    String[] textArray = text.split("\t", 5);
    if (textArray.length >= 5 && textArray[0].equals("MODULE")) {
      String text2 = textArray[1];
      return set.add("module:" + computeString(getDecoder(text2)));
    }
    if (textArray.length >= 4 && textArray[0].equals("SETTING")) {
      String text3 = textArray[2];
      String text4 = getDecoder(text3).toLowerCase(Locale.ROOT);
      if (text4.equals("smart check")) {
        text4 = "smart caculate";
      }
      String text5 = textArray[1];
      return set.add("setting:" + computeString(getDecoder(text5)) + ":" + text4);
    } else {
      return true;
    }
  }

  private static String getDecoder(String text) {
    try {
      return new String(Base64.getDecoder().decode(text), StandardCharsets.UTF_8);
    } catch (IllegalArgumentException failure) {
      return text;
    }
  }
}
