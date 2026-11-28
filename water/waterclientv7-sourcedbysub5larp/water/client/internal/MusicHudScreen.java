package water.client.internal;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.input.KeyInput;
import net.minecraft.text.Text;
import water.client.module.features.MusicHUDModule;

public final class MusicHudScreen extends Screen {
  public final Screen screen;
  private static final String elementCodec = "Music HUD";

  public MusicHudScreen(Screen screen2) {
    super(Text.literal(elementCodec));
    this.screen = screen2;
  }

  @Override
  public void render(DrawContext drawContext, int intValue, int intValue2, float floatValue) {}

  @Override
  public void renderBackground(
      DrawContext drawContext, int intValue, int intValue2, float floatValue) {}

  @Override
  public boolean shouldPause() {
    return false;
  }

  @Override
  public boolean keyPressed(KeyInput keyInput) {
    BlockSelectionController.getFeatureModuleArray();
    if (keyInput.key() == 256) {
      this.close();
    }
    return true;
  }

  @Override
  public void close() {
    MusicHUDModule.resetCountForINSTANCE();
    this.client.setScreen(this.screen);
  }

  @Override
  public void removed() {
    MusicHUDModule.resetCountForINSTANCE();
  }
}
