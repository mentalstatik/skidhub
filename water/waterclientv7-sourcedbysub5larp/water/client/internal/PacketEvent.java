package water.client.internal;

import net.minecraft.network.packet.Packet;

public final class PacketEvent extends CancellableEvent {
  private Packet<?> packet;
  private final PacketEvent.Direction direction;

  public PacketEvent(Packet<?> packet2, PacketEvent.Direction direction2) {
    Packet packet3 = packet2;
    this.packet = packet3;
    this.direction = direction2;
  }

  public boolean isInstance(Class<? extends Packet<?>> type) {
    return type.isInstance(this.packet);
  }

  public Packet<?> getPacket() {
    return this.packet;
  }

  public boolean matchesState() {
    return this.direction == PacketEvent.Direction.RECEIVE;
  }

  public boolean matchesStateForPacketEvent() {
    return this.direction == PacketEvent.Direction.SEND;
  }

  public void setPacket(Packet<?> packet2) {
    Packet packet3 = packet2;
    this.packet = packet3;
  }

  public PacketEvent.Direction getDirection() {
    return this.direction;
  }

  public enum Direction {
    SEND,
    RECEIVE;
  }
}
