package com.nexonclient.modules.misc;

import com.nexonclient.gui.Icons;
import com.nexonclient.gui.Notifications;
import com.nexonclient.modules.BooleanSetting;
import com.nexonclient.modules.Module;
import net.minecraft.client.MinecraftClient;

public class WeatherNotifierModule extends Module {
   public final BooleanSetting thunder = this.addSetting(new BooleanSetting("Thunder too", false));
   private Boolean lastRaining;
   private Boolean lastThundering;

   public WeatherNotifierModule() {
      super("Weather Notifier", "MISC", "Notifies you when it starts or stops raining.");
   }

   @Override
   protected void onEnable() {
      this.lastRaining = null;
      this.lastThundering = null;
   }

   @Override
   public void onTick() {
      MinecraftClient mc = MinecraftClient.getInstance();
      if (mc.world != null && mc.player != null) {
         boolean raining = mc.world.getRainGradient(1.0F) > 0.2F;
         boolean thundering = mc.world.getThunderGradient(1.0F) > 0.9F;
         if (this.lastRaining != null && raining != this.lastRaining) {
            if (raining) {
               Notifications.push("Rain started", "Grab some cover", Icons.Type.CLOUD_RAIN, -9459457, 5000L);
            } else {
               Notifications.push("Skies cleared", "The rain has stopped", Icons.Type.SUN, -14249, 5000L);
            }
         }

         if (this.thunder.get() && this.lastThundering != null && thundering && !this.lastThundering) {
            Notifications.push("Thunderstorm", "Lightning can strike, mobs spawn in the dark", Icons.Type.CLOUD_RAIN, -4944641, 6000L);
         }

         this.lastRaining = raining;
         this.lastThundering = thundering;
      } else {
         this.lastRaining = null;
         this.lastThundering = null;
      }
   }
}
