package dev.larp.addon.modules;

import dev.larp.addon.LarpAddon;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.settings.SettingGroup;
import meteordevelopment.meteorclient.settings.IntSetting.Builder;
import meteordevelopment.meteorclient.systems.modules.Module;

public class SwingSpeed extends Module {
   private final SettingGroup sgGeneral;
   public final Setting<Integer> duration;
   public final Setting<Boolean> smoothMining;

   public SwingSpeed() {
      super(LarpAddon.MISC, "swing-speed", "enable old animations and skip swapping animation in hand view");
      SettingGroup var12 = this.settings.getDefaultGroup();
      this.sgGeneral = var12;
      Setting var15 = this.sgGeneral.add(new Builder().name("duration").description("in ticks").defaultValue(20).min(0).max(100).sliderRange(0, 100).build());
      this.duration = var15;
      Setting var18 = this.sgGeneral
         .add(
            new meteordevelopment.meteorclient.settings.BoolSetting.Builder()
               .name("smooth-mining")
               .description("dont restart swing")
               .defaultValue(false)
               .build()
         );
      this.smoothMining = var18;
   }
}
