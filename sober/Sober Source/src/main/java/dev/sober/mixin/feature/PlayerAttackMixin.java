package dev.sober.mixin.feature;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import dev.sober.event.impl.PlayerAttackEntityEvent;
import dev.sober.modules.Fly;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(PlayerEntity.class)
public abstract class PlayerAttackMixin {
   @Inject(method = "attack", at = @At("HEAD"))
   private void sober$onAttack(Entity target, CallbackInfo ci) {
      if (((Object)this) == MinecraftClient.getInstance().player) {
         PlayerAttackEntityEvent.dispatch(target);
      }
   }

   @ModifyReturnValue(method = "getOffGroundSpeed", at = @At("RETURN"))
   private float sober$flySpeed(float original) {
      Fly fly = Fly.active;
      if (fly == null) {
         return original;
      } else {
         ClientPlayerEntity player = MinecraftClient.getInstance().player;
         if (player != null && ((Object)this) == player) {
            float override = fly.getOffGroundSpeed(player);
            return override != -1.0F ? override : original;
         } else {
            return original;
         }
      }
   }
}
