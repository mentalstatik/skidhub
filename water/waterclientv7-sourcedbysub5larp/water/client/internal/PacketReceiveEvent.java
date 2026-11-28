package water.client.internal;

import net.minecraft.network.packet.Packet;

public final class PacketReceiveEvent extends CancellableEvent {
  private final Packet<?> packet;

  public PacketReceiveEvent(Packet<?> packet2) {
    this.packet = packet2;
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
