package dev.sober.event.impl;

import dev.sober.event.CancellableEvent;
import dev.sober.event.PooledCancellableEventType;
import net.minecraft.network.packet.Packet;

public final class PacketReceiveNettyEvent extends CancellableEvent {
   public static final PooledCancellableEventType<PacketReceiveNettyEvent> TYPE = new PooledCancellableEventType<>(
      "PacketReceiveNettyEvent", PacketReceiveNettyEvent::new, 1024
   );
   public Packet<?> packet;

   private PacketReceiveNettyEvent() {
   }

   public static boolean dispatchSync(Packet<?> packet) {
      if (!TYPE.hasPreListeners()) {
         return false;
      }

      PacketReceiveNettyEvent event = TYPE.pool.acquire();
      event.packet = packet;
      event.resetCancellation();

      boolean var2;
      try {
         TYPE.dispatch(event);
         var2 = event.isCancelled();
      } finally {
         event.packet = null;
         TYPE.pool.release(event);
      }

      return var2;
   }
}
