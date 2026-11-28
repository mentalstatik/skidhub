package su.catlean.event.events.render;

import org.jetbrains.annotations.NotNull;
import su.catlean.event.Event;

public final class BossBarRenderEvent extends Event {
   @NotNull
   public static final BossBarRenderEvent INSTANCE = new BossBarRenderEvent();

   private BossBarRenderEvent() {
   }
}
