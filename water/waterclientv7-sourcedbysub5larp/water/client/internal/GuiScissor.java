package water.client.internal;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import water.client.module.FeatureModule;
import water.client.module.features.WaterModule;

public class GuiScissor {
  public static float stableUiScale() {
    MinecraftClient instance = MinecraftClient.getInstance();
    float floatValue = 5.0F * WaterModule.round();
    WaterModule.ensureInitialized();
    float floatValue2 = floatValue + 32.0F + 60.0F;
    float floatValue3 =
        instance.getWindow().getScaledWidth() / floatValue2 * WaterModule.clampForGuiScaleSetting();
    ClickGuiScreen clickGuiScreen =
        instance.currentScreen instanceof ClickGuiScreen clickGuiScreen2
            ? clickGuiScreen2
            : ClickGuiInput.getScreen();
    floatValue = clickGuiScreen != null ? clickGuiScreen.stableUiScale(floatValue3) : floatValue3;
    FeatureModule.ensureInitialized();
    return floatValue;
  }

  private static float getScreen(boolean flag) {
    MinecraftClient instance = MinecraftClient.getInstance();
    float floatValue = flag ? WaterModule.clamp() : WaterModule.clampForGuiStretchYSetting();
    ClickGuiScreen clickGuiScreen =
        instance.currentScreen instanceof ClickGuiScreen clickGuiScreen2
            ? clickGuiScreen2
            : ClickGuiInput.getScreen();
    return clickGuiScreen != null ? clickGuiScreen.stableStretch(flag, floatValue) : floatValue;
  }

  public static float getScreenAndStableUiScale() {
    return stableUiScale() * getScreen(true);
  }

  public static float getScreenForGuiScissor() {
    return stableUiScale() * getScreen(false);
  }

  public static float getWindow() {
    return MinecraftClient.getInstance().getWindow().getScaledWidth() / getScreenAndStableUiScale();
  }

  public static float getWindowAndScaledHeight() {
    return MinecraftClient.getInstance().getWindow().getScaledHeight() / getScreenForGuiScissor();
  }

  public static float computeAmount(double doubleValue) {
    return (float) doubleValue / stableUiScale();
  }

  public static float getScreen(double doubleValue) {
    return (float) doubleValue / getScreenAndStableUiScale();
  }

  public static float getScreenWithDistance(double doubleValue) {
    return (float) doubleValue / getScreenForGuiScissor();
  }

  public static float getScreen() {
    MinecraftClient instance = MinecraftClient.getInstance();
    return getScreen(instance.mouse.getX() / instance.getWindow().getScaleFactor());
  }

  public static float getScreenForMouse() {
    MinecraftClient instance = MinecraftClient.getInstance();
    return getScreenWithDistance(instance.mouse.getY() / instance.getWindow().getScaleFactor());
  }

  public static void getMatrices(
      DrawContext drawContext, GuiStateAccess guiStateAccess, int intValue, int intValue2) {
    Render2D.getBatchedBlurRenderer(drawContext);
    drawContext.getMatrices().pushMatrix();
    try {
      drawContext.getMatrices().scale(getScreenAndStableUiScale(), getScreenForGuiScissor());
      GuiRenderer guiRenderer = new GuiRenderer(drawContext);
      guiRenderer.setString(WaterModule.computeHashCode());
      guiRenderer.setEnabled(WaterModule.matchesStateForGuiFontSetting());
      guiRenderer.clamp();
      WaterModule.ensureInitialized();
      guiRenderer.clampForGuiRenderer();
      guiStateAccess.renderNvg(
          guiRenderer,
          getScreen(intValue),
          getScreenWithDistance(intValue2),
          getWindow(),
          getWindowAndScaledHeight());
    } finally {
      drawContext.getMatrices().popMatrix();
      Render2D.flush();
    }
  }
}
