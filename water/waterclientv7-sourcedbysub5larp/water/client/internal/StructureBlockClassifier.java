package water.client.internal;

import it.unimi.dsi.fastutil.bytes.ByteArrayList;
import it.unimi.dsi.fastutil.longs.LongArrayFIFOQueue;
import it.unimi.dsi.fastutil.longs.LongArrayList;
import it.unimi.dsi.fastutil.longs.LongOpenHashSet;
import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.registry.Registries;
import net.minecraft.util.math.BlockPos;

@Environment(EnvType.CLIENT)
public final class StructureBlockClassifier {
  private static final Set<Block> BLOCKS;
  private static final Set<Block> BLOCKSSet =
      newSetFromMap(
          Blocks.COAL_ORE,
          Blocks.DEEPSLATE_COAL_ORE,
          Blocks.IRON_ORE,
          Blocks.DEEPSLATE_IRON_ORE,
          Blocks.COPPER_ORE,
          Blocks.DEEPSLATE_COPPER_ORE,
          Blocks.GOLD_ORE,
          Blocks.DEEPSLATE_GOLD_ORE,
          Blocks.REDSTONE_ORE,
          Blocks.DEEPSLATE_REDSTONE_ORE,
          Blocks.LAPIS_ORE,
          Blocks.DEEPSLATE_LAPIS_ORE,
          Blocks.DIAMOND_ORE,
          Blocks.DEEPSLATE_DIAMOND_ORE,
          Blocks.EMERALD_ORE,
          Blocks.DEEPSLATE_EMERALD_ORE,
          Blocks.RAW_IRON_BLOCK,
          Blocks.RAW_COPPER_BLOCK,
          Blocks.INFESTED_STONE,
          Blocks.INFESTED_DEEPSLATE,
          Blocks.MOSSY_COBBLESTONE,
          Blocks.OBSIDIAN,
          Blocks.CHEST,
          Blocks.ENDER_CHEST);
  private static final Map<Block, Boolean> BOOLEAN_VALUES_BY_BLOCK = new ConcurrentHashMap<>();

  private StructureBlockClassifier() {}

  public static List<StructureBlockClassifier.BlockCluster> computeCount(
      int intValue, int intValue2, StructureBlockClassifier.HeightBand heightBand2) {
    ArrayList arrayList = new ArrayList();
    OreExposureModel oreExposureModel2 = heightBand2.band(intValue, intValue2);
    if (oreExposureModel2 == null) {
      return arrayList;
    }
    StructureBlockClassifier.ExposureBand exposureBand =
        new StructureBlockClassifier.ExposureBand(heightBand2);
    for (byte kind2 : new byte[] {4, 5, 6, 8}) {
      int count2 = OreBlobKinds.computeCount(kind2);
      LongOpenHashSet longOpenHashSet = new LongOpenHashSet();
      for (int index = 0; index <= 30; index++) {
        for (int index2 = intValue2 << 4; index2 < (intValue2 << 4) + 16; index2++) {
          for (int index3 = intValue << 4; index3 < (intValue << 4) + 16; index3++) {
            if ((oreExposureModel2.computeCountWithCountCountCount(index3, index, index2) & count2)
                != 0) {
              long x = BlockPos.asLong(index3, index, index2);
              if (!longOpenHashSet.contains(x)) {
                StructureBlockClassifier.BlockCluster blockCluster =
                    getEnqueue(x, kind2, exposureBand, longOpenHashSet);
                if (BlockPos.unpackLongX(blockCluster.owner()) >> 4 == intValue
                    && BlockPos.unpackLongZ(blockCluster.owner()) >> 4 == intValue2) {
                  arrayList.add(blockCluster);
                }
              }
            }
          }
        }
      }
    }
    return arrayList;
  }

