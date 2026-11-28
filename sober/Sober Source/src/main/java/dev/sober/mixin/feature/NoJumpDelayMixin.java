package dev.sober.mixin.feature;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import dev.sober.modules.NoJumpDelay;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(LivingEntity.class)
public abstract class NoJumpDelayMixin {
   @Shadow
   private int jumpingCooldown;

   @WrapOperation(method = "tickMovement", at = @At(value = "FIELD", target = "Lnet/minecraft/entity/LivingEntity;jumpingCooldown:I", opcode = 181))
   private void sober$noJumpDelay(LivingEntity self, int ticks, Operation<Void> original) {
      NoJumpDelay module = NoJumpDelay.active;
      if (module != null && ticks > this.jumpingCooldown && self == MinecraftClient.getInstance().player) {
         ticks = module.rearm(ticks);
      }

      original.call(new Object[]{self, ticks});
   }
}
