package su.catlean.event.events.render;

import org.jetbrains.annotations.NotNull;
import su.catlean.event.Event;

public final class RenderSpawnerEntityEvent extends Event {
   @NotNull
   public static final RenderSpawnerEntityEvent INSTANCE = new RenderSpawnerEntityEvent();

   private RenderSpawnerEntityEvent() {
   }
}