  private static StructureBlockClassifier.BlockCluster getEnqueue(
      long x,
      byte kind2,
      StructureBlockClassifier.ExposureBand exposureBand,
      LongOpenHashSet longOpenHashSet) {
    int count2 = OreBlobKinds.computeCount(kind2);
    LongArrayList longArrayList = new LongArrayList();
    LongOpenHashSet longOpenHashSet2 = new LongOpenHashSet();
    LongArrayFIFOQueue longArrayFIFOQueue = new LongArrayFIFOQueue();
    longArrayFIFOQueue.enqueue(x);
    longOpenHashSet2.add(x);
    boolean flag = false;
    boolean flag2 = false;
    boolean flag3 = false;
    long owner2 = x;
    while (!longArrayFIFOQueue.isEmpty()) {
      long packedPos = longArrayFIFOQueue.dequeueLong();
      longArrayList.add(packedPos);
      int intValue = BlockPos.unpackLongY(packedPos);
      if (intValue >= 0 && intValue <= 30) {
        label148:
        {
          if (flag3) {
            long packedPos2 = owner2;
            if (!matchesTimestamp(packedPos, packedPos2)) {
              break label148;
            }
          }
          owner2 = packedPos;
        }
        flag3 = true;
      }
      if (longArrayList.size() > 20000) {
        flag2 = true;
        break;
      }
      int intValue2 = BlockPos.unpackLongX(packedPos);
      int intValue3 = BlockPos.unpackLongY(packedPos);
      int intValue4 = BlockPos.unpackLongZ(packedPos);
      for (int index = -1; index <= 1; index++) {
        for (int index2 = -1; index2 <= 1; index2++) {
          for (int index3 = -1; index3 <= 1; index3++) {
            if (index != 0 || index2 != 0 || index3 != 0) {
              int x2 = intValue2 + index;
              int y = intValue3 + index2;
              int z = intValue4 + index3;
              long x3 = BlockPos.asLong(x2, y, z);
              if (!longOpenHashSet2.contains(x3)) {
                if (!OreExposureModel.matchesCount(y)) {
                  flag2 = true;
                } else {
                  OreExposureModel oreExposureModel2 = exposureBand.bandWithCountCount(x2, z);
                  if (oreExposureModel2 == null) {
                    flag = true;
                  } else if ((oreExposureModel2.computeCountWithCountCountCount(x2, y, z) & count2)
                      != 0) {
                    longOpenHashSet2.add(x3);
                    longArrayFIFOQueue.enqueue(x3);
                  }
                }
              }
            }
          }
        }
      }
    }
    longOpenHashSet.addAll(longOpenHashSet2);
    long[] cells2 = new long[0];
    if (flag2) {
      return new StructureBlockClassifier.BlockCluster(
          kind2,
          owner2,
          StructureBlockClassifier.Verdict.OUT_OF_BAND,
          cells2,
          cells2,
          cells2,
          new byte[0]);
    }
    if (flag) {
      return new StructureBlockClassifier.BlockCluster(
          kind2,
          owner2,
          StructureBlockClassifier.Verdict.INCOMPLETE,
          cells2,
          cells2,
          cells2,
          new byte[0]);
    }
    LongArrayList longArrayList2 = new LongArrayList();
    LongOpenHashSet longOpenHashSet3 = new LongOpenHashSet();
    for (int index4 = 0; index4 < longArrayList.size(); index4++) {
      long value2 = longArrayList.getLong(index4);
      int intValue5 = BlockPos.unpackLongX(value2);
      int intValue6 = BlockPos.unpackLongY(value2);
      int intValue7 = BlockPos.unpackLongZ(value2);
      if (intValue6 >= 0
          && intValue6 <= 30
          && exposureBand
                  .bandWithCountCount(intValue5, intValue7)
                  .computeCount(intValue5, intValue6, intValue7)
              == kind2) {
        longArrayList2.add(value2);
      }
      for (int index5 = -1; index5 <= 1; index5++) {
        for (int index6 = -1; index6 <= 1; index6++) {
          for (int index7 = -1; index7 <= 1; index7++) {
            long longValue =
                BlockPos.asLong(intValue5 + index5, intValue6 + index6, intValue7 + index7);
            if (!longOpenHashSet2.contains(longValue)) {
              longOpenHashSet3.add(longValue);
            }
          }
        }
      }
    }
    long[] shell2 = longOpenHashSet3.toLongArray();
    ByteArrayList byteArrayList = new ByteArrayList(shell2.length);
    for (long packedPos3 : shell2) {
      int intValue8 = BlockPos.unpackLongX(packedPos3);
      int intValue9 = BlockPos.unpackLongY(packedPos3);
      int intValue10 = BlockPos.unpackLongZ(packedPos3);
      int intValue11 = 0;
      OreExposureModel oreExposureModel3 = exposureBand.bandWithCountCount(intValue8, intValue10);
      if (oreExposureModel3 != null && OreExposureModel.matchesCount(intValue9)) {
        intValue11 =
            oreExposureModel3.computeCountWithCountCountCount(intValue8, intValue9, intValue10);
        byte count3 = oreExposureModel3.computeCount(intValue8, intValue9, intValue10);
        if (OreBlobKinds.matchesByteValueWithByteValue(count3)) {
          intValue11 |= 16;
        }
        if (count3 == 3) {
          intValue11 |= 64;
        }
        if (intValue9 >= 0 && intValue9 <= 30) {
          intValue11 |= 32;
        }
      }
      byteArrayList.add((byte) intValue11);
    }
    return new StructureBlockClassifier.BlockCluster(
        kind2,
        owner2,
        null,
        longArrayList.toLongArray(),
        longArrayList2.toLongArray(),
        shell2,
        byteArrayList.toByteArray());
  }

