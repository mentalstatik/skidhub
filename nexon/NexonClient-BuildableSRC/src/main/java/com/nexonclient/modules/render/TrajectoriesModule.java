package com.nexonclient.modules.render;

import com.nexonclient.modules.BooleanSetting;
import com.nexonclient.modules.ColorSetting;
import com.nexonclient.modules.Module;

public class TrajectoriesModule extends Module {
   public final BooleanSetting themeColor = this.addSetting(new BooleanSetting("Use theme colour", true));
   public final ColorSetting color = this.addSetting(new ColorSetting("Color", -8599553));
   public final BooleanSetting landingMarker;
   public final BooleanSetting offhand;

   public TrajectoriesModule() {
      super("Trajectories", "RENDER", "Shows where your ender pearl will land while you hold one.");
      this.color.visibleWhen(() -> !this.themeColor.get());
      this.landingMarker = this.addSetting(new BooleanSetting("Landing marker", true));
      this.offhand = this.addSetting(new BooleanSetting("Pearl in offhand too", true));
   }
}
