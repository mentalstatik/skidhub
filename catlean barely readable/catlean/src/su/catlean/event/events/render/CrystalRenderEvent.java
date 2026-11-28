package su.catlean.event.events.render;

import org.jetbrains.annotations.NotNull;
import su.catlean.event.Event;

public final class CrystalRenderEvent extends Event {
   @NotNull
   public static final CrystalRenderEvent INSTANCE = new CrystalRenderEvent();

   private CrystalRenderEvent() {
   }
}
