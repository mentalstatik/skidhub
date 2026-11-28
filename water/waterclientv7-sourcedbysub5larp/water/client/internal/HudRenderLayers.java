package water.client.internal;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.ProgressScreen;
import net.minecraft.client.gui.screen.ReconfiguringScreen;
import net.minecraft.client.gui.screen.SplashOverlay;
import net.minecraft.client.gui.screen.multiplayer.ConnectScreen;
import net.minecraft.client.gui.screen.world.LevelLoadingScreen;

public final class HudRenderLayers {
  private HudRenderLayers() {}

  public static boolean canOverlay(MinecraftClient client) {
    GuiSamplers.ensureInitialized();
    if (client == null) {
      return false;
    } else {
      return client.getOverlay() instanceof SplashOverlay
          ? true
          : client.currentScreen instanceof LevelLoadingScreen
              || client.currentScreen instanceof ConnectScreen
              || client.currentScreen instanceof ProgressScreen
              || client.currentScreen instanceof ReconfiguringScreen;
    }
  }
}
