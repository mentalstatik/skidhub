package su.catlean.event.events.player;

import kotlin.jvm.internal.Intrinsics;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import org.jetbrains.annotations.NotNull;
import su.catlean.event.Event;
import su.catlean.event.bus.Gofra;

public final class AttackBlockEvent extends Event {
   @NotNull
   public static final AttackBlockEvent INSTANCE = new AttackBlockEvent();
   @NotNull
   private static Direction direction = Direction.UP;
   @NotNull
   private static BlockPos pos;

   private AttackBlockEvent() {
   }

   @NotNull
   public final Direction getDirection() {
      return direction;
   }

   public final void setDirection(@NotNull Direction var1) {
      Intrinsics.checkNotNullParameter(var1, "<set-?>");
      direction = var1;
   }

   @NotNull
   public final BlockPos getPos() {
      return pos;
   }

   public final void setPos(@NotNull BlockPos var1) {
      Intrinsics.checkNotNullParameter(var1, "<set-?>");
      pos = var1;
   }

   public final boolean call(@NotNull Direction var1, @NotNull BlockPos var2) {
      Intrinsics.checkNotNullParameter(var1, "direction");
      Intrinsics.checkNotNullParameter(var2, "pos");
      this.setCancelled(false);
      pos = var2;
      direction = var1;
      Gofra.INSTANCE.drain(this);
      return this.getCancelled();
   }

   static {
      BlockPos blockpos = BlockPos.ZERO;
      Intrinsics.checkNotNullExpressionValue(BlockPos.ZERO, "ZERO");
      pos = blockpos;
   }
}
