package su.catlean.event.events.render;

import kotlin.jvm.internal.Intrinsics;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import org.jetbrains.annotations.NotNull;
import su.catlean.event.Event;
import su.catlean.event.bus.Gofra;

public final class XRayBlockEvent extends Event {
   @NotNull
   private Block block;

   public XRayBlockEvent() {
      Block blockx = Blocks.DIRT;
      Intrinsics.checkNotNullExpressionValue(Blocks.DIRT, "DIRT");
      this.block = blockx;
   }

   @NotNull
   public final Block getBlock() {
      return this.block;
   }

   public final void setBlock(@NotNull Block var1) {
      Intrinsics.checkNotNullParameter(var1, "<set-?>");
      this.block = var1;
   }

   public final boolean call(@NotNull Block var1) {
      Intrinsics.checkNotNullParameter(var1, "block");
      this.setCancelled(false);
      this.block = var1;
      Gofra.INSTANCE.drain(this);
      return this.getCancelled();
   }
}
