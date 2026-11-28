package su.catlean.event.events.player;

import org.jetbrains.annotations.NotNull;
import su.catlean.event.Event;

public final class KeyboardInputEvent extends Event {
   @NotNull
   public static final KeyboardInputEvent INSTANCE = new KeyboardInputEvent();

   private KeyboardInputEvent() {
   }
}
