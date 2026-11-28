package water.client.internal;

import net.minecraft.network.packet.Packet;

public final class PacketSendEvent extends CancellableEvent {
  private Packet<?> packet;

  public PacketSendEvent(Packet<?> packet2) {
    Packet packet3 = packet2;
    this.packet = packet3;
  }

  public Packet<?> getPacket() {
    return this.packet;
  }

  public <T extends Packet<?>> T isInstance(Class<T> type) {
    Packet packet2;
    if (type.isInstance(this.packet)) {
      packet2 = this.packet;
    } else {
      packet2 = null;
    }
    return (T) packet2;
  }
}
