package water.client.internal;

import org.lwjgl.glfw.GLFW;

public final class GuiKeyNames {
  private GuiKeyNames() {}

  public static String isBlank(int key) {
    StorageRenderer.ensureInitialized();
    if (key != 0 && key != -1) {
      String text = GLFW.glfwGetKeyName(key, 0);
      if (text != null && !text.isBlank()) {
        return computeHashCode(text);
      }
      String text2;
      switch (key) {
        case 32:
          text2 = "Space";
          break;
        case 256:
          text2 = "Esc";
          break;
        case 257:
          text2 = "Enter";
          break;
        case 258:
          text2 = "Tab";
          break;
        case 259:
          text2 = "Backspace";
          break;
        case 260:
          text2 = "Insert";
          break;
        case 261:
          text2 = "Delete";
          break;
        case 262:
          text2 = "Right";
          break;
        case 263:
          text2 = "Left";
          break;
        case 264:
          text2 = "Down";
          break;
        case 265:
          text2 = "Up";
          break;
        case 266:
          text2 = "Page Up";
          break;
        case 267:
          text2 = "Page Down";
          break;
        case 268:
          text2 = "Home";
          break;
        case 269:
          text2 = "End";
          break;
        case 280:
          text2 = "Caps";
          break;
        case 340:
          text2 = "LShift";
          break;
        case 341:
          text2 = "LCtrl";
          break;
        case 342:
          text2 = "LAlt";
          break;
        case 344:
          text2 = "RShift";
          break;
        case 345:
          text2 = "RCtrl";
          break;
        case 346:
          text2 = "RAlt";
          break;
        default:
          text2 = "Key " + key;
      }
      return text2;
    } else {
      return "None";
    }
  }

  private static String computeHashCode(String text) {
    String text2 = text.trim();
    StorageRenderer.ensureInitialized();
    String text3;
    switch (text2.toLowerCase()) {
      case "right shift":
        text3 = "RShift";
        break;
      case "left shift":
        text3 = "LShift";
        break;
      case "right control":
      case "right ctrl":
        text3 = "RCtrl";
        break;
      case "left control":
      case "left ctrl":
        text3 = "LCtrl";
        break;
      case "right alt":
        text3 = "RAlt";
        break;
      case "left alt":
        text3 = "LAlt";
        break;
      case "escape":
        text3 = "Esc";
        break;
      case "caps lock":
        text3 = "Caps";
        break;
      case "page up":
        text3 = "Page Up";
        break;
      case "page down":
        text3 = "Page Down";
        break;
      default:
        text3 = text2.length() == 1 ? text2.toUpperCase() : text2;
    }
    return text3;
  }
}
