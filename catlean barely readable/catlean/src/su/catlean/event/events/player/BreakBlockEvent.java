package su.catlean.event.events.player;

import kotlin.jvm.internal.Intrinsics;
import net.minecraft.core.BlockPos;
import org.jetbrains.annotations.NotNull;
import su.catlean.event.Event;
import su.catlean.event.bus.Gofra;

public final class BreakBlockEvent extends Event {
   @NotNull
   public static final BreakBlockEvent INSTANCE = new BreakBlockEvent();
   @NotNull
   private static BlockPos pos;

   private BreakBlockEvent() {
   }

   @NotNull
   public final BlockPos getPos() {
      return pos;
   }

   public final void setPos(@NotNull BlockPos var1) {
      Intrinsics.checkNotNullParameter(var1, "<set-?>");
      pos = var1;
   }

   public final boolean call(@NotNull BlockPos var1) {
      Intrinsics.checkNotNullParameter(var1, "pos");
      this.setCancelled(false);
      pos = var1;
      Gofra.INSTANCE.drain(this);
      return this.getCancelled();
   }

   static {
      BlockPos blockpos = BlockPos.ZERO;
      Intrinsics.checkNotNullExpressionValue(BlockPos.ZERO, "ZERO");
      pos = blockpos;
   }
}
