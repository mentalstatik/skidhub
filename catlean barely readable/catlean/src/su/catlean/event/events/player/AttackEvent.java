package su.catlean.event.events.player;

import org.jetbrains.annotations.NotNull;
import su.catlean.event.Event;

public final class AttackEvent extends Event {
   @NotNull
   public static final AttackEvent INSTANCE = new AttackEvent();

   private AttackEvent() {
   }
}
