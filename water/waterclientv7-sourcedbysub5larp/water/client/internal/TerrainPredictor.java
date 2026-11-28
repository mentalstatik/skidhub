package water.client.internal;

import it.unimi.dsi.fastutil.ints.IntIterator;
import it.unimi.dsi.fastutil.ints.IntOpenHashSet;
import it.unimi.dsi.fastutil.longs.Long2IntOpenHashMap;
import it.unimi.dsi.fastutil.longs.Long2LongOpenHashMap;
import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.longs.LongCollection;
import it.unimi.dsi.fastutil.longs.LongIterator;
import it.unimi.dsi.fastutil.longs.LongOpenHashSet;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.ChunkPos;
import water.client.module.FeatureModule;

@Environment(EnvType.CLIENT)
public final class TerrainPredictor {
  private final SeedWorldgen seedWorldgen;
  private final Long2ObjectOpenHashMap<PredictedTerrainChunk> long2ObjectOpenHashMap;
  private final Long2ObjectOpenHashMap<SurfaceBlockClassifier> primaryLong2ObjectOpenHashMap;
  private final Long2ObjectOpenHashMap<PredictedOreChunk> secondaryLong2ObjectOpenHashMap;
  private final Long2ObjectOpenHashMap<TerrainPredictor.CachedPrediction>
      tertiaryLong2ObjectOpenHashMap;
  private final Long2ObjectOpenHashMap<SurfaceAllowance> quaternaryLong2ObjectOpenHashMap;
  private final ChunkBlockSnapshot chunkBlockSnapshot;
  private final Long2IntOpenHashMap long2IntOpenHashMap;
  private LongOpenHashSet longOpenHashSet;
  private LongOpenHashSet primaryLongOpenHashSet;
  private final LongOpenHashSet secondaryLongOpenHashSet;
  private final LongOpenHashSet tertiaryLongOpenHashSet;
  private final Long2ObjectOpenHashMap<OreExposureModel> quinaryLong2ObjectOpenHashMap;
  private final LongOpenHashSet quaternaryLongOpenHashSet;
  private final LongOpenHashSet quinaryLongOpenHashSet;
  private final ArrayDeque<TerrainPredictor.ChunkClusters> chunkClusterss;
  private final LongOpenHashSet senaryLongOpenHashSet;
  private final Long2LongOpenHashMap long2LongOpenHashMap;
  private int count;
  private int primaryCount;
  private int secondaryCount;
  private int tertiaryCount;

  public TerrainPredictor(SeedWorldgen seedWorldgen2) {
    StructureBlockClassifier.ensureInitialized();
    this.long2ObjectOpenHashMap = new Long2ObjectOpenHashMap<>();
    this.primaryLong2ObjectOpenHashMap = new Long2ObjectOpenHashMap<>();
    this.secondaryLong2ObjectOpenHashMap = new Long2ObjectOpenHashMap<>();
    this.tertiaryLong2ObjectOpenHashMap = new Long2ObjectOpenHashMap<>();
    this.quaternaryLong2ObjectOpenHashMap = new Long2ObjectOpenHashMap<>();
    this.chunkBlockSnapshot = new ChunkBlockSnapshot();
    this.long2IntOpenHashMap = new Long2IntOpenHashMap();
    this.longOpenHashSet = new LongOpenHashSet();
    this.primaryLongOpenHashSet = new LongOpenHashSet();
    this.secondaryLongOpenHashSet = new LongOpenHashSet();
    this.tertiaryLongOpenHashSet = new LongOpenHashSet();
    this.quinaryLong2ObjectOpenHashMap = new Long2ObjectOpenHashMap<>();
    this.quaternaryLongOpenHashSet = new LongOpenHashSet();
    this.quinaryLongOpenHashSet = new LongOpenHashSet();
    this.chunkClusterss = new ArrayDeque<>();
    this.senaryLongOpenHashSet = new LongOpenHashSet();
    this.long2LongOpenHashMap = new Long2LongOpenHashMap();
    this.seedWorldgen = seedWorldgen2;
    this.long2IntOpenHashMap.defaultReturnValue(-1);
    FeatureModule.ensureInitialized();
  }

