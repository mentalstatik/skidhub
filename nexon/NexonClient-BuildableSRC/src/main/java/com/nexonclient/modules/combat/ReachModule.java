package com.nexonclient.modules.combat;

import com.nexonclient.modules.Module;
import com.nexonclient.modules.SliderSetting;

public class ReachModule extends Module {
   public final SliderSetting entityReach = this.addSetting(new SliderSetting("Entity reach", 3.0F, 6.0F, 3.5F, 0.05F, " blocks"));
   public final SliderSetting blockReach = this.addSetting(new SliderSetting("Block reach", 4.5F, 7.0F, 5.0F, 0.05F, " blocks"));
   private static ReachModule instance;

   public ReachModule() {
      super("Reach", "COMBAT", "Hit entities and reach blocks from further away.");
      instance = this;
   }

   public static ReachModule getActive() {
      return instance != null && instance.isEnabled() ? instance : null;
   }
}
