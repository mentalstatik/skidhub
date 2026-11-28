package water.client.internal;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.network.packet.Packet;

@Environment(EnvType.CLIENT)
public class AlternatePacketEvent extends AlternateCancellableEvent {
  private Packet<?> packet;
  private AlternatePacketEvent.Direction type;

  public boolean matchesState() {
    return this.type.equals(AlternatePacketEvent.Direction.SEND);
  }

  public Packet<?> getPacket() {
    return this.packet;
  }

  public AlternatePacketEvent.Direction getType() {
    return this.type;
  }

  public void setPacket(Packet<?> packet2) {
    Packet packet3 = packet2;
    this.packet = packet3;
  }

  public void setType(AlternatePacketEvent.Direction type2) {
    this.type = type2;
  }

  public AlternatePacketEvent(Packet<?> packet2, AlternatePacketEvent.Direction type2) {
    Packet packet3 = packet2;
    this.packet = packet3;
    this.type = type2;
  }

  public static void ensureInitialized() {}

  @Environment(EnvType.CLIENT)
  public enum Direction {
    SEND,
    RECEIVE;
  }
}
