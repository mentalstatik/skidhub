package su.catlean.event.events.render;

import org.jetbrains.annotations.NotNull;
import su.catlean.event.Event;

public final class HotBarRenderEventPre extends Event {
   @NotNull
   public static final HotBarRenderEventPre INSTANCE = new HotBarRenderEventPre();

   private HotBarRenderEventPre() {
   }
}
