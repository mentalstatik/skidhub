package com.nexonclient.modules.combat;

import com.nexonclient.combat.LegitAim;
import com.nexonclient.combat.Rotations;
import com.nexonclient.combat.Targets;
import com.nexonclient.modules.BooleanSetting;
import com.nexonclient.modules.Module;
import com.nexonclient.modules.SliderSetting;
import java.util.List;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.LivingEntity;
import net.minecraft.util.hit.EntityHitResult;
import net.minecraft.util.hit.HitResult;

public class AimAssistModule extends Module {
   public final SliderSetting range = this.addSetting(new SliderSetting("Range", 2.0F, 8.0F, 4.5F, 0.1F, " blocks"));
   public final SliderSetting fov = this.addSetting(new SliderSetting("FOV", 10.0F, 120.0F, 60.0F, 5.0F, " deg"));
   public final SliderSetting speed = this.addSetting(new SliderSetting("Speed", 20.0F, 400.0F, 140.0F, 10.0F, " deg/s"));
   public final SliderSetting smoothness = this.addSetting(new SliderSetting("Smoothness", 1.0F, 10.0F, 4.0F, 0.5F));
   public final BooleanSetting players = this.addSetting(new BooleanSetting("Players", true));
   public final BooleanSetting hostiles = this.addSetting(new BooleanSetting("Hostile mobs", true));
   public final BooleanSetting animals = this.addSetting(new BooleanSetting("Animals", false));
   public final BooleanSetting whileClicking = this.addSetting(new BooleanSetting("Only while clicking", false));

   public AimAssistModule() {
      super("Aim Assist", "COMBAT", "Gently helps your aim onto visible targets near your crosshair.");
   }

   @Override
   protected void onDisable() {
      Rotations.release(this);
   }

   @Override
   public void onTick() {
      MinecraftClient mc = MinecraftClient.getInstance();
      if (mc.player == null || mc.world == null || LegitAim.busy(mc, mc.player)) {
         Rotations.release(this);
      } else if (this.whileClicking.get() && !mc.options.attackKey.isPressed()) {
         Rotations.release(this);
      } else {
         List<LivingEntity> found = Targets.find(
            new Targets.Filter(this.range.getFloat(), this.players.get(), this.hostiles.get(), this.animals.get(), false, this.fov.getFloat(), false), "Angle"
         );
         HitResult h = mc.crosshairTarget;
         if (!found.isEmpty() && !(h instanceof EntityHitResult eh && eh.getEntity() == found.get(0))) {
            float smoothTime = Math.max(0.08F, Math.min(0.35F, 0.05F + this.smoothness.getFloat() * 0.03F));
            Rotations.aim(this, 1, KillAuraModule.torso(mc.player, found.get(0)), this.speed.getFloat(), smoothTime);
         } else {
            Rotations.release(this);
         }
      }
   }
}
