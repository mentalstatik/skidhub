package com.nexonclient.modules.combat;

import com.nexonclient.modules.BooleanSetting;
import com.nexonclient.modules.Module;
import com.nexonclient.modules.SliderSetting;
import java.util.Random;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.Entity;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.EntityHitResult;
import net.minecraft.util.hit.HitResult;

public class AutoClickerModule extends Module {
   public final SliderSetting minCps = this.addSetting(new SliderSetting("Min CPS", 1.0F, 20.0F, 9.0F, 0.5F));
   public final SliderSetting maxCps = this.addSetting(new SliderSetting("Max CPS", 1.0F, 20.0F, 12.0F, 0.5F));
   public final BooleanSetting onlyEntities = this.addSetting(new BooleanSetting("Only on entities", true));
   public final BooleanSetting waitCooldown = this.addSetting(new BooleanSetting("Wait for charge", false));
   private final Random random = new Random();
   private long nextClick;

   public AutoClickerModule() {
      super("Auto Clicker", "COMBAT", "Clicks for you while you hold attack.");
      ClientTickEvents.START_CLIENT_TICK.register(mc -> {
         if (this.isEnabled()) {
            this.click(mc);
         }
      });
   }

   private void click(MinecraftClient mc) {
      if (mc.player != null && mc.interactionManager != null && mc.currentScreen == null) {
         if (!mc.options.attackKey.isPressed()) {
            this.nextClick = 0L;
         } else {
            long now = System.currentTimeMillis();
            if (now >= this.nextClick) {
               HitResult hit = mc.crosshairTarget;
               boolean onEntity = hit instanceof EntityHitResult;
               if (!this.onlyEntities.get() || onEntity) {
                  if (!this.waitCooldown.get() || !(mc.player.getAttackCooldownProgress(0.5F) < 0.95F)) {
                     if (onEntity) {
                        Entity e = ((EntityHitResult)hit).getEntity();
                        mc.interactionManager.attackEntity(mc.player, e);
                     }

                     mc.player.swingHand(Hand.MAIN_HAND);
                     float lo = Math.min(this.minCps.getFloat(), this.maxCps.getFloat());
                     float hi = Math.max(this.minCps.getFloat(), this.maxCps.getFloat());
                     float cps = lo + this.random.nextFloat() * (hi - lo);
                     this.nextClick = now + (long)(1000.0F / Math.max(1.0F, cps));
                  }
               }
            }
         }
      }
   }
}
