package com.nexonclient.modules.combat;

import com.nexonclient.gui.Icons;
import com.nexonclient.gui.Notifications;
import com.nexonclient.modules.BooleanSetting;
import com.nexonclient.modules.KeybindSetting;
import com.nexonclient.modules.Module;
import com.nexonclient.modules.SliderSetting;
import com.nexonclient.util.Keys;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.util.Hand;

public class PearlCatchModule extends Module {
   public final KeybindSetting key = this.addSetting(new KeybindSetting("Key", "Press this to throw a pearl and catch it with a wind charge.", -1));
   public final SliderSetting delay = this.addSetting(
      new SliderSetting("Wind charge delay", "Ticks between the pearl and the wind charge.", 1.0F, 10.0F, 2.0F, 1.0F, " ticks")
   );
   public final BooleanSetting aimDown = this.addSetting(
      new BooleanSetting("Wind charge at feet", "Throws the wind charge straight down so it launches you. Off: where you look.", true)
   );
   public final BooleanSetting fromInventory = this.addSetting(
      new BooleanSetting("From inventory", "Nothing in your hotbar: swap it in from your inventory, use it, swap it back.", true)
   );
   public final BooleanSetting switchBack = this.addSetting(new BooleanSetting("Switch back", "Go back to what you were holding afterwards.", true));
   private boolean wasDown;
   private boolean requested;
   private int step = -1;
   private int wait;
   private PearlCatchModule.Undo undo;

   public PearlCatchModule() {
      super("Pearl Catch", "COMBAT", "One key throws a pearl, then a wind charge at your feet to fly after it.");
      this.setEnabled(true);
      ClientTickEvents.END_CLIENT_TICK.register(this::tick);
   }

   public void fire() {
      this.requested = true;
   }

   private void tick(MinecraftClient mc) {
      ClientPlayerEntity p = mc.player;
      if (true && p != null && mc.interactionManager != null) {
         int k = this.key.getValue();
         boolean down = k > 0 && mc.currentScreen == null && Keys.isDown(mc.getWindow().getHandle(), k);
         if (down && !this.wasDown) {
            this.requested = true;
         }

         this.wasDown = down;
         if (this.undo != null) {
            undo(mc, p, this.undo);
            this.undo = null;
         }

         if (this.step < 0) {
            if (this.requested && mc.currentScreen == null) {
               this.requested = false;
               this.undo = this.use(mc, p, Items.ENDER_PEARL, false);
               if (this.undo == null) {
                  say(this.fromInventory.get() ? "No ender pearls on you." : "No ender pearls in your hotbar.");
                  return;
               }

               this.step = 1;
               this.wait = Math.max(1, this.delay.getInt());
            }

            this.requested = false;
         } else if (--this.wait <= 0) {
            this.undo = this.use(mc, p, Items.WIND_CHARGE, this.aimDown.get());
            if (this.undo == null) {
               say("Pearl thrown, but no wind charge to catch it.");
            }

            this.step = -1;
         }
      } else {
         this.requested = false;
         this.wasDown = false;
         this.step = -1;
         this.undo = null;
      }
   }

   private PearlCatchModule.Undo use(MinecraftClient mc, ClientPlayerEntity p, Item item, boolean down) {
      PlayerInventory inv = p.getInventory();
      int held = inv.getSelectedSlot();
      int hotbar = is(inv.getStack(held), item) ? held : -1;

      for (int i = 0; hotbar < 0 && i < 9; i++) {
         if (is(inv.getStack(i), item)) {
            hotbar = i;
         }
      }

      PearlCatchModule.Undo back = null;
      if (hotbar >= 0) {
         inv.setSelectedSlot(hotbar);
         back = new PearlCatchModule.Undo(hotbar != held && this.switchBack.get() ? held : -1, -1, -1);
      } else if (this.fromInventory.get()) {
         for (int ix = 9; ix < 36 && back == null; ix++) {
            if (is(inv.getStack(ix), item)) {
               mc.interactionManager.clickSlot(p.playerScreenHandler.syncId, ix, held, SlotActionType.SWAP, p);
               back = this.switchBack.get() ? new PearlCatchModule.Undo(-1, ix, held) : new PearlCatchModule.Undo(-1, -1, -1);
            }
         }
      }

      if (back == null) {
         return null;
      } else {
         float pitch = p.getPitch();
         if (down) {
            p.setPitch(90.0F);
         }

         mc.interactionManager.interactItem(p, Hand.MAIN_HAND);
         if (down) {
            p.setPitch(pitch);
         }

         return back;
      }
   }

   private static void undo(MinecraftClient mc, ClientPlayerEntity p, PearlCatchModule.Undo u) {
      if (u.inventorySlot() >= 0) {
         mc.interactionManager.clickSlot(p.playerScreenHandler.syncId, u.inventorySlot(), u.hotbarSlot(), SlotActionType.SWAP, p);
      }

      if (u.selected() >= 0) {
         p.getInventory().setSelectedSlot(u.selected());
      }
   }

   private static boolean is(ItemStack s, Item item) {
      return s != null && !s.isEmpty() && s.isOf(item);
   }

   private static void say(String text) {
      Notifications.push("Pearl Catch", text, Icons.Type.INFO, -1876643, 2500L);
   }

   private record Undo(int selected, int inventorySlot, int hotbarSlot) {
   }
}