  public void getPackedX(LongCollection longCollection, int count2, int primaryCount2) {
    this.count = count2;
    this.primaryCount = primaryCount2;
    StructureBlockClassifier.ensureInitialized();
    LongOpenHashSet longOpenHashSet2 = new LongOpenHashSet(longCollection);
    LongOpenHashSet primaryLongOpenHashSet2 = new LongOpenHashSet();
    LongIterator iterator = longOpenHashSet2.iterator();
    while (iterator.hasNext()) {
      long pos = iterator.nextLong();
      int packedX = ChunkPos.getPackedX(pos);
      int packedZ = ChunkPos.getPackedZ(pos);
      for (int index = -2; index <= 2; index++) {
        for (int index2 = -2; index2 <= 2; index2++) {
          primaryLongOpenHashSet2.add(ChunkPos.toLong(packedX + index, packedZ + index2));
        }
      }
    }
    iterator = primaryLongOpenHashSet2.iterator();
    while (iterator.hasNext()) {
      long longValue = iterator.nextLong();
      if (!this.secondaryLong2ObjectOpenHashMap.containsKey(longValue)) {
        this.secondaryLongOpenHashSet.add(longValue);
      }
    }
    this.longOpenHashSet = longOpenHashSet2;
    this.primaryLongOpenHashSet = primaryLongOpenHashSet2;
    this.tertiaryLongOpenHashSet.retainAll(longOpenHashSet2);
    this.quinaryLong2ObjectOpenHashMap.keySet().retainAll(longOpenHashSet2);
    this.quaternaryLongOpenHashSet.retainAll(longOpenHashSet2);
    this.quinaryLongOpenHashSet.retainAll(longOpenHashSet2);
    this.secondaryLongOpenHashSet.retainAll(primaryLongOpenHashSet2);
    this.getPackedX(primaryLongOpenHashSet2);
  }

  private void getPackedX(LongOpenHashSet longOpenHashSet2) {
    LongOpenHashSet longOpenHashSet3 = new LongOpenHashSet();
    StructureBlockClassifier.ensureInitialized();
    LongIterator iterator = longOpenHashSet2.iterator();
    while (iterator.hasNext()) {
      long pos = iterator.nextLong();
      int packedX = ChunkPos.getPackedX(pos);
      int packedZ = ChunkPos.getPackedZ(pos);
      for (int index = -1; index <= 1; index++) {
        for (int index2 = -1; index2 <= 1; index2++) {
          longOpenHashSet3.add(ChunkPos.toLong(packedX + index, packedZ + index2));
        }
      }
    }
    this.long2ObjectOpenHashMap.keySet().retainAll(longOpenHashSet3);
    this.primaryLong2ObjectOpenHashMap.keySet().retainAll(longOpenHashSet3);
    this.quaternaryLong2ObjectOpenHashMap.keySet().retainAll(longOpenHashSet3);
    this.long2IntOpenHashMap.keySet().retainAll(longOpenHashSet3);
    this.secondaryLong2ObjectOpenHashMap.keySet().retainAll(longOpenHashSet2);
    this.tertiaryLong2ObjectOpenHashMap.keySet().retainAll(longOpenHashSet2);
    this.senaryLongOpenHashSet.retainAll(longOpenHashSet2);
    this.long2LongOpenHashMap.keySet().retainAll(longOpenHashSet2);
  }

  public void remove(SurfaceBlockClassifier v) {
    long longValue = ChunkPos.toLong(v.chunkX, v.chunkZ);
    StructureBlockClassifier.ensureInitialized();
    this.primaryLong2ObjectOpenHashMap.put(longValue, v);
    this.long2IntOpenHashMap.remove(longValue);
    this.quaternaryLong2ObjectOpenHashMap.remove(longValue);
    for (int index = -3; index <= 3; index++) {
      for (int index2 = -3; index2 <= 3; index2++) {
        this.senaryLongOpenHashSet.remove(ChunkPos.toLong(v.chunkX + index, v.chunkZ + index2));
      }
    }
    for (int index3 = -1; index3 <= 1; index3++) {
      for (int index4 = -1; index4 <= 1; index4++) {
        long pos = ChunkPos.toLong(v.chunkX + index3, v.chunkZ + index4);
        if (this.primaryLongOpenHashSet.contains(pos)) {
          this.getPackedX(pos);
        }
      }
    }
  }

