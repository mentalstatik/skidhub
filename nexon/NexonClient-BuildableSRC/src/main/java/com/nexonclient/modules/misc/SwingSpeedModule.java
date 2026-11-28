package com.nexonclient.modules.misc;

import com.nexonclient.modules.Module;
import com.nexonclient.modules.SliderSetting;

public class SwingSpeedModule extends Module {
   private static volatile SwingSpeedModule ACTIVE;
   private final SliderSetting speed = this.addSetting(
      new SliderSetting("Speed", "Multiplier for your own hand-swing animation speed (1.0 = vanilla, lower = slower)", 0.01F, 3.0F, 1.0F, 0.01F)
   );

   public SwingSpeedModule() {
      super("Swing Speed", "VISUALS", "Speeds up or slows down your own hand-swing animation — visual only");
      ACTIVE = this;
   }

   public static SwingSpeedModule getActive() {
      return ACTIVE;
   }

   public float getSpeedMultiplier() {
      return this.speed.getFloat();
   }
}
