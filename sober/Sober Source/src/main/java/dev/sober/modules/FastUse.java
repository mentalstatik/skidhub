package dev.sober.modules;

import dev.sober.mixin.MinecraftClientAccessor;
import dev.sober.module.Category;
import dev.sober.module.Module;
import dev.sober.setting.EnumSetting;
import dev.sober.setting.Setting;
import net.minecraft.item.Items;

public class FastUse extends Module {
   private final Setting<FastUse.Mode> mode = this.add(
      new EnumSetting<>(
         "Mode", "All places and throws every item as fast as possible. Xp Bottles only speeds up throwing experience bottles.", FastUse.Mode.All
      )
   );

   public FastUse() {
      super("Fast Use", "Removes the delay between placing blocks and throwing items while you hold right click.", Category.COMBAT);
   }

   @Override
   public void onTick() {
      if (mc.player != null) {
         MinecraftClientAccessor client = (MinecraftClientAccessor)mc;
         if (client.sober$getItemUseCooldown() > 0) {
            if (this.mode.get() != FastUse.Mode.XpBottles
               || mc.player.getMainHandStack().isOf(Items.EXPERIENCE_BOTTLE)
               || mc.player.getOffHandStack().isOf(Items.EXPERIENCE_BOTTLE)) {
               client.sober$setItemUseCooldown(0);
            }
         }
      }
   }

   @Override
   public String getInfoString() {
      return this.mode.get().toString();
   }

   public enum Mode {
      All("All"),
      XpBottles("Xp Bottles");

      private final String title;

      Mode(String title) {
         this.title = title;
      }

      @Override
      public String toString() {
         return this.title;
      }
   }
}
