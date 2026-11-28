package water.client.internal;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import water.client.module.FeatureModule;

public final class KeyNames {
  private static final Map<String, Integer> INTEGERS_BY_STRING = getMap();
  private static final Map<Integer, String> STRINGS_BY_INTEGER = buildCodeMap();
  private static final Map<Integer, String> STRINGS_BY_INTEGERMap = getMapForKeyNames();

  private KeyNames() {}

  public static List<String> getList() {
    return new ArrayList<>(INTEGERS_BY_STRING.keySet());
  }

  public static String computeString(int intValue) {
    KeyBind.ensureInitialized();
    if (intValue == -1 || intValue < 0) {
      return "NONE";
    }
    if (intValue >= 0 && intValue <= 7) {
      return "M" + (intValue - 0 + 1);
    }
    if (intValue >= 290 && intValue <= 314) {
      return "F" + (intValue - 290 + 1);
    }
    if (intValue >= 320 && intValue <= 329) {
      return "NUM" + (intValue - 320);
    }
    String text = STRINGS_BY_INTEGERMap.get(intValue);
    return text != null ? text : computeStringForSTRINGS_BY_INTEGER(intValue);
  }

  public static int isBlank(String text) {
    KeyBind.ensureInitialized();
    if (text != null && !text.isBlank()) {
      String text2 = text.trim().toUpperCase();
      Integer intValue = INTEGERS_BY_STRING.get(text2);
      return intValue != null ? intValue : -1;
    } else {
      return -1;
    }
  }

  public static String computeStringForSTRINGS_BY_INTEGER(int intValue) {
    KeyBind.ensureInitialized();
    if (intValue == -1) {
      return "NONE";
    }
    if (intValue == 1000) {
      return "SCROLL_UP";
    }
    if (intValue == 1001) {
      return "SCROLL_DOWN";
    }
    if (intValue == 1002) {
      return "MMB";
    }
    String text = STRINGS_BY_INTEGER.get(intValue);
    return text != null ? text : "KEY_" + intValue;
  }

  public static boolean matchesCount(int intValue) {
    KeyBind.ensureInitialized();
    FeatureModule.ensureInitialized();
    return (intValue >= 0 && intValue <= 7 || intValue == 1002);
  }

  private static Map getMap() {
    LinkedHashMap linkedHashMap = new LinkedHashMap();
    linkedHashMap.put("MOUSE1", 0);
    linkedHashMap.put("MOUSE2", 1);
    linkedHashMap.put("MOUSE3", 2);
    linkedHashMap.put("MOUSE4", 3);
    linkedHashMap.put("MOUSE5", 4);
    linkedHashMap.put("MOUSE6", 5);
    linkedHashMap.put("MOUSE7", 6);
    linkedHashMap.put("MOUSE8", 7);
    linkedHashMap.put("LMB", 0);
    linkedHashMap.put("RMB", 1);
    linkedHashMap.put("MMB", 2);
    linkedHashMap.put("MIDDLE_MOUSE", 2);
    linkedHashMap.put("MOUSE_MIDDLE", 2);
    linkedHashMap.put("WHEEL", 2);
    linkedHashMap.put("MOUSE_WHEEL", 2);
    linkedHashMap.put("SCROLL_UP", 1000);
    linkedHashMap.put("SCROLLUP", 1000);
    linkedHashMap.put("WHEEL_UP", 1000);
    linkedHashMap.put("MOUSE_WHEEL_UP", 1000);
    linkedHashMap.put("SCROLL_DOWN", 1001);
    linkedHashMap.put("SCROLLDOWN", 1001);
    linkedHashMap.put("WHEEL_DOWN", 1001);
    linkedHashMap.put("MOUSE_WHEEL_DOWN", 1001);
    for (int index = 0; index < 26; index++) {
      String text = String.valueOf((char) (65 + index));
      linkedHashMap.put(text, 65 + index);
    }
    linkedHashMap.put("0", 48);
    linkedHashMap.put("1", 49);
    linkedHashMap.put("2", 50);
    linkedHashMap.put("3", 51);
    linkedHashMap.put("4", 52);
    linkedHashMap.put("5", 53);
    linkedHashMap.put("6", 54);
    linkedHashMap.put("7", 55);
    linkedHashMap.put("8", 56);
    linkedHashMap.put("9", 57);
    for (int index2 = 1; index2 <= 25; index2++) {
      linkedHashMap.put("F" + index2, 290 + index2 - 1);
    }
    linkedHashMap.put("SPACE", 32);
    linkedHashMap.put("ESCAPE", 256);
    linkedHashMap.put("ESC", 256);
    linkedHashMap.put("ENTER", 257);
    linkedHashMap.put("TAB", 258);
    linkedHashMap.put("BACKSPACE", 259);
    linkedHashMap.put("INSERT", 260);
    linkedHashMap.put("DELETE", 261);
    linkedHashMap.put("DEL", 261);
    linkedHashMap.put("RIGHT", 262);
    linkedHashMap.put("LEFT", 263);
    linkedHashMap.put("DOWN", 264);
    linkedHashMap.put("UP", 265);
    linkedHashMap.put("PAGE_UP", 266);
    linkedHashMap.put("PAGE_DOWN", 267);
    linkedHashMap.put("HOME", 268);
    linkedHashMap.put("END", 269);
    linkedHashMap.put("CAPS_LOCK", 280);
    linkedHashMap.put("SCROLL_LOCK", 281);
    linkedHashMap.put("NUM_LOCK", 282);
    linkedHashMap.put("PRINT_SCREEN", 283);
    linkedHashMap.put("PAUSE", 284);
    linkedHashMap.put("LEFT_SHIFT", 340);
    linkedHashMap.put("LSHIFT", 340);
    linkedHashMap.put("LEFT_CONTROL", 341);
    linkedHashMap.put("LCTRL", 341);
    linkedHashMap.put("LEFT_ALT", 342);
    linkedHashMap.put("LALT", 342);
    linkedHashMap.put("RIGHT_SHIFT", 344);
    linkedHashMap.put("RSHIFT", 344);
    linkedHashMap.put("RIGHT_CONTROL", 345);
    linkedHashMap.put("RCTRL", 345);
    linkedHashMap.put("RIGHT_ALT", 346);
    linkedHashMap.put("RALT", 346);
    linkedHashMap.put("LEFT_SUPER", 343);
    linkedHashMap.put("LSUPER", 343);
    linkedHashMap.put("RIGHT_SUPER", 347);
    linkedHashMap.put("RSUPER", 347);
    linkedHashMap.put("MENU", 348);
    linkedHashMap.put("GRAVE", 96);
    linkedHashMap.put("MINUS", 45);
    linkedHashMap.put("EQUAL", 61);
    linkedHashMap.put("SEMICOLON", 59);
    linkedHashMap.put("APOSTROPHE", 39);
    linkedHashMap.put("COMMA", 44);
    linkedHashMap.put("PERIOD", 46);
    linkedHashMap.put("SLASH", 47);
    linkedHashMap.put("BACKSLASH", 92);
    linkedHashMap.put("NUM0", 320);
    linkedHashMap.put("NUM1", 321);
    linkedHashMap.put("NUM2", 322);
    linkedHashMap.put("NUM3", 323);
    linkedHashMap.put("NUM4", 324);
    linkedHashMap.put("NUM5", 325);
    linkedHashMap.put("NUM6", 326);
    linkedHashMap.put("NUM7", 327);
    linkedHashMap.put("NUM8", 328);
    linkedHashMap.put("NUM9", 329);
    linkedHashMap.put("NUM_DECIMAL", 330);
    linkedHashMap.put("NUM_DIVIDE", 331);
    linkedHashMap.put("NUM_MULTIPLY", 332);
    linkedHashMap.put("NUM_SUBTRACT", 333);
    linkedHashMap.put("NUM_ADD", 334);
    linkedHashMap.put("NUM_ENTER", 335);
    linkedHashMap.put("NUM_EQUAL", 336);
    return linkedHashMap;
  }

