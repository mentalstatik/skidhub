package com.nexonclient.modules.combat;

import com.nexonclient.combat.Targets;
import com.nexonclient.modules.BooleanSetting;
import com.nexonclient.modules.ModeSetting;
import com.nexonclient.modules.Module;
import com.nexonclient.modules.SliderSetting;
import java.util.Random;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.EntityHitResult;

public class TriggerbotModule extends Module {
   public final SliderSetting minDelay = this.addSetting(new SliderSetting("Min delay", 0.0F, 300.0F, 30.0F, 5.0F, " ms"));
   public final SliderSetting maxDelay = this.addSetting(new SliderSetting("Max delay", 0.0F, 300.0F, 90.0F, 5.0F, " ms"));
   public final SliderSetting charge = this.addSetting(new SliderSetting("Attack at charge", 0.5F, 1.0F, 0.95F, 0.01F));
   public final ModeSetting weapon = this.addSetting(new ModeSetting("Weapon", new String[]{"Any", "Sword", "Axe", "Sword or axe"}, "Any"));
   public final BooleanSetting players = this.addSetting(new BooleanSetting("Players", true));
   public final BooleanSetting mobs = this.addSetting(new BooleanSetting("Mobs", true));
   public final BooleanSetting onlyCrit = this.addSetting(new BooleanSetting("Only when falling (crits)", false));
   public final BooleanSetting skipShield = this.addSetting(new BooleanSetting("Skip blocking players", false));
   private final Random random = new Random();
   private long onTargetSince = -1L;
   private long waitMs;

   public TriggerbotModule() {
      super("Triggerbot", "COMBAT", "Auto-attacks the entity on your crosshair.");
   }

   @Override
   public void onTick() {
      MinecraftClient mc = MinecraftClient.getInstance();
      if (mc.player != null && mc.interactionManager != null) {
         if (mc.crosshairTarget instanceof EntityHitResult hit && hit.getEntity() instanceof LivingEntity target && target.isAlive()) {
            if (!(hit.getEntity() instanceof PlayerEntity p ? !this.players.get() || this.skipShield.get() && p.isBlocking() : !this.mobs.get())) {
               ItemStack held = mc.player.getMainHandStack();
               String selectedWeapon = this.weapon.get();

               boolean weaponOk = switch (selectedWeapon) {
                  case "Sword" -> CombatItems.isSword(held);
                  case "Axe" -> CombatItems.isAxe(held);
                  case "Sword or axe" -> CombatItems.isSword(held) || CombatItems.isAxe(held);
                  default -> true;
               };
               if (weaponOk) {
                  if (!this.onlyCrit.get() || !mc.player.isOnGround() && !(mc.player.getVelocity().y >= 0.0)) {
                     long now = System.currentTimeMillis();
                     if (this.onTargetSince < 0L) {
                        this.onTargetSince = now;
                        float lo = Math.min(this.minDelay.getFloat(), this.maxDelay.getFloat());
                        float hi = Math.max(this.minDelay.getFloat(), this.maxDelay.getFloat());
                        this.waitMs = (long)(lo + this.random.nextFloat() * (hi - lo));
                     }

                     if (now - this.onTargetSince >= this.waitMs && Targets.cooldownReady(this.charge.getFloat())) {
                        mc.interactionManager.attackEntity(mc.player, target);
                        mc.player.swingHand(Hand.MAIN_HAND);
                        this.onTargetSince = -1L;
                     }
                  }
               }
            }
         } else {
            this.onTargetSince = -1L;
         }
      }
   }
}
