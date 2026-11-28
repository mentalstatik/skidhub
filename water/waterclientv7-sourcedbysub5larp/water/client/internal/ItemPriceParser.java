package water.client.internal;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.LoreComponent;
import net.minecraft.item.ItemStack;
import net.minecraft.text.Text;

@Environment(EnvType.CLIENT)
final class ItemPriceParser {
  private static final Pattern PATTERN = Pattern.compile("§.");
  private static final Pattern primaryPATTERN =
      Pattern.compile("^\\$?\\s*([0-9][0-9,]*(?:\\.[0-9]+)?)\\s*([kmb])?$");
  private static final Pattern secondaryPATTERN =
      Pattern.compile("\\$?[ \\t]*([0-9][0-9,]*(?:\\.[0-9]+)?)[ \\t]*([kmb])?(?![a-z])");
  private static final String[] STRING_ARRAY =
      new String[] {"i", "ii", "iii", "iv", "v", "vi", "vii", "viii", "ix", "x"};

  private ItemPriceParser() {}

  static String getAppend(String text) {
    TpaHereBotModule.ensureInitialized();
    if (text == null) {
      return "";
    }
    String text2 = PATTERN.matcher(text).replaceAll("");
    StringBuilder builder = new StringBuilder(text2.length());
    for (int index = 0; index < text2.length(); index++) {
      char character = text2.charAt(index);
      int intValue = "ᴀʙᴄᴅᴇꜰɢʜɪᴊᴋʟᴍɴᴏᴘʀѕꜱᴛᴜᴠᴡʏᴢ".indexOf(character);
      if (intValue >= 0) {
        builder.append("abcdefghijklmnoprsstuvwyz".charAt(intValue));
      } else if (character != 10140 && character != 8594) {
        builder.append(character);
      } else {
        builder.append('-');
      }
    }
    return builder.toString().toLowerCase(Locale.ROOT).replaceAll("\\s+", " ").trim();
  }

  static String getString(Text text) {
    TpaHereBotModule.ensureInitialized();
    return text == null ? "" : getAppend(text.getString());
  }

  static String getAppendWithString(String text) {
    String text2 = getAppend(text);
    TpaHereBotModule.ensureInitialized();
    StringBuilder builder = new StringBuilder(text2.length());
    for (int index = 0; index < text2.length(); index++) {
      char character = text2.charAt(index);
      if (character >= 'a' && character <= 'z' || character >= '0' && character <= '9') {
        builder.append(character);
      }
    }
    return builder.toString();
  }

  static long matches(String text) {
    TpaHereBotModule.ensureInitialized();
    if (text == null) {
      return -1L;
    }
    Matcher matcher = primaryPATTERN.matcher(text.trim().toLowerCase(Locale.ROOT));
    long longValue;
    if (!matcher.matches()) {
      longValue = -1L;
    } else {
      String text2 = matcher.group(1);
      String text3 = matcher.group(2);
      longValue = Math.round(computeHashCode(text2, text3));
    }
    return longValue;
  }

  static List<Double> getAppendForSecondaryPATTERN(String text) {
    TpaHereBotModule.ensureInitialized();
    ArrayList arrayList = new ArrayList();
    if (text == null) {
      return arrayList;
    }
    Matcher matcher = secondaryPATTERN.matcher(getAppend(text));
    while (matcher.find()) {
      String text2 = matcher.group(1);
      String text3 = matcher.group(2);
      double doubleValue = computeHashCode(text2, text3);
      if (doubleValue > 0.0) {
        arrayList.add(doubleValue);
      }
    }
    return arrayList;
  }

  static String getAppendAndMatcher(String text) {
    TpaHereBotModule.ensureInitialized();
    Matcher matcher = secondaryPATTERN.matcher(getAppend(text));
    if (!matcher.find()) {
      return null;
    }
    String text2 = matcher.group(2);
    return matcher.group(1).replace(",", "") + (text2 == null ? "" : text2);
  }

  static double getAppendAndFind(String text) {
    TpaHereBotModule.ensureInitialized();
    Matcher matcher = secondaryPATTERN.matcher(getAppend(text));
    if (!matcher.find()) {
      return 1.0;
    }
    String text2 = matcher.group(1);
    int intValue = text2.indexOf(46);
    int intValue2 = intValue < 0 ? 0 : text2.length() - intValue - 1;
    String text3 = matcher.group(2);
    return Math.max(1.0, computeHashCode("1", text3) / Math.pow(10.0, intValue2));
  }

  private static double computeHashCode(String text, String text2) {
    TpaHereBotModule.ensureInitialized();
    double doubleValue;
    try {
      doubleValue = Double.parseDouble(text.replace(",", ""));
    } catch (NumberFormatException failure) {
      return -1.0;
    }
    if (text2 == null) {
      return doubleValue;
    }
    double doubleValue2;
    switch (text2) {
      case "k":
        doubleValue2 = doubleValue * 1000.0;
        break;
      case "m":
        doubleValue2 = doubleValue * 1000000.0;
        break;
      case "b":
        doubleValue2 = doubleValue * 1.0E9;
        break;
      default:
        doubleValue2 = doubleValue;
    }
    return doubleValue2;
  }

