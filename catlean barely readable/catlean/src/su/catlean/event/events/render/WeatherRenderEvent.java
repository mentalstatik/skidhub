package su.catlean.event.events.render;

import org.jetbrains.annotations.NotNull;
import su.catlean.event.Event;

public final class WeatherRenderEvent extends Event {
   @NotNull
   public static final WeatherRenderEvent INSTANCE = new WeatherRenderEvent();

   private WeatherRenderEvent() {
   }
}
