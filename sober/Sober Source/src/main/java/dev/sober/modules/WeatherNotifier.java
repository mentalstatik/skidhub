package dev.sober.modules;

import dev.sober.gui.Notifications;
import dev.sober.module.Category;
import dev.sober.module.Module;
import dev.sober.setting.BoolSetting;
import dev.sober.setting.Setting;

public class WeatherNotifier extends Module {
   private final Setting<Boolean> rain = this.add(new BoolSetting("Rain", "Notifies when it starts raining.", true));
   private final Setting<Boolean> thunder = this.add(new BoolSetting("Thunder", "Notifies when a thunderstorm starts.", true));
   private final Setting<Boolean> clear = this.add(new BoolSetting("Clear", "Notifies when the weather clears up.", true));
   private int state = -1;
   private int settle;

   public WeatherNotifier() {
      super("Weather Notifier", "Notifies you when the weather changes.", Category.VISUALS);
   }

   @Override
   public void onEnable() {
      this.state = -1;
   }

   @Override
   public void onGameLeft() {
      this.state = -1;
   }

   @Override
   public void onTick() {
      if (mc.world != null) {
         int now = mc.world.isThundering() ? 2 : (mc.world.isRaining() ? 1 : 0);
         if (this.state < 0) {
            this.state = now;
            this.settle = 40;
         } else if (this.settle > 0) {
            this.settle--;
            this.state = now;
         } else if (now != this.state) {
            int previous = this.state;
            this.state = now;
            if (now == 2 && this.thunder.get()) {
               Notifications.push("Weather", "A thunderstorm started.", Notifications.Type.WARNING);
            } else if (now == 1 && previous == 0 && this.rain.get()) {
               Notifications.push("Weather", "It started raining.", Notifications.Type.INFO);
            } else if (now == 0 && this.clear.get()) {
               Notifications.push("Weather", "The weather cleared up.", Notifications.Type.SUCCESS);
            }
         }
      }
   }

   @Override
   public String getInfoString() {
      return this.state == 2 ? "Thunder" : (this.state == 1 ? "Rain" : (this.state == 0 ? "Clear" : null));
   }
}
