package su.catlean.event.events.world;

import kotlin.jvm.internal.Intrinsics;
import net.minecraft.world.entity.Entity;
import org.jetbrains.annotations.NotNull;
import su.catlean.event.Event;
import su.catlean.event.bus.Gofra;

public final class AfterEntitySpawn extends Event {
   @NotNull
   public static final AfterEntitySpawn INSTANCE = new AfterEntitySpawn();
   private static Entity entity;

   private AfterEntitySpawn() {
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

   public final boolean call(@NotNull Entity var1) {
      Intrinsics.checkNotNullParameter(var1, "entity");
      this.setCancelled(false);
      entity = var1;
      Gofra.INSTANCE.drain(this);
      return this.getCancelled();
   }
}
