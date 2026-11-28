package water.client.internal;

import java.nio.charset.StandardCharsets;
import net.minecraft.network.PacketByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.packet.CustomPayload;
import net.minecraft.network.packet.CustomPayload.Id;
import net.minecraft.util.Identifier;

public record LiteApiPayload(String json) implements CustomPayload {
  public static final Identifier featureControlIdentifier =
      Identifier.of("liteapi", "feature-control");
  public static final Id<LiteApiPayload> id = new Id<>(featureControlIdentifier);
  public static final PacketCodec<PacketByteBuf, LiteApiPayload> PACKET_CODEC =
      PacketCodec.ofStatic(
          (packetByteBuf, liteApiPayload) -> {
            byte[] bytes = liteApiPayload.json().getBytes(StandardCharsets.UTF_8);
            packetByteBuf.writeBytes(bytes);
          },
          packetByteBuf2 -> {
            try {
              int intValue = packetByteBuf2.readableBytes();
              if (intValue > 0 && intValue <= 262144) {
                byte[] bs = new byte[intValue];
                packetByteBuf2.readBytes(bs);
                return new LiteApiPayload(new String(bs, StandardCharsets.UTF_8));
              }
              if (intValue > 0) {
                packetByteBuf2.skipBytes(intValue);
              }
              return new LiteApiPayload("");
            } catch (RuntimeException failure) {
              if (packetByteBuf2.isReadable()) {
                packetByteBuf2.skipBytes(packetByteBuf2.readableBytes());
              }
              return new LiteApiPayload("");
            }
          });

  @Override
  public Id<LiteApiPayload> getId() {
    return id;
  }

  public String json() {
    return this.json;
  }
}
