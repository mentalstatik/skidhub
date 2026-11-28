package dev.sober.mixin.feature;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import dev.sober.modules.ElytraFly;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(LivingEntity.class)
public abstract class ElytraFlyMixin {
   @ModifyReturnValue(method = "isGliding", at = @At("RETURN"))
   private boolean sober$elytraFlyIsFallFlying(boolean original) {
      ElytraFly module = ElytraFly.active;
      if (module == null) {
         return original;
      }

      MinecraftClient mc = MinecraftClient.getInstance();
      ClientPlayerEntity player = mc.player;
      return ((Object)this) == player && mc.isOnThread() ? module.modifyFallFlying(player, original) : original;
   }
}
