package com.nexonclient.modules.combat;

import com.nexonclient.gui.Icons;
import com.nexonclient.gui.Notifications;
import com.nexonclient.modules.BooleanSetting;
import com.nexonclient.modules.KeybindSetting;
import com.nexonclient.modules.Module;
import com.nexonclient.util.Keys;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.util.Hand;

public class KeyPearlModule extends Module {
   public final KeybindSetting key = this.addSetting(new KeybindSetting("Key", "Press this to throw a pearl.", -1));
   public final BooleanSetting fromInventory = this.addSetting(
      new BooleanSetting("From inventory", "No pearl in your hotbar: swap one in from your inventory, throw it, swap it back.", true)
   );
   public final BooleanSetting switchBack = this.addSetting(new BooleanSetting("Switch back", "Go back to what you were holding after the throw.", true));
   private boolean wasDown;
   private boolean requested;
   private int restoreSelected = -1;
   private int swappedInventorySlot = -1;
   private int swappedHotbarSlot = -1;

   public KeyPearlModule() {
      super("Key Pearl", "COMBAT", "One key finds an ender pearl in your hotbar or inventory, throws it and switches back.");
      this.setEnabled(true);
      ClientTickEvents.END_CLIENT_TICK.register(this::tick);
   }

   public void fire() {
      this.requested = true;
   }

   private void tick(MinecraftClient mc) {
      ClientPlayerEntity p = mc.player;
      if (true && p != null && mc.interactionManager != null) {
         this.undoLastThrow(mc, p);
         int k = this.key.getValue();
         boolean down = k > 0 && mc.currentScreen == null && Keys.isDown(mc.getWindow().getHandle(), k);
         if (down && !this.wasDown) {
            this.requested = true;
         }

         this.wasDown = down;
         if (this.requested) {
            this.requested = false;
            if (mc.currentScreen == null) {
               this.throwPearl(mc, p);
            }
         }
      } else {
         this.requested = false;
         this.wasDown = false;
         this.restoreSelected = this.swappedInventorySlot = this.swappedHotbarSlot = -1;
      }
   }

   private void throwPearl(MinecraftClient mc, ClientPlayerEntity p) {
      PlayerInventory inv = p.getInventory();
      int held = inv.getSelectedSlot();
      int hotbar = isPearl(inv.getStack(held)) ? held : -1;

      for (int i = 0; hotbar < 0 && i < 9; i++) {
         if (isPearl(inv.getStack(i))) {
            hotbar = i;
         }
      }

      if (hotbar >= 0) {
         inv.setSelectedSlot(hotbar);
         mc.interactionManager.interactItem(p, Hand.MAIN_HAND);
         if (hotbar != held && this.switchBack.get()) {
            this.restoreSelected = held;
         }
      } else {
         if (this.fromInventory.get()) {
            for (int ix = 9; ix < 36; ix++) {
               if (isPearl(inv.getStack(ix))) {
                  int syncId = p.playerScreenHandler.syncId;
                  mc.interactionManager.clickSlot(syncId, ix, held, SlotActionType.SWAP, p);
                  mc.interactionManager.interactItem(p, Hand.MAIN_HAND);
                  if (this.switchBack.get()) {
                     this.swappedInventorySlot = ix;
                     this.swappedHotbarSlot = held;
                  }

                  return;
               }
            }
         }

         Notifications.push(
            "Key Pearl", this.fromInventory.get() ? "No ender pearls on you." : "No ender pearls in your hotbar.", Icons.Type.INFO, -1876643, 2500L
         );
      }
   }

   private void undoLastThrow(MinecraftClient mc, ClientPlayerEntity p) {
      if (this.swappedInventorySlot >= 0) {
         mc.interactionManager.clickSlot(p.playerScreenHandler.syncId, this.swappedInventorySlot, this.swappedHotbarSlot, SlotActionType.SWAP, p);
         this.swappedInventorySlot = this.swappedHotbarSlot = -1;
      }

      if (this.restoreSelected >= 0) {
         p.getInventory().setSelectedSlot(this.restoreSelected);
         this.restoreSelected = -1;
      }
   }

   private static boolean isPearl(ItemStack s) {
      return s != null && !s.isEmpty() && s.isOf(Items.ENDER_PEARL);
   }
}
