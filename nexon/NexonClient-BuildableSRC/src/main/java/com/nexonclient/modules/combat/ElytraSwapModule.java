package com.nexonclient.modules.combat;

import com.nexonclient.modules.BooleanSetting;
import com.nexonclient.modules.KeybindSetting;
import com.nexonclient.modules.Module;
import com.nexonclient.modules.SliderSetting;
import net.minecraft.client.MinecraftClient;
import net.minecraft.screen.slot.SlotActionType;
import org.lwjgl.glfw.GLFW;

public class ElytraSwapModule extends Module {
   public final KeybindSetting activateKey = this.addSetting(new KeybindSetting("Activate Key", 71));
   public final SliderSetting swapDelay = this.addSetting(new SliderSetting("Swap Delay", 0.0F, 20.0F, 0.0F, 1.0F));
   public final BooleanSetting switchBack = this.addSetting(new BooleanSetting("Switch Back", true));
   public final SliderSetting switchDelay = this.addSetting(new SliderSetting("Switch Delay", 0.0F, 20.0F, 0.0F, 1.0F));
   public final BooleanSetting moveToSlot = this.addSetting(new BooleanSetting("Move To Slot", true));
   public final SliderSetting elytraSlot = this.addSetting(new SliderSetting("Elytra Slot", 1.0F, 9.0F, 9.0F, 1.0F));
   private boolean keyWasDown;
   private boolean swappedToElytra;
   private int tickCounter;
   private boolean waitingForSwap;
   private boolean waitingForSwitchBack;

   public ElytraSwapModule() {
      super("Elytra Swap", "COMBAT", "Swaps your chestplate with an elytra on key press.");
   }

   @Override
   protected void onEnable() {
      this.reset();
   }

   @Override
   protected void onDisable() {
      this.reset();
   }

   private void reset() {
      this.keyWasDown = false;
      this.swappedToElytra = false;
      this.tickCounter = 0;
      this.waitingForSwap = false;
      this.waitingForSwitchBack = false;
   }

   @Override
   public void onTick() {
      MinecraftClient mc = MinecraftClient.getInstance();
      if (mc.player != null && mc.interactionManager != null) {
         boolean keyDown = this.activateKey.getValue() != -1 && GLFW.glfwGetKey(mc.getWindow().getHandle(), this.activateKey.getValue()) == 1;
         if (keyDown && !this.keyWasDown && !this.waitingForSwap && !this.waitingForSwitchBack) {
            this.waitingForSwap = true;
            this.tickCounter = 0;
         }

         this.keyWasDown = keyDown;
         if (this.waitingForSwap) {
            this.tickCounter++;
            if (this.tickCounter >= Math.max(0, this.swapDelay.getInt())) {
               this.performSwap(mc);
               this.waitingForSwap = false;
               this.swappedToElytra = !this.swappedToElytra;
               if (this.switchBack.get()) {
                  this.waitingForSwitchBack = true;
                  this.tickCounter = 0;
               }
            }
         } else if (this.waitingForSwitchBack) {
            this.tickCounter++;
            if (this.tickCounter >= Math.max(0, this.switchDelay.getInt())) {
               this.performSwap(mc);
               this.waitingForSwitchBack = false;
               this.swappedToElytra = false;
            }
         }
      }
   }

   private void performSwap(MinecraftClient mc) {
      if (mc.player != null && mc.interactionManager != null) {
         int syncId = mc.player.playerScreenHandler.syncId;
         int chestSlot = 6;
         if (this.moveToSlot.get() && this.elytraSlot.getInt() >= 1 && this.elytraSlot.getInt() <= 9) {
            int target = 36 + (this.elytraSlot.getInt() - 1);
            mc.interactionManager.clickSlot(syncId, target, 0, SlotActionType.PICKUP, mc.player);
            mc.interactionManager.clickSlot(syncId, chestSlot, 0, SlotActionType.PICKUP, mc.player);
            mc.interactionManager.clickSlot(syncId, target, 0, SlotActionType.PICKUP, mc.player);
         } else {
            mc.interactionManager.clickSlot(syncId, chestSlot, 0, SlotActionType.PICKUP, mc.player);
         }
      }
   }
}
