package com.nexonclient.modules.combat;

import com.nexonclient.modules.BooleanSetting;
import com.nexonclient.modules.Module;
import com.nexonclient.modules.SliderSetting;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayConnectionEvents;
import net.minecraft.client.MinecraftClient;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.screen.ScreenHandler;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.text.Text;

public class AutoTotemModule extends Module {
   private static final int OFFHAND_SLOT = 45;
   private static final int MAIN_INVENTORY_START = 9;
   private static final int MAIN_INVENTORY_END = 44;
   private final SliderSetting delay;
   private final SliderSetting healthThreshold;
   private final BooleanSetting onlyWhenFalling;
   private final BooleanSetting notify;
   private long offhandEmptySinceMs = -1L;
   private static AutoTotemModule instance;

   public AutoTotemModule() {
      super("Auto Totem", "COMBAT", "Automatically equips totems to the offhand slot.");
      this.delay = this.addSetting(new SliderSetting("Delay", "Extra delay (ms) after the offhand empties before swapping in a totem", 0.0F, 500.0F, 0.0F));
      this.healthThreshold = this.addSetting(new SliderSetting("Health Threshold", 0.0F, 20.0F, 10.0F));
      this.onlyWhenFalling = this.addSetting(new BooleanSetting("Only when falling", false));
      this.notify = this.addSetting(new BooleanSetting("Notify", true));
      instance = this;
   }

   public static void init() {
      ClientTickEvents.END_CLIENT_TICK.register(client -> {
         if (instance != null && instance.isEnabled()) {
            instance.tick(client);
         }
      });
      ClientPlayConnectionEvents.DISCONNECT.register((handler, client) -> {
         if (instance != null) {
            instance.offhandEmptySinceMs = -1L;
         }
      });
   }

   @Override
   public void setEnabled(boolean enabled) {
      super.setEnabled(enabled);
      this.offhandEmptySinceMs = -1L;
   }

   private void tick(MinecraftClient client) {
      if (client.player != null && client.interactionManager != null) {
         ScreenHandler handler = client.player.playerScreenHandler;
         if (client.player.currentScreenHandler != handler) {
            this.offhandEmptySinceMs = -1L;
         } else if (handler.getCursorStack().isEmpty()) {
            ItemStack offhandStack = handler.getSlot(45).getStack();
            if (!offhandStack.isEmpty()) {
               this.offhandEmptySinceMs = -1L;
            } else {
               if (this.offhandEmptySinceMs < 0L) {
                  this.offhandEmptySinceMs = System.currentTimeMillis();
               }

               if (!((float)(System.currentTimeMillis() - this.offhandEmptySinceMs) < this.delay.getValue())) {
                  int totemSlot = this.findTotemSlot(handler);
                  if (totemSlot >= 0) {
                     this.performSwap(client, handler, totemSlot);
                     this.offhandEmptySinceMs = -1L;
                  }
               }
            }
         }
      } else {
         this.offhandEmptySinceMs = -1L;
      }
   }

   private int findTotemSlot(ScreenHandler handler) {
      for (int i = 9; i <= 44; i++) {
         if (this.isTotem(handler.getSlot(i).getStack())) {
            return i;
         }
      }

      return -1;
   }

   private boolean isTotem(ItemStack stack) {
      return !stack.isEmpty() && stack.isOf(Items.TOTEM_OF_UNDYING);
   }

   private void performSwap(MinecraftClient client, ScreenHandler handler, int totemSlot) {
      int syncId = handler.syncId;
      client.interactionManager.clickSlot(syncId, totemSlot, 0, SlotActionType.PICKUP, client.player);
      if (!this.isTotem(handler.getCursorStack())) {
         if (!handler.getCursorStack().isEmpty()) {
            client.interactionManager.clickSlot(syncId, totemSlot, 0, SlotActionType.PICKUP, client.player);
         }
      } else {
         client.interactionManager.clickSlot(syncId, 45, 0, SlotActionType.PICKUP, client.player);
         if (this.notify.getValue() && client.player != null) {
            client.player.sendMessage(Text.literal("§7[NexonClient] §fAuto-equipped a Totem of Undying."), false);
         }
      }
   }
}
