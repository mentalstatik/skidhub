package water.client.internal;

import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.util.InputUtil;
import org.lwjgl.glfw.GLFW;

@Environment(EnvType.CLIENT)
public class KeyDisplayNames {
  public static final Map<String, Integer> INTEGERS_BY_STRING = new HashMap<>();
  public static final Map<Integer, String> STRINGS_BY_INTEGER = new HashMap<>();
  private static MinecraftClient instance;

  private static MinecraftClient getMinecraftClient() {
    if (instance == null) {
      instance = MinecraftClient.getInstance();
    }
    return instance;
  }

  public static boolean canWindow(int code) {
    MinecraftClient minecraftClient = getMinecraftClient();
    if (minecraftClient == null || minecraftClient.getWindow() == null) {
      return false;
    } else {
      return matchesCount(code)
          ? GLFW.glfwGetMouseButton(
                  minecraftClient.getWindow().getHandle(), computeCountForKeyDisplayNames(code))
              == 1
          : InputUtil.isKeyPressed(minecraftClient.getWindow(), code);
    }
  }

  public static boolean matchesCount(int intValue) {
    return intValue <= -100;
  }

  public static int computeCountWithCount(int intValue) {
    return -100 - intValue;
  }

  public static int computeCountForKeyDisplayNames(int intValue) {
    return -100 - intValue;
  }

