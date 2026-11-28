package water.client.internal;

import it.unimi.dsi.fastutil.longs.Long2ByteMap.Entry;
import it.unimi.dsi.fastutil.shorts.ShortArrayList;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.util.math.BlockPos;

@Environment(EnvType.CLIENT)
public final class OreChunkBuilder {
  private static final ThreadLocal<OreChunkBuilder.PlacementBuffer> THREAD_LOCAL =
      ThreadLocal.withInitial(OreChunkBuilder.PlacementBuffer::new);

  private OreChunkBuilder() {}

  static boolean matchesByteValue(byte byteValue) {
    StructureBlockClassifier.ensureInitialized();
    return OreBlobKinds.matchesByteValue(byteValue) || byteValue == 11;
  }

  static boolean matchesByteValue(
      OreChunkBuilder.TerrainAccess terrainAccess2,
      byte byteValue,
      int intValue,
      int intValue2,
      int intValue3) {
    StructureBlockClassifier.ensureInitialized();
    byte byteValue2 = terrainAccess2.shown(intValue, intValue2, intValue3);
    if (byteValue2 == 15) {
      return true;
    }
    boolean flag = matchesByteValue(byteValue);
    return byteValue2 != 11
        ? flag != OreBlobKinds.matchesByteValue(byteValue2)
        : !flag || byteValue != 11 && !terrainAccess2.predictedOre(intValue, intValue2, intValue3);
  }

  static boolean matchesByteValueWithTerrainAccessByteValueCount(
      OreChunkBuilder.TerrainAccess terrainAccess2,
      byte byteValue,
      int intValue,
      int intValue2,
      int intValue3) {
    StructureBlockClassifier.ensureInitialized();
    byte byteValue2 = terrainAccess2.shown(intValue, intValue2, intValue3);
    return byteValue2 == 15
        || byteValue == 0 != (byteValue2 == 0)
        || matchesByteValue(terrainAccess2, byteValue, intValue, intValue2, intValue3);
  }

  public static PredictedOreChunk getShort(
      SeedWorldgen seedWorldgen2,
      int chunkX2,
      int chunkZ2,
      OreChunkBuilder.TerrainAccess terrainAccess2) {
    OreChunkBuilder.PlacementContext placementContext =
        new OreChunkBuilder.PlacementContext(seedWorldgen2, chunkX2, chunkZ2, terrainAccess2);
    StructureBlockClassifier.ensureInitialized();
    for (OrePlacement orePlacement2 : seedWorldgen2.getOrePlacements()) {
      placementContext.orePlacement = orePlacement2;
      OrePredictor.OreCluster longKey =
          OrePredictor.getLongKey(orePlacement2, chunkX2, chunkZ2, placementContext);
      var objectIterator = longKey.long2ByteOpenHashMap.long2ByteEntrySet().fastIterator();
      while (objectIterator.hasNext()) {
        Entry entry = objectIterator.next();
        placementContext.builder.add(
            entry.getLongKey(),
            PredictedOreChunk.computeShortValue(
                orePlacement2.order(), orePlacement2.kind(), entry.getByteValue() == 2));
      }
      if (longKey.matchesState()) {
        int[] countArray2 = longKey.getCountArray();
        placementContext.builder.applyBuilder(
            new PredictedOreChunk.OreBounds(
                orePlacement2.order(),
                orePlacement2.kind(),
                countArray2[0],
                countArray2[1],
                countArray2[2],
                countArray2[3],
                countArray2[4],
                countArray2[5]));
      }
    }
    return placementContext.builder.getShort();
  }

  @Environment(EnvType.CLIENT)
  private static final class PlacementBuffer {
    final int[] countArray = new int[884736];
    final byte[] bytes = new byte[884736];
    int count;
  }

