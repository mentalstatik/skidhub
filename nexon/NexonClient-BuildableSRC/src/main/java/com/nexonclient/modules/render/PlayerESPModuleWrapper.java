package com.nexonclient.modules.render;

import com.nexonclient.modules.BooleanSetting;
import com.nexonclient.modules.ColorSetting;
import com.nexonclient.modules.Module;
import com.nexonclient.modules.SliderSetting;

public class PlayerESPModuleWrapper extends Module {
   private static PlayerESPModuleWrapper instance;
   public final ColorSetting color = this.addSetting(new ColorSetting("Color", -1743762));
   public final BooleanSetting tracers = this.addSetting(new BooleanSetting("Tracers", false));
   public final SliderSetting range = this.addSetting(new SliderSetting("Range", 8.0F, 256.0F, 128.0F, 4.0F, " blocks"));

   public PlayerESPModuleWrapper() {
      super("Player ESP", "RENDER", "Highlights players through walls.");
      instance = this;
   }

   public static PlayerESPModuleWrapper getActive() {
      return instance != null && instance.isEnabled() ? instance : null;
   }
}
