package water.client.mixin;

import java.util.Set;
import net.minecraft.client.network.ClientPlayNetworkHandler;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.client.world.ClientWorld.Properties;
import net.minecraft.registry.RegistryKey;
import net.minecraft.world.World;
import org.spongepowered.asm.mixin.gen.Accessor;

@org.spongepowered.asm.mixin.Mixin(ClientPlayNetworkHandler.class)
public interface ClientPlayNetworkHandlerMixin {
  @Accessor("worldKeys")
  void waterclient_setLevels(Set<RegistryKey<World>> set);

  @Accessor("worldProperties")
  Properties waterclient_getLevelData();

  @Accessor("world")
  void waterclient_setLevel(ClientWorld clientWorld);

  @Accessor("worldProperties")
  void waterclient_setLevelData(Properties properties);

  @Accessor("chunkLoadDistance")
  void waterclient_setServerChunkRadius(int intValue);

  @Accessor("simulationDistance")
  void waterclient_setServerSimulationDistance(int intValue);

  @Accessor("simulationDistance")
  int waterclient_getServerSimulationDistance();

  @Accessor("chunkLoadDistance")
  int waterclient_getServerChunkRadius();
}
