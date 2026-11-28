package water.client.mixin;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.client.render.command.OrderedRenderCommandQueue;
import net.minecraft.client.render.entity.feature.ElytraFeatureRenderer;
import net.minecraft.client.render.entity.state.BipedEntityRenderState;
import net.minecraft.client.render.entity.state.PlayerEntityRenderState;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.Entity;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import water.client.legacy.module.CustomizationModule;

@org.spongepowered.asm.mixin.Mixin(ElytraFeatureRenderer.class)
public abstract class ElytraFeatureRendererMixin {
  @Inject(method = "render", at = @At("HEAD"), cancellable = true, require = 0)
  private void waterclient_hideElytra(
      MatrixStack matrixStack,
      OrderedRenderCommandQueue orderedRenderCommandQueue,
      int intValue,
      BipedEntityRenderState bipedEntityRenderState,
      float floatValue,
      float floatValue2,
      CallbackInfo callbackInfo) {
    if (bipedEntityRenderState instanceof PlayerEntityRenderState playerEntityRenderState) {
      CustomizationModule instanceForINSTANCE = CustomizationModule.getINSTANCEForINSTANCE();
      if (instanceForINSTANCE != null) {
        MinecraftClient instance = MinecraftClient.getInstance();
        if (instance.world != null) {
          Entity entityById = instance.world.getEntityById(playerEntityRenderState.id);
          if (entityById instanceof AbstractClientPlayerEntity
              && instanceForINSTANCE.isWings((AbstractClientPlayerEntity) entityById)) {
            callbackInfo.cancel();
          }
        }
      }
    }
  }
}
