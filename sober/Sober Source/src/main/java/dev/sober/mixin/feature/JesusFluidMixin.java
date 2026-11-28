package dev.sober.mixin.feature;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import dev.sober.modules.Jesus;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.LivingEntity;
import net.minecraft.fluid.FluidState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(LivingEntity.class)
public abstract class JesusFluidMixin {
   @ModifyReturnValue(method = "canWalkOnFluid", at = @At("RETURN"))
   private boolean sober$jesusCanStandOnFluid(boolean original, FluidState fluidState) {
      if (original) {
         return true;
      }

      Jesus jesus = Jesus.active;
      return jesus != null && ((Object)this) == MinecraftClient.getInstance().player ? jesus.canWalkOnFluid(fluidState) : false;
   }
}
