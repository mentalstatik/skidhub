package su.catlean.event.events.player;

import kotlin.jvm.internal.Intrinsics;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.NotNull;
import su.catlean.event.Event;
import su.catlean.event.bus.Gofra;

public final class CalcBlockBreakingDeltaEvent extends Event {
   @NotNull
   public static final CalcBlockBreakingDeltaEvent INSTANCE = new CalcBlockBreakingDeltaEvent();
   public static BlockPos blockPos;
   public static BlockState state;
   private static float delta;

   private CalcBlockBreakingDeltaEvent() {
   }

   @NotNull
   public final BlockPos getBlockPos() {
      if (blockPos != null) {
         return blockPos;
      } else {
         Intrinsics.throwUninitializedPropertyAccessException("blockPos");
         return null;
      }
   }

   public final void setBlockPos(@NotNull BlockPos var1) {
      Intrinsics.checkNotNullParameter(var1, "<set-?>");
      blockPos = var1;
   }

   @NotNull
   public final BlockState getState() {
      if (state != null) {
         return state;
      } else {
         Intrinsics.throwUninitializedPropertyAccessException("state");
         return null;
      }
   }

   public final void setState(@NotNull BlockState var1) {
      Intrinsics.checkNotNullParameter(var1, "<set-?>");
      state = var1;
   }

   public final float getDelta() {
      return delta;
   }

   public final void setDelta(float var1) {
      delta = var1;
   }

   public final boolean call(@NotNull BlockPos var1, @NotNull BlockState var2) {
      Intrinsics.checkNotNullParameter(var1, "pos");
      Intrinsics.checkNotNullParameter(var2, "state");
      this.setCancelled(false);
      this.setBlockPos(var1);
      INSTANCE.setState(var2);
      Gofra.INSTANCE.drain(this);
      return this.getCancelled();
   }
}