  public boolean matchesState() {
    StructureBlockClassifier.ensureInitialized();
    if (this.secondaryLongOpenHashSet.isEmpty()
        && this.chunkClusterss.isEmpty()
        && this.quaternaryLongOpenHashSet.isEmpty()) {
      LongIterator iterator = this.longOpenHashSet.iterator();
      while (iterator.hasNext()) {
        if (!this.tertiaryLongOpenHashSet.contains(iterator.nextLong())) {
          return false;
        }
      }
      return true;
    } else {
      return false;
    }
  }

  public int getSecondaryCount() {
    return this.secondaryCount;
  }

  public int getTertiaryCount() {
    return this.tertiaryCount;
  }

  public TerrainPredictor.ChunkClusters step() {
    StructureBlockClassifier.ensureInitialized();
    if (!this.chunkClusterss.isEmpty()) {
      return this.chunkClusterss.poll();
    }
    LongOpenHashSet longOpenHashSet2 = new LongOpenHashSet();
    LongIterator iterator = this.secondaryLongOpenHashSet.iterator();
    while (iterator.hasNext()) {
      long longValue = iterator.nextLong();
      if (!this.secondaryLong2ObjectOpenHashMap.containsKey(longValue)) {
        longOpenHashSet2.add(longValue);
      }
    }
    LongOpenHashSet longOpenHashSet3 =
        longOpenHashSet2.isEmpty() ? this.secondaryLongOpenHashSet : longOpenHashSet2;
    long packedXWithLongOpenHashSet = this.getPackedXWithLongOpenHashSet(longOpenHashSet3);
    if (packedXWithLongOpenHashSet != Long.MIN_VALUE) {
      int packedX = ChunkPos.getPackedX(packedXWithLongOpenHashSet);
      int packedZ = ChunkPos.getPackedZ(packedXWithLongOpenHashSet);
      for (int index = -1; index <= 1; index++) {
        for (int index2 = -1; index2 <= 1; index2++) {
          long longValue2 = ChunkPos.toLong(packedX + index, packedZ + index2);
          if (!this.long2ObjectOpenHashMap.containsKey(longValue2)) {
            this.long2ObjectOpenHashMap.put(
                longValue2, this.seedWorldgen.getPos(packedX + index, packedZ + index2));
            return null;
          }
        }
      }
      this.predict(packedXWithLongOpenHashSet);
      return null;
    } else {
      LongOpenHashSet longOpenHashSet4 = new LongOpenHashSet();
      LongIterator iterator2 = this.longOpenHashSet.iterator();
      while (iterator2.hasNext()) {
        long longValue3 = iterator2.nextLong();
        if (!this.tertiaryLongOpenHashSet.contains(longValue3)) {
          longOpenHashSet4.add(longValue3);
        }
      }
      while (!longOpenHashSet4.isEmpty()) {
        long packedXWithLongOpenHashSet2 = this.getPackedXWithLongOpenHashSet(longOpenHashSet4);
        longOpenHashSet4.remove(packedXWithLongOpenHashSet2);
        if (this.containsKeyForSecondaryLong2ObjectOpenHashMap(packedXWithLongOpenHashSet2)) {
          int packedX2 = ChunkPos.getPackedX(packedXWithLongOpenHashSet2);
          int packedZ2 = ChunkPos.getPackedZ(packedXWithLongOpenHashSet2);
          PredictedOreChunk[] predictedOreChunkArray = new PredictedOreChunk[9];
          for (int index3 = -1; index3 <= 1; index3++) {
            for (int index4 = -1; index4 <= 1; index4++) {
              predictedOreChunkArray[(index3 + 1) * 3 + index4 + 1] =
                  this.secondaryLong2ObjectOpenHashMap.get(
                      ChunkPos.toLong(packedX2 + index3, packedZ2 + index4));
            }
          }
          OreExposureModel byteValue =
              OreExposureModel.computeByteValue(
                  this.long2ObjectOpenHashMap.get(packedXWithLongOpenHashSet2),
                  predictedOreChunkArray,
                  this.chunkBlockSnapshot);
          this.tertiaryLongOpenHashSet.add(packedXWithLongOpenHashSet2);
          this.quinaryLong2ObjectOpenHashMap.put(packedXWithLongOpenHashSet2, byteValue);
          for (int index5 = -2; index5 <= 2; index5++) {
            for (int index6 = -2; index6 <= 2; index6++) {
              long longValue4 = ChunkPos.toLong(packedX2 + index5, packedZ2 + index6);
              if (this.longOpenHashSet.contains(longValue4)) {
                this.quaternaryLongOpenHashSet.add(longValue4);
              }
            }
          }
          return null;
        }
      }
      LongOpenHashSet longOpenHashSet5 = new LongOpenHashSet(this.quaternaryLongOpenHashSet);
      while (!longOpenHashSet5.isEmpty()) {
        long packedXWithLongOpenHashSet3 = this.getPackedXWithLongOpenHashSet(longOpenHashSet5);
        longOpenHashSet5.remove(packedXWithLongOpenHashSet3);
        if (this.containsKey(packedXWithLongOpenHashSet3)) {
          this.quaternaryLongOpenHashSet.remove(packedXWithLongOpenHashSet3);
          this.quinaryLongOpenHashSet.add(packedXWithLongOpenHashSet3);
          return new TerrainPredictor.ChunkClusters(
              packedXWithLongOpenHashSet3,
              List.copyOf(
                  StructureBlockClassifier.computeCount(
                      ChunkPos.getPackedX(packedXWithLongOpenHashSet3),
                      ChunkPos.getPackedZ(packedXWithLongOpenHashSet3),
                      (chunkX, chunkZ) ->
                          this.quinaryLong2ObjectOpenHashMap.get(
                              ChunkPos.toLong(chunkX, chunkZ)))));
        }
      }
      return null;
    }
  }

