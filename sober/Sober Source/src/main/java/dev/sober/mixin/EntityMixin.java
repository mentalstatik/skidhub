package dev.sober.mixin;

import dev.sober.modules.Boatfly;
import net.minecraft.entity.Entity;
import net.minecraft.entity.MovementType;
import net.minecraft.util.math.Vec3d;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Entity.class)
public class EntityMixin {
   @Inject(method = "move", at = @At("HEAD"), cancellable = true)
   private void sober$move(MovementType type, Vec3d movement, CallbackInfo ci) {
      if (Boatfly.move(((Entity)(Object)this), type)) {
         ci.cancel();
      }
   }
}
