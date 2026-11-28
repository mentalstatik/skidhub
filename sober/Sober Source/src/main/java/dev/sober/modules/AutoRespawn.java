package dev.sober.modules;

import dev.sober.module.Category;
import dev.sober.module.Module;
import dev.sober.setting.BoolSetting;
import dev.sober.setting.IntSetting;
import dev.sober.setting.Setting;
import net.minecraft.client.gui.screen.DeathScreen;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;
import net.minecraft.util.math.BlockPos;

public class AutoRespawn extends Module {
   private final Setting<Integer> delay = this.add(new IntSetting("Delay", "Ticks to wait on the death screen before respawning.", 0, 0, 60));
   private final Setting<Boolean> coords = this.add(new BoolSetting("Death Coords", "Writes where you died into your chat.", true));
   private int waited;
   private boolean dead;

   public AutoRespawn() {
      super("Auto Respawn", "Respawns you right away when you die.", Category.COMBAT);
   }

   @Override
   public void onTick() {
      if (mc.player != null) {
         if (!(mc.currentScreen instanceof DeathScreen)) {
            this.waited = 0;
            this.dead = false;
         } else {
            if (!this.dead) {
               this.dead = true;
               if (this.coords.get()) {
                  BlockPos pos = mc.player.getBlockPos();
                  mc.inGameHud
                     .getChatHud()
                     .addMessage(
                        Text.literal("[Auto Respawn] ")
                           .formatted(Formatting.GRAY)
                           .append(Text.literal("You died at " + pos.getX() + ", " + pos.getY() + ", " + pos.getZ()).formatted(Formatting.WHITE))
                     );
               }
            }

            if (this.waited++ >= this.delay.get()) {
               mc.player.requestRespawn();
               mc.setScreen(null);
            }
         }
      }
   }
}