  private boolean containsKey(long pos) {
    StructureBlockClassifier.ensureInitialized();
    if (!this.quinaryLong2ObjectOpenHashMap.containsKey(pos)) {
      return false;
    }
    int packedX = ChunkPos.getPackedX(pos);
    int packedZ = ChunkPos.getPackedZ(pos);
    for (int index = -1; index <= 1; index++) {
      for (int index2 = -1; index2 <= 1; index2++) {
        long longValue = ChunkPos.toLong(packedX + index, packedZ + index2);
        if (this.longOpenHashSet.contains(longValue)
            && !this.quinaryLong2ObjectOpenHashMap.containsKey(longValue)) {
          return false;
        }
      }
    }
    return true;
  }

  private void remove(long pos) {
    StructureBlockClassifier.ensureInitialized();
    if (this.tertiaryLongOpenHashSet.remove(pos)) {
      this.quinaryLong2ObjectOpenHashMap.remove(pos);
      int packedX = ChunkPos.getPackedX(pos);
      int packedZ = ChunkPos.getPackedZ(pos);
      for (int index = -2; index <= 2; index++) {
        for (int index2 = -2; index2 <= 2; index2++) {
          long chunk2 = ChunkPos.toLong(packedX + index, packedZ + index2);
          if (this.quinaryLongOpenHashSet.remove(chunk2)) {
            this.chunkClusterss.add(new TerrainPredictor.ChunkClusters(chunk2, null));
          }
          if (this.longOpenHashSet.contains(chunk2)) {
            this.quaternaryLongOpenHashSet.add(chunk2);
          }
        }
      }
    }
  }

  private boolean containsKeyForSecondaryLong2ObjectOpenHashMap(long pos) {
    int packedX = ChunkPos.getPackedX(pos);
    StructureBlockClassifier.ensureInitialized();
    int packedZ = ChunkPos.getPackedZ(pos);
    for (int index = -1; index <= 1; index++) {
      for (int index2 = -1; index2 <= 1; index2++) {
        if (!this.secondaryLong2ObjectOpenHashMap.containsKey(
            ChunkPos.toLong(packedX + index, packedZ + index2))) {
          return false;
        }
      }
    }
    if (!this.long2ObjectOpenHashMap.containsKey(pos)) {
      return false;
    }
    for (int index3 = -3; index3 <= 3; index3++) {
      for (int index4 = -3; index4 <= 3; index4++) {
        if (this.secondaryLongOpenHashSet.contains(
            ChunkPos.toLong(packedX + index3, packedZ + index4))) {
          return false;
        }
      }
    }
    return true;
  }