  public static StructureBlockClassifier.ClusterResult getBlock(
      StructureBlockClassifier.BlockCluster blockCluster,
      StructureBlockClassifier.BlockReader blockReader) {
    byte kind2 = blockCluster.kind();
    long owner2 = blockCluster.owner();
    if (blockCluster.unfinished() != null) {
      return computeClusterResult(blockCluster.unfinished(), kind2, owner2);
    }
    boolean flag = false;
    for (long packedPos : blockCluster.cells()) {
      BlockState blockState =
          blockReader.state(
              BlockPos.unpackLongX(packedPos),
              BlockPos.unpackLongY(packedPos),
              BlockPos.unpackLongZ(packedPos));
      if (blockState == null) {
        return computeClusterResult(StructureBlockClassifier.Verdict.INCOMPLETE, kind2, owner2);
      }
      if (isAir(blockState)) {
        return computeClusterResult(StructureBlockClassifier.Verdict.OPEN, kind2, owner2);
      }
      flag |= canComputeIfAbsent(blockState.getBlock());
    }
    long[] longValues = blockCluster.shell();
    byte[] bytes = blockCluster.shellFlags();
    int index = 0;
    for (int index2 = 0; index2 < longValues.length; index2++) {
      BlockState blockState2 =
          blockReader.state(
              BlockPos.unpackLongX(longValues[index2]),
              BlockPos.unpackLongY(longValues[index2]),
              BlockPos.unpackLongZ(longValues[index2]));
      if (blockState2 == null) {
        return computeClusterResult(StructureBlockClassifier.Verdict.INCOMPLETE, kind2, owner2);
      }
      if (isAir(blockState2)) {
        return computeClusterResult(StructureBlockClassifier.Verdict.OPEN, kind2, owner2);
      }
      flag |= canComputeIfAbsent(blockState2.getBlock());
      if ((bytes[index2] & 16) != 0) {
        index++;
      }
    }
    if (flag) {
      return computeClusterResult(StructureBlockClassifier.Verdict.STRUCTURE, kind2, owner2);
    }
    if (index > 3) {
      return computeClusterResult(StructureBlockClassifier.Verdict.TERRAIN, kind2, owner2);
    }
    Block block = OreBlobKinds.computeBlock(kind2);
    int index3 = 0;
    int index4 = 0;
    int index5 = 0;
    LongArrayList longArrayList = new LongArrayList();
    LongArrayList longArrayList2 = new LongArrayList();
    for (long packedPos2 : blockCluster.judged()) {
      Block block2 =
          blockReader
              .state(
                  BlockPos.unpackLongX(packedPos2),
                  BlockPos.unpackLongY(packedPos2),
                  BlockPos.unpackLongZ(packedPos2))
              .getBlock();
      if (block2 == block) {
        index3++;
        index4++;
      } else if (BLOCKSSet.contains(block2)) {
        index5++;
      } else if (!BLOCKS.contains(block2)) {
        index3++;
        longArrayList.add(packedPos2);
      }
    }
    for (int index6 = 0; index6 < longValues.length; index6++) {
      if ((bytes[index6] & 32) != 0 && (bytes[index6] & 16) == 0) {
        int intValue = BlockPos.unpackLongX(longValues[index6]);
        int intValue2 = BlockPos.unpackLongY(longValues[index6]);
        int intValue3 = BlockPos.unpackLongZ(longValues[index6]);
        BlockState blockState3 = blockReader.state(intValue, intValue2, intValue3);
        byte air = OreBlobKinds.isAir(blockState3);
        int count2 = OreBlobKinds.computeCount(air);
        if (count2 != 0) {
          if ((bytes[index6] & count2) == 0) {
            if (air == 8) {
              if (isAir(blockReader, intValue, intValue2, intValue3)) {
                continue;
              }
            }
            longArrayList2.add(longValues[index6]);
          }
        } else if ((bytes[index6] & 64) != 0
            && air != 3
            && !BLOCKSSet.contains(blockState3.getBlock())
            && !BLOCKS.contains(blockState3.getBlock())) {
          if (!isAir(blockReader, intValue, intValue2, intValue3)) {
            longArrayList2.add(longValues[index6]);
          }
        }
      }
    }
    if (index3 + index5 > 0 && index5 * 10 > (index3 + index5) * 3) {
      return computeClusterResult(StructureBlockClassifier.Verdict.HIDDEN, kind2, owner2);
    }
    if (index3 < 8) {
      return computeClusterResult(StructureBlockClassifier.Verdict.TOO_FEW, kind2, owner2);
    }
    if (index4 < 0.6 * index3) {
      return computeClusterResult(StructureBlockClassifier.Verdict.MISPREDICTED, kind2, owner2);
    }
    long[] changes2 = new long[longArrayList.size() + longArrayList2.size()];
    for (int index7 = 0; index7 < longArrayList.size(); index7++) {
      changes2[index7] = longArrayList.getLong(index7);
    }
    for (int index8 = 0; index8 < longArrayList2.size(); index8++) {
      changes2[longArrayList.size() + index8] = longArrayList2.getLong(index8);
    }
    StructureBlockClassifier.Verdict status2 =
        changes2.length >= Math.max(1, 1)
            ? StructureBlockClassifier.Verdict.ALERT
            : StructureBlockClassifier.Verdict.CLEAN;
    return new StructureBlockClassifier.ClusterResult(status2, kind2, owner2, changes2);
  }

