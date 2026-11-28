package com.nexonclient.modules.render;

import com.nexonclient.modules.BooleanSetting;
import com.nexonclient.modules.ColorSetting;
import com.nexonclient.modules.Module;
import com.nexonclient.modules.SliderSetting;

public class HoleESPModule extends Module {
   public final SliderSetting minDepth = this.addSetting(new SliderSetting("Min depth", 2.0F, 30.0F, 4.0F, 1.0F, " blocks"));
   public final ColorSetting color = this.addSetting(new ColorSetting("Color", -38070));
   public final BooleanSetting fill = this.addSetting(new BooleanSetting("Fill", true));
   public final BooleanSetting tracers = this.addSetting(new BooleanSetting("Tracers", false));
   private static HoleESPModule instance;

   public HoleESPModule() {
      super("Hole ESP", "RENDER", "Highlights 1x1 holes dug straight down in every loaded chunk.");
      instance = this;
   }

   public static HoleESPModule getActive() {
      return instance != null && instance.isEnabled() ? instance : null;
   }
}
