package water.client.mixin;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.hud.InGameHud;
import net.minecraft.client.render.RenderTickCounter;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import water.client.legacy.module.BetterMinecraftModule;

@org.spongepowered.asm.mixin.Mixin(InGameHud.class)
public abstract class InGameHudAnimateHotbarSelectionMixin {
  @ModifyArg(
      method = "renderHotbar",
      at =
          @At(
              value = "INVOKE",
              target =
                  "Lnet/minecraft/client/gui/DrawContext;drawGuiTexture(Lcom/mojang/blaze3d/pipeline/RenderPipeline;Lnet/minecraft/util/Identifier;IIII)V",
              ordinal = 1),
      index = 2,
      require = 0)
  private int waterclient_animateHotbarSelection(int intValue) {
    return BetterMinecraftModule.canINSTANCE(intValue);
  }

  @WrapMethod(method = "renderMainHud")
  private void waterclient_liftHotbarWithChat(
      DrawContext drawContext, RenderTickCounter renderTickCounter, Operation<Void> operation) {
    float amount = BetterMinecraftModule.computeAmount();
    if (amount <= 0.01F) {
      operation.call(drawContext, renderTickCounter);
    } else {
      drawContext.getMatrices().pushMatrix();
      drawContext.getMatrices().translate(0.0F, -amount);
      try {
        operation.call(drawContext, renderTickCounter);
      } finally {
        drawContext.getMatrices().popMatrix();
      }
    }
  }
}
