package dev.larp.addon.modules;

import dev.larp.addon.LarpAddon;
import meteordevelopment.meteorclient.events.world.TickEvent.Post;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.text.Text;

public class RelogMethod extends Module {
   private boolean wasAboveSafe = false;

   public RelogMethod() {
      super(LarpAddon.MISC, "relog-method", "relogs for you");
   }

   @EventHandler
   private void onTick(Post var1) {
      if (this.mc.player != null && this.mc.getNetworkHandler() != null) {
         double var6 = this.mc.player.getY();
         if (!this.wasAboveSafe) {
            if (var6 >= 63.0) {
               this.wasAboveSafe = true;
               return;
            }
         } else if (var6 < -5.0) {
            Object[] var43 = new Object[0];
            this.info("relog", var43);
            this.mc.getNetworkHandler().getConnection().disconnect(Text.literal("relog"));
            this.wasAboveSafe = false;
            return;
         }
      }
   }

   @Override
   public void onActivate() {
      this.wasAboveSafe = false;
   }

   @Override
   public void onDeactivate() {
      this.wasAboveSafe = false;
   }
}
