package su.catlean.event.events.world;

import org.jetbrains.annotations.NotNull;
import su.catlean.event.Event;

public final class CrystalCreateEvent extends Event {
   @NotNull
   public static final CrystalCreateEvent INSTANCE = new CrystalCreateEvent();

   private CrystalCreateEvent() {
   }
}
