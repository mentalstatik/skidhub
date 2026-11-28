package dev.sober.modules;

import dev.sober.gui.Notifications;
import dev.sober.module.Category;
import dev.sober.module.Module;
import dev.sober.setting.IntSetting;
import dev.sober.setting.Setting;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.DisconnectedScreen;
import net.minecraft.client.gui.screen.TitleScreen;
import net.minecraft.client.gui.screen.multiplayer.ConnectScreen;
import net.minecraft.client.gui.screen.multiplayer.MultiplayerScreen;
import net.minecraft.client.network.ServerAddress;
import net.minecraft.client.network.ServerInfo;

public class AutoReconnect extends Module {
   private static boolean skip;
   private final Setting<Integer> delay = this.add(new IntSetting("Delay", "Seconds to wait before joining again.", 5, 1, 60));
   private final Setting<Integer> attempts = this.add(new IntSetting("Attempts", "How often it tries in a row before giving up. 0 tries forever.", 5, 0, 50) {
      @Override
      public String display() {
         return this.value == 0 ? "Forever" : String.valueOf(this.value);
      }
   });
   private ServerInfo server;
   private DisconnectedScreen waitingOn;
   private long reconnectAt;
   private int tries;

   public AutoReconnect() {
      super("Auto Reconnect", "Joins the server again a few seconds after you were kicked or lost the connection.", Category.DONUT);
      ClientTickEvents.END_CLIENT_TICK.register(this::tickAlways);
   }

   public static void skipNext() {
      skip = true;
   }

   private void tickAlways(MinecraftClient client) {
      if (client.world != null) {
         ServerInfo entry = client.getCurrentServerEntry();
         if (entry != null && !client.isInSingleplayer()) {
            this.server = entry;
         }

         if (client.player != null && client.player.age > 100) {
            this.tries = 0;
         }

         this.waitingOn = null;
      } else if (client.currentScreen instanceof DisconnectedScreen screen) {
         if (this.isActive() && this.server != null) {
            long now = System.currentTimeMillis();
            if (this.waitingOn != screen) {
               this.waitingOn = screen;
               if (skip) {
                  skip = false;
                  this.reconnectAt = -1L;
               } else if (this.attempts.get() > 0 && this.tries >= this.attempts.get()) {
                  Notifications.push("Auto Reconnect", "Gave up after " + this.tries + " tries.", Notifications.Type.WARNING);
                  this.reconnectAt = -1L;
               } else {
                  this.reconnectAt = now + this.delay.get().intValue() * 1000L;
                  Notifications.push("Auto Reconnect", "Joining " + this.server.address + " again in " + this.delay.get() + " s.", Notifications.Type.INFO);
               }
            } else if (this.reconnectAt >= 0L && now >= this.reconnectAt) {
               this.reconnectAt = -1L;
               this.tries++;
               ConnectScreen.connect(new MultiplayerScreen(new TitleScreen()), client, ServerAddress.parse(this.server.address), this.server, false, null);
            }
         }
      } else {
         this.waitingOn = null;
      }
   }

   @Override
   public String getInfoString() {
      return this.delay.get() + "s";
   }
}
