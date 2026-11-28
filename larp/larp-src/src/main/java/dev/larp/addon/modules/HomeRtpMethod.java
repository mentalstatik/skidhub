package dev.larp.addon.modules;

import dev.larp.addon.LarpAddon;
import dev.larp.addon.util.HomeRtpState;
import meteordevelopment.meteorclient.events.world.TickEvent.Post;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.settings.SettingGroup;
import meteordevelopment.meteorclient.settings.IntSetting.Builder;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.meteorclient.utils.player.ChatUtils;
import meteordevelopment.orbit.EventHandler;

public class HomeRtpMethod extends Module {
   private final SettingGroup sgGeneral;
   private final Setting<Integer> home;
   private HomeRtpState step;
   private int timer;
   private boolean armed;

   public HomeRtpMethod() {
      super(LarpAddon.MISC, "home-rtp-method", "sets a home then rtps when youre below y-5 or something i forgot");
      SettingGroup var12 = this.settings.getDefaultGroup();
      this.sgGeneral = var12;
      Setting var15 = this.sgGeneral.add(new Builder().name("home").description("which home").defaultValue(2).min(1).max(3).sliderRange(1, 3).build());
      this.home = var15;
      this.step = HomeRtpState.IDLE;
   }

   @EventHandler
   private void onTick(Post var1) {
      if (this.mc.player != null) {
         if (this.step != HomeRtpState.IDLE) {
            int var60 = this.timer - 1;
            this.timer = var60;
            if (var60 > 0) {
               return;
            }

            switch (this.step) {
               case SETHOME:
                  String var33 = String.valueOf(this.home.get());
                  ChatUtils.sendPlayerMsg("/sethome " + var33);
                  this.step = HomeRtpState.RTP;
                  this.timer = 20;
                  return;
               case RTP:
                  ChatUtils.sendPlayerMsg("/rtp");
                  this.step = HomeRtpState.HOME;
                  this.timer = 40;
                  return;
               case HOME:
                  String var26 = String.valueOf(this.home.get());
                  ChatUtils.sendPlayerMsg("/home " + var26);
                  this.step = HomeRtpState.SETTLE;
                  this.timer = 40;
                  return;
               case SETTLE:
                  this.step = HomeRtpState.IDLE;
                  return;
               default:
                  this.step = HomeRtpState.IDLE;
                  return;
            }
         }

         double var5 = this.mc.player.getY();
         if (this.armed) {
            if (var5 >= -5.0) {
               return;
            }

            this.armed = false;
            String var51 = String.valueOf(this.home.get());
            ChatUtils.sendPlayerMsg("/delhome " + var51);
            this.step = HomeRtpState.SETHOME;
            this.timer = 20;
            return;
         }

         if (var5 >= 63.0) {
            this.armed = true;
            return;
         }
      }
   }

   @Override
   public void onActivate() {
      this.step = HomeRtpState.IDLE;
      this.timer = 0;
      this.armed = false;
   }

   @Override
   public void onDeactivate() {
      this.step = HomeRtpState.IDLE;
      this.timer = 0;
   }
}
