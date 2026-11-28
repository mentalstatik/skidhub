package com.nexonclient.modules.combat;

import com.nexonclient.mixin.HandledScreenAccessor;
import com.nexonclient.modules.BooleanSetting;
import com.nexonclient.modules.Module;
import com.nexonclient.modules.SliderSetting;
import com.nexonclient.util.InventoryHelper;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.ingame.InventoryScreen;
import net.minecraft.item.Items;
import net.minecraft.screen.slot.Slot;
import net.minecraft.screen.slot.SlotActionType;

public class HoverTotemModule extends Module {
   public final SliderSetting tickDelay;
   public final BooleanSetting hotbarTotem;
   public final SliderSetting hotbarSlot;
   public final BooleanSetting autoSwitchToTotem;
   private int tickCounter = 0;

   public HoverTotemModule() {
      super("Hover Totem", "COMBAT", "In your inventory, hovering a totem puts it in your offhand, then your totem hotbar slot.");
      this.tickDelay = this.addSetting(new SliderSetting("Tick Delay", 0.0F, 20.0F, 0.0F, 1.0F));
      this.hotbarTotem = this.addSetting(new BooleanSetting("Hotbar Totem", true));
      this.hotbarSlot = this.addSetting(new SliderSetting("Hotbar Slot", 1.0F, 9.0F, 1.0F, 1.0F));
      this.autoSwitchToTotem = this.addSetting(new BooleanSetting("Auto Switch To Totem", false));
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
         if (mc.currentScreen instanceof InventoryScreen screen) {
            if (this.autoSwitchToTotem.get() && this.hotbarTotem.get()) {
               int slot = this.hotbarSlot.getInt() - 1;
               if (mc.player.getInventory().getStack(slot).isOf(Items.TOTEM_OF_UNDYING)) {
                  InventoryHelper.selectHotbarSlot(slot);
               }
            }

            Slot hovered = ((HandledScreenAccessor)screen).getHoveredSlot();
            if (hovered != null && hovered.getStack().isOf(Items.TOTEM_OF_UNDYING)) {
               boolean offhandDone = mc.player.getOffHandStack().isOf(Items.TOTEM_OF_UNDYING);
               int hotbar = this.hotbarSlot.getInt() - 1;
               boolean hotbarDone = !this.hotbarTotem.get() || mc.player.getInventory().getStack(hotbar).isOf(Items.TOTEM_OF_UNDYING);
               if (!offhandDone || !hotbarDone) {
                  this.tickCounter++;
                  if (this.tickCounter > Math.max(0, this.tickDelay.getInt())) {
                     this.tickCounter = 0;
                     int syncId = mc.player.playerScreenHandler.syncId;
                     int button = !offhandDone ? 40 : hotbar;
                     if (hovered.id != 45 && (button != hotbar || hovered.id != 36 + hotbar)) {
                        mc.interactionManager.clickSlot(syncId, hovered.id, button, SlotActionType.SWAP, mc.player);
                     }
                  }
               }
            } else {
               this.tickCounter = 0;
            }
         } else {
            this.tickCounter = 0;
         }
      }
   }
}
