package dev.sober.mixin.feature;

import dev.sober.modules.Hitbox;
import net.minecraft.entity.Entity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Entity.class)
public abstract class HitboxMixin {
   @Inject(method = "getTargetingMargin", at = @At("RETURN"), cancellable = true)
   private void sober$growHitbox(CallbackInfoReturnable<Float> cir) {
      float extra = Hitbox.extra((Entity)(Object)this);
      if (extra > 0.0F) {
         cir.setReturnValue(cir.getReturnValueF() + extra);
      }
   }
}
