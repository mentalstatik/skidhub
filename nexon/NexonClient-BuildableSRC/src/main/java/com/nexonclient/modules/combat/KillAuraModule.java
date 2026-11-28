package com.nexonclient.modules.combat;

import com.nexonclient.combat.LegitAim;
import com.nexonclient.combat.Rotations;
import com.nexonclient.combat.Targets;
import com.nexonclient.modules.BooleanSetting;
import com.nexonclient.modules.ModeSetting;
import com.nexonclient.modules.Module;
import com.nexonclient.modules.SliderSetting;
import java.util.List;
import java.util.Random;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.EntityHitResult;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;

public class KillAuraModule extends Module {
   public final SliderSetting range;
   public final SliderSetting fov;
   public final ModeSetting priority;
   public final BooleanSetting players;
   public final BooleanSetting hostiles;
   public final BooleanSetting passives;
   public final SliderSetting turnSpeed;
   public final SliderSetting smoothness;
   public final SliderSetting reaction;
   public final SliderSetting cooldown;
   public final BooleanSetting onlyWithWeapon;
   private final Random random = new Random();
   private float nextThreshold = 0.95F;
   private LivingEntity locked;
   private int reactionLeft;

   public KillAuraModule() {
      super("Kill Aura", "COMBAT", "Turns your camera onto a target in front of you and hits it when your crosshair is on it.");
      this.range = this.addSetting(new SliderSetting("Range", 2.0F, 6.0F, 3.4F, 0.1F, " blocks"));
      this.fov = this.addSetting(new SliderSetting("FOV", 30.0F, 180.0F, 90.0F, 5.0F, " deg"));
      this.priority = this.addSetting(new ModeSetting("Priority", new String[]{"Distance", "Angle", "Health"}, "Angle"));
      this.players = this.addSetting(new BooleanSetting("Players", true));
      this.hostiles = this.addSetting(new BooleanSetting("Hostile mobs", true));
      this.passives = this.addSetting(new BooleanSetting("Animals", false));
      this.turnSpeed = this.addSetting(new SliderSetting("Turn speed", 60.0F, 720.0F, 300.0F, 10.0F, " deg/s"));
      this.smoothness = this.addSetting(new SliderSetting("Smoothness", 1.0F, 10.0F, 6.0F, 0.5F));
      this.reaction = this.addSetting(new SliderSetting("Reaction", 0.0F, 300.0F, 140.0F, 10.0F, " ms"));
      this.cooldown = this.addSetting(new SliderSetting("Attack at charge", 0.5F, 1.0F, 0.95F, 0.01F));
      this.onlyWithWeapon = this.addSetting(new BooleanSetting("Only with sword/axe/mace", false));
   }

   @Override
   protected void onDisable() {
      Rotations.release(this);
      this.locked = null;
   }

   @Override
   public void onTick() {
      MinecraftClient mc = MinecraftClient.getInstance();
      ClientPlayerEntity p = mc.player;
      if (p != null && mc.interactionManager != null && mc.world != null) {
         if ((!this.onlyWithWeapon.get() || CombatItems.isWeapon(p.getMainHandStack())) && !p.isUsingItem() && !LegitAim.busy(mc, p)) {
            float fovDeg = this.fov.getFloat();
            LivingEntity target = this.locked;
            if (target == null
               || !target.isAlive()
               || p.getEyePos().distanceTo(Targets.aimPoint(target)) > this.range.getFloat() + 1.5F
               || Rotations.lookAngle(torso(p, target)) > fovDeg / 2.0F + 15.0F
               || !Targets.canSee(p.getEyePos(), Targets.aimPoint(target))) {
               List<LivingEntity> found = Targets.find(
                  new Targets.Filter(this.range.getFloat() + 1.5F, this.players.get(), this.hostiles.get(), this.passives.get(), false, fovDeg, false),
                  this.priority.get()
               );
               target = found.isEmpty() ? null : found.get(0);
               if (target != this.locked) {
                  float ms = this.reaction.getFloat() * (0.75F + 0.5F * this.random.nextFloat());
                  this.reactionLeft = Math.round(ms / 50.0F);
               }

               this.locked = target;
            }

            if (target == null) {
               Rotations.release(this);
            } else if (this.reactionLeft > 0) {
               this.reactionLeft--;
            } else {
               float smoothTime = Math.max(0.06F, Math.min(0.3F, 0.03F + this.smoothness.getFloat() * 0.025F));
               Rotations.aim(this, 5, torso(p, target), this.turnSpeed.getFloat(), smoothTime);
               if (mc.crosshairTarget instanceof EntityHitResult eh && eh.getEntity() == target && Targets.cooldownReady(this.nextThreshold)) {
                  mc.interactionManager.attackEntity(p, target);
                  p.swingHand(Hand.MAIN_HAND);
                  float base = this.cooldown.getFloat();
                  this.nextThreshold = Math.min(1.0F, base + this.random.nextFloat() * (1.0F - base) * 0.5F);
               }
            }
         } else {
            Rotations.release(this);
         }
      }
   }

   static Vec3d torso(ClientPlayerEntity p, LivingEntity e) {
      Box b = e.getBoundingBox();
      double h = b.getLengthY();
      double var10001 = b.minY + h * 0.45;
      double y = MathHelper.clamp(p.getEyePos().y, var10001, b.maxY - h * 0.2);
      Vec3d c = b.getCenter();
      return new Vec3d(c.x, y, c.z);
   }
}
