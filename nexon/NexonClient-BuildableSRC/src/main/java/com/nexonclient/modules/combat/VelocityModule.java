package com.nexonclient.modules.combat;

import com.nexonclient.modules.BooleanSetting;
import com.nexonclient.modules.Module;
import com.nexonclient.modules.SliderSetting;

public class VelocityModule extends Module {
   public final SliderSetting horizontal = this.addSetting(new SliderSetting("Horizontal", 0.0F, 100.0F, 60.0F, 5.0F, "%"));
   public final SliderSetting vertical = this.addSetting(new SliderSetting("Vertical", 0.0F, 100.0F, 100.0F, 5.0F, "%"));
   public final BooleanSetting explosions = this.addSetting(new BooleanSetting("Explosions too", true));
   private static VelocityModule instance;

   public VelocityModule() {
      super("Velocity", "COMBAT", "Reduces the knockback you take.");
      instance = this;
   }

   public static VelocityModule getInstance() {
      return instance;
   }

   public static VelocityModule getActive() {
      return instance != null && instance.isEnabled() ? instance : null;
   }
}
