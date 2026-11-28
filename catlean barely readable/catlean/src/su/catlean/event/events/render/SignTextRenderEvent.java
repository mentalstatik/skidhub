package su.catlean.event.events.render;

import kotlin.jvm.internal.Intrinsics;
import net.minecraft.core.BlockPos;
import org.jetbrains.annotations.NotNull;
import su.catlean.event.Event;
import su.catlean.event.bus.Gofra;

public final class SignTextRenderEvent extends Event {
   @NotNull
   public static final SignTextRenderEvent INSTANCE = new SignTextRenderEvent();
   private static BlockPos pos;

   private SignTextRenderEvent() {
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

   public final boolean call(@NotNull BlockPos var1) {
      Intrinsics.checkNotNullParameter(var1, "pos");
      this.setCancelled(false);
      pos = var1;
      Gofra.INSTANCE.drain(this);
      return this.getCancelled();
   }
}
