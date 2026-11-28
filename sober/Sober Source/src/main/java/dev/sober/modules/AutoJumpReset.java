package dev.sober.modules;

import dev.sober.module.Category;
import dev.sober.module.Module;
import dev.sober.setting.IntSetting;
import dev.sober.setting.Setting;
import java.util.concurrent.ThreadLocalRandom;

public class AutoJumpReset extends Module {
   private final Setting<Integer> chance = this.add(new IntSetting("Chance", "How often it jumps when you get hit, in percent.", 100, 1, 100));
   private final Setting<Integer> delay = this.add(new IntSetting("Delay", "Ticks to wait after the hit before jumping.", 0, 0, 3));
   private boolean holding;

   public AutoJumpReset() {
      super("Auto Jump Reset", "Jumps right when you take a hit, so you take less knockback.", Category.COMBAT);
   }

   @Override
   public void onDisable() {
      this.release();
   }

   @Override
   public void onTick() {
      if (mc.player == null || mc.currentScreen != null) {
         this.release();
      } else if (this.holding) {
         this.release();
      } else if (mc.player.hurtTime != 0 && mc.player.hurtTime == mc.player.maxHurtTime - 1 - this.delay.get()) {
         if (mc.player.isOnGround() && !mc.player.isTouchingWater() && !mc.player.isInLava()) {
            if (ThreadLocalRandom.current().nextInt(100) < this.chance.get()) {
               mc.options.jumpKey.setPressed(true);
               this.holding = true;
            }
         }
      }
   }

   private void release() {
      if (this.holding) {
         this.holding = false;
         mc.options.jumpKey.setPressed(false);
      }
   }
}
