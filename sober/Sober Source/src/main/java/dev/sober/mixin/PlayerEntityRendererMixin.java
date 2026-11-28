package dev.sober.mixin;

import dev.sober.modules.Capes;
import dev.sober.modules.NameTags;
import net.minecraft.client.render.entity.PlayerEntityRenderer;
import net.minecraft.client.render.entity.state.PlayerEntityRenderState;
import net.minecraft.entity.PlayerLikeEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(PlayerEntityRenderer.class)
public abstract class PlayerEntityRendererMixin {
   @Inject(method = "hasLabel(Lnet/minecraft/entity/PlayerLikeEntity;D)Z", at = @At("RETURN"), cancellable = true, require = 0)
   private void sober$ownTag(PlayerLikeEntity entity, double distance, CallbackInfoReturnable<Boolean> cir) {
      if (!cir.getReturnValueZ() && NameTags.showOwnTag(entity)) {
         cir.setReturnValue(true);
      }
   }

   @Inject(method = "updateRenderState(Lnet/minecraft/entity/PlayerLikeEntity;Lnet/minecraft/client/render/entity/state/PlayerEntityRenderState;F)V", at = @At("TAIL"))
   private void sober$fakeRole(PlayerLikeEntity entity, PlayerEntityRenderState state, float tickProgress, CallbackInfo ci) {
      state.displayName = NameTags.decorate(entity, state.displayName);
      Capes.apply(entity, state);
   }
}
