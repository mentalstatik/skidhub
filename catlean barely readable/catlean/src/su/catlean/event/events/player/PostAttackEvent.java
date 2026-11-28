package su.catlean.event.events.player;

import org.jetbrains.annotations.NotNull;
import su.catlean.event.Event;

public final class PostAttackEvent extends Event {
   @NotNull
   public static final PostAttackEvent INSTANCE = new PostAttackEvent();

   private PostAttackEvent() {
   }
}