  private static Map buildCodeMap() {
    HashMap hashMap = new HashMap();
    getMap().forEach((value, value2) -> hashMap.putIfAbsent(value2, value));
    hashMap.put(256, "ESC");
    hashMap.put(257, "ENT");
    hashMap.put(259, "BKSP");
    hashMap.put(260, "INS");
    hashMap.put(261, "DEL");
    hashMap.put(266, "PGUP");
    hashMap.put(267, "PGDN");
    hashMap.put(280, "CAPS");
    hashMap.put(281, "SCRLK");
    hashMap.put(282, "NUMLK");
    hashMap.put(283, "PRTSC");
    hashMap.put(343, "LWIN");
    hashMap.put(347, "RWIN");
    hashMap.put(96, "`");
    hashMap.put(45, "-");
    hashMap.put(61, "=");
    hashMap.put(91, "[");
    hashMap.put(93, "]");
    hashMap.put(92, "\\");
    hashMap.put(59, ";");
    hashMap.put(39, "'");
    hashMap.put(44, ",");
    hashMap.put(46, ".");
    hashMap.put(47, "/");
    hashMap.put(330, "NUM.");
    hashMap.put(331, "NUM/");
    hashMap.put(332, "NUM*");
    hashMap.put(333, "NUM-");
    hashMap.put(334, "NUM+");
    hashMap.put(335, "NUMENT");
    hashMap.put(336, "NUM=");
    hashMap.put(161, "WORLD1");
    hashMap.put(162, "WORLD2");
    hashMap.put(1000, "SU");
    hashMap.put(1001, "SD");
    hashMap.put(1002, "M3");
    return hashMap;
  }

  private static Map getMapForKeyNames() {
    HashMap hashMap = new HashMap();
    hashMap.put(344, "RSH");
    hashMap.put(340, "LSH");
    hashMap.put(345, "RCT");
    hashMap.put(341, "LCT");
    hashMap.put(346, "RALT");
    hashMap.put(342, "LALT");
    hashMap.put(32, "SPC");
    hashMap.put(1000, "SCR↑");
    hashMap.put(1001, "SCR↓");
    hashMap.put(1000, "SU");
    hashMap.put(1001, "SD");
    hashMap.put(1002, "M3");
    return hashMap;
  }

  public static boolean matchesCountWithCount(int intValue) {
    KeyBind.ensureInitialized();
    return intValue == 1000 || intValue == 1001;
  }
}
