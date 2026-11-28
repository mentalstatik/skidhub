package dev.sober.modules;

import dev.sober.module.Category;
import dev.sober.module.Module;
import dev.sober.setting.BoolSetting;
import dev.sober.setting.IntSetting;
import dev.sober.setting.Setting;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.util.Hand;

public class KeyPearl extends Module {
   private final Setting<Boolean> switchBack = this.add(new BoolSetting("Switch Back", "Goes back to the slot you held before.", true));
   private final Setting<Integer> delay = this.add(new IntSetting("Switch Delay", "Ticks to wait before switching back.", 1, 0, 10))
      .visible(this.switchBack::get);
   private int previous = -1;
   private int timer;

   public KeyPearl() {
      super("Key Pearl", "Throws an ender pearl from your hotbar with one key press.", Category.COMBAT);
   }

   @Override
   public void onEnable() {
      this.previous = -1;
      if (mc.player != null && mc.interactionManager != null) {
         if (mc.player.getOffHandStack().isOf(Items.ENDER_PEARL)) {
            if (!this.cooling(mc.player.getOffHandStack())) {
               this.throwPearl(Hand.OFF_HAND);
            }

            this.setEnabled(false);
         } else {
            PlayerInventory inventory = mc.player.getInventory();
            int slot = -1;

            for (int i = 0; i < 9; i++) {
               if (inventory.getStack(i).isOf(Items.ENDER_PEARL)) {
                  slot = i;
                  break;
               }
            }

            if (slot < 0) {
               this.warning("No ender pearl in your hotbar.");
               this.setEnabled(false);
            } else if (this.cooling(inventory.getStack(slot))) {
               this.setEnabled(false);
            } else {
               if (inventory.getSelectedSlot() != slot) {
                  this.previous = inventory.getSelectedSlot();
                  inventory.setSelectedSlot(slot);
               }

               this.throwPearl(Hand.MAIN_HAND);
               this.timer = this.delay.get();
               if (!this.switchBack.get() || this.previous < 0 || this.timer == 0) {
                  this.setEnabled(false);
               }
            }
         }
      } else {
         this.setEnabled(false);
      }
   }

   @Override
   public void onDisable() {
      if (this.previous >= 0 && this.switchBack.get() && mc.player != null) {
         mc.player.getInventory().setSelectedSlot(this.previous);
      }

      this.previous = -1;
   }

   @Override
   public void onTick() {
      if (this.timer-- <= 0) {
         this.setEnabled(false);
      }
   }

   private boolean cooling(ItemStack stack) {
      return mc.player.getItemCooldownManager().isCoolingDown(stack);
   }

   private void throwPearl(Hand hand) {
      mc.interactionManager.interactItem(mc.player, hand);
      mc.player.swingHand(hand);
   }
}
