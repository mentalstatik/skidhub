package su.catlean.event.events.player;

import org.jetbrains.annotations.NotNull;
import su.catlean.event.Event;

public final class PushOutOfBlocksEvent extends Event {
   @NotNull
   public static final PushOutOfBlocksEvent INSTANCE = new PushOutOfBlocksEvent();

   private PushOutOfBlocksEvent() {
   }
}