  private void getPackedX(long pos) {
    StructureBlockClassifier.ensureInitialized();
    if (this.primaryLongOpenHashSet.contains(pos)) {
      this.secondaryLongOpenHashSet.add(pos);
      int packedX = ChunkPos.getPackedX(pos);
      int packedZ = ChunkPos.getPackedZ(pos);
      for (int index = -1; index <= 1; index++) {
        for (int index2 = -1; index2 <= 1; index2++) {
          long pos2 = ChunkPos.toLong(packedX + index, packedZ + index2);
          this.remove(pos2);
        }
      }
    }
  }

  private void predict(long pos) {
    int packedX = ChunkPos.getPackedX(pos);
    int packedZ = ChunkPos.getPackedZ(pos);
    PredictedOreChunk value2 =
        OreChunkBuilder.getShort(
            this.seedWorldgen, packedX, packedZ, this.computeTerrainAccess(packedX, packedZ));
    this.secondaryLongOpenHashSet.remove(pos);
    StructureBlockClassifier.ensureInitialized();
    PredictedOreChunk value3 = value2.getShort();
    PredictedOreChunk predictedOreChunk = this.secondaryLong2ObjectOpenHashMap.put(pos, value3);
    for (int index = -1; index <= 1; index++) {
      for (int index2 = -1; index2 <= 1; index2++) {
        long pos2 = ChunkPos.toLong(packedX + index, packedZ + index2);
        this.remove(pos2);
      }
    }
    TerrainPredictor.CachedPrediction ifAbsent =
        this.tertiaryLong2ObjectOpenHashMap.computeIfAbsent(
            pos, longValue -> new TerrainPredictor.CachedPrediction(packedX, packedZ));
    if (ifAbsent.canComputeCount(value2)) {
      for (int index3 = -2; index3 <= 2; index3++) {
        for (int index4 = -2; index4 <= 2; index4++) {
          if (index3 != 0 || index4 != 0) {
            long pos3 = ChunkPos.toLong(packedX + index3, packedZ + index4);
            this.getPackedX(pos3);
          }
        }
      }
    }
    long count2 = ChunkBlockSnapshot.getCount(value3);
    boolean flag =
        predictedOreChunk == null
            || this.long2LongOpenHashMap.get(pos) != count2
            || !this.senaryLongOpenHashSet.contains(pos);
    this.long2LongOpenHashMap.put(pos, count2);
    ArrayList arrayList = new ArrayList();
    for (int index5 = -2; index5 <= 2; index5++) {
      for (int index6 = -2; index6 <= 2; index6++) {
        long pos4 = ChunkPos.toLong(packedX + index5, packedZ + index6);
        PredictedOreChunk predictedOreChunk2 = this.secondaryLong2ObjectOpenHashMap.get(pos4);
        if (predictedOreChunk2 != null) {
          if (this.canPackedX(pos4) && (flag || !this.senaryLongOpenHashSet.contains(pos4))) {
            ChunkBlockSnapshot chunkBlockSnapshot2 = this.chunkBlockSnapshot;
            var secondaryLong2ObjectOpenHashMap2 = this.secondaryLong2ObjectOpenHashMap;
            ChunkBlockSnapshot.ChunkProvider chunkProvider = this::computePredictedTerrainChunk;
            arrayList.addAll(
                chunkBlockSnapshot2.collect(
                    predictedOreChunk2,
                    secondaryLong2ObjectOpenHashMap2,
                    chunkProvider,
                    this::computeByteValue));
            this.senaryLongOpenHashSet.add(pos4);
          }
        }
      }
    }
    for (long[] longValues : (java.lang.Iterable<long[]>) (java.lang.Iterable<?>) arrayList) {
      for (long pos5 : longValues) {
        int packedX2 = ChunkPos.getPackedX(pos5);
        int packedZ2 = ChunkPos.getPackedZ(pos5);
        for (int index7 = -2; index7 <= 2; index7++) {
          for (int index8 = -2; index8 <= 2; index8++) {
            long pos6 = ChunkPos.toLong(packedX2 + index7, packedZ2 + index8);
            this.getPackedX(pos6);
          }
        }
      }
    }
  }

