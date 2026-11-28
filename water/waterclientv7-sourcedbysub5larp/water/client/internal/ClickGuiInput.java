package water.client.internal;

import java.util.HashSet;
import java.util.Set;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.Click;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.ingame.HandledScreen;
import net.minecraft.client.input.MouseInput;

public final class ClickGuiInput {
  private static ClickGuiScreen screen;
  private static boolean enabled;
  private static final Set<Integer> INTEGERS = new HashSet<>();

  private ClickGuiInput() {}

  public static ClickGuiScreen getScreen() {
    return screen;
  }

  public static void getWindow(ClickGuiScreen screen2) {
    clear();
    ClickGuiScreen.ensureInitialized();
    screen = screen2;
    screen2.setWorldOverlay(true);
    MinecraftClient instance = MinecraftClient.getInstance();
    screen2.init(instance.getWindow().getScaledWidth(), instance.getWindow().getScaledHeight());
    screen2.onDisplayed();
    if (instance.currentScreen instanceof ClickGuiScreen) {
      instance.setScreen(null);
    }
    if (instance.currentScreen == null) {
      instance.mouse.lockCursor();
    }
  }

  public static void setWorldOverlay(ClickGuiScreen screen2) {
    ClickGuiScreen.ensureInitialized();
    if (screen != screen2) {
      clear();
      screen = screen2;
    }
    screen2.setWorldOverlay(true);
  }

  public static void applyClickGuiInput() {
    ClickGuiScreen.ensureInitialized();
    if (screen != null) {
      screen.close();
    }
  }

  private static void clear() {
    ClickGuiScreen.ensureInitialized();
    if (screen != null) {
      ClickGuiScreen clickGuiScreen = screen;
      screen = null;
      INTEGERS.clear();
      clickGuiScreen.setWorldOverlay(false);
      clickGuiScreen.removed();
    }
  }

  public static boolean canCapturesOverlayInput() {
    ClickGuiScreen.ensureInitialized();
    return screen != null
        && MinecraftClient.getInstance().currentScreen == null
        && screen.capturesOverlayInput();
  }

  public static boolean isWindowFocused() {
    ClickGuiScreen.ensureInitialized();
    MinecraftClient instance = MinecraftClient.getInstance();
    return screen != null
        && !screen.overlayClosing()
        && instance.player != null
        && instance.world != null
        && instance.isWindowFocused()
        && !canCapturesOverlayInput()
        && (instance.currentScreen == null || instance.currentScreen instanceof HandledScreen);
  }

  public static boolean canCaptureActive() {
    ClickGuiScreen.ensureInitialized();
    return screen != null && screen.captureActive();
  }

  public static void resetEnabled() {
    enabled = false;
  }

  public static boolean canWindow(MouseInput buttonInfo, int intValue) {
    ClickGuiScreen.ensureInitialized();
    MinecraftClient instance = MinecraftClient.getInstance();
    if (screen != null && instance.currentScreen == null) {
      Click click =
          new Click(
              instance.getWindow().getScaledWidth() / 2.0,
              instance.getWindow().getScaledHeight() / 2.0,
              buttonInfo);
      if (intValue == 0 && INTEGERS.remove(buttonInfo.button())) {
        screen.mouseReleased(click);
        return true;
      }
      if (intValue != 1
          || !screen.capturesOverlayInput() && !screen.containsPointer(click.x(), click.y())) {
        return false;
      }
      INTEGERS.add(buttonInfo.button());
      screen.mouseClicked(click, false);
      return true;
    } else {
      return false;
    }
  }

  public static boolean canWindow(double doubleValue, double doubleValue2) {
    ClickGuiScreen.ensureInitialized();
    MinecraftClient instance = MinecraftClient.getInstance();
    if (screen != null && instance.currentScreen == null) {
      double doubleValue3 = instance.getWindow().getScaledWidth() / 2.0;
      double doubleValue4 = instance.getWindow().getScaledHeight() / 2.0;
      screen.mouseScrolled(doubleValue3, doubleValue4, doubleValue, doubleValue2);
      return true;
    } else {
      return false;
    }
  }

  public static void clearForScreen() {
    ClickGuiScreen.ensureInitialized();
    if (screen != null) {
      MinecraftClient instance = MinecraftClient.getInstance();
      if (instance.world == null || instance.player == null) {
        clear();
      } else if (screen.overlayCloseFinished()) {
        clear();
      } else {
        if (instance.currentScreen != null && !INTEGERS.isEmpty()) {
          INTEGERS.clear();
          screen.cancelOverlayInteraction();
        }
        if (!screen.captureActive() && instance.currentScreen == null && !screen.overlayClosing()) {
          ClickGuiScreen screen2 = screen;
          screen = null;
          INTEGERS.clear();
          screen2.setWorldOverlay(false);
          instance.setScreen(screen2);
        } else {
          if (instance.currentScreen == null) {
            for (int button : INTEGERS) {
              screen.mouseDragged(
                  new Click(screen.width / 2.0, screen.height / 2.0, new MouseInput(button, 0)),
                  0.0,
                  0.0);
            }
          }
        }
      }
    }
  }

  public static void getWindow(DrawContext drawContext, float floatValue) {
    ClickGuiScreen.ensureInitialized();
    MinecraftClient instance = MinecraftClient.getInstance();
    if (!enabled && screen != null && instance.world != null && instance.currentScreen != screen) {
      enabled = true;
      int scaledWidth = instance.getWindow().getScaledWidth();
      int scaledHeight = instance.getWindow().getScaledHeight();
      if (screen.width != scaledWidth || screen.height != scaledHeight) {
        screen.init(scaledWidth, scaledHeight);
      }
      screen.renderWorldOverlay(drawContext, floatValue);
    }
  }
}
