package dev.sober.mixin.feature;

import dev.sober.module.ModuleRegistry;
import dev.sober.modules.SkinChange;
import net.minecraft.client.render.entity.PlayerEntityRenderer;
import net.minecraft.client.render.entity.state.PlayerEntityRenderState;
import net.minecraft.entity.PlayerLikeEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value = PlayerEntityRenderer.class, priority = 1500)
public abstract class SkinChangeRendererMixin {
   @Inject(method = "updateRenderState", at = @At("TAIL"))
   private void sober$applySkin(PlayerLikeEntity entity, PlayerEntityRenderState state, float partialTick, CallbackInfo ci) {
      SkinChange module = ModuleRegistry.get(SkinChange.class);
      if (module != null && module.isEnabled()) {
         state.skinTextures = module.skinFor(state.id, state.skinTextures);
      }
   }
}
