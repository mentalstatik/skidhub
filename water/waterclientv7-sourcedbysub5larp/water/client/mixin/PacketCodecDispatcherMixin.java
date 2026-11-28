package water.client.mixin;

import java.util.List;
import net.minecraft.network.handler.PacketCodecDispatcher;
import org.spongepowered.asm.mixin.gen.Accessor;

@org.spongepowered.asm.mixin.Mixin(PacketCodecDispatcher.class)
public interface PacketCodecDispatcherMixin {
  @Accessor("packetTypes")
  List<?> waterclient_getById();
}
