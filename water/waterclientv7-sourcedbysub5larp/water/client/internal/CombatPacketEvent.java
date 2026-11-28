package water.client.internal;

import net.minecraft.network.packet.Packet;

public final class CombatPacketEvent extends CombatCancellableEvent {
  public static final CombatEventKey<CombatPacketEvent> COMBAT_EVENT_KEY =
      new CombatEventKey<>(CombatPacketEvent.class);
  public Packet<?> packet;

  public CombatPacketEvent(Packet<?> packet2) {
    this.packet = packet2;
  }
}
