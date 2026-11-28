package dev.sober.event.impl;

import dev.sober.event.CancellableEvent;
import dev.sober.event.CancellableEventType;
import net.minecraft.entity.Entity;

public final class PlayerAttackEntityEvent extends CancellableEvent {
   public static final CancellableEventType<PlayerAttackEntityEvent> TYPE = new CancellableEventType<>("PlayerAttackEntityEvent");
   public Entity target;
   private static final PlayerAttackEntityEvent INSTANCE = new PlayerAttackEntityEvent();

   private PlayerAttackEntityEvent() {
   }

   public static boolean dispatch(Entity target) {
      if (!TYPE.hasPreListeners()) {
         return false;
      }

      INSTANCE.target = target;
      INSTANCE.resetCancellation();
      TYPE.dispatch(INSTANCE);
      boolean cancelled = INSTANCE.isCancelled();
      INSTANCE.target = null;
      return cancelled;
   }
}
