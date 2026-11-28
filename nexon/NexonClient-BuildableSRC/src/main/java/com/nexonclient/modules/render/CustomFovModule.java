package com.nexonclient.modules.render;

import com.nexonclient.modules.BooleanSetting;
import com.nexonclient.modules.Module;
import com.nexonclient.modules.SliderSetting;
import net.minecraft.client.MinecraftClient;
import net.minecraft.util.math.Vec3d;

public class CustomFovModule extends Module {
   private static final double EASE_SPEED = 12.0;
   private static final double SPRINT_SPEED = 0.2825;
   public final SliderSetting fov = this.addSetting(new SliderSetting("FOV", 30.0F, 140.0F, 95.0F, 1.0F, "°"));
   public final BooleanSetting smooth = this.addSetting(new BooleanSetting("Smooth", true));
   public final BooleanSetting noSprintZoom = this.addSetting(new BooleanSetting("No Sprint Zoom", true));
   public final BooleanSetting speedFov = this.addSetting(new BooleanSetting("Speed FOV", false));
   public final SliderSetting speedStrength = this.addSetting(new SliderSetting("Speed Strength", 0.0F, 30.0F, 12.0F, 1.0F, "°"));
   private double current = -1.0;
   private long lastNanos = 0L;
   private static CustomFovModule instance;

   public CustomFovModule() {
      super("Custom FOV", "VISUALS", "Overrides the field of view.");
      instance = this;
      this.speedStrength.visibleWhen(() -> this.speedFov.get());
   }

   public static CustomFovModule getInstance() {
      return instance;
   }

   public float computeFov(float vanillaFov) {
      if (!this.isEnabled()) {
         return vanillaFov;
      } else {
         MinecraftClient mc = MinecraftClient.getInstance();
         double target = this.fov.getFloat() + this.speedBonus(mc);
         long now = System.nanoTime();
         double delta = this.lastNanos == 0L ? 0.0 : (now - this.lastNanos) / 1.0E9;
         this.lastNanos = now;
         if (this.current < 0.0) {
            this.current = vanillaFov;
         }

         if (!this.smooth.get()) {
            this.current = target;
         } else {
            double ease = 1.0 - Math.exp(-12.0 * Math.max(0.0, delta));
            this.current = this.current + (target - this.current) * ease;
            if (Math.abs(this.current - target) < 0.01) {
               this.current = target;
            }
         }

         return (float)this.current;
      }
   }

   private double speedBonus(MinecraftClient mc) {
      if (this.speedFov.get() && mc.player != null) {
         Vec3d vel = mc.player.getVelocity();
         double horizontalSpeed = Math.sqrt(vel.x * vel.x + vel.z * vel.z);
         double factor = Math.min(1.0, horizontalSpeed / 0.2825);
         return this.speedStrength.getFloat() * factor;
      } else {
         return 0.0;
      }
   }

   @Override
   protected void onEnable() {
      this.current = -1.0;
      this.lastNanos = 0L;
   }

   @Override
   protected void onDisable() {
      this.current = -1.0;
      this.lastNanos = 0L;
   }
}
