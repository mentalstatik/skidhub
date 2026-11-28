package water.client.mixin;

import net.minecraft.client.gui.render.state.GuiRenderState;
import net.minecraft.client.gui.render.state.ItemGuiElementRenderState;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import water.client.internal.ChunkFinderHud;

@org.spongepowered.asm.mixin.Mixin(GuiRenderState.class)
public class GuiRenderStateCaptureToastItemMixin {
  @Inject(method = "addItem", at = @At("HEAD"))
  private void water$captureToastItem(
      ItemGuiElementRenderState itemGuiElementRenderState, CallbackInfo callbackInfo) {
    ChunkFinderHud.applyChunkFinderHud(itemGuiElementRenderState);
  }
}
