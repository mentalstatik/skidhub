package dev.sober.mixin.feature;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import dev.sober.modules.Jesus;
import net.minecraft.block.PowderSnowBlock;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.Entity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(PowderSnowBlock.class)
public abstract class JesusPowderSnowMixin {
   @ModifyReturnValue(method = "canWalkOnPowderSnow", at = @At("RETURN"))
   private static boolean sober$jesusWalkOnPowderSnow(boolean original, Entity entity) {
      if (original) {
         return true;
      }

      Jesus jesus = Jesus.active;
      return jesus != null && entity == MinecraftClient.getInstance().player && jesus.canWalkOnPowderSnow();
   }
}
