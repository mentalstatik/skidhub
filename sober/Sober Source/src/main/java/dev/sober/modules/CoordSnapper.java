package dev.sober.modules;

import dev.sober.module.Category;
import dev.sober.module.Module;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

public class CoordSnapper extends Module {
   private boolean reported;

   public CoordSnapper() {
      super("Coord Snapper", "Writes the coordinates where you died into your chat.", Category.CLIENT);
   }

   @Override
   public void onDisable() {
      this.reported = false;
   }

   @Override
   public void onGameLeft() {
      this.reported = false;
   }

   @Override
   public void onTick() {
      ClientPlayerEntity player = mc.player;
      if (player != null && mc.world != null) {
         if (!player.isDead() && player.getHealth() > 0.0F) {
            this.reported = false;
         } else if (!this.reported) {
            this.reported = true;
            BlockPos pos = player.getBlockPos();
            this.info("You died at %d %d %d in the %s.", pos.getX(), pos.getY(), pos.getZ(), this.dimension());
         }
      }
   }

   private String dimension() {
      if (mc.world.getRegistryKey() == World.NETHER) {
         return "Nether";
      } else if (mc.world.getRegistryKey() == World.END) {
         return "End";
      } else {
         return mc.world.getRegistryKey() == World.OVERWORLD ? "Overworld" : mc.world.getRegistryKey().getValue().getPath();
      }
   }
}
