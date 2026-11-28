package com.nexonclient.modules.misc;

import com.nexonclient.gui.Icons;
import com.nexonclient.gui.Notifications;
import com.nexonclient.modules.Module;
import com.nexonclient.modules.SliderSetting;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.DisconnectedScreen;
import net.minecraft.client.gui.screen.TitleScreen;
import net.minecraft.client.gui.screen.multiplayer.ConnectScreen;
import net.minecraft.client.gui.screen.multiplayer.MultiplayerScreen;
import net.minecraft.client.network.ServerAddress;
import net.minecraft.client.network.ServerInfo;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.text.Text;

public class AutoRelogModule extends Module {
   public final SliderSetting triggerY = this.addSetting(new SliderSetting("Trigger Y", -64.0F, 64.0F, -5.0F, 1.0F));
   public final SliderSetting delay = this.addSetting(
      new SliderSetting("Rejoin after", "How long to wait before joining again. Servers refuse you if it's too quick.", 2.0F, 30.0F, 6.0F, 1.0F, " s")
   );
   public final SliderSetting retries = this.addSetting(
      new SliderSetting("Retries", "How many more times to try if the server turns you away.", 0.0F, 10.0F, 5.0F, 1.0F)
   );
   private AutoRelogModule.Step step = AutoRelogModule.Step.IDLE;
   private boolean armed = true;
   private ServerInfo server;
   private int countdown;
   private int tries;
   private boolean leaveNow;

   public AutoRelogModule() {
      super("Auto Relog", "DONUT", "Disconnects when you dig down to the trigger height and rejoins the same server.");
      ClientTickEvents.END_CLIENT_TICK.register(this::tick);
      ClientTickEvents.START_CLIENT_TICK.register(mc -> {
         if (this.leaveNow) {
            this.leaveNow = false;
            if (mc.world != null) {
               mc.disconnect(ClientWorld.QUITTING_MULTIPLAYER_TEXT);
            }
         }
      });
   }

   @Override
   protected void onDisable() {
      this.step = AutoRelogModule.Step.IDLE;
   }

   private void tick(MinecraftClient mc) {
      switch (this.step) {
         case LEAVING:
            if (mc.world == null) {
               this.step = AutoRelogModule.Step.WAITING;
               this.countdown = ticks(this.delay.getFloat());
            }
            break;
         case WAITING:
            if (mc.world != null) {
               this.step = AutoRelogModule.Step.IDLE;
            } else if (--this.countdown <= 0) {
               this.step = AutoRelogModule.Step.JOINING;
               this.countdown = 600;
               ConnectScreen.connect(new MultiplayerScreen(new TitleScreen()), mc, ServerAddress.parse(this.server.address), this.server, false, null);
            }
            break;
         case JOINING:
            if (mc.world != null && mc.player != null) {
               this.step = AutoRelogModule.Step.IDLE;
               this.tries = 0;
            } else if (mc.currentScreen instanceof DisconnectedScreen || --this.countdown <= 0) {
               if (this.tries < this.retries.getInt()) {
                  this.tries++;
                  this.step = AutoRelogModule.Step.WAITING;
                  this.countdown = ticks(this.delay.getFloat() + 3.0F * this.tries);
                  Notifications.push(
                     "Auto Relog",
                     "Server said no, trying again in " + this.countdown / 20 + " s (" + this.tries + "/" + this.retries.getInt() + ")",
                     Icons.Type.SPINNER,
                     -19372,
                     4000L
                  );
               } else {
                  this.step = AutoRelogModule.Step.IDLE;
                  Notifications.push("Auto Relog", "Couldn't get back in. Join again yourself.", Icons.Type.CLOSE, -38037, 6000L);
               }
            }
            break;
         default:
            this.watch(mc);
      }
   }

   private void watch(MinecraftClient mc) {
      if (this.isEnabled() && mc.player != null && mc.world != null && mc.getCurrentServerEntry() != null) {
         double y = mc.player.getY();
         if (y > this.triggerY.getFloat() + 3.0) {
            this.armed = true;
         }

         if (this.armed && y <= this.triggerY.getFloat()) {
            this.armed = false;
            this.server = mc.getCurrentServerEntry();
            this.tries = 0;
            this.step = AutoRelogModule.Step.LEAVING;
            mc.player.sendMessage(Text.literal("§8[§fNexon§8] §7Reached Y " + (int)Math.floor(y) + ", relogging..."), false);
            this.leaveNow = true;
         }
      }
   }

   private static int ticks(float seconds) {
      return Math.max(20, Math.round(seconds * 20.0F));
   }

   private static enum Step {
      IDLE,
      LEAVING,
      WAITING,
      JOINING;
   }
}