  private boolean canPackedX(long pos) {
    int packedX = ChunkPos.getPackedX(pos);
    StructureBlockClassifier.ensureInitialized();
    int packedZ = ChunkPos.getPackedZ(pos);
    for (int index = -2; index <= 2; index++) {
      for (int index2 = -2; index2 <= 2; index2++) {
        long longValue = ChunkPos.toLong(packedX + index, packedZ + index2);
        if (this.primaryLongOpenHashSet.contains(longValue)
            && !this.secondaryLong2ObjectOpenHashMap.containsKey(longValue)) {
          return false;
        }
      }
    }
    return true;
  }

  private PredictedTerrainChunk computePredictedTerrainChunk(int chunkX, int chunkZ) {
    return this.long2ObjectOpenHashMap.get(ChunkPos.toLong(chunkX, chunkZ));
  }

  private byte computeByteValue(int intValue, int intValue2, int intValue3) {
    StructureBlockClassifier.ensureInitialized();
    SurfaceBlockClassifier surfaceBlockClassifier =
        this.primaryLong2ObjectOpenHashMap.get(ChunkPos.toLong(intValue >> 4, intValue3 >> 4));
    return surfaceBlockClassifier == null
        ? 15
        : surfaceBlockClassifier.computeByteValue(intValue, intValue2, intValue3);
  }

  private int getPackedX(
      long pos,
      PredictedTerrainChunk predictedTerrainChunk,
      SurfaceBlockClassifier surfaceBlockClassifier) {
    StructureBlockClassifier.ensureInitialized();
    int intValue = this.long2IntOpenHashMap.get(pos);
    if (intValue != -1) {
      return intValue;
    }
    int index = 0;
    int index2 = 0;
    int packedX = ChunkPos.getPackedX(pos);
    int packedZ = ChunkPos.getPackedZ(pos);
    for (int index3 = 0; index3 < 16; index3++) {
      for (int index4 = 0; index4 < 16; index4++) {
        int intValue2 = (packedX << 4) + index4;
        int intValue3 = (packedZ << 4) + index3;
        int count2 = surfaceBlockClassifier.computeCount(intValue2, intValue3);
        if (count2 != Integer.MIN_VALUE) {
          index2++;
          if (Math.abs(count2 - predictedTerrainChunk.computeCount(intValue2, intValue3)) > 2) {
            index++;
          }
        }
      }
    }
    int v = index2 >= 64 && index * 256 > 26 * index2 ? 8 : 0;
    this.long2IntOpenHashMap.put(pos, v);
    if (index2 >= 64) {
      this.secondaryCount++;
      if (v == 8) {
        this.tertiaryCount++;
      }
    }
    return v;
  }

  private SurfaceAllowance getPackedX(int chunkX, int chunkZ) {
    long pos = ChunkPos.toLong(chunkX, chunkZ);
    StructureBlockClassifier.ensureInitialized();
    SurfaceAllowance v = this.quaternaryLong2ObjectOpenHashMap.get(pos);
    if (v != null) {
      return v;
    }
    PredictedTerrainChunk predictedTerrainChunk = this.long2ObjectOpenHashMap.get(pos);
    SurfaceBlockClassifier surfaceBlockClassifier = this.primaryLong2ObjectOpenHashMap.get(pos);
    int intValue;
    if (surfaceBlockClassifier == null) {
      intValue = 0;
    } else {
      intValue = this.getPackedX(pos, predictedTerrainChunk, surfaceBlockClassifier);
    }
    v =
        SurfaceAllowance.computeCount(
            predictedTerrainChunk,
            surfaceBlockClassifier,
            intValue,
            this.seedWorldgen.isPresent(chunkX, chunkZ));
    this.quaternaryLong2ObjectOpenHashMap.put(pos, v);
    return v;
  }

