package dev.sober.mixin.feature;

import com.llamalad7.mixinextras.sugar.Local;
import dev.sober.modules.Speed;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.entity.MovementType;
import net.minecraft.util.math.Vec3d;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

@Mixin(ClientPlayerEntity.class)
public abstract class SpeedMixin {
   @ModifyVariable(method = "move", at = @At("HEAD"), argsOnly = true)
   private Vec3d sober$speedMove(Vec3d movement, @Local(argsOnly = true) MovementType type) {
      Speed speed = Speed.active;
      return speed != null && type == MovementType.SELF ? speed.onSelfMove(((ClientPlayerEntity)(Object)this), movement) : movement;
   }
}
