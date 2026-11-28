package water.client.internal;

import java.nio.IntBuffer;
import java.util.Locale;
import net.minecraft.SharedConstants;
import org.lwjgl.glfw.GLFWNativeWin32;
import org.lwjgl.system.JNI;
import org.lwjgl.system.MemoryStack;
import org.lwjgl.system.MemoryUtil;
import org.lwjgl.system.windows.WindowsLibrary;

public final class WindowAppearance {
  private static WindowsLibrary windowsLibrary;
  private static long functionAddress;

  private WindowAppearance() {}

  private static boolean canProperty() {
    return System.getProperty("os.name", "").toLowerCase(Locale.ROOT).contains("win");
  }

  public static String name() {
    return SharedConstants.getGameVersion().name();
  }

  public static String getStringAndName() {
    return "WATERCLIENT v1.0  ·  " + name();
  }

  private static long getFunctionAddress() {
    GuiShatterEffect.ensureInitialized();
    if (functionAddress != 0L) {
      return functionAddress;
    }
    if (windowsLibrary == null) {
      windowsLibrary = new WindowsLibrary("dwmapi.dll");
    }
    functionAddress = windowsLibrary.getFunctionAddress("DwmSetWindowAttribute");
    return functionAddress;
  }

  public static void canProperty(long window) {
    GuiShatterEffect.ensureInitialized();
    if (canProperty() && window != 0L) {
      try {
        long longValue = GLFWNativeWin32.glfwGetWin32Window(window);
        long longValue2 = getFunctionAddress();
        if (longValue == 0L || longValue2 == 0L) {
          return;
        }
        try (MemoryStack memoryStack = MemoryStack.stackPush()) {
          IntBuffer buffer = memoryStack.ints(1);
          long longValue3 = MemoryUtil.memAddress(buffer);
          int intValue = JNI.callPPI(longValue, -99, longValue3, 4, longValue2);
          if (intValue != 0) {
            JNI.callPPI(longValue, -91, longValue3, 4, longValue2);
          }
        }
      } catch (Throwable failure) {
      }
    }
  }

  public static String getString() {
    return ProfilePanel.getINSTANCE().getStringForProfilePanel();
  }

  static {
    getString();
  }
}