  @Environment(EnvType.CLIENT)
  private static final class PlacementContext implements OrePredictor.PlacementAccess {
    final SeedWorldgen seedWorldgen;
    final int chunkX;
    final int chunkZ;
    final OreChunkBuilder.TerrainAccess terrainAccess;
    final PredictedTerrainChunk[] predictedTerrainChunkArray = new PredictedTerrainChunk[9];
    final SurfaceAllowance[] surfaceAllowanceArray;
    final PredictedOreChunk.Builder builder;
    final OreChunkBuilder.PlacementBuffer get;
    final int count;
    final int primaryCount;
    final int secondaryCount;
    OrePlacement orePlacement;

    PlacementContext(
        SeedWorldgen seedWorldgen2,
        int chunkX2,
        int chunkZ2,
        OreChunkBuilder.TerrainAccess terrainAccess2) {
      StructureBlockClassifier.ensureInitialized();
      this.surfaceAllowanceArray = new SurfaceAllowance[9];
      this.get = OreChunkBuilder.THREAD_LOCAL.get();
      this.seedWorldgen = seedWorldgen2;
      this.chunkX = chunkX2;
      this.chunkZ = chunkZ2;
      this.terrainAccess = terrainAccess2;
      this.builder = new PredictedOreChunk.Builder(chunkX2, chunkZ2);
      for (int index = -1; index <= 1; index++) {
        for (int index2 = -1; index2 <= 1; index2++) {
          this.predictedTerrainChunkArray[(index + 1) * 3 + index2 + 1] =
              terrainAccess2.terrain(chunkX2 + index, chunkZ2 + index2);
          this.surfaceAllowanceArray[(index + 1) * 3 + index2 + 1] =
              terrainAccess2.gateHeights(chunkX2 + index, chunkZ2 + index2);
        }
      }
      this.count = ++this.get.count;
      this.primaryCount = chunkX2 - 1 << 4;
      this.secondaryCount = chunkZ2 - 1 << 4;
    }

    private int computeCountWithCountCount(int intValue, int intValue2) {
      int intValue3 = (intValue >> 4) - this.chunkX;
      StructureBlockClassifier.ensureInitialized();
      int intValue4 = (intValue2 >> 4) - this.chunkZ;
      if (intValue3 >= -1 && intValue3 <= 1 && intValue4 >= -1 && intValue4 <= 1) {
        return (intValue3 + 1) * 3 + intValue4 + 1;
      } else {
        throw new IllegalStateException(
            "read outside the 3x3 chunks at " + intValue + ", " + intValue2);
      }
    }

    private PredictedTerrainChunk computeCount(int intValue, int intValue2) {
      return this.predictedTerrainChunkArray[this.computeCountWithCountCount(intValue, intValue2)];
    }

    private byte matchesByteValue(int intValue, int intValue2, int intValue3) {
      int intValue4 = intValue - this.primaryCount;
      int intValue5 = intValue3 - this.secondaryCount;
      StructureBlockClassifier.ensureInitialized();
      int index = ((intValue2 - -64) * 48 + intValue5) * 48 + intValue4;
      if (this.get.countArray[index] == this.count) {
        return this.get.bytes[index];
      }
      byte byteValue =
          this.computeCount(intValue, intValue3).computeByteValue(intValue, intValue2, intValue3);
      byte byteValue2 = (byte) (OreBlobKinds.matchesByteValue(byteValue) ? 1 : 0);
      boolean flag =
          OreChunkBuilder.matchesByteValue(
              this.terrainAccess, byteValue, intValue, intValue2, intValue3);
      byte byteValue3 = (flag ? 2 : byteValue2);
      if (byteValue3 == 1 && this.terrainAccess.othersMayWrite(intValue, intValue2, intValue3)) {
        byteValue3 = 2;
      }
      byte byteValue4 =
          (byte)
              (OreChunkBuilder.matchesByteValueWithTerrainAccessByteValueCount(
                      this.terrainAccess, byteValue, intValue, intValue2, intValue3)
                  ? 2
                  : (byteValue == 0 ? 1 : 0));
      byte byteValue5 = (byte) (byteValue3 | (flag ? 2 : byteValue2) << 2 | byteValue4 << 4);
      this.get.countArray[index] = this.count;
      this.get.bytes[index] = byteValue5;
      return byteValue5;
    }

