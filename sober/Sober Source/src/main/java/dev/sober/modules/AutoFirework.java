package dev.sober.modules;

import dev.sober.module.Category;
import dev.sober.module.Module;
import dev.sober.setting.BoolSetting;
import dev.sober.setting.KeySetting;
import dev.sober.setting.Setting;
import net.minecraft.item.Items;
import net.minecraft.util.Hand;

public class AutoFirework extends Module {
   private final KeySetting key = (KeySetting)this.<Integer>add(
      new KeySetting("Firework Key", "Press it to fire a rocket from your hotbar. Click and press a key. Right click removes it.", () -> null)
   );
   private final Setting<Boolean> glidingOnly = this.add(new BoolSetting("Only While Flying", "Only fires while you fly with an elytra.", true));
   private final Setting<Boolean> switchBack = this.add(new BoolSetting("Switch Back", "Goes back to the slot you held before.", true));
   private boolean keyDown;
   private int previous = -1;

   public AutoFirework() {
      super("Auto Firework", "Switches to a firework rocket, uses it and switches back when you press your firework key.", Category.COMBAT);
   }

   @Override
   public void onEnable() {
      this.keyDown = this.key.isPressed();
   }

   @Override
   public void onTick() {
      if (mc.player != null && mc.interactionManager != null) {
         if (this.previous >= 0) {
            if (this.switchBack.get()) {
               mc.player.getInventory().setSelectedSlot(this.previous);
            }

            this.previous = -1;
         }

         boolean down = this.key.isPressed();
         boolean pressed = down && !this.keyDown;
         this.keyDown = down;
         if (pressed && (!this.glidingOnly.get() || mc.player.isGliding())) {
            int slot = CombatItems.hotbarSlot(stack -> stack.isOf(Items.FIREWORK_ROCKET));
            if (slot < 0) {
               this.warning("No firework rockets in your hotbar.");
            } else {
               int held = mc.player.getInventory().getSelectedSlot();
               mc.player.getInventory().setSelectedSlot(slot);
               mc.interactionManager.interactItem(mc.player, Hand.MAIN_HAND);
               mc.player.swingHand(Hand.MAIN_HAND);
               if (held != slot) {
                  this.previous = held;
               }
            }
         }
      }
   }

   @Override
   public String getInfoString() {
      return this.key.display();
   }
}