  private OreChunkBuilder.TerrainAccess computeTerrainAccess(int chunkX, int chunkZ) {
    final long val$self = ChunkPos.toLong(chunkX, chunkZ);
    return new OreChunkBuilder.TerrainAccess() {
      @Override
      public PredictedTerrainChunk terrain(int chunkX2, int chunkZ2) {
        return TerrainPredictor.this.long2ObjectOpenHashMap.get(ChunkPos.toLong(chunkX2, chunkZ2));
      }

      @Override
      public SurfaceAllowance gateHeights(int chunkX3, int chunkZ3) {
        return TerrainPredictor.this.getPackedX(chunkX3, chunkZ3);
      }

      @Override
      public boolean othersMayWrite(int intValue, int intValue2, int intValue3) {
        StructureBlockClassifier.ensureInitialized();
        for (int index = -1; index <= 1; index++) {
          for (int index2 = -1; index2 <= 1; index2++) {
            long longValue = ChunkPos.toLong((intValue >> 4) + index, (intValue3 >> 4) + index2);
            if (longValue != val$self
                && !TerrainPredictor.this.chunkBlockSnapshot.canComputeCount(longValue, val$self)) {
              if (!TerrainPredictor.this.primaryLongOpenHashSet.contains(longValue)) {
                return true;
              }
              TerrainPredictor.CachedPrediction cachedPrediction =
                  TerrainPredictor.this.tertiaryLong2ObjectOpenHashMap.get(longValue);
              if (cachedPrediction != null
                  && cachedPrediction.canComputeCount(intValue, intValue2, intValue3)) {
                return true;
              }
            }
          }
        }
        return false;
      }

      @Override
      public byte shown(int intValue4, int intValue5, int intValue6) {
        return TerrainPredictor.this.computeByteValue(intValue4, intValue5, intValue6);
      }

      @Override
      public boolean predictedOre(int intValue7, int intValue8, int intValue9) {
        StructureBlockClassifier.ensureInitialized();
        for (int index3 = -1; index3 <= 1; index3++) {
          for (int index4 = -1; index4 <= 1; index4++) {
            TerrainPredictor.CachedPrediction cachedPrediction2 =
                TerrainPredictor.this.tertiaryLong2ObjectOpenHashMap.get(
                    ChunkPos.toLong((intValue7 >> 4) + index3, (intValue9 >> 4) + index4));
            if (cachedPrediction2 != null
                && cachedPrediction2.canComputeCountForOreBoundss(
                    intValue7, intValue8, intValue9)) {
              return true;
            }
          }
        }
        return false;
      }
    };
  }

  private long getPackedXWithLongOpenHashSet(LongOpenHashSet longOpenHashSet2) {
    long MIN_VALUE = Long.MIN_VALUE;
    StructureBlockClassifier.ensureInitialized();
    int MAX_VALUE = Integer.MAX_VALUE;
    LongIterator iterator = longOpenHashSet2.iterator();
    while (iterator.hasNext()) {
      long pos = iterator.nextLong();
      int intValue =
          Math.max(
              Math.abs(ChunkPos.getPackedX(pos) - this.count),
              Math.abs(ChunkPos.getPackedZ(pos) - this.primaryCount));
      if (intValue < MAX_VALUE) {
        MAX_VALUE = intValue;
        MIN_VALUE = pos;
      }
    }
    return MIN_VALUE;
  }

  @Environment(EnvType.CLIENT)
  static final class CachedPrediction {
    private final int count;
    private final int primaryCount;
    private int[] countArray = new int[0];
    private int[] primaryCountArray = new int[0];
    private final List<PredictedOreChunk.OreBounds> oreBoundss = new ArrayList<>();

    CachedPrediction(int intValue, int intValue2) {
      this.count = intValue - 1 << 4;
      this.primaryCount = intValue2 - 1 << 4;
    }

    private int computeCount(int intValue, int intValue2, int intValue3) {
      int intValue4 = intValue - this.count;
      StructureBlockClassifier.ensureInitialized();
      int intValue5 = intValue3 - this.primaryCount;
      return intValue4 >= 0
              && intValue4 < 48
              && intValue5 >= 0
              && intValue5 < 48
              && intValue2 >= -64
              && intValue2 <= 200
          ? ((intValue2 - -64) * 48 + intValue5) * 48 + intValue4
          : -1;
    }

