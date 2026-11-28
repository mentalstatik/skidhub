package water.client.internal;

import net.minecraft.client.gui.screen.Screen;

public final class ScreenOpenEvent extends CancellableEvent {
  private final Screen screen;

  public ScreenOpenEvent(Screen screen2) {
    this.screen = screen2;
  }

  public Screen getScreen() {
    return this.screen;
  }
}
