package su.catlean.event.events.render;

import org.jetbrains.annotations.NotNull;
import su.catlean.event.Event;

public final class SetupTerrainEvent extends Event {
   @NotNull
   public static final SetupTerrainEvent INSTANCE = new SetupTerrainEvent();

   private SetupTerrainEvent() {
   }
}
