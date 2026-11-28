package su.catlean.event.events.world;

import net.minecraft.world.entity.Entity;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import su.catlean.event.Event;
import su.catlean.event.bus.Gofra;

public final class EntityRemove extends Event {
   @NotNull
   public static final EntityRemove INSTANCE = new EntityRemove();
   @Nullable
   private static Entity entity;

   private EntityRemove() {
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
