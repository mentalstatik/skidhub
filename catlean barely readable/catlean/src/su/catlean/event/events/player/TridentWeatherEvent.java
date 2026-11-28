package su.catlean.event.events.player;

import org.jetbrains.annotations.NotNull;
import su.catlean.event.Event;

public final class TridentWeatherEvent extends Event {
   @NotNull
   public static final TridentWeatherEvent INSTANCE = new TridentWeatherEvent();

   private TridentWeatherEvent() {
   }
}
