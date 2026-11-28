package dev.sober.modules;

import dev.sober.module.Category;
import dev.sober.module.Module;
import dev.sober.setting.BoolSetting;
import dev.sober.setting.IntSetting;
import dev.sober.setting.Setting;
import net.minecraft.util.math.Vec3d;

public class Velocity extends Module {
   private static volatile Velocity instance;
   private final Setting<Integer> horizontal = this.add(
      new IntSetting("Horizontal", "How much of the sideways knockback you still take, in percent.", 0, 0, 100)
   );
   private final Setting<Integer> vertical = this.add(new IntSetting("Vertical", "How much of the upward knockback you still take, in percent.", 0, 0, 100));
   private final Setting<Boolean> explosions = this.add(new BoolSetting("Explosions", "Also takes away the push of explosions.", true));

   public Velocity() {
      super("Velocity", "Takes away the knockback you get from hits and explosions.", Category.MOVEMENT);
      instance = this;
   }

   private static Velocity active() {
      Velocity module = instance;
      return module != null && module.isActive() && mc.player != null ? module : null;
   }

   public static void onKnockback(int entityId, Vec3d velocity) {
      Velocity module = active();
      if (module != null && entityId == mc.player.getId()) {
         double h = module.horizontal.get().intValue() / 100.0;
         double v = module.vertical.get().intValue() / 100.0;
         mc.player.setVelocity(velocity.x * h, velocity.y * v, velocity.z * h);
      }
   }

   public static Vec3d onExplosion(Vec3d before, Vec3d after) {
      Velocity module = active();
      if (module != null && module.explosions.get()) {
         double h = module.horizontal.get().intValue() / 100.0;
         double v = module.vertical.get().intValue() / 100.0;
         Vec3d push = after.subtract(before);
         return before.add(push.x * h, push.y * v, push.z * h);
      } else {
         return after;
      }
   }

   @Override
   public String getInfoString() {
      return this.horizontal.get() + "% " + this.vertical.get() + "%";
   }
}
