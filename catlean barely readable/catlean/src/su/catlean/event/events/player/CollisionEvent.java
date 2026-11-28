package su.catlean.event.events.player;

import kotlin.jvm.internal.Intrinsics;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.NotNull;
import su.catlean.event.Event;
import su.catlean.event.bus.Gofra;

public final class CollisionEvent extends Event {
   @NotNull
   private BlockState state;
   @NotNull
   private BlockPos pos;

   public CollisionEvent() {
      BlockState blockstate = Blocks.AIR.defaultBlockState();
      Intrinsics.checkNotNullExpressionValue(blockstate, "defaultBlockState(...)");
      this.state = blockstate;
      BlockPos blockpos = BlockPos.ZERO;
      Intrinsics.checkNotNullExpressionValue(BlockPos.ZERO, "ZERO");
      this.pos = blockpos;
   }

   @NotNull
   public final BlockState getState() {
      return this.state;
   }

   public final void setState(@NotNull BlockState var1) {
      Intrinsics.checkNotNullParameter(var1, "<set-?>");
      this.state = var1;
   }

   @NotNull
   public final BlockPos getPos() {
      return this.pos;
   }

   public final void setPos(@NotNull BlockPos var1) {
      Intrinsics.checkNotNullParameter(var1, "<set-?>");
      this.pos = var1;
   }

   public final boolean call(@NotNull BlockState var1, @NotNull BlockPos var2) {
      Intrinsics.checkNotNullParameter(var1, "state");
      Intrinsics.checkNotNullParameter(var2, "pos");
      this.setCancelled(false);
      this.pos = var2;
      this.state = var1;
      Gofra.INSTANCE.drain(this);
      return this.getCancelled();
   }
}
