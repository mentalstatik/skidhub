package su.catlean.event.events.render;

import kotlin.jvm.internal.Intrinsics;
import net.minecraft.world.entity.Entity;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import su.catlean.event.Event;
import su.catlean.event.bus.Gofra;

public final class RenderEntityEvent extends Event {
   @NotNull
   public static final RenderEntityEvent INSTANCE = new RenderEntityEvent();
   @Nullable
   private static Entity state;

   private RenderEntityEvent() {
   }

   @Nullable
   public final Entity getState() {
      return state;
   }

   public final void setState(@Nullable Entity var1) {
      state = var1;
   }

   public final boolean call(@NotNull Entity var1) {
      Intrinsics.checkNotNullParameter(var1, "state");
      state = var1;
      this.setCancelled(false);
      Gofra.INSTANCE.drain(this);
      return this.getCancelled();
   }
}
