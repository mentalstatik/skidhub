package dev.sober.mixin.feature;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import dev.sober.modules.EntityControl;
import net.minecraft.entity.mob.MobEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(MobEntity.class)
public abstract class EntityControlMobMixin {
   @ModifyReturnValue(method = "hasSaddleEquipped", at = @At("RETURN"))
   private boolean sober$entityControlSpoofSaddle(boolean original) {
      return original || EntityControl.spoofSaddle();
   }
}
