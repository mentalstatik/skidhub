package com.nexonclient.modules.combat;

import com.nexonclient.combat.LegitAim;
import com.nexonclient.combat.Rotations;
import com.nexonclient.modules.BooleanSetting;
import com.nexonclient.modules.Module;
import com.nexonclient.modules.SliderSetting;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.PotionContentsComponent;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.util.Hand;
import net.minecraft.util.math.Vec3d;

public class AutoPotModule extends Module {
   public final SliderSetting health = this.addSetting(new SliderSetting("Health", 2.0F, 19.0F, 10.0F, 1.0F, " hp"));
   public final BooleanSetting splash = this.addSetting(new BooleanSetting("Use splash potions", true));
   public final BooleanSetting drink = this.addSetting(new BooleanSetting("Drink potions", true));
   public final SliderSetting cooldown = this.addSetting(new SliderSetting("Cooldown", 5.0F, 60.0F, 20.0F, 1.0F, " ticks"));
   public final BooleanSetting lookBack = this.addSetting(new BooleanSetting("Look back up", true));
   private int wait;
   private int backSlot = -1;
   private int drinking;
   private int stage;
   private int stageTicks;
   private float savedPitch;

   public AutoPotModule() {
      super("Auto Pot", "COMBAT", "Uses healing potions when your health is low: looks down and throws splash potions, or drinks.");
   }

   @Override
   protected void onDisable() {
      MinecraftClient mc = MinecraftClient.getInstance();
      if (this.drinking > 0) {
         mc.options.useKey.setPressed(false);
      }

      this.drinking = 0;
      this.stage = 0;
      Rotations.release(this);
   }

   @Override
   public void onTick() {
      MinecraftClient mc = MinecraftClient.getInstance();
      ClientPlayerEntity p = mc.player;
      if (p != null && mc.interactionManager != null) {
         if (this.drinking > 0) {
            mc.options.useKey.setPressed(true);
            if (--this.drinking == 0 || !p.isUsingItem() && this.drinking < 30) {
               mc.options.useKey.setPressed(false);
               this.drinking = 0;
               this.restore(p);
            }
         } else if (this.stage > 0) {
            this.splashStep(mc, p);
         } else if (this.wait > 0) {
            this.wait--;
         } else if (!(p.getHealth() > this.health.getFloat())) {
            int slot = this.splash.get() && !LegitAim.busy(mc, p) ? find(p, true) : -1;
            if (slot >= 0) {
               this.backSlot = p.getInventory().getSelectedSlot();
               p.getInventory().setSelectedSlot(slot);
               this.savedPitch = p.getPitch();
               this.stage = 1;
               this.stageTicks = 0;
            } else {
               slot = this.drink.get() ? find(p, false) : -1;
               if (slot >= 0) {
                  this.backSlot = p.getInventory().getSelectedSlot();
                  p.getInventory().setSelectedSlot(slot);
                  mc.options.useKey.setPressed(true);
                  this.drinking = 40;
               }
            }
         }
      }
   }

   private void splashStep(MinecraftClient mc, ClientPlayerEntity p) {
      this.stageTicks++;
      if (this.stageTicks <= 40 && !LegitAim.busy(mc, p)) {
         switch (this.stage) {
            case 1:
               if (this.stageTicks >= 2) {
                  this.stage = 2;
                  this.stageTicks = 0;
               }
               break;
            case 2:
               Rotations.aim(this, 9, lookPoint(p, 85.0F), 420.0F, 0.07F);
               if (p.getPitch() >= 78.0F && LegitAim.serverSees(p)) {
                  if (mc.interactionManager.interactItem(p, Hand.MAIN_HAND).isAccepted()) {
                     p.swingHand(Hand.MAIN_HAND);
                  }

                  this.stage = 3;
                  this.stageTicks = 0;
               }
               break;
            case 3:
               Rotations.aim(this, 9, lookPoint(p, 85.0F), 420.0F, 0.07F);
               if (this.stageTicks >= 3) {
                  this.stage = this.lookBack.get() ? 4 : 0;
                  this.stageTicks = 0;
                  if (this.stage == 0) {
                     this.finish(p);
                  }
               }
               break;
            case 4:
               Rotations.aim(this, 9, lookPoint(p, this.savedPitch), 360.0F, 0.08F);
               if (Math.abs(p.getPitch() - this.savedPitch) < 2.0F || this.stageTicks > 15) {
                  this.finish(p);
               }
               break;
            default:
               this.finish(p);
         }
      } else {
         this.finish(p);
      }
   }

   private void finish(ClientPlayerEntity p) {
      Rotations.release(this);
      this.stage = 0;
      this.wait = this.cooldown.getInt();
      this.restore(p);
   }

   private static Vec3d lookPoint(ClientPlayerEntity p, float pitch) {
      return p.getEyePos().add(Vec3d.fromPolar(Math.min(89.0F, pitch), p.getYaw()).multiply(4.0));
   }

   private void restore(ClientPlayerEntity p) {
      if (this.backSlot >= 0) {
         p.getInventory().setSelectedSlot(this.backSlot);
         this.backSlot = -1;
      }
   }

   private static int find(ClientPlayerEntity p, boolean splash) {
      for (int i = 0; i < 9; i++) {
         ItemStack s = p.getInventory().getStack(i);
         boolean type = splash ? s.isOf(Items.SPLASH_POTION) : s.isOf(Items.POTION);
         if (type && heals(s)) {
            return i;
         }
      }

      return -1;
   }

   private static boolean heals(ItemStack s) {
      PotionContentsComponent c = s.get(DataComponentTypes.POTION_CONTENTS);
      if (c == null) {
         return false;
      } else {
         for (StatusEffectInstance e : c.getEffects()) {
            if (e.getEffectType().equals(StatusEffects.INSTANT_HEALTH) || e.getEffectType().equals(StatusEffects.REGENERATION)) {
               return true;
            }
         }

         return false;
      }
   }
}
