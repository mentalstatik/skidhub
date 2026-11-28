package water.client.internal;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;
import net.minecraft.block.Block;
import net.minecraft.block.Blocks;
import net.minecraft.block.RespawnAnchorBlock;
import net.minecraft.client.MinecraftClient;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.world.chunk.WorldChunk;

public final class CombatBlockUtils {
  public static Stream<WorldChunk> getClampedViewDistance() {
    return getClampedViewDistanceForOptions().stream();
  }

  public static List<WorldChunk> getClampedViewDistanceForOptions() {
    int intValue = Math.max(2, MinecraftClient.getInstance().options.getClampedViewDistance()) + 3;
    ChunkPos chunkPos = MinecraftClient.getInstance().player.getChunkPos();
    CombatText.ensureInitialized();
    ArrayList arrayList = new ArrayList((intValue * 2 + 1) * (intValue * 2 + 1));
    for (int index = chunkPos.x - intValue; index <= chunkPos.x + intValue; index++) {
      for (int index2 = chunkPos.z - intValue; index2 <= chunkPos.z + intValue; index2++) {
        if (MinecraftClient.getInstance().world.isChunkLoaded(index, index2)) {
          WorldChunk chunk = MinecraftClient.getInstance().world.getChunk(index, index2);
          if (chunk != null) {
            arrayList.add(chunk);
          }
        }
      }
    }
    return arrayList;
  }

  public static boolean canBlockState(BlockPos blockPos, Block block) {
    return MinecraftClient.getInstance().world.getBlockState(blockPos).getBlock() == block;
  }

  public static boolean canBlockState(BlockPos blockPos) {
    CombatText.ensureInitialized();
    return canBlockState(blockPos, Blocks.RESPAWN_ANCHOR)
        && MinecraftClient.getInstance()
                .world
                .getBlockState(blockPos)
                .get(RespawnAnchorBlock.CHARGES)
            != 0;
  }

  public static boolean canBlockStateForWorld(BlockPos blockPos) {
    CombatText.ensureInitialized();
    return canBlockState(blockPos, Blocks.RESPAWN_ANCHOR)
        && MinecraftClient.getInstance()
                .world
                .getBlockState(blockPos)
                .get(RespawnAnchorBlock.CHARGES)
            == 0;
  }

  public static void isAccepted(BlockHitResult hitResult) {
    CombatText.ensureInitialized();
    ActionResult actionResult =
        MinecraftClient.getInstance()
            .interactionManager
            .interactBlock(MinecraftClient.getInstance().player, Hand.MAIN_HAND, hitResult);
    if (actionResult.isAccepted()) {
      MinecraftClient.getInstance().player.swingHand(Hand.MAIN_HAND);
    }
  }
}
