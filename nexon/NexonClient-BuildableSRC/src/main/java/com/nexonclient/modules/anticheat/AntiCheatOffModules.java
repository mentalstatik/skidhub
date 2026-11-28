package com.nexonclient.modules.anticheat;

import com.nexonclient.mixin.InteractionManagerAccessor;
import com.nexonclient.modules.BooleanSetting;
import com.nexonclient.modules.ModeSetting;
import com.nexonclient.modules.Module;
import com.nexonclient.modules.SliderSetting;
import java.util.List;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.option.GameOptions;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec2f;
import net.minecraft.util.math.Vec3d;

public final class AntiCheatOffModules {
   private static String category = "MISC";

   private AntiCheatOffModules() {
   }

   public static List<Module> all(String cat) {
      category = cat;
      return List.of(new AntiCheatOffModules.Speed(), new AntiCheatOffModules.Fly(), new AntiCheatOffModules.BoatFly(), new AntiCheatOffModules.SpeedMine());
   }

   private static double[] wish(ClientPlayerEntity p) {
      Vec2f in = p.input.getMovementInput();
      double fwd = in.y;
      double side = in.x;
      double len = Math.sqrt(fwd * fwd + side * side);
      if (len < 0.001) {
         return new double[]{0.0, 0.0};
      } else {
         fwd /= len;
         side /= len;
         double yr = Math.toRadians(p.getYaw());
         return new double[]{-Math.sin(yr) * fwd + Math.cos(yr) * side, Math.cos(yr) * fwd + Math.sin(yr) * side};
      }
   }

   public static final class BoatFly extends Module {
      final SliderSetting speed = this.addSetting(new SliderSetting("Speed", 2.0F, 60.0F, 20.0F, 0.5F, " b/s"));
      final SliderSetting vertical = this.addSetting(new SliderSetting("Vertical speed", 1.0F, 30.0F, 8.0F, 0.5F, " b/s"));

      BoatFly() {
         super("Boat Fly", AntiCheatOffModules.category, "(no anticheat) Fly the boat you're in. Jump to rise, sprint key to sink.");
         ClientTickEvents.END_CLIENT_TICK.register(this::tick);
      }

      private void tick(MinecraftClient mc) {
         ClientPlayerEntity p = mc.player;
         if (this.isEnabled() && p != null) {
            Entity v = p.getVehicle();
            if (v != null) {
               GameOptions o = mc.options;
               double[] d = AntiCheatOffModules.wish(p);
               double s = this.speed.getFloat() / 20.0;
               double vs = this.vertical.getFloat() / 20.0;
               double vy = (o.jumpKey.isPressed() ? vs : 0.0) - (o.sprintKey.isPressed() ? vs : 0.0);
               v.setYaw(p.getYaw());
               v.setVelocity(d[0] * s, vy, d[1] * s);
            }
         }
      }
   }

   public static final class Fly extends Module {
      final SliderSetting speed = this.addSetting(new SliderSetting("Speed", 2.0F, 60.0F, 15.0F, 0.5F, " b/s"));
      final SliderSetting vertical = this.addSetting(new SliderSetting("Vertical speed", 2.0F, 40.0F, 10.0F, 0.5F, " b/s"));
      final BooleanSetting antiKick = this.addSetting(new BooleanSetting("Anti kick", true));
      private int ticks;

      Fly() {
         super("Fly", AntiCheatOffModules.category, "(no anticheat) Fly around. Jump to rise, sneak to sink.");
         ClientTickEvents.END_CLIENT_TICK.register(this::tick);
      }

