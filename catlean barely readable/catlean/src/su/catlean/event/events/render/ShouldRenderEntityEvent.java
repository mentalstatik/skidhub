package su.catlean.event.events.render;

import kotlin.jvm.internal.Intrinsics;
import net.minecraft.world.entity.Entity;
import org.jetbrains.annotations.NotNull;
import su.catlean.event.Event;
import su.catlean.event.bus.Gofra;

public final class ShouldRenderEntityEvent extends Event {
   @NotNull
   public static final ShouldRenderEntityEvent INSTANCE = new ShouldRenderEntityEvent();
   public static Entity entity;

   private ShouldRenderEntityEvent() {
   }

   @NotNull
   public final Entity getEntity() {
      if (entity != null) {
         return entity;
      } else {
         Intrinsics.throwUninitializedPropertyAccessException("entity");
         return null;
      }
   }

   public final void setEntity(@NotNull Entity var1) {
      Intrinsics.checkNotNullParameter(var1, "<set-?>");
      entity = var1;
   }

   public final boolean call(@NotNull Entity var1) {
      Intrinsics.checkNotNullParameter(var1, "entity");
      this.setCancelled(false);
      this.setEntity(var1);
      Gofra.INSTANCE.drain(this);
      return this.getCancelled();
   }
}
