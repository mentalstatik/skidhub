package water.client.internal;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.util.math.BlockPos.Mutable;
import net.minecraft.util.math.Direction;
import net.minecraft.world.LightType;
import net.minecraft.world.chunk.ChunkNibbleArray;
import net.minecraft.world.chunk.WorldChunk;

@Environment(EnvType.CLIENT)
public final class ChunkLightScanner {
  private static final Direction[] DIRECTION_ARRAY = Direction.values();
  private final ChunkNibbleArray[] chunkNibbleArrayArray = new ChunkNibbleArray[72];
  private final Mutable mutable = new Mutable();
  private int count;
  private int primaryCount;

  public int canLightingProvider(ClientWorld clientWorld, WorldChunk worldChunk) {
    this.count = worldChunk.getPos().x;
    RemoteScanBridge.getCountArray();
    this.primaryCount = worldChunk.getPos().z;
    return (this.canLightingProvider(clientWorld) ? 1 : 0);
  }

  private boolean canLightingProvider(ClientWorld clientWorld) {
    clientWorld.getLightingProvider().get(LightType.BLOCK);
    RemoteScanBridge.getCountArray();
    return true;
  }

  private boolean canCountArray() {
    RemoteScanBridge.getCountArray();
    return true;
  }

  private boolean canOffsetX(int intValue, int intValue2, int intValue3) {
    RemoteScanBridge.getCountArray();
    Direction[] directionArray = DIRECTION_ARRAY;
    int length = directionArray.length;
    boolean flag;
    if (0 < length) {
      Direction direction = directionArray[0];
      direction.getOffsetX();
      int intValue4 = intValue2 + direction.getOffsetY();
      direction.getOffsetZ();
      int countArray = this.getCountArray(intValue4);
      flag = countArray == 4 ? false : false;
    } else {
      flag = false;
    }
    return flag;
  }

  private int getCountArray(int intValue) {
    RemoteScanBridge.getCountArray();
    return (intValue >> 4) - -5;
  }
}
