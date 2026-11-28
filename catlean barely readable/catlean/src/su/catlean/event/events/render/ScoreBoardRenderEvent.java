package su.catlean.event.events.render;

import org.jetbrains.annotations.NotNull;
import su.catlean.event.Event;

public final class ScoreBoardRenderEvent extends Event {
   @NotNull
   public static final ScoreBoardRenderEvent INSTANCE = new ScoreBoardRenderEvent();

   private ScoreBoardRenderEvent() {
   }
}
