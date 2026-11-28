package su.catlean.event.events.world;

import org.jetbrains.annotations.NotNull;
import su.catlean.event.Event;

public final class SweetBerryBushCollisionEvent extends Event {
   @NotNull
   public static final SweetBerryBushCollisionEvent INSTANCE = new SweetBerryBushCollisionEvent();

   private SweetBerryBushCollisionEvent() {
   }
}
