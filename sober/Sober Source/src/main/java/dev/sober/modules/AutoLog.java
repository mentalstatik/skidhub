package dev.sober.modules;

import dev.sober.SoberClient;
import dev.sober.module.Category;
import dev.sober.module.Module;
import dev.sober.setting.BoolSetting;
import dev.sober.setting.IntSetting;
import dev.sober.setting.Setting;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.text.Text;

public class AutoLog extends Module {
   private final Setting<Integer> range = this.add(
      new IntSetting("Range", "Logs out when another player comes within this many blocks. 0 turns it off.", 32, 0, 128) {
         @Override
         public String display() {
            return this.value == 0 ? "Off" : this.value + " blocks";
         }
      }
   );
   private final Setting<Integer> health = this.add(new IntSetting("Health", "Also logs out at or below this many hearts. 0 turns it off.", 0, 0, 20) {
      @Override
      public String display() {
         return this.value == 0 ? "Off" : this.value + " hearts";
      }
   });
   private final Setting<Boolean> autoOff = this.add(new BoolSetting("Auto Off", "Turns Auto Log off after it logged you out, so you can join again.", true));

   public AutoLog() {
      super("Auto Log", "Leaves the server when a player comes near you or your health gets low.", Category.DONUT);
   }

   @Override
   public void onTick() {
      if (mc.player != null && mc.world != null && mc.getNetworkHandler() != null && !mc.isInSingleplayer() && mc.player.age >= 40) {
         String reason = null;
         if (this.health.get() > 0 && mc.player.getHealth() + mc.player.getAbsorptionAmount() <= this.health.get().intValue() * 2.0F) {
            reason = "Your health went down to " + Math.round(mc.player.getHealth() / 2.0F) + " hearts.";
         } else if (this.range.get() > 0) {
            PlayerEntity near = this.nearest();
            if (near != null) {
               reason = near.getGameProfile().name() + " came within " + Math.round(near.distanceTo(mc.player)) + " blocks.";
            }
         }

         if (reason != null) {
            if (this.autoOff.get()) {
               this.setEnabledSilently(false);
               SoberClient.CONFIG.save();
            }

            AutoReconnect.skipNext();
            mc.getNetworkHandler().getConnection().disconnect(Text.literal("[Auto Log] " + reason));
         }
      }
   }

   private PlayerEntity nearest() {
      PlayerEntity best = null;
      double bestDistance = this.range.get() * this.range.get();

      for (PlayerEntity player : mc.world.getPlayers()) {
         if (player != mc.player && !player.isSpectator() && mc.getNetworkHandler().getPlayerListEntry(player.getUuid()) != null) {
            double distance = player.squaredDistanceTo(mc.player);
            if (distance <= bestDistance) {
               bestDistance = distance;
               best = player;
            }
         }
      }

      return best;
   }

   @Override
   public String getInfoString() {
      return this.range.get() > 0 ? this.range.get() + "m" : null;
   }
}
