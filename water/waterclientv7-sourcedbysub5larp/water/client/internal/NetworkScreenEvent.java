package water.client.internal;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.gui.screen.Screen;

@Environment(EnvType.CLIENT)
public class NetworkScreenEvent extends AlternateCancellableEvent {
  private Screen screen;
  private int windowId;

  public Screen getScreen() {
    return this.screen;
  }

  public int getWindowId() {
    return this.windowId;
  }

  public NetworkScreenEvent(Screen screen2, int windowId2) {
    this.screen = screen2;
    this.windowId = windowId2;
  }
}