  private static StructureBlockClassifier.ClusterResult computeClusterResult(
      StructureBlockClassifier.Verdict status2, byte kind2, long owner2) {
    return new StructureBlockClassifier.ClusterResult(status2, kind2, owner2, new long[0]);
  }

  public static boolean isAir(BlockState blockState) {
    return blockState.isAir() || !blockState.getFluidState().isEmpty();
  }

  private static boolean isAir(
      StructureBlockClassifier.BlockReader blockReader,
      int intValue,
      int intValue2,
      int intValue3) {
    for (int index = -1; index <= 1; index++) {
      for (int index2 = -1; index2 <= 1; index2++) {
        for (int index3 = -1; index3 <= 1; index3++) {
          BlockState blockState =
              blockReader.state(intValue + index, intValue2 + index2, intValue3 + index3);
          if (blockState == null || isAir(blockState)) {
            return true;
          }
        }
      }
    }
    return false;
  }

  private static boolean matchesTimestamp(long packedPos, long packedPos2) {
    if (BlockPos.unpackLongY(packedPos) != BlockPos.unpackLongY(packedPos2)) {
      return BlockPos.unpackLongY(packedPos) < BlockPos.unpackLongY(packedPos2);
    } else {
      return BlockPos.unpackLongZ(packedPos) != BlockPos.unpackLongZ(packedPos2)
          ? BlockPos.unpackLongZ(packedPos) < BlockPos.unpackLongZ(packedPos2)
          : BlockPos.unpackLongX(packedPos) < BlockPos.unpackLongX(packedPos2);
    }
  }

  static boolean canComputeIfAbsent(Block block) {
    Boolean flag = BOOLEAN_VALUES_BY_BLOCK.get(block);
    return flag != null
        ? flag
        : BOOLEAN_VALUES_BY_BLOCK.computeIfAbsent(block, StructureBlockClassifier::canStartsWith);
  }

