package water.client.internal;

import java.util.ArrayList;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.world.chunk.ChunkSection;
import net.minecraft.world.chunk.WorldChunk;

public final class OreChunkFilter {
  private OreChunkFilter() {}

  public static boolean isOf(WorldChunk worldChunk, int intValue, boolean flag) {
    ChunkSection[] sectionArray = worldChunk.getSectionArray();
    int bottomY = worldChunk.getBottomY();
    boolean flag2 = false;
    for (int index = 0; index < sectionArray.length; index++) {
      int intValue2 = bottomY + index * 16;
      if (intValue2 <= 64 && intValue2 + 16 >= -64) {
        ChunkSection chunkSection = sectionArray[index];
        if (chunkSection != null
            && !chunkSection.isEmpty()
            && chunkSection.hasAny(OreChunkFilter::isOf)) {
          flag2 = true;
          break;
        }
      }
    }
    if (!flag2) {
      return false;
    }
    int index2 = 0;
    int index3 = 0;
    int index4 = 0;
    int index5 = 0;
    int index6 = 0;
    int intValue3 = 0;
    int intValue4 = 0;
    int intValue5 = 0;
    ArrayList arrayList = new ArrayList();
    byte[][][] bytesArrayArray = new byte[16][384][16];
    for (int index7 = 0; index7 < sectionArray.length; index7++) {
      int intValue6 = bottomY + index7 * 16;
      if (intValue6 <= 64 && intValue6 + 16 >= -64) {
        ChunkSection chunkSection2 = sectionArray[index7];
        if (chunkSection2 != null && !chunkSection2.isEmpty()) {
          for (int index8 = 0; index8 < 16; index8++) {
            for (int index9 = 0; index9 < 16; index9++) {
              int intValue7 = intValue6 + index9;
              if (intValue7 >= -64 && intValue7 <= 64) {
                int index10 = intValue7 + 64;
                if (index10 >= 0 && index10 < 384) {
                  for (int index11 = 0; index11 < 16; index11++) {
                    BlockState blockState = chunkSection2.getBlockState(index8, index9, index11);
                    if (blockState.isOf(Blocks.BUDDING_AMETHYST)) {
                      return false;
                    }
                    if (isOf(blockState)) {
                      bytesArrayArray[index8][index10][index11] = 1;
                      index2++;
                      intValue3 += index8;
                      intValue4 += intValue7;
                      intValue5 += index11;
                      arrayList.add(new int[] {index8, intValue7, index11});
                    } else if (blockState.isOf(Blocks.CALCITE)) {
                      bytesArrayArray[index8][index10][index11] = 2;
                      index3++;
                    } else if (blockState.isOf(Blocks.SMOOTH_BASALT)) {
                      bytesArrayArray[index8][index10][index11] = 3;
                      index4++;
                    } else if (!blockState.isAir()
                        && !blockState.isOf(Blocks.CAVE_AIR)
                        && !blockState.isOf(Blocks.VOID_AIR)) {
                      bytesArrayArray[index8][index10][index11] = 5;
                    } else {
                      bytesArrayArray[index8][index10][index11] = 4;
                    }
                  }
                }
              }
            }
          }
        }
      }
    }
    if (index2 == 0) {
      return false;
    }
    if (!flag) {
      return index2 >= computeCount(intValue);
    }
    int MAX_VALUE = Integer.MAX_VALUE;
    int MIN_VALUE = Integer.MIN_VALUE;
    for (int[] intValues : (java.lang.Iterable<int[]>) (java.lang.Iterable<?>) arrayList) {
      MAX_VALUE = Math.min(MAX_VALUE, intValues[1]);
      MIN_VALUE = Math.max(MIN_VALUE, intValues[1]);
    }
    float floatValue = index2 / (256.0F * Math.max(1, MIN_VALUE - MAX_VALUE + 1));
    float floatValue2 = (float) intValue3 / index2;
    float floatValue3 = (float) intValue4 / index2;
    float floatValue4 = (float) intValue5 / index2;
    float floatValue5 = 0.0F;
    for (int[] intValues2 : (java.lang.Iterable<int[]>) (java.lang.Iterable<?>) arrayList) {
      float floatValue6 = intValues2[0] - floatValue2;
      float floatValue7 = intValues2[1] - floatValue3;
      float floatValue8 = intValues2[2] - floatValue4;
      floatValue5 +=
          (float)
              Math.sqrt(
                  floatValue6 * floatValue6
                      + floatValue7 * floatValue7
                      + floatValue8 * floatValue8);
    }
    floatValue5 /= index2;
    int[] intValues3 = new int[] {1, -1, 0, 0, 0, 0};
    int[] intValues4 = new int[] {0, 0, 1, -1, 0, 0};
    int[] intValues5 = new int[] {0, 0, 0, 0, 1, -1};
    for (int[] intValues6 : (java.lang.Iterable<int[]>) (java.lang.Iterable<?>) arrayList) {
      int intValue8 = intValues6[0];
      int intValue9 = intValues6[1] + 64;
      int intValue10 = intValues6[2];
      for (int index12 = 0; index12 < 6; index12++) {
        int index13 = intValue8 + intValues3[index12];
        int index14 = intValue9 + intValues4[index12];
        int index15 = intValue10 + intValues5[index12];
        if (index13 >= 0
            && index13 <= 15
            && index14 >= 0
            && index14 < 384
            && index15 >= 0
            && index15 <= 15) {
          byte byteValue = bytesArrayArray[index13][index14][index15];
          if (byteValue == 4) {
            index5++;
          } else if (byteValue >= 2) {
            index6++;
          }
        }
      }
    }
    int intValue11 = index5 + index6;
    float floatValue9 = intValue11 > 0 ? (float) index5 / intValue11 : 0.0F;
    return index2 >= computeCount(intValue)
        && floatValue >= computeAmount(intValue)
        && index3 + index4 >= computeCountWithCount(intValue)
        && floatValue5 <= computeAmountForOreChunkFilter(intValue)
        && floatValue9 <= computeAmountWithCount(intValue);
  }

  private static boolean isOf(BlockState blockState) {
    return blockState.isOf(Blocks.AMETHYST_CLUSTER)
        || blockState.isOf(Blocks.LARGE_AMETHYST_BUD)
        || blockState.isOf(Blocks.MEDIUM_AMETHYST_BUD)
        || blockState.isOf(Blocks.SMALL_AMETHYST_BUD)
        || blockState.isOf(Blocks.AMETHYST_BLOCK);
  }

  private static int computeCount(int intValue) {
    return (int) (40.0 - (intValue - 1) * 3.5555555555555554);
  }

  private static float computeAmount(int intValue) {
    return 0.01F - (intValue - 1) * 8.8888896E-4F;
  }

  private static int computeCountWithCount(int intValue) {
    return (int) (15.0 - (intValue - 1) * 1.3333333333333333);
  }

  private static float computeAmountWithCount(int intValue) {
    return 0.35F + (intValue - 1) * 0.05F;
  }

  private static float computeAmountForOreChunkFilter(int intValue) {
    return 7.0F + (intValue - 1) * 0.5555556F;
  }
}
