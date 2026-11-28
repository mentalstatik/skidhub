package water.client.mixin;

import net.minecraft.client.gui.DrawContext;
import org.spongepowered.asm.mixin.Unique;
import water.client.internal.ShulkerTooltipAccess;

@org.spongepowered.asm.mixin.Mixin(DrawContext.class)
public abstract class DrawContextGetMouseXMixin implements ShulkerTooltipAccess {
  @Unique private int waterclient_shulkerPreviewMouseX = Integer.MIN_VALUE;
  @Unique private int waterclient_shulkerPreviewMouseY = Integer.MIN_VALUE;

  @Override
  public int waterclient_getMouseX() {
    return this.waterclient_shulkerPreviewMouseX;
  }

  @Override
  public int waterclient_getMouseY() {
    return this.waterclient_shulkerPreviewMouseY;
  }

  @Override
  public void waterclient_setMouse(
      int waterclient_shulkerPreviewMouseX2, int waterclient_shulkerPreviewMouseY2) {
    this.waterclient_shulkerPreviewMouseX = waterclient_shulkerPreviewMouseX2;
    this.waterclient_shulkerPreviewMouseY = waterclient_shulkerPreviewMouseY2;
  }
}
