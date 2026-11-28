package su.catlean.event.events.world;

import net.minecraft.world.entity.Entity;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import su.catlean.event.Event;
import su.catlean.event.bus.Gofra;

public final class AfterEntityRemove extends Event {
   @NotNull
   public static final AfterEntityRemove INSTANCE = new AfterEntityRemove();
   @Nullable
   private static Entity entity;

   private AfterEntityRemove() {
   }

   @Nullable
   public final Entity getEntity() {
      return entity;
   }

   public final boolean call(@Nullable Entity var1) {
      this.setCancelled(false);
      entity = var1;
      Gofra.INSTANCE.drain(this);
      return this.getCancelled();
   }
}
