package water.client.internal;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.render.RenderTickCounter;

public final class GuiRenderEvent extends Event {
  private final DrawContext drawContext;
  private final RenderTickCounter renderTickCounter;

  public GuiRenderEvent(DrawContext drawContext2, RenderTickCounter renderTickCounter2) {
    this.drawContext = drawContext2;
    this.renderTickCounter = renderTickCounter2;
  }

  public RenderTickCounter getRenderTickCounter() {
    return this.renderTickCounter;
  }

  public DrawContext getDrawContext() {
    return this.drawContext;
  }

  public float getTickProgress() {
    return this.renderTickCounter.getTickProgress(true);
  }
}
