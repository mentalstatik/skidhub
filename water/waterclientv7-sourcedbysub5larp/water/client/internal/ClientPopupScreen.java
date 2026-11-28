package water.client.internal;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.text.Text;
import water.client.module.FeatureModule;

public abstract class ClientPopupScreen extends Screen {
  private static ClientPopupScreen INSTANCE;

  protected ClientPopupScreen(Text title) {
    super(title);
  }

  public static boolean matchesState() {
    return INSTANCE != null;
  }

  public static void setINSTANCE(ClientPopupScreen INSTANCE2) {
    INSTANCE = INSTANCE2;
  }

  public static void updateINSTANCE(ClientPopupScreen clientPopupScreen) {
    if (INSTANCE == clientPopupScreen) {
      Object value = null;
      INSTANCE = (ClientPopupScreen) value;
    }
  }

  protected void onClosingOverlayDropped() {}

  public static void renderScreen(DrawContext drawContext) {
    LegacyClickGuiScreen.ensureInitialized();
    ClientPopupScreen clientPopupScreen = INSTANCE;
    if (clientPopupScreen != null) {
      MinecraftClient instance = MinecraftClient.getInstance();
      if (instance.currentScreen == null && instance.world != null && !instance.options.hudHidden) {
        Render2D.getBatchedBlurRenderer(drawContext);
        clientPopupScreen.renderScreen(drawContext, 0, 0, 0.0F);
        Render2D.flush();
        SharedGuiCompositor.createNewRootLayer(drawContext);
      } else {
        onClosingOverlayDroppedForINSTANCE();
      }
    }
  }

  @Override
  public void renderBackground(
      DrawContext drawContext, int intValue, int intValue2, float floatValue) {}

  @Override
  public final void render(DrawContext drawContext, int intValue, int intValue2, float floatValue) {
    Render2D.getBatchedBlurRenderer(drawContext);
    LegacyClickGuiScreen.ensureInitialized();
    this.renderScreen(drawContext, intValue, intValue2, floatValue);
    Render2D.flush();
    SharedGuiCompositor.createNewRootLayer(drawContext);
    FeatureModule.ensureInitialized();
  }

  @Override
  public boolean shouldPause() {
    return false;
  }

  public static void onClosingOverlayDroppedForINSTANCE() {
    ClientPopupScreen clientPopupScreen = INSTANCE;
    LegacyClickGuiScreen.ensureInitialized();
    Object value = null;
    INSTANCE = (ClientPopupScreen) value;
    if (clientPopupScreen != null) {
      clientPopupScreen.onClosingOverlayDropped();
    }
  }

  protected abstract void renderScreen(
      DrawContext drawContext, int intValue, int intValue2, float floatValue);
}
