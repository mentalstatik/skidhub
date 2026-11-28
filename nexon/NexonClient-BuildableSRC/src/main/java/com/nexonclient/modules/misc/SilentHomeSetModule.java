package com.nexonclient.modules.misc;

import com.nexonclient.modules.BooleanSetting;
import com.nexonclient.modules.Module;
import com.nexonclient.modules.StringSetting;
import net.minecraft.client.MinecraftClient;

public class SilentHomeSetModule extends Module {
   private static final long WINDOW_MS = 1000L;
   private static SilentHomeSetModule instance;
   public final StringSetting command = this.addSetting(new StringSetting("Command", "Sent without the slash, straight to the server.", "sethome 1"));
   public final BooleanSetting hideReply = this.addSetting(new BooleanSetting("Hide the reply", "Drops what the server says back, chat and action bar.", true));
   private long quietUntil;
   private long lastFire;

   public SilentHomeSetModule() {
      super("Silent Home Set", "DONUT", "Sets a home on a keypress, with no message and no typing.");
      instance = this;
      this.setEnabled(true);
   }

   public static boolean suppressing() {
      SilentHomeSetModule m = instance;
      return m != null && m.hideReply.get() && System.currentTimeMillis() < m.quietUntil;
   }

   public void fire() {
      MinecraftClient mc = MinecraftClient.getInstance();
      if (mc.player != null && mc.getNetworkHandler() != null) {
         long now = System.currentTimeMillis();
         if (now - this.lastFire >= 300L) {
            this.lastFire = now;
            this.quietUntil = now + 1000L;
            mc.getNetworkHandler().sendChatCommand(this.command());
         }
      }
   }

   private String command() {
      String s = this.command.get();
      return s != null && !s.trim().isEmpty() ? s.trim().replaceFirst("^/", "") : "sethome 1";
   }
}
