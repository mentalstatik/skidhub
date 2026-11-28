package dev.sober.event.impl;

import dev.sober.event.Event;
import dev.sober.event.EventType;
import net.minecraft.network.packet.Packet;

public final class PacketAppliedEvent extends Event {
   public static final EventType<PacketAppliedEvent> TYPE = new EventType<>("PacketAppliedEvent");
   public Packet<?> packet;
   private static final PacketAppliedEvent INSTANCE = new PacketAppliedEvent();

   private PacketAppliedEvent() {
   }

   public static void dispatch(Packet<?> packet) {
      if (TYPE.hasPreListeners()) {
         INSTANCE.packet = packet;
         TYPE.dispatch(INSTANCE);
         INSTANCE.packet = null;
      }
   }
}
