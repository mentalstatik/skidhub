package com.nexonclient.combat;

import com.nexonclient.modules.combat.AntiKnockbackModule;
import com.nexonclient.modules.combat.VelocityModule;
import net.minecraft.util.math.Vec3d;

public final class Knockback {
   private Knockback() {
   }

   public static double[] multipliers(boolean explosion) {
      AntiKnockbackModule anti = AntiKnockbackModule.getActive();
      if (anti != null) {
         return new double[]{anti.horizontal.get() ? 0.0 : 1.0, anti.vertical.get() ? 0.0 : 1.0};
      } else {
         VelocityModule v = VelocityModule.getActive();
         return v == null || explosion && !v.explosions.get() ? null : new double[]{v.horizontal.getFloat() / 100.0, v.vertical.getFloat() / 100.0};
      }
   }

   public static Vec3d scale(Vec3d vel, double[] m) {
      return new Vec3d(vel.x * m[0], vel.y * m[1], vel.z * m[0]);
   }
}
