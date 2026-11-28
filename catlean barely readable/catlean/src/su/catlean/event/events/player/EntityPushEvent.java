package su.catlean.event.events.player;

import org.jetbrains.annotations.NotNull;
import su.catlean.event.Event;

public final class EntityPushEvent extends Event {
   @NotNull
   public static final EntityPushEvent INSTANCE = new EntityPushEvent();

   private EntityPushEvent() {
   }
}
