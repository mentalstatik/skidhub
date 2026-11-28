package water.client.internal;

import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.ShulkerBoxBlock;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.BlockPos.Mutable;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.util.math.Direction;
import net.minecraft.world.LightType;
import net.minecraft.world.chunk.ChunkSection;
import net.minecraft.world.chunk.WorldChunk;

public final class ChunkLightSimulation {
  public int getLuminance(ClientWorld clientWorld, WorldChunk worldChunk) {
    int index = 0;
    int luminance = Blocks.AMETHYST_CLUSTER.getDefaultState().getLuminance();
    Mutable pos = new Mutable();
    ChunkSection[] sectionArray = worldChunk.getSectionArray();
    for (int index2 = 0; index2 < sectionArray.length; index2++) {
      ChunkSection chunkSection = sectionArray[index2];
      if (chunkSection != null) {
        int intValue = (worldChunk.getBottomSectionCoord() + index2) * 16;
        for (int index3 = 0; index3 < 16; index3++) {
          for (int index4 = 0; index4 < 16; index4++) {
            for (int index5 = 0; index5 < 16; index5++) {
              BlockState blockState = chunkSection.getBlockState(index5, index3, index4);
              if (blockState.isOf(Blocks.AMETHYST_CLUSTER)) {
                index++;
              } else if (blockState.isAir()) {
                pos.set(
                    worldChunk.getPos().getStartX() + index5,
                    intValue + index3,
                    worldChunk.getPos().getStartZ() + index4);
                if (clientWorld.getLightLevel(LightType.BLOCK, pos) == luminance) {
                  if (canBlockState(clientWorld, pos)) {
                    boolean flag = true;
                    for (Direction direction : Direction.values()) {
                      BlockPos pos2 = pos.offset(direction);
                      if (!clientWorld
                              .getChunkManager()
                              .isChunkLoaded(pos2.getX() >> 4, pos2.getZ() >> 4)
                          || clientWorld.getBlockState(pos2).getLuminance() > 0
                          || clientWorld.getLightLevel(LightType.BLOCK, pos2) >= luminance) {
                        flag = false;
                        break;
                      }
                    }
                    if (flag) {
                      index++;
                    }
                  }
                }
              }
            }
          }
        }
      }
    }
    return index;
  }

  public ChunkLightSimulation.LightCluster getSectionArray(
      ClientWorld clientWorld, WorldChunk worldChunk) {
    ChunkSection[] sectionArray = worldChunk.getSectionArray();
    int bottomSectionCoord = worldChunk.getBottomSectionCoord();
    ChunkPos pos = worldChunk.getPos();
    Mutable pos2 = new Mutable();
    int index = 0;
    int index2 = 0;
    int index3 = 0;
    int index4 = 0;
    int index5 = 0;
    long longValue = 0L;
    long longValue2 = 0L;
    long longValue3 = 0L;
    double doubleValue = 0.0;
    for (int index6 = 0; index6 < sectionArray.length; index6++) {
      ChunkSection chunkSection = sectionArray[index6];
      if (chunkSection != null && !chunkSection.isEmpty()) {
        boolean flag =
            chunkSection.getBlockStateContainer().hasAny(ChunkLightSimulation::isOfWithBlockState);
        if (flag) {
          int intValue = (bottomSectionCoord + index6) * 16;
          for (int index7 = 0; index7 < 16; index7++) {
            for (int index8 = 0; index8 < 16; index8++) {
              for (int index9 = 0; index9 < 16; index9++) {
                BlockState blockState = chunkSection.getBlockState(index9, index7, index8);
                if (isOfWithBlockState(blockState)) {
                  index2++;
                }
                if (canBlock(blockState)) {
                  index3++;
                } else {
                  if (canBlockWithBlockState(blockState)) {
                    index4++;
                  } else {
                    if (canBlockAndBlock(blockState)) {
                      index5++;
                    }
                  }
                }
                if (blockState.getLuminance() <= 0) {
                  int x = pos.getStartX() + index9;
                  int y = intValue + index7;
                  int z = pos.getStartZ() + index8;
                  pos2.set(x, y, z);
                  int lightLevel = clientWorld.getLightLevel(LightType.BLOCK, pos2);
                  if (matchesCount(lightLevel)) {
                    if (canBlockState(clientWorld, pos2)) {
                      if (canLightLevel(clientWorld, pos2, lightLevel)) {
                        index++;
                        longValue += x;
                        longValue2 += y;
                        longValue3 += z;
                        doubleValue += (double) x * x + (double) y * y + (double) z * z;
                      }
                    }
                  }
                }
              }
            }
          }
        }
      }
    }
    if (index == 0) {
      return new ChunkLightSimulation.LightCluster(0, index2, index3, index4, index5, null, 0.0);
    }
    BlockPos center2 =
        new BlockPos(
            (int) Math.round((double) longValue / index),
            (int) Math.round((double) longValue2 / index),
            (int) Math.round((double) longValue3 / index));
    double doubleValue2 =
        ((double) longValue * longValue
                + (double) longValue2 * longValue2
                + (double) longValue3 * longValue3)
            / ((double) index * index);
    double doubleValue3 = Math.sqrt(Math.max(0.0, doubleValue / index - doubleValue2));
    return new ChunkLightSimulation.LightCluster(
        index, index2, index3, index4, index5, center2, 1.0 / (1.0 + doubleValue3 / 8.0));
  }

