package dev.sober.modules;

import dev.sober.event.EventHandler;
import dev.sober.event.impl.TickEvent;
import dev.sober.module.BusModule;
import dev.sober.module.ModuleCategory;
import dev.sober.setting.lite.NumberSetting;
import net.minecraft.client.MinecraftClient;
import net.minecraft.util.math.Vec3d;

public final class HomeMeta extends BusModule {
   private static final double TELEPORT_DISTANCE_SQ = 25.0;
   private final NumberSetting homeNumber = this.addSetting("home-number", new NumberSetting("Home Number", 3.0F, 1.0F, 10.0F).step(1.0F));
   private final NumberSetting delay = this.addSetting("delay", new NumberSetting("Delay (s)", 0.5F, 0.0F, 10.0F).step(0.5F));
   private final NumberSetting rtpTimeout = this.addSetting("rtp-max-timeout", new NumberSetting("RTP Timeout (s)", 10.0F, 1.0F, 30.0F).step(1.0F));
   private HomeMeta.Step step;
   private long nextAtMs;
   private long rtpDeadlineMs;
   private Vec3d rtpStart;
   private int home;

   public HomeMeta() {
      super("home-meta", "Home Meta", "Re-sets a home, RTPs away, then teleports back home.", ModuleCategory.BASE_RAID);
   }

   @Override
   public boolean persistEnabled() {
      return false;
   }

   @Override
   public boolean inConfigs() {
      return false;
   }

   @Override
   public void onEnable() {
      if (MinecraftClient.getInstance().player == null) {
         this.requestDisable();
      } else {
         this.home = this.homeNumber.getInt();
         this.step = HomeMeta.Step.DELHOME;
         this.nextAtMs = 0L;
      }
   }

   @EventHandler
   public void onTick(TickEvent event) {
      MinecraftClient mc = MinecraftClient.getInstance();
      if (mc.player != null && mc.getNetworkHandler() != null) {
         long now = System.currentTimeMillis();
         if (now >= this.nextAtMs) {
            long delayMs = (long)(this.delay.get() * 1000.0);
            switch (this.step) {
               case DELHOME:
                  command(mc, "delhome " + this.home);
                  this.step = HomeMeta.Step.SETHOME;
                  this.nextAtMs = now + delayMs;
                  break;
               case SETHOME:
                  command(mc, "sethome " + this.home);
                  this.step = HomeMeta.Step.RTP;
                  this.nextAtMs = now + delayMs;
                  break;
               case RTP:
                  this.rtpStart = mc.player.getEntityPos();
                  command(mc, "rtp");
                  this.rtpDeadlineMs = now + (long)(this.rtpTimeout.get() * 1000.0);
                  this.step = HomeMeta.Step.WAIT_TELEPORT;
                  break;
               case WAIT_TELEPORT:
                  boolean moved = mc.player.getEntityPos().squaredDistanceTo(this.rtpStart) > 25.0;
                  if (moved || now >= this.rtpDeadlineMs) {
                     this.step = HomeMeta.Step.HOME;
                     this.nextAtMs = now + delayMs;
                  }
                  break;
               case HOME:
                  command(mc, "home " + this.home);
                  this.requestDisable();
            }
         }
      } else {
         this.requestDisable();
      }
   }

   private static void command(MinecraftClient mc, String command) {
      mc.getNetworkHandler().sendChatCommand(command);
   }

   private enum Step {
      DELHOME,
      SETHOME,
      RTP,
      WAIT_TELEPORT,
      HOME;
   }
}
