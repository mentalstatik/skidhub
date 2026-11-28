package dev.larp.addon.modules;

import dev.larp.addon.LarpAddon;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.settings.SettingGroup;
import meteordevelopment.meteorclient.settings.IntSetting.Builder;
import meteordevelopment.meteorclient.systems.modules.Module;

public class AutoSneak extends Module {
   private final SettingGroup sgGeneral;
   private final Setting<Integer> pitch;
   private final Setting<Boolean> waterOnly;

   public AutoSneak() {
      super(LarpAddon.MISC, "auto-sneak", "sneaks for you");
      SettingGroup var12 = this.settings.getDefaultGroup();
      this.sgGeneral = var12;
      Setting var15 = this.sgGeneral
         .add(
            new Builder().name("pitch").description("more = sneaks when not looking that much down").defaultValue(5).min(0).max(10).sliderRange(0, 10).build()
         );
      this.pitch = var15;
      Setting var18 = this.sgGeneral
         .add(
            new meteordevelopment.meteorclient.settings.BoolSetting.Builder()
               .name("water-only")
               .description("only sneak when in water")
               .defaultValue(false)
               .build()
         );
      this.waterOnly = var18;
   }

   public boolean shouldSneak() {
      if (this.isActive() && this.mc.player != null) {
         float var10000 = this.mc.player.getPitch();
         float var30 = this.pitch.get().intValue();
         return var10000 < 90.0F - var30 ? false : !this.waterOnly.get() || this.mc.player.isTouchingWater();
      } else {
         return false;
      }
   }
}
