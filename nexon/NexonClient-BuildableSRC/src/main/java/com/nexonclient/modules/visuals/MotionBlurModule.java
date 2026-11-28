package com.nexonclient.modules.visuals;

import com.nexonclient.modules.Module;
import com.nexonclient.modules.SliderSetting;
import net.minecraft.util.Identifier;

public class MotionBlurModule extends Module {
   public final SliderSetting strength = this.addSetting(new SliderSetting("Strength", 1.0F, 10.0F, 5.0F, 1.0F));
   private static MotionBlurModule instance;

   public MotionBlurModule() {
      super("Motion Blur", "VISUALS", "Smooth camera motion blur with adjustable strength.");
      instance = this;
   }

   public static Identifier activeEffect() {
      if (instance != null && instance.isEnabled()) {
         int level = Math.max(1, Math.min(10, Math.round(instance.strength.getFloat())));
         return Identifier.of("nexonclient", "motion_blur_" + level);
      } else {
         return null;
      }
   }
}