  private static boolean canStartsWith(Block value2) {
    if (value2 != Blocks.BONE_BLOCK
        && value2 != Blocks.SPAWNER
        && value2 != Blocks.TRIAL_SPAWNER
        && value2 != Blocks.VAULT
        && value2 != Blocks.END_PORTAL_FRAME
        && value2 != Blocks.REINFORCED_DEEPSLATE
        && value2 != Blocks.SEA_LANTERN) {
      String path = Registries.BLOCK.getId(value2).getPath();
      return path.contains("stone_brick")
          || path.contains("tuff") && !path.equals("tuff")
          || path.contains("copper") && !path.contains("ore") && !path.equals("raw_copper_block")
          || path.startsWith("deepslate_brick")
          || path.startsWith("deepslate_tile")
          || path.startsWith("cracked_deepslate")
          || path.startsWith("polished_deepslate")
          || path.equals("chiseled_deepslate")
          || path.startsWith("suspicious_")
          || path.contains("prismarine")
          || path.endsWith("sponge")
          || path.contains("terracotta")
          || path.startsWith("mud_brick");
    } else {
      return true;
    }
  }

  private static Set<Block> newSetFromMap(Block... blockArray) {
    Set set = Collections.newSetFromMap(new IdentityHashMap());
    Collections.addAll(set, blockArray);
    return set;
  }

  static {
    Block[] blockArray;
    Block[] blockArray2 = blockArray = new Block[18];
    blockArray[0] = Blocks.CALCITE;
    blockArray2[1] = Blocks.SMOOTH_BASALT;
    blockArray2[2] = Blocks.AMETHYST_BLOCK;
    blockArray2[3] = Blocks.BUDDING_AMETHYST;
    blockArray2[4] = Blocks.DRIPSTONE_BLOCK;
    blockArray2[5] = Blocks.POINTED_DRIPSTONE;
    blockArray2[6] = Blocks.MOSS_BLOCK;
    blockArray2[7] = Blocks.MOSS_CARPET;
    blockArray2[8] = Blocks.ROOTED_DIRT;
    blockArray2[9] = Blocks.CLAY;
    blockArray2[10] = Blocks.SCULK;
    blockArray2[11] = Blocks.SCULK_VEIN;
    blockArray2[12] = Blocks.SCULK_CATALYST;
    blockArray2[13] = Blocks.SCULK_SENSOR;
    blockArray2[14] = Blocks.SCULK_SHRIEKER;
    blockArray2[15] = Blocks.MAGMA_BLOCK;
    blockArray2[16] = Blocks.NETHERRACK;
    blockArray2[17] = Blocks.CRYING_OBSIDIAN;
    BLOCKS = newSetFromMap(blockArray2);
  }

  public static void ensureInitialized() {}

  @Environment(EnvType.CLIENT)
  public record BlockCluster(
      byte kind,
      long owner,
      StructureBlockClassifier.Verdict unfinished,
      long[] cells,
      long[] judged,
      long[] shell,
      byte[] shellFlags) {}

  @Environment(EnvType.CLIENT)
  public interface BlockReader {
    BlockState state(int intValue, int intValue2, int intValue3);
  }

  @Environment(EnvType.CLIENT)
  public record ClusterResult(
      StructureBlockClassifier.Verdict status, byte kind, long owner, long[] changes) {
    public boolean alert() {
      return this.status == StructureBlockClassifier.Verdict.ALERT;
    }
  }

  @Environment(EnvType.CLIENT)
  private static final class ExposureBand implements StructureBlockClassifier.HeightBand {
    private final StructureBlockClassifier.HeightBand heightBand;
    private int count = Integer.MIN_VALUE;
    private int primaryCount = Integer.MIN_VALUE;
    private OreExposureModel oreExposureModel;

    ExposureBand(StructureBlockClassifier.HeightBand heightBand2) {
      this.heightBand = heightBand2;
    }

    OreExposureModel bandWithCountCount(int intValue, int intValue2) {
      return this.band(intValue >> 4, intValue2 >> 4);
    }

    @Override
    public OreExposureModel band(int count2, int primaryCount2) {
      StructureBlockClassifier.ensureInitialized();
      if (count2 != this.count || primaryCount2 != this.primaryCount) {
        this.count = count2;
        this.primaryCount = primaryCount2;
        this.oreExposureModel = this.heightBand.band(count2, primaryCount2);
      }
      return this.oreExposureModel;
    }
  }

  @Environment(EnvType.CLIENT)
  public interface HeightBand {
    OreExposureModel band(int intValue, int intValue2);
  }

  @Environment(EnvType.CLIENT)
  public enum Verdict {
    ALERT,
    CLEAN,
    OPEN,
    STRUCTURE,
    TERRAIN,
    MISPREDICTED,
    HIDDEN,
    TOO_FEW,
    INCOMPLETE,
    OUT_OF_BAND;
  }
}
