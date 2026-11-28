package com.nexonclient.modules.combat;

import com.nexonclient.modules.BooleanSetting;
import com.nexonclient.modules.ModeSetting;
import com.nexonclient.modules.Module;
import com.nexonclient.modules.SliderSetting;
import com.nexonclient.util.InventoryHelper;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.Entity;
import net.minecraft.item.Items;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.EntityHitResult;

public class MaceBomberModule extends Module {
   public final SliderSetting height;
   public final ModeSetting mode;
   public final BooleanSetting autoMace;
   public final BooleanSetting switchBack;
   private int returnSlot = -1;
   private int cooldown = 0;
   private int strafeTicks = 0;
   private int strafeDirection = 1;

   public MaceBomberModule() {
      super("Mace Bomber", "COMBAT", "Automates mace wind-burst bombing.");
      this.height = this.addSetting(new SliderSetting("Height", 3.0F, 30.0F, 8.0F, 1.0F, "m"));
      this.mode = this.addSetting(new ModeSetting("Mode", new String[]{"Default", "Spiral", "Velocity"}, "Default"));
      this.autoMace = this.addSetting(new BooleanSetting("Auto Mace", true));
      this.switchBack = this.addSetting(new BooleanSetting("Switch Back", false));
   }

   @Override
   protected void onDisable() {
      MinecraftClient mc = MinecraftClient.getInstance();
      if (mc.player != null) {
         mc.options.leftKey.setPressed(false);
         mc.options.rightKey.setPressed(false);
      }

      this.returnSlot = -1;
      this.cooldown = 0;
      this.strafeTicks = 0;
   }

   @Override
   public void onTick() {
      MinecraftClient mc = MinecraftClient.getInstance();
      if (mc.player != null && mc.interactionManager != null && mc.world != null) {
         if (this.cooldown > 0) {
            this.cooldown--;
         } else if (!mc.player.isOnGround()) {
            Entity target = this.crosshairEntity(mc);
            if (target != null) {
               if (this.mode.is("Spiral")) {
                  this.strafeTicks++;
                  boolean dir = this.strafeTicks / 12 % 2 == 0;
                  mc.options.leftKey.setPressed(dir);
                  mc.options.rightKey.setPressed(!dir);
               }

               if (!(mc.player.getY() > target.getY() + this.height.getFloat())) {
                  if (!this.mode.is("Velocity") || !(mc.player.getVelocity().y > -0.3)) {
                     int prevSlot = mc.player.getInventory().getSelectedSlot();
                     if (this.autoMace.get() && !mc.player.getMainHandStack().isOf(Items.MACE)) {
                        if (!InventoryHelper.swapToItem(Items.MACE)) {
                           return;
                        }

                        this.returnSlot = prevSlot;
                     }

                     mc.interactionManager.attackEntity(mc.player, target);
                     mc.player.swingHand(Hand.MAIN_HAND);
                     this.cooldown = 6;
                     if (this.switchBack.get() && this.returnSlot >= 0) {
                        InventoryHelper.selectHotbarSlot(this.returnSlot);
                        this.returnSlot = -1;
                     }
                  }
               }
            }
         }
      }
   }

   private Entity crosshairEntity(MinecraftClient mc) {
      return mc.crosshairTarget instanceof EntityHitResult hit ? hit.getEntity() : null;
   }
}
