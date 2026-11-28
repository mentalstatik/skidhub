package dev.sober.mixin.feature;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import dev.sober.modules.TridentBoost;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.TridentItem;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(TridentItem.class)
public abstract class TridentBoostMixin {
   @WrapOperation(method = "onStoppedUsing", at = @At(value = "INVOKE", target = "Lnet/minecraft/entity/player/PlayerEntity;addVelocity(DDD)V"), require = 0)
   private void sober$tridentBoostPush(PlayerEntity player, double x, double y, double z, Operation<Void> original) {
      double multiplier = TridentBoost.riptideMultiplier();
      original.call(new Object[]{player, x * multiplier, y * multiplier, z * multiplier});
   }

   @ModifyExpressionValue(method = "use", at = @At(value = "INVOKE", target = "Lnet/minecraft/entity/player/PlayerEntity;isTouchingWaterOrRain()Z"), require = 0)
   private boolean sober$tridentBoostUseOutOfWater(boolean original) {
      return original || TridentBoost.allowOutOfWater();
   }

   @ModifyExpressionValue(method = "onStoppedUsing", at = @At(value = "INVOKE", target = "Lnet/minecraft/entity/player/PlayerEntity;isTouchingWaterOrRain()Z"), require = 0)
   private boolean sober$tridentBoostReleaseOutOfWater(boolean original) {
      return original || TridentBoost.allowOutOfWater();
   }
}