    boolean canComputeCount(PredictedOreChunk predictedOreChunk) {
      IntOpenHashSet intOpenHashSet = new IntOpenHashSet();
      StructureBlockClassifier.ensureInitialized();
      IntOpenHashSet intOpenHashSet2 = new IntOpenHashSet();
      for (int index = 0; index < predictedOreChunk.getCount(); index++) {
        long timestamp = predictedOreChunk.computeTimestamp(index);
        int intValue = BlockPos.unpackLongX(timestamp);
        int intValue2 = BlockPos.unpackLongY(timestamp);
        int intValue3 = BlockPos.unpackLongZ(timestamp);
        int count2 = this.computeCount(intValue, intValue2, intValue3);
        if (count2 >= 0) {
          for (int index2 = 0; index2 < predictedOreChunk.computeCount(index); index2++) {
            byte byteValue =
                PredictedOreChunk.computeByteValue(
                    predictedOreChunk.computeShortValue(index, index2));
            if (!OreBlobKinds.matchesByteValue(byteValue)) {
              if (Arrays.binarySearch(this.countArray, count2) < 0) {
                intOpenHashSet.add(count2);
              }
              if (byteValue == 11 && Arrays.binarySearch(this.primaryCountArray, count2) < 0) {
                intOpenHashSet2.add(count2);
              }
            }
          }
        }
      }
      boolean flag = !intOpenHashSet.isEmpty() || !intOpenHashSet2.isEmpty();
      int[] countArray2 = this.countArray;
      this.countArray = copyOf(countArray2, intOpenHashSet);
      int[] primaryCountArray2 = this.primaryCountArray;
      this.primaryCountArray = copyOf(primaryCountArray2, intOpenHashSet2);
      for (PredictedOreChunk.OreBounds oreBounds : predictedOreChunk.asList()) {
        if (!OreBlobKinds.matchesByteValue(oreBounds.kind())
            && !this.oreBoundss.contains(oreBounds)) {
          this.oreBoundss.add(oreBounds);
          flag = true;
        }
      }
      return flag;
    }

    private static int[] copyOf(int[] intValues, IntOpenHashSet intOpenHashSet) {
      StructureBlockClassifier.ensureInitialized();
      if (intOpenHashSet.isEmpty()) {
        return intValues;
      }
      int[] intValues2 = Arrays.copyOf(intValues, intValues.length + intOpenHashSet.size());
      int length = intValues.length;
      IntIterator iterator = intOpenHashSet.iterator();
      while (iterator.hasNext()) {
        intValues2[length++] = iterator.nextInt();
      }
      Arrays.sort(intValues2);
      return intValues2;
    }

    boolean canComputeCount(int intValue, int intValue2, int intValue3) {
      StructureBlockClassifier.ensureInitialized();
      int count2 = this.computeCount(intValue, intValue2, intValue3);
      if (count2 >= 0 && Arrays.binarySearch(this.countArray, count2) >= 0) {
        return true;
      }
      for (PredictedOreChunk.OreBounds oreBounds : this.oreBoundss) {
        if (oreBounds.contains(intValue, intValue2, intValue3)) {
          return true;
        }
      }
      return false;
    }

    boolean canComputeCountForOreBoundss(int intValue, int intValue2, int intValue3) {
      StructureBlockClassifier.ensureInitialized();
      int count2 = this.computeCount(intValue, intValue2, intValue3);
      if (count2 >= 0 && Arrays.binarySearch(this.primaryCountArray, count2) >= 0) {
        return true;
      }
      for (PredictedOreChunk.OreBounds oreBounds : this.oreBoundss) {
        if (oreBounds.kind() == 11 && oreBounds.contains(intValue, intValue2, intValue3)) {
          return true;
        }
      }
      return false;
    }
  }

  @Environment(EnvType.CLIENT)
  public record ChunkClusters(long chunk, List<StructureBlockClassifier.BlockCluster> clusters) {}
}