  static String computeString(long longValue) {
    TpaHereBotModule.ensureInitialized();
    if (longValue >= 1000000000L && longValue % 1000000000L == 0L) {
      return longValue / 1000000000L + "b";
    } else if (longValue >= 1000000L && longValue % 1000000L == 0L) {
      return longValue / 1000000L + "m";
    } else if (longValue >= 1000000L && longValue % 100000L == 0L) {
      return longValue / 1000000L + "." + longValue % 1000000L / 100000L + "m";
    } else {
      return longValue >= 1000L && longValue % 1000L == 0L
          ? longValue / 1000L + "k"
          : Long.toString(longValue);
    }
  }

  static String computeString(double doubleValue) {
    TpaHereBotModule.ensureInitialized();
    if (doubleValue >= 1.0E9) {
      double doubleValue2 = doubleValue / 1.0E9;
      return computeStringWithDistance(doubleValue2) + "b";
    }
    if (doubleValue >= 1000000.0) {
      double doubleValue3 = doubleValue / 1000000.0;
      return computeStringWithDistance(doubleValue3) + "m";
    }
    String text;
    if (doubleValue >= 1000.0) {
      double doubleValue4 = doubleValue / 1000.0;
      text = computeStringWithDistance(doubleValue4) + "k";
    } else {
      text = Long.toString(Math.round(doubleValue));
    }
    return text;
  }

  private static String computeStringWithDistance(double doubleValue) {
    TpaHereBotModule.ensureInitialized();
    String text = String.format(Locale.ROOT, "%.2f", doubleValue);
    return text.contains(".") ? text.replaceAll("0+$", "").replaceAll("\\.$", "") : text;
  }

  static int getAppendForItemPriceParser(String text) {
    String text2 = getAppend(text);
    TpaHereBotModule.ensureInitialized();
    for (int index = 0; index < STRING_ARRAY.length; index++) {
      if (STRING_ARRAY[index].equals(text2)) {
        return index + 1;
      }
    }
    return 0;
  }

  static String getAppendAndLastIndexOf(String text) {
    String text2 = getAppend(text);
    TpaHereBotModule.ensureInitialized();
    int intValue = text2.lastIndexOf(32);
    return intValue > 0 && getAppendForItemPriceParser(text2.substring(intValue + 1)) > 0
        ? text2.substring(0, intValue)
        : text2;
  }

  static List<String> getOrDefault(ItemStack itemStack) {
    ArrayList arrayList = new ArrayList();
    TpaHereBotModule.ensureInitialized();
    for (Text text :
        itemStack.getOrDefault(DataComponentTypes.LORE, LoreComponent.DEFAULT).lines()) {
      arrayList.add(text.getString());
    }
    return arrayList;
  }

  static double getAppend(ItemStack itemStack) {
    var list = getOrDefault(itemStack);
    double doubleValue = -1.0;
    TpaHereBotModule.ensureInitialized();
    for (String text : (java.lang.Iterable<String>) (java.lang.Iterable<?>) list) {
      String text2 = getAppend(text);
      if (text2.contains("price") || text2.contains("cost") || text2.contains("buy")) {
        for (double doubleValue2 : getAppendForSecondaryPATTERN(text)) {
          if (doubleValue2 >= 100.0 && (doubleValue < 0.0 || doubleValue2 < doubleValue)) {
            doubleValue = doubleValue2;
          }
        }
      }
    }
    if (doubleValue > 0.0) {
      return doubleValue;
    }
    for (String text3 : (java.lang.Iterable<String>) (java.lang.Iterable<?>) list) {
      if (text3.contains("$")) {
        for (double doubleValue3 : getAppendForSecondaryPATTERN(text3)) {
          if (doubleValue3 >= 100.0 && (doubleValue < 0.0 || doubleValue3 < doubleValue)) {
            doubleValue = doubleValue3;
          }
        }
      }
    }
    return doubleValue;
  }

  static double getAppendWithItemStack(ItemStack itemStack) {
    var list = getOrDefault(itemStack);
    TpaHereBotModule.ensureInitialized();
    double doubleValue = -1.0;
    for (String text : (java.lang.Iterable<String>) (java.lang.Iterable<?>) list) {
      String text2 = getAppend(text);
      if (text.contains("$")
          && (text2.contains("price")
              || text2.contains("each")
              || text2.contains("per item")
              || text2.contains("pay"))) {
        for (double doubleValue2 : getAppendForSecondaryPATTERN(text)) {
          if (doubleValue2 > 0.0 && (doubleValue < 0.0 || doubleValue2 < doubleValue)) {
            doubleValue = doubleValue2;
          }
        }
      }
    }
    if (doubleValue > 0.0) {
      return doubleValue;
    }
    for (String text3 : (java.lang.Iterable<String>) (java.lang.Iterable<?>) list) {
      if (text3.contains("$")) {
        var list2 = getAppendForSecondaryPATTERN(text3);
        if (!list2.isEmpty()) {
          return list2.get(0);
        }
      }
    }
    return -1.0;
  }
}
