package water.client.mixin;

import net.minecraft.client.gui.hud.InGameOverlayRenderer;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.texture.Sprite;
import net.minecraft.client.util.math.MatrixStack;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import water.client.legacy.module.NoRenderModule;

@org.spongepowered.asm.mixin.Mixin(InGameOverlayRenderer.class)
public abstract class InGameOverlayRendererMixin {
  @Inject(method = "renderFireOverlay", at = @At("HEAD"), cancellable = true, require = 0)
  private static void waterclient_noRenderFire(
      MatrixStack matrixStack,
      VertexConsumerProvider vertexConsumerProvider,
      Sprite sprite,
      CallbackInfo callbackInfo) {
    if (NoRenderModule.isElements("Огонь")) {
      callbackInfo.cancel();
    }
  }
}
