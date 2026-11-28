package com.nexonclient.modules.combat;

import com.nexonclient.modules.BooleanSetting;
import com.nexonclient.modules.KeybindSetting;
import com.nexonclient.modules.Module;
import com.nexonclient.modules.SliderSetting;
import com.nexonclient.util.BlockHelper;
import com.nexonclient.util.InventoryHelper;
import net.minecraft.client.MinecraftClient;
import net.minecraft.item.Items;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import org.lwjgl.glfw.GLFW;

public class DoubleAnchorModule extends Module {
   public final KeybindSetting activateKey;
   public final SliderSetting timing;
   public final SliderSetting detonateSlot;
   public final BooleanSetting rePlace;
   public final BooleanSetting switchBack;
   private int step = 0;
   private int tickCounter = 0;
   private BlockPos targetPos;
   private int previousSlot = -1;

   public DoubleAnchorModule() {
      super("Double Anchor", "COMBAT", "Charges and detonates an anchor twice.");
      this.activateKey = this.addSetting(new KeybindSetting("Activate Key", 72));
      this.timing = this.addSetting(new SliderSetting("Timing", 40.0F, 400.0F, 120.0F, 10.0F, "ms"));
      this.detonateSlot = this.addSetting(new SliderSetting("Detonate Slot", 1.0F, 9.0F, 1.0F, 1.0F));
      this.rePlace = this.addSetting(new BooleanSetting("Re-place", true));
      this.switchBack = this.addSetting(new BooleanSetting("Switch Back", true));
   }

   @Override
   protected void onEnable() {
      this.resetState();
   }

   @Override
   protected void onDisable() {
      this.resetState();
   }

   private void resetState() {
      this.step = 0;
      this.tickCounter = 0;
      this.targetPos = null;
      this.previousSlot = -1;
   }

   @Override
   public void onTick() {
      MinecraftClient mc = MinecraftClient.getInstance();
      if (mc.player != null && mc.interactionManager != null && mc.crosshairTarget != null) {
         boolean keyDown = this.activateKey.getValue() == -1 ? false : GLFW.glfwGetKey(mc.getWindow().getHandle(), this.activateKey.getValue()) == 1;
         if (!keyDown) {
            if (this.step != 0) {
               this.resetState();
            }
         } else if (mc.crosshairTarget instanceof BlockHitResult hit) {
            if (this.step != 0) {
               if (this.targetPos != null && hit.getBlockPos().equals(this.targetPos)) {
                  this.tickCounter++;
                  switch (this.step) {
                     case 1:
                        if (BlockHelper.isAnchorUncharged(this.targetPos)) {
                           InventoryHelper.swapToItem(Items.GLOWSTONE);
                           mc.interactionManager.interactBlock(mc.player, Hand.MAIN_HAND, hit);
                        }

                        if (this.tickCounter >= 1) {
                           this.step = 2;
                           this.tickCounter = 0;
                        }
                        break;
                     case 2:
                        InventoryHelper.selectHotbarSlot(this.detonateSlot.getInt() - 1);
                        mc.interactionManager.interactBlock(mc.player, Hand.MAIN_HAND, hit);
                        this.step = 3;
                        this.tickCounter = 0;
                        break;
                     case 3:
                        if (this.tickCounter >= Math.max(1, this.timing.getInt() / 50)) {
                           this.step = 4;
                           this.tickCounter = 0;
                        }
                        break;
                     case 4:
                        if (BlockHelper.isAnchorUncharged(this.targetPos)) {
                           InventoryHelper.swapToItem(Items.GLOWSTONE);
                           mc.interactionManager.interactBlock(mc.player, Hand.MAIN_HAND, hit);
                        }

                        this.step = 5;
                        this.tickCounter = 0;
                        break;
                     case 5:
                        InventoryHelper.selectHotbarSlot(this.detonateSlot.getInt() - 1);
                        mc.interactionManager.interactBlock(mc.player, Hand.MAIN_HAND, hit);
                        this.finish();
                        break;
                     default:
                        this.resetState();
                  }
               } else {
                  this.resetState();
               }
            } else {
               if (BlockHelper.isAnchorUncharged(hit.getBlockPos()) || BlockHelper.isAnchorCharged(hit.getBlockPos())) {
                  this.targetPos = hit.getBlockPos().toImmutable();
                  this.previousSlot = mc.player.getInventory().getSelectedSlot();
                  this.step = 1;
                  this.tickCounter = 0;
               }
            }
         } else {
            this.resetState();
         }
      }
   }

   private void finish() {
      MinecraftClient mc = MinecraftClient.getInstance();
      if (this.switchBack.get() && this.previousSlot >= 0 && mc.player != null) {
         InventoryHelper.selectHotbarSlot(this.previousSlot);
      }

      this.resetState();
   }
}
