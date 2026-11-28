package dev.sober.mixin.feature;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import dev.sober.modules.EntityControl;
import net.minecraft.client.network.ClientPlayerEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(ClientPlayerEntity.class)
public abstract class EntityControlPlayerMixin {
   @ModifyReturnValue(method = "getMountJumpStrength", at = @At("RETURN"))
   private float sober$maxMountJump(float original) {
      return EntityControl.maxJump() ? 1.0F : original;
   }
}
