package su.catlean.event.events.render;

import org.jetbrains.annotations.NotNull;
import su.catlean.event.Event;

public final class StatusEffectsRenderEvent extends Event {
   @NotNull
   public static final StatusEffectsRenderEvent INSTANCE = new StatusEffectsRenderEvent();

   private StatusEffectsRenderEvent() {
   }
}
