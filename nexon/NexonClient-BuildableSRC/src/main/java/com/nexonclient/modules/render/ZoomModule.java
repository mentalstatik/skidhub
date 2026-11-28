package com.nexonclient.modules.render;

import com.nexonclient.modules.BooleanSetting;
import com.nexonclient.modules.Module;
import com.nexonclient.modules.SliderSetting;

public class ZoomModule extends Module {
   private static final double EASE_SPEED = 11.0;
   public final SliderSetting factor = this.addSetting(new SliderSetting("Factor", 2.0F, 10.0F, 4.0F, 0.5F, "x"));
   public final BooleanSetting smooth = this.addSetting(new BooleanSetting("Smooth", true));
   private double current = 1.0;
   private long lastNanos = 0L;
   private static ZoomModule instance;

   public ZoomModule() {
      super("Zoom", "VISUALS", "Allows you to zoom in for a closer view.");
      instance = this;
   }

   public static ZoomModule getInstance() {
      return instance;
   }

   public double currentFactor() {
      long now = System.nanoTime();
      double delta = this.lastNanos == 0L ? 0.0 : Math.min(0.1, (now - this.lastNanos) / 1.0E9);
      this.lastNanos = now;
      double target = this.isEnabled() ? this.factor.getFloat() : 1.0;
      if (!this.smooth.get()) {
         this.current = target;
         return this.current;
      } else {
         double ease = 1.0 - Math.exp(-11.0 * Math.max(0.0, delta));
         this.current = this.current + (target - this.current) * ease;
         if (Math.abs(this.current - target) < 0.001) {
            this.current = target;
         }

         return this.current;
      }
   }
}
