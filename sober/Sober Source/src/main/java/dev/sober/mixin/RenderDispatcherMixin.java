package dev.sober.mixin;

import dev.sober.sky.ItemAuraRenderer;
import net.minecraft.client.render.command.RenderDispatcher;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(RenderDispatcher.class)
public abstract class RenderDispatcherMixin {
   @Inject(method = "render", at = @At("TAIL"))
   private void sober$afterFeatures(CallbackInfo ci) {
      try {
         ItemAuraRenderer.afterFeatures();
      } catch (RuntimeException var3) {
      }
   }
}