  public static String computeCount(int intValue) {
    if (intValue == -1) {
      return "KEY";
    } else if (intValue == -100) {
      return "Mouse Left";
    } else if (intValue == -101) {
      return "Mouse Right";
    } else if (intValue == -102) {
      return "Mouse Middle";
    } else if (intValue <= -103) {
      return "Mouse " + (computeCountForKeyDisplayNames(intValue) + 1);
    } else if (intValue == 32) {
      return "Space";
    } else if (intValue == 39) {
      return "Apostrophe";
    } else if (intValue == 44) {
      return "Comma";
    } else if (intValue == 45) {
      return "Minus";
    } else if (intValue == 46) {
      return "Period";
    } else if (intValue == 47) {
      return "Slash";
    } else if (intValue == 48) {
      return "0";
    } else if (intValue == 49) {
      return "1";
    } else if (intValue == 50) {
      return "2";
    } else if (intValue == 51) {
      return "3";
    } else if (intValue == 52) {
      return "4";
    } else if (intValue == 53) {
      return "5";
    } else if (intValue == 54) {
      return "6";
    } else if (intValue == 55) {
      return "7";
    } else if (intValue == 56) {
      return "8";
    } else if (intValue == 57) {
      return "9";
    } else if (intValue == 59) {
      return "SemiColon";
    } else if (intValue == 61) {
      return "Equal";
    } else if (intValue == 65) {
      return "A";
    } else if (intValue == 66) {
      return "B";
    } else if (intValue == 67) {
      return "C";
    } else if (intValue == 68) {
      return "D";
    } else if (intValue == 69) {
      return "E";
    } else if (intValue == 70) {
      return "F";
    } else if (intValue == 71) {
      return "G";
    } else if (intValue == 72) {
      return "H";
    } else if (intValue == 73) {
      return "I";
    } else if (intValue == 74) {
      return "J";
    } else if (intValue == 75) {
      return "K";
    } else if (intValue == 76) {
      return "L";
    } else if (intValue == 77) {
      return "M";
    } else if (intValue == 78) {
      return "N";
    } else if (intValue == 79) {
      return "O";
    } else if (intValue == 80) {
      return "P";
    } else if (intValue == 81) {
      return "Q";
    } else if (intValue == 82) {
      return "R";
    } else if (intValue == 83) {
      return "S";
    } else if (intValue == 84) {
      return "T";
    } else if (intValue == 85) {
      return "U";
    } else if (intValue == 86) {
      return "V";
    } else if (intValue == 87) {
      return "W";
    } else if (intValue == 88) {
      return "X";
    } else if (intValue == 89) {
      return "Y";
    } else if (intValue == 90) {
      return "Z";
    } else if (intValue == 91) {
      return "LeftBracket";
    } else if (intValue == 92) {
      return "BackSlash";
    } else if (intValue == 93) {
      return "RightBracket";
    } else if (intValue == 96) {
      return "GraveAccent";
    } else if (intValue == 161) {
      return "World1";
    } else if (intValue == 162) {
      return "World2";
    } else if (intValue == 256) {
      return "Escape";
    } else if (intValue == 257) {
      return "Enter";
    } else if (intValue == 258) {
      return "Tab";
    } else if (intValue == 259) {
      return "BackSpace";
    } else if (intValue == 260) {
      return "Insert";
    } else if (intValue == 261) {
      return "Delete";
    } else if (intValue == 262) {
      return "Right";
    } else if (intValue == 263) {
      return "Left";
    } else if (intValue == 264) {
      return "Down";
    } else if (intValue == 265) {
      return "Up";
    } else if (intValue == 266) {
      return "PageUp";
    } else if (intValue == 267) {
      return "PageDown";
    } else if (intValue == 268) {
      return "Home";
    } else if (intValue == 269) {
      return "End";
    } else if (intValue == 280) {
      return "CapsLock";
    } else if (intValue == 281) {
      return "ScrollLock";
    } else if (intValue == 282) {
      return "NumLock";
    } else if (intValue == 283) {
      return "PrintScreen";
    } else if (intValue == 284) {
      return "Pause";
    } else if (intValue == 290) {
      return "F1";
    } else if (intValue == 291) {
      return "F2";
    } else if (intValue == 292) {
      return "F3";
    } else if (intValue == 293) {
      return "F4";
    } else if (intValue == 294) {
      return "F5";
    } else if (intValue == 295) {
      return "F6";
    } else if (intValue == 296) {
      return "F7";
    } else if (intValue == 297) {
      return "F8";
    } else if (intValue == 298) {
      return "F9";
    } else if (intValue == 299) {
      return "F10";
    } else if (intValue == 300) {
      return "F11";
    } else if (intValue == 301) {
      return "F12";
    } else if (intValue == 302) {
      return "F13";
    } else if (intValue == 303) {
      return "F14";
    } else if (intValue == 304) {
      return "F15";
    } else if (intValue == 305) {
      return "F16";
    } else if (intValue == 306) {
      return "F17";
    } else if (intValue == 307) {
      return "F18";
    } else if (intValue == 308) {
      return "F19";
    } else if (intValue == 309) {
      return "F20";
    } else if (intValue == 310) {
      return "F21";
    } else if (intValue == 311) {
      return "F22";
    } else if (intValue == 312) {
      return "F23";
    } else if (intValue == 313) {
      return "F24";
    } else if (intValue == 314) {
      return "F25";
    } else if (intValue == 320) {
      return "NUM 0";
    } else if (intValue == 321) {
      return "NUM 1";
    } else if (intValue == 322) {
      return "NUM 2";
    } else if (intValue == 323) {
      return "NUM 3";
    } else if (intValue == 324) {
      return "NUM 4";
    } else if (intValue == 325) {
      return "NUM 5";
    } else if (intValue == 326) {
      return "NUM 6";
    } else if (intValue == 327) {
      return "NUM 7";
    } else if (intValue == 328) {
      return "NUM 8";
    } else if (intValue == 329) {
      return "NUM 9";
    } else if (intValue == 330) {
      return "Decimal";
    } else if (intValue == 331) {
      return "Divine";
    } else if (intValue == 332) {
      return "Multiply";
    } else if (intValue == 333) {
      return "Subtract";
    } else if (intValue == 334) {
      return "Add";
    } else if (intValue == 335) {
      return "Enter";
    } else if (intValue == 336) {
      return "Equal";
    } else if (intValue == 340) {
      return "LeftShift";
    } else if (intValue == 341) {
      return "LeftControl";
    } else if (intValue == 342) {
      return "LeftAlt";
    } else if (intValue == 343) {
      return "LeftSuper";
    } else if (intValue == 344) {
      return "RightShift";
    } else if (intValue == 345) {
      return "RightControl";
    } else if (intValue == 346) {
      return "RightAlt";
    } else if (intValue == 347) {
      return "RightSuper";
    } else {
      return intValue == 348 ? "Menu" : "error";
    }
  }

