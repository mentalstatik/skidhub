package water.client.internal;

import net.minecraft.client.gui.DrawContext;

public final class EmotionOverlay {
  private static EmotionWheel emotionWheel;

  private EmotionOverlay() {}

  public static void resetEnabled(EmotionWheel emotionWheel2) {
    if (emotionWheel2 != null) {
      emotionWheel2.resetEnabled();
      emotionWheel = emotionWheel2;
    }
  }

  public static void resetEnabled() {
    if (emotionWheel != null) {
      emotionWheel.resetEnabledForEmotionWheel();
      Object value = null;
      emotionWheel = (EmotionWheel) value;
    }
  }

  public static void isEnabled(DrawContext drawContext) {
    EmotionWheel emotionWheel2 = emotionWheel;
    if (emotionWheel2 != null) {
      if (MinecraftAccess.instance.currentScreen == null
          && MinecraftAccess.instance.world != null
          && !MinecraftAccess.instance.options.hudHidden
          && !emotionWheel2.isEnabled()) {
        Render2D.getBatchedBlurRenderer(drawContext);
        emotionWheel2.getWindow(drawContext, false);
        Render2D.flush();
        SharedGuiCompositor.createNewRootLayer(drawContext);
      } else {
        emotionWheel2.resetEnabledForEmotionWheel();
        Object value = null;
        emotionWheel = (EmotionWheel) value;
      }
    }
  }

  public static EmotionWheel getEmotionWheel() {
    EmotionWheel emotionWheel2 = emotionWheel;
    Object value = null;
    emotionWheel = (EmotionWheel) value;
    return emotionWheel2;
  }
}
