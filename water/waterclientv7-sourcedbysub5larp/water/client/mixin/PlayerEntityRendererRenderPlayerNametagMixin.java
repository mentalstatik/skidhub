package water.client.mixin;

import net.minecraft.client.render.command.OrderedRenderCommandQueue;
import net.minecraft.client.render.entity.PlayerEntityRenderer;
import net.minecraft.client.render.entity.state.PlayerEntityRenderState;
import net.minecraft.client.render.state.CameraRenderState;
import net.minecraft.client.util.math.MatrixStack;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import water.client.internal.ChatGlyphCache;

@org.spongepowered.asm.mixin.Mixin(PlayerEntityRenderer.class)
public class PlayerEntityRendererRenderPlayerNametagMixin {
  @Inject(method = "renderLabelIfPresent", at = @At("HEAD"), cancellable = true)
  private void water$renderPlayerNametag(
      PlayerEntityRenderState playerEntityRenderState,
      MatrixStack matrixStack,
      OrderedRenderCommandQueue orderedRenderCommandQueue,
      CameraRenderState cameraRenderState,
      CallbackInfo callbackInfo) {
    if (ChatGlyphCache.matchesEntityRenderState(playerEntityRenderState)) {
      callbackInfo.cancel();
    }
  }
}