  private static void applyKeyDisplayNames() {
    INTEGERS_BY_STRING.put("A", 65);
    INTEGERS_BY_STRING.put("B", 66);
    INTEGERS_BY_STRING.put("C", 67);
    INTEGERS_BY_STRING.put("D", 68);
    INTEGERS_BY_STRING.put("E", 69);
    INTEGERS_BY_STRING.put("F", 70);
    INTEGERS_BY_STRING.put("G", 71);
    INTEGERS_BY_STRING.put("H", 72);
    INTEGERS_BY_STRING.put("I", 73);
    INTEGERS_BY_STRING.put("J", 74);
    INTEGERS_BY_STRING.put("K", 75);
    INTEGERS_BY_STRING.put("L", 76);
    INTEGERS_BY_STRING.put("M", 77);
    INTEGERS_BY_STRING.put("N", 78);
    INTEGERS_BY_STRING.put("O", 79);
    INTEGERS_BY_STRING.put("P", 80);
    INTEGERS_BY_STRING.put("Q", 81);
    INTEGERS_BY_STRING.put("R", 82);
    INTEGERS_BY_STRING.put("S", 83);
    INTEGERS_BY_STRING.put("T", 84);
    INTEGERS_BY_STRING.put("U", 85);
    INTEGERS_BY_STRING.put("V", 86);
    INTEGERS_BY_STRING.put("W", 87);
    INTEGERS_BY_STRING.put("X", 88);
    INTEGERS_BY_STRING.put("Y", 89);
    INTEGERS_BY_STRING.put("Z", 90);
    INTEGERS_BY_STRING.put("0", 48);
    INTEGERS_BY_STRING.put("1", 49);
    INTEGERS_BY_STRING.put("2", 50);
    INTEGERS_BY_STRING.put("3", 51);
    INTEGERS_BY_STRING.put("4", 52);
    INTEGERS_BY_STRING.put("5", 53);
    INTEGERS_BY_STRING.put("6", 54);
    INTEGERS_BY_STRING.put("7", 55);
    INTEGERS_BY_STRING.put("8", 56);
    INTEGERS_BY_STRING.put("9", 57);
    INTEGERS_BY_STRING.put("F1", 290);
    INTEGERS_BY_STRING.put("F2", 291);
    INTEGERS_BY_STRING.put("F3", 292);
    INTEGERS_BY_STRING.put("F4", 293);
    INTEGERS_BY_STRING.put("F5", 294);
    INTEGERS_BY_STRING.put("F6", 295);
    INTEGERS_BY_STRING.put("F7", 296);
    INTEGERS_BY_STRING.put("F8", 297);
    INTEGERS_BY_STRING.put("F9", 298);
    INTEGERS_BY_STRING.put("F10", 299);
    INTEGERS_BY_STRING.put("F11", 300);
    INTEGERS_BY_STRING.put("F12", 301);
    INTEGERS_BY_STRING.put("NUMPAD1", 321);
    INTEGERS_BY_STRING.put("NUMPAD2", 322);
    INTEGERS_BY_STRING.put("NUMPAD3", 323);
    INTEGERS_BY_STRING.put("NUMPAD4", 324);
    INTEGERS_BY_STRING.put("NUMPAD5", 325);
    INTEGERS_BY_STRING.put("NUMPAD6", 326);
    INTEGERS_BY_STRING.put("NUMPAD7", 327);
    INTEGERS_BY_STRING.put("NUMPAD8", 328);
    INTEGERS_BY_STRING.put("NUMPAD9", 329);
    INTEGERS_BY_STRING.put("SPACE", 32);
    INTEGERS_BY_STRING.put("ENTER", 257);
    INTEGERS_BY_STRING.put("ESCAPE", 256);
    INTEGERS_BY_STRING.put("HOME", 268);
    INTEGERS_BY_STRING.put("INSERT", 260);
    INTEGERS_BY_STRING.put("DELETE", 261);
    INTEGERS_BY_STRING.put("END", 269);
    INTEGERS_BY_STRING.put("PAGEUP", 266);
    INTEGERS_BY_STRING.put("PAGEDOWN", 267);
    INTEGERS_BY_STRING.put("RIGHT", 262);
    INTEGERS_BY_STRING.put("LEFT", 263);
    INTEGERS_BY_STRING.put("DOWN", 264);
    INTEGERS_BY_STRING.put("UP", 265);
    INTEGERS_BY_STRING.put("RIGHT_SHIFT", 344);
    INTEGERS_BY_STRING.put("LEFT_SHIFT", 340);
    INTEGERS_BY_STRING.put("RIGHT_CONTROL", 345);
    INTEGERS_BY_STRING.put("LEFT_CONTROL", 341);
    INTEGERS_BY_STRING.put("RIGHT_ALT", 346);
    INTEGERS_BY_STRING.put("LEFT_ALT", 342);
    INTEGERS_BY_STRING.put("RIGHT_SUPER", 347);
    INTEGERS_BY_STRING.put("LEFT_SUPER", 343);
    INTEGERS_BY_STRING.put("MENU", 348);
    INTEGERS_BY_STRING.put("CAPS_LOCK", 280);
    INTEGERS_BY_STRING.put("NUM_LOCK", 282);
    INTEGERS_BY_STRING.put("SCROLL_LOCK", 281);
    INTEGERS_BY_STRING.put("KP_DECIMAL", 330);
    INTEGERS_BY_STRING.put("KP_DIVIDE", 331);
    INTEGERS_BY_STRING.put("KP_MULTIPLY", 332);
    INTEGERS_BY_STRING.put("KP_SUBTRACT", 333);
    INTEGERS_BY_STRING.put("KP_PLUS", 334);
    INTEGERS_BY_STRING.put("KP_ENTER", 335);
    INTEGERS_BY_STRING.put("KP_EQUAL", 336);
    INTEGERS_BY_STRING.put("'", 39);
    INTEGERS_BY_STRING.put("/", 47);
    INTEGERS_BY_STRING.put("-", 45);
    INTEGERS_BY_STRING.put("+", 61);
    INTEGERS_BY_STRING.put("BACK", 259);
    INTEGERS_BY_STRING.put("BACKSLASH", 92);
    INTEGERS_BY_STRING.put(".", 46);
    INTEGERS_BY_STRING.put("COMMA", 44);
    INTEGERS_BY_STRING.put("PAUSE", 284);
    INTEGERS_BY_STRING.put("MOUSE_LEFT", -100);
    INTEGERS_BY_STRING.put("MOUSE_RIGHT", -101);
    INTEGERS_BY_STRING.put("MOUSE_MIDDLE", -102);
    INTEGERS_BY_STRING.put("MOUSE_4", -103);
    INTEGERS_BY_STRING.put("MOUSE_5", -104);
    INTEGERS_BY_STRING.put("MOUSE_6", -105);
    INTEGERS_BY_STRING.put("MOUSE_7", -106);
    INTEGERS_BY_STRING.put("MOUSE_8", -107);
  }

  private static void applyKeyDisplayNamesForINTEGERS_BY_STRING() {
    for (Entry entry : INTEGERS_BY_STRING.entrySet()) {
      STRINGS_BY_INTEGER.put((Integer) entry.getValue(), (String) entry.getKey());
    }
  }

  static {
    applyKeyDisplayNames();
    applyKeyDisplayNamesForINTEGERS_BY_STRING();
  }
}
