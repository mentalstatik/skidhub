package su.catlean.api.addon.feature;

import net.minecraft.world.entity.Entity
import net.minecraft.world.phys.Vec3

public abstract class AddonAuraRotation {
   open fun AddonAuraRotation() {
   }

   public abstract fun getRotation(target: Entity, currentRotation: Rotation, attackTick: Boolean): Rotation {
   }

   public abstract fun getPoint(target: Entity): Vec3 {
   }

   public open fun needRayCast(): Boolean {
      return true;
   }

   public open fun needExtend(): Boolean {
      return true;
   }
}
