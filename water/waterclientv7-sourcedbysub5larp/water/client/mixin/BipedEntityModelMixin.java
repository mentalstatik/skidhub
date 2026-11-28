package water.client.mixin;

import net.minecraft.client.render.entity.model.BipedEntityModel;
import net.minecraft.client.render.entity.state.BipedEntityRenderState;
import net.minecraft.client.render.entity.state.PlayerEntityRenderState;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import water.client.internal.EmotionAnimator;

@org.spongepowered.asm.mixin.Mixin(BipedEntityModel.class)
public abstract class BipedEntityModelMixin {
  @Inject(method = "setAngles", at = @At("TAIL"), require = 0)
  private void waterclient_applyEmotion(
      BipedEntityRenderState bipedEntityRenderState, CallbackInfo callbackInfo) {
    if (bipedEntityRenderState instanceof PlayerEntityRenderState) {
      EmotionAnimator.tertiaryInitialize();
    }
  }
}
