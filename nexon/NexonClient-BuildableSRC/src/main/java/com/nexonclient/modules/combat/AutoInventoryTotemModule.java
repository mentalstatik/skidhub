package com.nexonclient.modules.combat;

import com.nexonclient.modules.BooleanSetting;
import com.nexonclient.modules.Module;
import com.nexonclient.modules.SliderSetting;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.ingame.HandledScreen;
import net.minecraft.item.Items;
import net.minecraft.screen.PlayerScreenHandler;
import net.minecraft.screen.slot.SlotActionType;

public class AutoInventoryTotemModule extends Module {
   public final SliderSetting delay;
   public final BooleanSetting forceTotem;
   public final BooleanSetting hotbarTotem;
   public final SliderSetting hotbarSlot;
   public final SliderSetting hotbarDelay;
   private int tickCounter = 0;

   public AutoInventoryTotemModule() {
      super("Auto Inventory Totem", "COMBAT", "Keeps a totem in your offhand while your inventory is open.");
      this.delay = this.addSetting(new SliderSetting("Delay", 1.0F, 40.0F, 4.0F, 1.0F));
      this.forceTotem = this.addSetting(new BooleanSetting("Force Totem", false));
      this.hotbarTotem = this.addSetting(new BooleanSetting("Hotbar Totem", false));
      this.hotbarSlot = this.addSetting(new SliderSetting("Hotbar Slot", 1.0F, 9.0F, 1.0F, 1.0F));
      this.hotbarDelay = this.addSetting(new SliderSetting("Hotbar Delay", 1.0F, 40.0F, 4.0F, 1.0F));
   }

   @Override
   protected void onEnable() {
      this.tickCounter = 0;
   }

   @Override
   protected void onDisable() {
      this.tickCounter = 0;
   }

   @Override
   public void onTick() {
      MinecraftClient mc = MinecraftClient.getInstance();
      if (mc.player != null && mc.interactionManager != null) {
         if (!(mc.currentScreen instanceof HandledScreen)) {
            this.tickCounter = 0;
         } else {
            PlayerScreenHandler handler = mc.player.playerScreenHandler;
            if (handler != null) {
               int syncId = handler.syncId;
               this.tickCounter++;
               boolean offhandReady = handler.getSlot(45).getStack().isOf(Items.TOTEM_OF_UNDYING);
               if (!offhandReady && this.tickCounter >= Math.max(1, this.delay.getInt())) {
                  int totem = this.findTotem(handler);
                  if (totem >= 0) {
                     mc.interactionManager.clickSlot(syncId, totem, 0, SlotActionType.PICKUP, mc.player);
                     mc.interactionManager.clickSlot(syncId, 45, 0, SlotActionType.PICKUP, mc.player);
                     this.tickCounter = 0;
                  }
               }

               if (this.hotbarTotem.get()) {
                  int hs = this.hotbarSlot.getInt() - 1;
                  boolean hotbarReady = handler.getSlot(36 + hs).getStack().isOf(Items.TOTEM_OF_UNDYING);
                  if (!hotbarReady && this.tickCounter >= Math.max(1, this.hotbarDelay.getInt())) {
                     int totem = this.findTotem(handler);
                     if (totem >= 0) {
                        mc.interactionManager.clickSlot(syncId, totem, 0, SlotActionType.PICKUP, mc.player);
                        mc.interactionManager.clickSlot(syncId, 36 + hs, 0, SlotActionType.PICKUP, mc.player);
                        this.tickCounter = 0;
                     }
                  }
               }
            }
         }
      }
   }

   private int findTotem(PlayerScreenHandler handler) {
      for (int i = 9; i < 45; i++) {
         if (handler.getSlot(i).getStack().isOf(Items.TOTEM_OF_UNDYING)) {
            return i;
         }
      }

      return -1;
   }
}
