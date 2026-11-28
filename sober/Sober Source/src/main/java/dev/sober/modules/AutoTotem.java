package dev.sober.modules;

import dev.sober.module.Category;
import dev.sober.module.Module;
import dev.sober.setting.BoolSetting;
import dev.sober.setting.IntSetting;
import dev.sober.setting.Setting;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.item.Items;
import net.minecraft.screen.slot.SlotActionType;

public class AutoTotem extends Module {
   private final Setting<Integer> health = this.add(
      new IntSetting("Health", "Only puts a totem in your offhand at or below this many hearts. 0 always keeps one there.", 0, 0, 20) {
         @Override
         public String display() {
            return this.value == 0 ? "Always" : this.value + " hearts";
         }
      }
   );
   private final Setting<Integer> delay = this.add(new IntSetting("Delay", "Ticks to wait between two swaps.", 0, 0, 20));
   private final Setting<Boolean> hotbar = this.add(new BoolSetting("Use Hotbar", "Also takes totems from your hotbar when your inventory has none.", true));
   private int timer;

   public AutoTotem() {
      super("Auto Totem", "Keeps a totem of undying in your offhand.", Category.COMBAT);
   }

   @Override
   public void onTick() {
      if (mc.player != null && mc.interactionManager != null && !mc.player.isCreative() && !mc.player.isSpectator()) {
         if (mc.player.currentScreenHandler == mc.player.playerScreenHandler) {
            if (!mc.player.getOffHandStack().isOf(Items.TOTEM_OF_UNDYING)) {
               if (this.health.get() <= 0 || !(mc.player.getHealth() + mc.player.getAbsorptionAmount() > this.health.get().intValue() * 2.0F)) {
                  if (this.timer > 0) {
                     this.timer--;
                  } else {
                     int slot = totemSlot(this.hotbar.get());
                     if (slot >= 0) {
                        mc.interactionManager.clickSlot(mc.player.playerScreenHandler.syncId, slot, 40, SlotActionType.SWAP, mc.player);
                        this.timer = this.delay.get();
                     }
                  }
               }
            }
         }
      }
   }

   private static int totemSlot(boolean hotbar) {
      PlayerInventory inventory = mc.player.getInventory();

      for (int i = 9; i < 36; i++) {
         if (inventory.getStack(i).isOf(Items.TOTEM_OF_UNDYING)) {
            return i;
         }
      }

      if (hotbar) {
         for (int i = 0; i < 9; i++) {
            if (inventory.getStack(i).isOf(Items.TOTEM_OF_UNDYING)) {
               return 36 + i;
            }
         }
      }

      return -1;
   }

   @Override
   public String getInfoString() {
      if (mc.player == null) {
         return null;
      }

      int count = 0;
      PlayerInventory inventory = mc.player.getInventory();

      for (int i = 0; i < 36; i++) {
         if (inventory.getStack(i).isOf(Items.TOTEM_OF_UNDYING)) {
            count += inventory.getStack(i).getCount();
         }
      }

      if (mc.player.getOffHandStack().isOf(Items.TOTEM_OF_UNDYING)) {
         count++;
      }

      return String.valueOf(count);
   }
}
