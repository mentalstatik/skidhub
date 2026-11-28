package dev.sober.mixin.feature;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import dev.sober.modules.Fly;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.Entity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(Entity.class)
public abstract class FlyEntityMixin {
   @ModifyReturnValue(method = "isTouchingWater", at = @At("RETURN"))
   private boolean sober$flyIsInWater(boolean original) {
      return original && !this.sober$flyAffects();
   }

   @ModifyReturnValue(method = "isInLava", at = @At("RETURN"))
   private boolean sober$flyIsInLava(boolean original) {
      return original && !this.sober$flyAffects();
   }

   @ModifyExpressionValue(method = "updateSwimming", at = @At(value = "INVOKE", target = "Lnet/minecraft/entity/Entity;isSubmergedInWater()Z"))
   private boolean sober$flyIsUnderWater(boolean original) {
      return original && !this.sober$flyAffects();
   }

   @Unique
   private boolean sober$flyAffects() {
      return Fly.active != null && ((Object)this) == MinecraftClient.getInstance().player;
   }
}
