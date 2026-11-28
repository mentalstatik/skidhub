package water.client.internal;

import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.world.chunk.WorldChunk;

public final class StorageChunkScore {
  private StorageChunkScore() {}

  public static int getBlockEntities(WorldChunk worldChunk) {
    RemoteScanBridge.getCountArray();
    if (worldChunk == null) {
      return 0;
    }
    int index = 0;
    int index2 = 0;
    var iterator = worldChunk.getBlockEntities().values().iterator();
    if (iterator.hasNext()) {
      BlockEntity blockEntity = iterator.next();
      if (canBlock(blockEntity.getCachedState())) {
        index++;
      }
      index2++;
      if (index >= 8) {}
    }
    return Math.min(30, index * 4 + Math.min(4, index2));
  }

  public static boolean canBlock(BlockState blockState) {
    RemoteScanBridge.getCountArray();
    Block block = blockState.getBlock();
    return block == Blocks.CHEST;
  }
}
