package dev.sober.modules;

import dev.sober.module.Category;
import dev.sober.module.Module;
import dev.sober.setting.BoolSetting;
import dev.sober.setting.IntSetting;
import dev.sober.setting.Setting;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.registry.tag.ItemTags;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.EntityHitResult;

public class ShieldBreaker extends Module {
   private final Setting<Integer> delay = this.add(new IntSetting("Delay", "Ticks between two shield breaks.", 4, 0, 20));
   private final Setting<Boolean> switchBack = this.add(new BoolSetting("Switch Back", "Goes back to your weapon right after the hit.", true));
   private final Setting<Boolean> clicking = this.add(new BoolSetting("Only While Clicking", "Only breaks shields while you hold the attack key.", false));
   private int timer;
   private int previous = -1;

   public ShieldBreaker() {
      super("Shield Breaker", "Hits a player who blocks with a shield using an axe from your hotbar, which disables the shield.", Category.COMBAT);
   }

   @Override
   public void onDisable() {
      this.restore();
   }

   @Override
   public void onTick() {
      if (mc.player != null && mc.interactionManager != null && mc.currentScreen == null && !mc.player.isSpectator()) {
         if (this.previous >= 0) {
            this.restore();
         } else if (this.timer > 0) {
            this.timer--;
         } else if (!this.clicking.get() || mc.options.attackKey.isPressed()) {
            if (mc.crosshairTarget instanceof EntityHitResult hit && hit.getEntity() instanceof PlayerEntity target) {
               if (target.isBlocking() && target.isAlive()) {
                  int axe = CombatItems.hotbarSlot(stack -> stack.isIn(ItemTags.AXES));
                  if (axe >= 0) {
                     int held = mc.player.getInventory().getSelectedSlot();
                     mc.player.getInventory().setSelectedSlot(axe);
                     mc.interactionManager.attackEntity(mc.player, target);
                     mc.player.swingHand(Hand.MAIN_HAND);
                     if (held != axe) {
                        this.previous = held;
                     }

                     this.timer = this.delay.get();
                  }
               }
            }
         }
      }
   }

   private void restore() {
      if (this.previous >= 0 && this.switchBack.get() && mc.player != null) {
         mc.player.getInventory().setSelectedSlot(this.previous);
      }

      this.previous = -1;
   }
}
