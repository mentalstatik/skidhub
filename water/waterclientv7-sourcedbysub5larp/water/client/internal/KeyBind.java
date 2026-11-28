package water.client.internal;

import org.lwjgl.glfw.GLFW;

public final class KeyBind {
  public static final KeyBind INSTANCE = new KeyBind(-1);
  private final int key;

  public KeyBind(int key2) {
    this.key = key2;
  }

  public BindDevice matchesState() {
    if (!this.matchesStateForKeyBind()) {
      return BindDevice.NONE;
    }
    if (this.key != 1000) {
      if (this.key != 1001) {
        if (this.key != 1002) {
          int key2 = this.key;
          if (!matchesCount(key2)) {
            return BindDevice.KEYBOARD;
          }
        }
        return BindDevice.MOUSE;
      }
    }
    return BindDevice.SCROLL;
  }

  public boolean matchesStateForKeyBind() {
    return this.key != -1;
  }

  public String computeString() {
    return KeyNames.computeString(this.key);
  }

  public String getString() {
    return this.computeString();
  }

  public static KeyBind getKeyBind() {
    return new KeyBind(1001);
  }

  public boolean canBindDevice(long window) {
    if (!this.matchesStateForKeyBind()) {
      return false;
    }
    if (this.matchesState() == BindDevice.MOUSE) {
      return GLFW.glfwGetMouseButton(window, this.getCount()) == 1;
    }
    if (this.matchesState() == BindDevice.SCROLL) {
      return false;
    }
    return GLFW.glfwGetKey(window, this.key) == 1;
  }

  public static KeyBind getKeyBindForKeyBind() {
    return new KeyBind(1000);
  }

  public boolean canBindDevice(int intValue) {
    if (this.matchesState() == BindDevice.MOUSE) {
      if (this.getCount() == intValue) {
        return true;
      }
    }
    return false;
  }

  public boolean matchesDistance(double doubleValue) {
    if (this.key != 1000 || !(doubleValue > 0.0)) {
      if (this.key != 1001 || !(doubleValue < 0.0)) {
        return false;
      }
    }
    return true;
  }

  private static int computeCountWithCount(int intValue) {
    return intValue == 2 ? 1002 : intValue;
  }

  private int getCount() {
    int intValue;
    if (this.key == 1002) {
      intValue = 2;
    } else {
      intValue = this.key;
    }
    return intValue;
  }

  private static boolean matchesCount(int intValue) {
    return intValue >= 0 && intValue <= 7;
  }

  public static KeyBind computeKeyBind(int keyIndex) {
    return new KeyBind(keyIndex);
  }

  public static KeyBind computeCount(int intValue) {
    return new KeyBind(computeCountWithCount(intValue));
  }

  public int getKey() {
    return this.key;
  }

  public static void ensureInitialized() {}
}
