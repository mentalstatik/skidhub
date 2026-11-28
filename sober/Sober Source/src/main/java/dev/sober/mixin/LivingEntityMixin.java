package dev.sober.mixin;

import dev.sober.SoberClient;
import dev.sober.modules.SwingAnimations;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(LivingEntity.class)
public abstract class LivingEntityMixin {
   @Inject(method = "getHandSwingDuration", at = @At("RETURN"), cancellable = true, require = 0)
   private void sober$swingDuration(CallbackInfoReturnable<Integer> cir) {
      if (((Object)this) == MinecraftClient.getInstance().player) {
         SwingAnimations module = SoberClient.MODULES.get(SwingAnimations.class);
         if (module != null && module.isActive()) {
            cir.setReturnValue(module.duration(cir.getReturnValueI()));
         }
      }
   }
}
