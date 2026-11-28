package com.nexonclient.modules.misc;

import com.nexonclient.modules.BooleanSetting;
import com.nexonclient.modules.ModeSetting;
import com.nexonclient.modules.Module;
import com.nexonclient.modules.SliderSetting;
import com.nexonclient.modules.StringSetting;
import java.util.Random;
import net.minecraft.client.MinecraftClient;

public class AutoTpaModule extends Module {
   public final ModeSetting mode;
   public final StringSetting target;
   public final SliderSetting delay;
   public final SliderSetting humanize;
   public final BooleanSetting notify;
   private long nextSendAtMs = 0L;
   private final Random random = new Random();

   public AutoTpaModule() {
      super("Auto TPA", "MISC", "Sends /tpa to a player on a delay.");
      this.mode = this.addSetting(new ModeSetting("Mode", new String[]{"TPA", "TPA Here"}, "TPA"));
      this.target = this.addSetting(new StringSetting("Target", ""));
      this.delay = this.addSetting(new SliderSetting("Delay", 250.0F, 10000.0F, 2000.0F, 50.0F, "ms"));
      this.humanize = this.addSetting(new SliderSetting("Humanize", 0.0F, 60.0F, 25.0F, 5.0F, "%"));
      this.notify = this.addSetting(new BooleanSetting("Notify", false));
   }

   @Override
   protected void onEnable() {
      this.nextSendAtMs = 0L;
   }

   @Override
   public void onTick() {
      MinecraftClient mc = MinecraftClient.getInstance();
      if (mc.player != null) {
         if (!this.target.get().isBlank()) {
            long now = System.currentTimeMillis();
            if (this.nextSendAtMs == 0L || now >= this.nextSendAtMs) {
               String cmd = this.mode.is("TPA Here") ? "tpahere " : "tpa ";
               mc.player.networkHandler.sendChatCommand(cmd + this.target.get().trim());
               this.scheduleNext();
            }
         }
      }
   }

   private void scheduleNext() {
      double base = this.delay.getFloat();
      double jitter = base * (this.humanize.getFloat() / 100.0) * (this.random.nextDouble() * 2.0 - 1.0);
      this.nextSendAtMs = System.currentTimeMillis() + (long)Math.max(250.0, base + jitter);
   }
}
