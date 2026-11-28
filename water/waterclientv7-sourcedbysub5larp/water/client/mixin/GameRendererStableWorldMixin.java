package water.client.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.client.render.GameRenderer;
import net.minecraft.client.util.math.MatrixStack;
import org.spongepowered.asm.mixin.injection.At;
import water.client.module.features.ViewBobbingModule;

@org.spongepowered.asm.mixin.Mixin(GameRenderer.class)
public class GameRendererStableWorldMixin {
  @WrapOperation(
      method = "renderWorld",
      at =
          @At(
              value = "INVOKE",
              target =
                  "Lnet/minecraft/client/render/GameRenderer;bobView(Lnet/minecraft/client/util/math/MatrixStack;F)V"))
  private void water$stableWorld(
      GameRenderer gameRenderer,
      MatrixStack matrixStack,
      float floatValue,
      Operation<Void> operation) {
    if (!ViewBobbingModule.isEnabledForStableTracersSetting()) {
      operation.call(gameRenderer, matrixStack, floatValue);
    }
  }
}
