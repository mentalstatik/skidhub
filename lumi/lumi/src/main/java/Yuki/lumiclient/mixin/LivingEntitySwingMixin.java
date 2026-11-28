package Yuki.lumiclient.mixin;

import Yuki.lumiclient.LumiClient;
import Yuki.lumiclient.module.ModuleManager;
import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import net.minecraft.entity.LivingEntity;
import net.minecraft.client.MinecraftClient;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin({LivingEntity.class})
public class LivingEntitySwingMixin {
   @ModifyReturnValue(
      method = {"getHandSwingDuration"},
      at = {@At("RETURN")}
   )
   private int lumiclient$swingSpeed(int original) {
      LivingEntity self = (LivingEntity)(Object)this;
      if (MinecraftClient.getInstance().player != self) {
         return original;
      } else {
         ModuleManager modules = LumiClient.modules();
         if (modules != null && modules.swingSpeed != null && modules.swingSpeed.isEnabled()) {
            float multiplier = modules.swingSpeed.multiplier();
            return multiplier <= 0.01F ? original : Math.max(1, Math.round((float)original / multiplier));
         } else {
            return original;
         }
      }
   }
}
