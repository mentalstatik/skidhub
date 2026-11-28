package su.catlean.event.events.world;

import org.jetbrains.annotations.NotNull;
import su.catlean.event.Event;

public final class GetFogModifierEvent extends Event {
   @NotNull
   public static final GetFogModifierEvent INSTANCE = new GetFogModifierEvent();

   private GetFogModifierEvent() {
   }
}
