package dev.larp.addon.modules;

import dev.larp.addon.LarpAddon;
import meteordevelopment.meteorclient.events.world.TickEvent.Post;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.settings.SettingGroup;
import meteordevelopment.meteorclient.settings.IntSetting.Builder;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.meteorclient.utils.misc.Keybind;
import meteordevelopment.meteorclient.utils.player.ChatUtils;
import meteordevelopment.orbit.EventHandler;

public class HomeMacro extends Module {
   private final SettingGroup sgGeneral;
   private final Setting<Integer> home;
   private final Setting<Keybind> setKey;
   private final Setting<Keybind> tpKey;
   private int t;

   public HomeMacro() {
      super(LarpAddon.MISC, "home-macro", "pretty self explanatory");
      SettingGroup var14 = this.settings.getDefaultGroup();
      this.sgGeneral = var14;
      Setting var17 = this.sgGeneral.add(new Builder().name("home").description("which home slot").defaultValue(1).min(1).max(3).sliderRange(1, 3).build());
      this.home = var17;
      Setting var20 = this.sgGeneral
         .add(new meteordevelopment.meteorclient.settings.KeybindSetting.Builder().name("set-key").description("sets home").action(this::set).build());
      this.setKey = var20;
      Setting var23 = this.sgGeneral
         .add(new meteordevelopment.meteorclient.settings.KeybindSetting.Builder().name("tp-key").description("goes to home").action(this::tp).build());
      this.tpKey = var23;
      this.t = -1;
   }

   private void set() {
      if (this.isActive() && this.mc.player != null && this.mc.currentScreen == null) {
         String var14 = String.valueOf(this.home.get());
         ChatUtils.sendPlayerMsg("/delhome " + var14);
         this.t = 0;
      }
   }

   private void tp() {
      if (this.isActive() && this.mc.player != null && this.mc.currentScreen == null) {
         String var14 = String.valueOf(this.home.get());
         ChatUtils.sendPlayerMsg("/home " + var14);
      }
   }

   @EventHandler
   private void onTick(Post var1) {
      if (this.t >= 0) {
         int var13 = this.t + 1;
         this.t = var13;
         if (var13 >= 20) {
            String var9 = String.valueOf(this.home.get());
            ChatUtils.sendPlayerMsg("/sethome " + var9);
            this.t = -1;
            return;
         }
      }
   }

   @Override
   public void onActivate() {
      this.t = -1;
   }

   @Override
   public void onDeactivate() {
      this.t = -1;
   }
}
