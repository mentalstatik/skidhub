package su.catlean.event.events.world;

import kotlin.jvm.internal.Intrinsics;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import su.catlean.event.Event;
import su.catlean.event.bus.Gofra;

public final class BlockStateEvent extends Event {
   @NotNull
   public static final BlockStateEvent INSTANCE = new BlockStateEvent();
   private static BlockPos pos;
   @Nullable
   private static BlockState prevState;
   @Nullable
   private static BlockState state;

   private BlockStateEvent() {
   }

   @NotNull
   public final BlockPos getPos() {
      if (pos != null) {
         return pos;
      } else {
         Intrinsics.throwUninitializedPropertyAccessException("pos");
         return null;
      }
   }

   @Nullable
   public final BlockState getPrevState() {
      return prevState;
   }

   public final void setPrevState(@Nullable BlockState var1) {
      prevState = var1;
   }

   @Nullable
   public final BlockState getState() {
      return state;
   }

   public final boolean call(@NotNull BlockPos var1, @Nullable BlockState var2, @Nullable BlockState var3) {
      Intrinsics.checkNotNullParameter(var1, "pos");
      this.setCancelled(false);
      pos = var1;
      state = var3;
      prevState = var2;
      Gofra.INSTANCE.drain(this);
      return this.getCancelled();
   }
}
