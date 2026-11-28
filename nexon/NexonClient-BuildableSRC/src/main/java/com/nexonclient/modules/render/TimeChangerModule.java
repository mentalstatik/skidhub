package com.nexonclient.modules.render;

import com.nexonclient.modules.ModeSetting;
import com.nexonclient.modules.Module;
import com.nexonclient.modules.SliderSetting;

public class TimeChangerModule extends Module {
   private static TimeChangerModule instance;
   public final ModeSetting time = this.addSetting(new ModeSetting("Time", new String[]{"Day", "Noon", "Sunset", "Night", "Sunrise", "Custom"}, "Noon"));
   public final SliderSetting custom = this.addSetting(new SliderSetting("Custom ticks", 0.0F, 23999.0F, 6000.0F, 100.0F));

   public TimeChangerModule() {
      super("Time Changer", "RENDER", "Locks the sky to a time of day you pick (just for you).");
      this.custom.visibleWhen(() -> this.time.is("Custom"));
      instance = this;
   }

   public static long forced() {
      TimeChangerModule m = instance;
      if (m != null && m.isEnabled()) {
         String var1 = m.time.get();
         switch (var1) {
            case "Day":
               return 1000L;
            case "Noon":
               return 6000L;
            case "Sunset":
               return 12000L;
            case "Night":
               return 18000L;
            case "Sunrise":
               return 23000L;
            default:
               return m.custom.getInt();
         }
      } else {
         return -1L;
      }
   }
}