    @Override
    public long seed() {
      return this.seedWorldgen.seed;
    }

    @Override
    public int gateLow(int intValue, int intValue2) {
      return this.surfaceAllowanceArray[this.computeCountWithCountCount(intValue, intValue2)]
          .computeCount(intValue, intValue2);
    }

    @Override
    public int gateHigh(int intValue, int intValue2) {
      return this.surfaceAllowanceArray[this.computeCountWithCountCount(intValue, intValue2)]
          .computeCountWithCountCount(intValue, intValue2);
    }

    @Override
    public byte base(int x, int y, int z) {
      StructureBlockClassifier.ensureInitialized();
      byte byteValue;
      if (this.orePlacement.drawsOnTerrain()) {
        byteValue = (byte) (this.matchesByteValue(x, y, z) & 3);
        if (byteValue == 1) {
          if (this.canOreBoundss(x, y, z)) {
            byteValue = 2;
          }
        }
      } else if (this.orePlacement.discard() > 0.0F) {
        byteValue = (byte) (this.matchesByteValue(x, y, z) >> 2 & 3);
      } else {
        byteValue =
            (byte)
                (OreBlobKinds.matchesByteValue(this.computeCount(x, z).computeByteValue(x, y, z))
                    ? 1
                    : 0);
      }
      ShortArrayList shortArrayList = this.builder.computeShortArrayList(BlockPos.asLong(x, y, z));
      if (shortArrayList != null) {
        for (int index = 0; index < shortArrayList.size(); index++) {
          short value2 = shortArrayList.getShort(index);
          if (!OreBlobKinds.matchesByteValue(PredictedOreChunk.computeByteValue(value2))) {
            byteValue =
                (byte) (PredictedOreChunk.matchesShortValue(value2) && byteValue != 0 ? 2 : 0);
          }
        }
      }
      return byteValue;
    }

    private boolean canOreBoundss(int intValue, int intValue2, int intValue3) {
      StructureBlockClassifier.ensureInitialized();
      for (PredictedOreChunk.OreBounds oreBounds : this.builder.getOreBoundss()) {
        if (!OreBlobKinds.matchesByteValue(oreBounds.kind())
            && oreBounds.contains(intValue, intValue2, intValue3)) {
          return true;
        }
      }
      return false;
    }

    @Override
    public byte air(int intValue, int intValue2, int intValue3) {
      StructureBlockClassifier.ensureInitialized();
      if (intValue2 >= -64 && intValue2 <= 319) {
        if (this.orePlacement.discard() > 0.0F) {
          return (byte) (this.matchesByteValue(intValue, intValue2, intValue3) >> 4 & 3);
        } else {
          return (byte)
              (this.computeCount(intValue, intValue3)
                          .computeByteValue(intValue, intValue2, intValue3)
                      == 0
                  ? 1
                  : 0);
        }
      } else {
        return 1;
      }
    }

    @Override
    public boolean inBiome(OrePlacement orePlacement2, int intValue, int intValue2, int intValue3) {
      StructureBlockClassifier.ensureInitialized();
      return orePlacement2.biomes() == null
          || orePlacement2.inBiome(this.seedWorldgen.getBiome(intValue, intValue2, intValue3));
    }
  }

  @Environment(EnvType.CLIENT)
  public interface TerrainAccess {
    PredictedTerrainChunk terrain(int intValue, int intValue2);

    SurfaceAllowance gateHeights(int intValue, int intValue2);

    boolean othersMayWrite(int intValue, int intValue2, int intValue3);

    byte shown(int intValue, int intValue2, int intValue3);

    boolean predictedOre(int intValue, int intValue2, int intValue3);
  }
}
