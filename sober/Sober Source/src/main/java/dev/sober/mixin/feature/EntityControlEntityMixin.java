package dev.sober.mixin.feature;

import dev.sober.modules.entitycontrol.EntityControlVehicleHook;
import net.minecraft.entity.Entity;
import net.minecraft.entity.MovementType;
import net.minecraft.util.math.Vec3d;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

@Mixin(Entity.class)
public abstract class EntityControlEntityMixin {
   @ModifyVariable(method = "move", at = @At("HEAD"), argsOnly = true)
   private Vec3d sober$entityControlVehicleMove(Vec3d movement, MovementType type) {
      return !EntityControlVehicleHook.anyActive ? movement : EntityControlVehicleHook.onEntityMove(((Entity)(Object)this), type, movement);
   }
}
