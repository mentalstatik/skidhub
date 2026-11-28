package dev.sober.modules;

import dev.sober.module.Category;
import dev.sober.module.Module;
import dev.sober.setting.BoolSetting;
import dev.sober.setting.IntSetting;
import dev.sober.setting.Setting;
import net.minecraft.client.gui.screen.ingame.InventoryScreen;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.item.Items;
import net.minecraft.screen.slot.SlotActionType;

public class AutoInvTotem extends Module {
   private final Setting<Boolean> offhand = this.add(new BoolSetting("Offhand", "Puts a totem in your offhand when you open your inventory.", true));
   private final Setting<Integer> hotbarSlot = this.add(
      new IntSetting("Hotbar Slot", "Hotbar slot that gets refilled with a totem when you open your inventory.", 9, 0, 9) {
         @Override
         public String display() {
            return this.value == 0 ? "Off" : String.valueOf(this.value);
         }
      }
   );
   private final Setting<Integer> delay = this.add(new IntSetting("Delay", "Ticks to wait between two moves.", 1, 0, 10));
   private final Setting<Boolean> closeAfter = this.add(new BoolSetting("Close After", "Closes the inventory again once everything is filled.", false));
   private int timer;
   private boolean closed;

   public AutoInvTotem() {
      super("Auto Inv Totem", "Refills your offhand and a hotbar slot with totems as soon as you open your inventory.", Category.COMBAT);
   }

   @Override
   public void onTick() {
      if (mc.player != null && mc.interactionManager != null) {
         if (!(mc.currentScreen instanceof InventoryScreen)) {
            this.closed = false;
         } else if (this.timer > 0) {
            this.timer--;
         } else {
            PlayerInventory inventory = mc.player.getInventory();
            int sync = mc.player.playerScreenHandler.syncId;
            int target = this.hotbarSlot.get() - 1;
            if (this.offhand.get() && !mc.player.getOffHandStack().isOf(Items.TOTEM_OF_UNDYING)) {
               int slot = source(inventory, target);
               if (slot >= 0) {
                  mc.interactionManager.clickSlot(sync, slot, 40, SlotActionType.SWAP, mc.player);
                  this.timer = this.delay.get();
                  return;
               }
            }

            if (target >= 0 && !inventory.getStack(target).isOf(Items.TOTEM_OF_UNDYING)) {
               for (int i = 9; i < 36; i++) {
                  if (inventory.getStack(i).isOf(Items.TOTEM_OF_UNDYING)) {
                     mc.interactionManager.clickSlot(sync, i, target, SlotActionType.SWAP, mc.player);
                     this.timer = this.delay.get();
                     return;
                  }
               }
            }

            if (this.closeAfter.get() && !this.closed) {
               this.closed = true;
               mc.player.closeHandledScreen();
            }
         }
      }
   }

   private static int source(PlayerInventory inventory, int keep) {
      for (int i = 9; i < 36; i++) {
         if (inventory.getStack(i).isOf(Items.TOTEM_OF_UNDYING)) {
            return i;
         }
      }

      for (int i = 0; i < 9; i++) {
         if (i != keep && inventory.getStack(i).isOf(Items.TOTEM_OF_UNDYING)) {
            return 36 + i;
         }
      }

      return -1;
   }
}
