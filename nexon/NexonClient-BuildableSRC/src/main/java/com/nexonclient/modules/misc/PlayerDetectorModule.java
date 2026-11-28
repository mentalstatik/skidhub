package com.nexonclient.modules.misc;

import com.nexonclient.gui.Icons;
import com.nexonclient.gui.Notifications;
import com.nexonclient.modules.BooleanSetting;
import com.nexonclient.modules.ModeSetting;
import com.nexonclient.modules.Module;
import com.nexonclient.modules.SliderSetting;
import com.nexonclient.social.Friends;
import java.util.HashSet;
import java.util.Set;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.DisconnectedScreen;
import net.minecraft.client.gui.screen.TitleScreen;
import net.minecraft.client.gui.screen.multiplayer.MultiplayerScreen;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.text.Text;

public class PlayerDetectorModule extends Module {
   public final ModeSetting action = this.addSetting(
      new ModeSetting("Action", "Leave the server, or just warn you.", new String[]{"Leave", "Warn only"}, "Leave")
   );
   public final SliderSetting range = this.addSetting(new SliderSetting("Range", 8.0F, 256.0F, 128.0F, 1.0F, " blocks"));
   public final BooleanSetting ignoreFriends = this.addSetting(new BooleanSetting("Ignore friends", true));
   public final BooleanSetting turnOff = this.addSetting(new BooleanSetting("Turn off after leaving", "So rejoining doesn't kick you straight back out.", true));
   private final Set<String> warned = new HashSet<>();
   private int grace;

   public PlayerDetectorModule() {
      super("Player Detector", "DONUT", "Leaves the server as soon as another player shows up, and tells you who it was.");
      ClientTickEvents.END_CLIENT_TICK.register(this::tick);
   }

   @Override
   protected void onEnable() {
      this.warned.clear();
      this.grace = 0;
   }

   private void tick(MinecraftClient mc) {
      if (this.isEnabled() && mc.player != null && mc.world != null && mc.getNetworkHandler() != null) {
         if (++this.grace >= 20) {
            double max = this.range.getFloat();
            AbstractClientPlayerEntity found = null;
            double foundD = Double.MAX_VALUE;

            for (AbstractClientPlayerEntity p : mc.world.getPlayers()) {
               if (p != mc.player
                  && !p.isSpectator()
                  && mc.getNetworkHandler().getPlayerListEntry(p.getUuid()) != null
                  && (!this.ignoreFriends.get() || !Friends.isFriend(p))) {
                  double d = p.distanceTo(mc.player);
                  if (d <= max && d < foundD) {
                     found = p;
                     foundD = d;
                  }
               }
            }

            if (found != null) {
               String name = Friends.nameOf(found);
               String where = "X " + (int)Math.floor(found.getX()) + "  Y " + (int)Math.floor(found.getY()) + "  Z " + (int)Math.floor(found.getZ());
               String text = name + " was " + Math.round(foundD) + " blocks away (" + where + ")";
               if (this.action.is("Warn only")) {
                  if (this.warned.add(name)) {
                     Notifications.push("Player Detector", text, Icons.Type.USER, -42406, 6000L);
                  }
               } else {
                  if (this.turnOff.get()) {
                     this.setEnabled(false);
                  }

                  mc.disconnect(ClientWorld.QUITTING_MULTIPLAYER_TEXT);
                  mc.setScreen(
                     new DisconnectedScreen(
                        new MultiplayerScreen(new TitleScreen()),
                        Text.literal("Player Detector"),
                        Text.literal("§c" + name + "§f spotted, so you left.\n\n§7" + Math.round(foundD) + " blocks away  ·  " + where)
                     )
                  );
               }
            }
         }
      } else {
         this.grace = 0;
      }
   }
}
