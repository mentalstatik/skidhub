package water.client.internal;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.world.dimension.DimensionTypes;

@Environment(EnvType.CLIENT)
public final class ScannerWorldChecks {
  private ScannerWorldChecks() {}

  public static boolean matchesKey(ClientWorld clientWorld) {
    RemoteScanBridge.getCountArray();
    return clientWorld.getDimensionEntry().matchesKey(DimensionTypes.OVERWORLD);
  }

  public static boolean isChunkLoaded(ClientWorld clientWorld, int x, int z) {
    return clientWorld.getChunkManager().isChunkLoaded(x, z);
  }
}
