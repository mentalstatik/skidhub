package dev.sober.mixin.feature;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import dev.sober.modules.Fly;
import net.minecraft.client.network.ClientPlayerEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(ClientPlayerEntity.class)
public abstract class FlyPlayerMixin {
   @ModifyReturnValue(method = "isSneaking", at = @At("RETURN"))
   private boolean sober$flyNoSneak(boolean original) {
      if (!original) {
         return false;
      }

      Fly fly = Fly.active;
      return fly == null || !fly.noSneak();
   }

   @ModifyExpressionValue(method = "tickMovement", at = @At(value = "INVOKE", target = "Lnet/minecraft/entity/player/PlayerAbilities;getFlySpeed()F"))
   private float sober$flyFreecamVertical(float original) {
      Fly fly = Fly.active;
      return fly != null && fly.suppressFlightVerticalInput() ? 0.0F : original;
   }
}
