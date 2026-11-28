package water.client.internal;

import com.mojang.blaze3d.systems.RenderSystem;
import org.lwjgl.opengl.GL11;

public final class RenderCompatibility {
  private static Boolean booleanValue;
  private static String string;
  private static Boolean primaryBooleanValue;
  private static String primaryString;

  private RenderCompatibility() {}

  private static String computeString(String text) {
    GuiSamplers.ensureInitialized();
    return text == null ? "" : text.trim().toLowerCase();
  }

  private static boolean isOnRenderThread() {
    GuiSamplers.ensureInitialized();
    if (!RenderSystem.isOnRenderThread()) {
      primaryString = "render thread unavailable";
      return false;
    } else {
      String text = getString(7936);
      String text2 = getString(7937);
      String text3 = getString(7938);
      primaryString =
          ("safe depth-copy shader path enabled: vendor="
              + text
              + ", renderer="
              + text2
              + ", version="
              + text3);
      return false;
    }
  }

  public static String getPrimaryString() {
    return primaryString;
  }

  public static boolean canProperty() {
    GuiSamplers.ensureInitialized();
    String property = System.getProperty("waterclient_disableFragEffectScanShader");
    Boolean flag = computeBooleanValue(property);
    if (flag == null) {
      String text = System.getenv("WATERCLIENT_DISABLE_FRAG_EFFECT_SCAN_SHADER");
      flag = computeBooleanValue(text);
    }
    if (flag != null) {
      primaryBooleanValue = flag;
      primaryString = "manual override";
      return flag;
    }
    if (primaryBooleanValue == null) {
      Boolean primaryBooleanValue3 = isOnRenderThread();
      primaryBooleanValue = primaryBooleanValue3;
    }
    return primaryBooleanValue;
  }

  public static void canPropertyForRenderCompatibility() {
    canPropertyForBooleanValue();
    canProperty();
  }

  private static String getString(int name) {
    try {
      String text = GL11.glGetString(name);
      return computeString(text);
    } catch (Throwable failure) {
      return "";
    }
  }

  public static boolean canPropertyForBooleanValue() {
    GuiSamplers.ensureInitialized();
    String property = System.getProperty("waterclient_safeWorldEffects");
    Boolean flag = computeBooleanValue(property);
    if (flag == null) {
      String text = System.getenv("WATERCLIENT_SAFE_WORLD_EFFECTS");
      flag = computeBooleanValue(text);
    }
    if (flag != null) {
      booleanValue = flag;
      string = "manual override";
      return flag;
    }
    if (booleanValue == null) {
      Boolean booleanValue3 = false;
      booleanValue = booleanValue3;
      string = "default-path";
    }
    return booleanValue;
  }

  private static Boolean computeBooleanValue(String text) {
    GuiSamplers.ensureInitialized();
    if (text == null) {
      return null;
    } else {
      String text2 = text.trim().toLowerCase();
      if (text2.equals("1") || text2.equals("true") || text2.equals("yes") || text2.equals("on")) {
        return true;
      } else {
        return !text2.equals("0")
                && !text2.equals("false")
                && !text2.equals("no")
                && !text2.equals("off")
            ? null
            : false;
      }
    }
  }

  public static String getString() {
    return string;
  }

  static {
    string = "unresolved";
    primaryString = "unresolved";
  }
}
