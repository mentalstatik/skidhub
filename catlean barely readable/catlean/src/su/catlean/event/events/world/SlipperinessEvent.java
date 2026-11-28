package su.catlean.event.events.world;

import kotlin.jvm.internal.Intrinsics;
import net.minecraft.world.level.block.Block;
import org.jetbrains.annotations.NotNull;
import su.catlean.event.Event;
import su.catlean.event.bus.Gofra;

public final class SlipperinessEvent extends Event {
   @NotNull
   public static final SlipperinessEvent INSTANCE = new SlipperinessEvent();
   private static Block block;

   private SlipperinessEvent() {
   }

   @NotNull
   public final Block getBlock() {
      if (block != null) {
         return block;
      } else {
         Intrinsics.throwUninitializedPropertyAccessException("block");
         return null;
      }
   }

   public final boolean call(@NotNull Block var1) {
      Intrinsics.checkNotNullParameter(var1, "block");
      this.setCancelled(false);
      block = var1;
      Gofra.INSTANCE.drain(this);
      return this.getCancelled();
   }
}
