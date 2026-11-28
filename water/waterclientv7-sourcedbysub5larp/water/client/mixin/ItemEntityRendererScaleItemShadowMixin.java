package water.client.mixin;

import net.minecraft.client.render.entity.ItemEntityRenderer;
import net.minecraft.client.render.entity.state.ItemEntityRenderState;
import net.minecraft.entity.ItemEntity;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import water.client.legacy.module.ItemPhysicsModule;

@org.spongepowered.asm.mixin.Mixin(ItemEntityRenderer.class)
public abstract class ItemEntityRendererScaleItemShadowMixin {
  @Inject(
      method =
          "updateRenderState(Lnet/minecraft/entity/ItemEntity;Lnet/minecraft/client/render/entity/state/ItemEntityRenderState;F)V",
      at = @At("TAIL"))
  private void waterclient_scaleItemShadow(
      ItemEntity itemEntity,
      ItemEntityRenderState itemEntityRenderState,
      float floatValue,
      CallbackInfo callbackInfo) {
    ItemPhysicsModule instanceForINSTANCE = ItemPhysicsModule.getINSTANCEForINSTANCE();
    if (instanceForINSTANCE != null
        && instanceForINSTANCE.isEnabled()
        && instanceForINSTANCE.isPhysics()) {
      float enabledForSizeSetting = instanceForINSTANCE.isEnabledForSizeSetting();
      if (Math.abs(enabledForSizeSetting - 1.0F) > 0.001F) {
        itemEntityRenderState.shadowRadius *= enabledForSizeSetting;
      }
    }
  }
}
