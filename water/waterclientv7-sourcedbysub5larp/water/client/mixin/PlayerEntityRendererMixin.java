package water.client.mixin;

import net.minecraft.client.render.entity.PlayerEntityRenderer;
import net.minecraft.client.render.entity.state.PlayerEntityRenderState;
import net.minecraft.entity.PlayerLikeEntity;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import water.client.internal.EmotionAnimator;

@org.spongepowered.asm.mixin.Mixin(PlayerEntityRenderer.class)
public abstract class PlayerEntityRendererMixin {
  @Inject(
      method =
          "updateRenderState(Lnet/minecraft/entity/PlayerLikeEntity;Lnet/minecraft/client/render/entity/state/PlayerEntityRenderState;F)V",
      at = @At("TAIL"))
  private void waterclient_extractEmotion(
      PlayerLikeEntity playerLikeEntity,
      PlayerEntityRenderState playerEntityRenderState,
      float floatValue,
      CallbackInfo callbackInfo) {
    EmotionAnimator.secondaryInitialize();
  }
}
