package dev.sober.modules;

import dev.sober.module.Category;
import dev.sober.module.Module;
import dev.sober.setting.EnumSetting;
import dev.sober.setting.IntSetting;
import dev.sober.setting.Setting;
import java.util.Locale;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.decoration.ArmorStandEntity;
import net.minecraft.entity.player.PlayerEntity;

public class Hitbox extends Module {
   private static volatile Hitbox instance;
   private final Setting<Integer> expand = this.add(new IntSetting("Expand", "Extra size around every hitbox, in hundredths of a block.", 20, 1, 100));
   private final Setting<Hitbox.Targets> targets = this.add(new EnumSetting<>("Targets", "Whose hitboxes get bigger.", Hitbox.Targets.Players));

   public Hitbox() {
      super("Hitbox", "Makes the hitboxes of players and mobs bigger, so they are easier to hit.", Category.COMBAT);
      instance = this;
   }

   public static float extra(Entity entity) {
      Hitbox module = instance;
      if (module != null && module.isActive() && entity != mc.player && entity instanceof LivingEntity && !(entity instanceof ArmorStandEntity)) {
         boolean player = entity instanceof PlayerEntity;

         boolean wanted = switch ((Hitbox.Targets)module.targets.get()) {
            case Players -> player;
            case Mobs -> !player;
            case All -> true;
         };
         return wanted ? module.expand.get().intValue() / 100.0F : 0.0F;
      } else {
         return 0.0F;
      }
   }

   @Override
   public String getInfoString() {
      return String.format(Locale.ROOT, "%.2f", this.expand.get().intValue() / 100.0F);
   }

   public enum Targets {
      Players,
      Mobs,
      All;
   }
}