      private void tick(MinecraftClient mc) {
         ClientPlayerEntity p = mc.player;
         if (this.isEnabled() && p != null && !p.hasVehicle()) {
            GameOptions o = mc.options;
            double[] d = AntiCheatOffModules.wish(p);
            double s = this.speed.getFloat() / 20.0;
            double vs = this.vertical.getFloat() / 20.0;
            double vy = (o.jumpKey.isPressed() ? vs : 0.0) - (o.sneakKey.isPressed() ? vs : 0.0);
            if (this.antiKick.get() && ++this.ticks % 40 == 0 && vy == 0.0) {
               vy = -0.04;
            }

            p.setVelocity(d[0] * s, vy, d[1] * s);
            p.fallDistance = 0.0;
         }
      }
   }

   public static final class Speed extends Module {
      final SliderSetting speed = this.addSetting(new SliderSetting("Speed", 5.0F, 40.0F, 12.0F, 0.5F, " b/s"));
      final BooleanSetting groundOnly = this.addSetting(new BooleanSetting("Only on ground", false));

      Speed() {
         super("Speed", AntiCheatOffModules.category, "(no anticheat) Move faster than sprinting.");
         ClientTickEvents.END_CLIENT_TICK.register(this::tick);
      }

      private void tick(MinecraftClient mc) {
         ClientPlayerEntity p = mc.player;
         if (this.isEnabled() && p != null && !p.hasVehicle() && !p.getAbilities().flying && (!this.groundOnly.get() || p.isOnGround())) {
            double[] d = AntiCheatOffModules.wish(p);
            Vec3d v = p.getVelocity();
            double s = this.speed.getFloat() / 20.0;
            if (d[0] == 0.0 && d[1] == 0.0) {
               if (p.isOnGround()) {
                  p.setVelocity(v.x * 0.5, v.y, v.z * 0.5);
               }
            } else {
               p.setVelocity(d[0] * s, v.y, d[1] * s);
            }
         }
      }
   }

   public static final class SpeedMine extends Module {
      final ModeSetting mode = this.addSetting(new ModeSetting("Mode", new String[]{"Safe", "Multiplier"}, "Safe"));
      final SliderSetting breakAt = this.addSetting(
         new SliderSetting("Break at", "How far through a block it finishes it. Servers accept 70% and up.", 0.5F, 1.0F, 0.72F, 0.01F, "")
      );
      final SliderSetting multiplier = this.addSetting(new SliderSetting("Speed", 1.0F, 3.0F, 1.5F, 0.05F, "x"));
      final BooleanSetting noDelay = this.addSetting(new BooleanSetting("No break delay", true));
      private float last;

      SpeedMine() {
         super("Speed Mine", AntiCheatOffModules.category, "(no anticheat) Mine faster. Safe finishes blocks as early as servers accept.");
         this.breakAt.visibleWhen(() -> this.mode.is("Safe"));
         this.multiplier.visibleWhen(() -> this.mode.is("Multiplier"));
         ClientTickEvents.END_CLIENT_TICK.register(this::tick);
      }

      private void tick(MinecraftClient mc) {
         if (this.isEnabled() && mc.player != null && mc.world != null && mc.interactionManager != null) {
            InteractionManagerAccessor im = (InteractionManagerAccessor)mc.interactionManager;
            if (this.noDelay.get()) {
               im.legion$setCooldown(0);
            }

            float progress = im.legion$getProgress();
            if (!mc.interactionManager.isBreakingBlock() || progress <= 0.0F || progress >= 1.0F) {
               this.last = Math.max(0.0F, Math.min(1.0F, progress));
            } else if (this.mode.is("Safe")) {
               BlockPos pos = im.legion$getPos();
               if (pos != null) {
                  float delta = mc.world.getBlockState(pos).calcBlockBreakingDelta(mc.player, mc.world, pos);
                  if (delta > 0.0F && progress + delta >= this.breakAt.getFloat()) {
                     im.legion$setProgress(1.0F);
                  }
               }

               this.last = progress;
            } else {
               float step = progress - this.last;
               if (step > 0.0F) {
                  progress = Math.min(1.0F, progress + (this.multiplier.getFloat() - 1.0F) * step);
                  im.legion$setProgress(progress);
               }

               this.last = progress;
            }
         }
      }
   }
}