  private static boolean matchesCount(int intValue) {
    int intValue2 = Math.max(0, 1);
    return Math.abs(intValue - 1) <= intValue2
        || Math.abs(intValue - 2) <= intValue2
        || Math.abs(intValue - 4) <= intValue2
        || Math.abs(intValue - 5) <= intValue2;
  }

  private static boolean canBlockState(ClientWorld clientWorld, BlockPos blockPos) {
    for (Direction direction : Direction.values()) {
      BlockState blockState = clientWorld.getBlockState(blockPos.offset(direction));
      if (isOf(blockState)) {
        return true;
      }
    }
    return false;
  }

  private static boolean canLightLevel(ClientWorld clientWorld, BlockPos blockPos, int intValue) {
    int intValue2 = Math.max(0, 0);
    for (Direction direction : Direction.values()) {
      int lightLevel = clientWorld.getLightLevel(LightType.BLOCK, blockPos.offset(direction));
      if (intValue2 == 0 ? lightLevel >= intValue : lightLevel > intValue + intValue2) {
        return false;
      }
    }
    return true;
  }

  private static boolean isOf(BlockState blockState) {
    return blockState.isOf(Blocks.AMETHYST_BLOCK) || blockState.isOf(Blocks.BUDDING_AMETHYST);
  }

  private static boolean isOfWithBlockState(BlockState blockState) {
    return isOf(blockState)
        || blockState.isOf(Blocks.AMETHYST_CLUSTER)
        || blockState.isOf(Blocks.LARGE_AMETHYST_BUD)
        || blockState.isOf(Blocks.MEDIUM_AMETHYST_BUD)
        || blockState.isOf(Blocks.SMALL_AMETHYST_BUD);
  }

  private static boolean canBlock(BlockState blockState) {
    Block block = blockState.getBlock();
    return block == Blocks.CHEST
        || block == Blocks.TRAPPED_CHEST
        || block == Blocks.ENDER_CHEST
        || block == Blocks.BARREL
        || block == Blocks.HOPPER
        || block instanceof ShulkerBoxBlock;
  }

  private static boolean canBlockWithBlockState(BlockState blockState) {
    Block block = blockState.getBlock();
    return block == Blocks.FURNACE
        || block == Blocks.BLAST_FURNACE
        || block == Blocks.SMOKER
        || block == Blocks.CRAFTING_TABLE
        || block == Blocks.ENCHANTING_TABLE
        || block == Blocks.BREWING_STAND
        || block == Blocks.DROPPER
        || block == Blocks.DISPENSER
        || block == Blocks.PISTON
        || block == Blocks.STICKY_PISTON;
  }

  private static boolean canBlockAndBlock(BlockState blockState) {
    Block block = blockState.getBlock();
    return block == Blocks.TORCH
        || block == Blocks.WALL_TORCH
        || block == Blocks.SOUL_TORCH
        || block == Blocks.SOUL_WALL_TORCH
        || block == Blocks.LANTERN
        || block == Blocks.SOUL_LANTERN
        || block == Blocks.GLOWSTONE
        || block == Blocks.SEA_LANTERN
        || block == Blocks.REDSTONE_LAMP;
  }

  public record LightCluster(
      int cells,
      int amethystBlocks,
      int storageBlocks,
      int utilityBlocks,
      int artificialLights,
      BlockPos center,
      double compactness) {}
}
