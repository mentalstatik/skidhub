package water.client.internal;

import it.unimi.dsi.fastutil.longs.Long2LongOpenHashMap;
import it.unimi.dsi.fastutil.longs.Long2ObjectMap.Entry;
import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.longs.LongArrayFIFOQueue;
import it.unimi.dsi.fastutil.longs.LongArrayList;
import it.unimi.dsi.fastutil.longs.LongOpenHashSet;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.OptionalLong;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.locks.LockSupport;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.world.biome.source.BiomeAccess;
import net.minecraft.world.chunk.ChunkSection;
import net.minecraft.world.chunk.PalettedContainer;
import net.minecraft.world.chunk.WorldChunk;

@Environment(EnvType.CLIENT)
public final class AdvancedScanner implements AutoCloseable {
  private final long seed;
  private final Thread thread;
  private volatile boolean enabled;
  private volatile boolean primaryEnabled;
  private final ConcurrentLinkedQueue<Object> objects = new ConcurrentLinkedQueue<>();
  private final ConcurrentLinkedQueue<Object> objectsConcurrentLinkedQueue =
      new ConcurrentLinkedQueue<>();
  private final Long2ObjectOpenHashMap<List<StructureBlockClassifier.BlockCluster>>
      long2ObjectOpenHashMap = new Long2ObjectOpenHashMap<>();
  private final Long2ObjectOpenHashMap<AdvancedScanner.ScanResult> primaryLong2ObjectOpenHashMap =
      new Long2ObjectOpenHashMap<>();
  private final LongOpenHashSet longOpenHashSet = new LongOpenHashSet();
  private final LongArrayFIFOQueue longArrayFifoQueue = new LongArrayFIFOQueue();
  private final LongOpenHashSet primaryLongOpenHashSet = new LongOpenHashSet();
  private final Long2LongOpenHashMap long2LongOpenHashMap = new Long2LongOpenHashMap();
  private final LongOpenHashSet secondaryLongOpenHashSet = new LongOpenHashSet();
  private final List<String> strings = new ArrayList<>();
  private LongOpenHashSet tertiaryLongOpenHashSet = new LongOpenHashSet();
  private int count = Integer.MIN_VALUE;
  private int primaryCount = Integer.MIN_VALUE;
  private int secondaryCount = -1;
  private boolean secondaryEnabled;
  private long timestamp;
  private int tertiaryCount;
  private int quaternaryCount;
  private int quinaryCount;
  private boolean tertiaryEnabled;
  private boolean quaternaryEnabled;
  private boolean quinaryEnabled;
  private boolean senaryEnabled;
  private boolean septenaryEnabled;
  private boolean octonaryEnabled;

  private AdvancedScanner(long seed2) {
    this.seed = seed2;
    this.thread = new Thread(this::clearForObjects, "Astral + Advanced Scanner");
    this.thread.setDaemon(true);
    this.thread.setPriority(2);
    this.thread.start();
  }

  public static AdvancedScanner computeAdvancedScanner(long seed2) {
    return new AdvancedScanner(seed2);
  }

  public long seed() {
    return this.seed;
  }

  @Override
  public void close() {
    this.enabled = true;
    LockSupport.unpark(this.thread);
  }

  public static boolean hashSeed(long seed2, long longValue) {
    StructureBlockClassifier.ensureInitialized();
    return BiomeAccess.hashSeed(seed2) == longValue;
  }

  static OptionalLong getDeclaredFields(ClientWorld clientWorld) {
    StructureBlockClassifier.ensureInitialized();
    try {
      Field field = null;
      for (Field field2 : BiomeAccess.class.getDeclaredFields()) {
        if (field2.getType() == long.class && !Modifier.isStatic(field2.getModifiers())) {
          if (field != null) {
            return OptionalLong.empty();
          }
          field = field2;
        }
      }
      if (field == null) {
        return OptionalLong.empty();
      }
      field.setAccessible(true);
      return OptionalLong.of(field.getLong(clientWorld.getBiomeAccess()));
    } catch (ReflectiveOperationException | RuntimeException failure) {
      return OptionalLong.empty();
    }
  }

  public List<String> drainNotices() {
    var arrayList = new ArrayList<>(this.strings);
    this.strings.clear();
    return arrayList;
  }

  public List<AdvancedScanner.ScanResult> tick(ClientWorld val$level, long longValue) {
    StructureBlockClassifier.ensureInitialized();
    this.timestamp++;
    Object value2;
    while ((value2 = this.objectsConcurrentLinkedQueue.poll()) != null) {
      if (value2 instanceof TerrainPredictor.ChunkClusters chunkClusters) {
        if (chunkClusters.clusters() == null) {
          this.long2ObjectOpenHashMap.remove(chunkClusters.chunk());
        } else {
          this.long2ObjectOpenHashMap.put(chunkClusters.chunk(), chunkClusters.clusters());
          long x2 = chunkClusters.chunk();
          this.enqueue(x2);
        }
      } else if (value2 instanceof String text) {
        this.strings.add(text);
      }
    }
    if (this.primaryEnabled) {
      this.clear();
      return List.of();
    }
    if (val$level.getBottomY() == -64 && val$level.getHeight() == 384) {
      if (!this.tertiaryEnabled) {
        this.tertiaryEnabled = true;
        OptionalLong optionalLong = getDeclaredFields(val$level);
        if (optionalLong.isPresent() && !hashSeed(this.seed, optionalLong.getAsLong())) {
          this.strings.add("Seed " + this.seed + " does not match this server. Check the seed.");
        }
      }
      MinecraftClient instance = MinecraftClient.getInstance();
      if (instance.player != null) {
        ChunkPos chunkPos = instance.player.getChunkPos();
        int intValue = Math.min(instance.options.getViewDistance().getValue(), 8);
        this.updateArea(val$level, chunkPos, intValue);
      }
      this.getChunkManager(val$level, longValue);
      ArrayList arrayList = new ArrayList();
      StructureBlockClassifier.BlockReader blockReader = computeBlockReader(val$level);
      int size = this.longArrayFifoQueue.size();
      while (size-- > 0 && !this.longArrayFifoQueue.isEmpty() && System.nanoTime() < longValue) {
        long x3 = this.longArrayFifoQueue.dequeueLong();
        this.primaryLongOpenHashSet.remove(x3);
        if (this.long2LongOpenHashMap.containsKey(x3)) {
          if (this.long2LongOpenHashMap.get(x3) > this.timestamp) {
            this.enqueue(x3);
            continue;
          }
          this.long2LongOpenHashMap.remove(x3);
        }
        var list = this.long2ObjectOpenHashMap.get(x3);
        if (list != null && this.tertiaryLongOpenHashSet.contains(x3)) {
          AdvancedScanner.ScanResult block = this.getBlock(x3, list, blockReader);
          if (block != null) {
            this.primaryLong2ObjectOpenHashMap.put(x3, block);
            arrayList.add(block);
          }
        }
      }
      return arrayList;
    } else {
      if (!this.septenaryEnabled) {
        this.septenaryEnabled = true;
        this.strings.add("Advanced Scanner only works with vanilla world height.");
      }
      return List.of();
    }
  }

  private AdvancedScanner.ScanResult getBlock(
      long chunk2, List list, StructureBlockClassifier.BlockReader blockReader) {
    ArrayList arrayList = new ArrayList(list.size());
    StructureBlockClassifier.ensureInitialized();
    for (StructureBlockClassifier.BlockCluster blockCluster :
        (java.lang.Iterable<StructureBlockClassifier.BlockCluster>) (java.lang.Iterable<?>) list) {
      StructureBlockClassifier.ClusterResult block =
          StructureBlockClassifier.getBlock(blockCluster, blockReader);
      arrayList.add(block);
      this.computeTimestamp(block);
    }
    return this.senaryEnabled
        ? new AdvancedScanner.ScanResult(chunk2, 0, new long[0], List.of())
        : getAddElements(chunk2, this.primaryLong2ObjectOpenHashMap.get(chunk2), arrayList);
  }

  static AdvancedScanner.ScanResult getAddElements(
      long chunk2,
      AdvancedScanner.ScanResult scanResult,
      List<StructureBlockClassifier.ClusterResult> list) {
    StructureBlockClassifier.ensureInitialized();
    HashMap hashMap = new HashMap();
    if (scanResult != null) {
      for (StructureBlockClassifier.ClusterResult clusterResult : scanResult.verdicts()) {
        if (clusterResult.status() != StructureBlockClassifier.Verdict.INCOMPLETE) {
          long longValue = clusterResult.owner();
          byte byteValue = clusterResult.kind();
          hashMap.put(computeTimestamp(longValue, byteValue), clusterResult);
        }
      }
    }
    boolean flag = false;
    ArrayList arrayList = new ArrayList(list.size());
    LongArrayList longArrayList = new LongArrayList();
    LongArrayList longArrayList2 = new LongArrayList();
    for (StructureBlockClassifier.ClusterResult clusterResult2 : list) {
      if (clusterResult2.status() == StructureBlockClassifier.Verdict.INCOMPLETE) {
        long longValue2 = clusterResult2.owner();
        byte byteValue2 = clusterResult2.kind();
        StructureBlockClassifier.ClusterResult clusterResult3 =
            (StructureBlockClassifier.ClusterResult)
                hashMap.get(computeTimestamp(longValue2, byteValue2));
        if (clusterResult3 != null) {
          clusterResult2 = clusterResult3;
        } else {
          flag = true;
        }
      }
      arrayList.add(clusterResult2);
      if (clusterResult2.alert()) {
        longArrayList2.add(clusterResult2.changes()[0]);
        longArrayList.addElements(longArrayList.size(), clusterResult2.changes());
      }
    }
    if (flag && longArrayList2.isEmpty()) {
      return null;
    }
    long[] longValues = longArrayList.toLongArray();
    Arrays.sort(longValues);
    int index = 0;
    for (long longValue3 : longValues) {
      if (index == 0 || longValues[index - 1] != longValue3) {
        longValues[index++] = longValue3;
      }
    }
    return new AdvancedScanner.ScanResult(
        chunk2, index, longArrayList2.toLongArray(), List.copyOf(arrayList));
  }

  static void getLongKey(
      Long2ObjectOpenHashMap<AdvancedScanner.ScanResult> long2ObjectOpenHashMap2,
      LongOpenHashSet longOpenHashSet2) {
    StructureBlockClassifier.ensureInitialized();
    var objectIterator = long2ObjectOpenHashMap2.long2ObjectEntrySet().fastIterator();
    while (objectIterator.hasNext()) {
      Entry entry = (Entry) objectIterator.next();
      if (!longOpenHashSet2.contains(entry.getLongKey())
          && !((AdvancedScanner.ScanResult) entry.getValue()).flagged()) {
        objectIterator.remove();
      }
    }
  }

  private static long computeTimestamp(long longValue, byte byteValue) {
    return longValue * 31L + byteValue;
  }

  public void blockChanged(BlockPos blockPos) {
    StructureBlockClassifier.ensureInitialized();
    if (!this.primaryEnabled && blockPos.getY() >= -17 && blockPos.getY() <= 64) {
      int intValue = blockPos.getX() >> 4;
      int intValue2 = blockPos.getZ() >> 4;
      for (int index = -2; index <= 2; index++) {
        for (int index2 = -2; index2 <= 2; index2++) {
          long x2 = ChunkPos.toLong(intValue + index, intValue2 + index2);
          if (this.long2ObjectOpenHashMap.containsKey(x2)) {
            this.long2LongOpenHashMap.put(x2, this.timestamp + 20L);
            this.enqueue(x2);
          }
        }
      }
    }
  }

  public void chunkArrived(int intValue, int intValue2) {
    StructureBlockClassifier.ensureInitialized();
    if (!this.primaryEnabled) {
      this.secondaryEnabled = true;
      for (int index = -1; index <= 1; index++) {
        for (int index2 = -1; index2 <= 1; index2++) {
          long x2 = ChunkPos.toLong(intValue + index, intValue2 + index2);
          this.enqueue(x2);
        }
      }
    }
  }

  static boolean matchesCount(int intValue, int intValue2) {
    StructureBlockClassifier.ensureInitialized();
    return intValue >= -15625 && intValue < 15625 && intValue2 >= -15625 && intValue2 < 15625;
  }

  private void enqueue(long x2) {
    StructureBlockClassifier.ensureInitialized();
    if (this.primaryLongOpenHashSet.add(x2)) {
      this.longArrayFifoQueue.enqueue(x2);
    }
  }

  private void updateArea(ClientWorld clientWorld, ChunkPos chunkPos, int secondaryCount2) {
    StructureBlockClassifier.ensureInitialized();
    boolean flag =
        chunkPos.x != this.count
            || chunkPos.z != this.primaryCount
            || secondaryCount2 != this.secondaryCount;
    if (flag || this.secondaryEnabled && this.timestamp % 20L == 0L) {
      this.secondaryEnabled = false;
      this.count = chunkPos.x;
      this.primaryCount = chunkPos.z;
      this.secondaryCount = secondaryCount2;
      LongOpenHashSet tertiaryLongOpenHashSet2 = new LongOpenHashSet();
      for (int index = chunkPos.x - secondaryCount2;
          index <= chunkPos.x + secondaryCount2;
          index++) {
        for (int index2 = chunkPos.z - secondaryCount2;
            index2 <= chunkPos.z + secondaryCount2;
            index2++) {
          if (matchesCount(index, index2)
              && clientWorld.getChunkManager().getWorldChunk(index, index2) != null) {
            tertiaryLongOpenHashSet2.add(ChunkPos.toLong(index, index2));
          }
        }
      }
      this.tertiaryLongOpenHashSet = tertiaryLongOpenHashSet2;
      this.long2ObjectOpenHashMap.keySet().retainAll(tertiaryLongOpenHashSet2);
      getLongKey(this.primaryLong2ObjectOpenHashMap, tertiaryLongOpenHashSet2);
      int intValue = secondaryCount2 + 1 + 1 + 1;
      ChunkPos chunkPos2 = chunkPos;
      this.longOpenHashSet.removeIf(
          pos -> {
            StructureBlockClassifier.ensureInitialized();
            return Math.max(
                    Math.abs(ChunkPos.getPackedX(pos) - chunkPos2.x),
                    Math.abs(ChunkPos.getPackedZ(pos) - chunkPos2.z))
                > intValue;
          });
      AdvancedScanner.NearbyChunks nearbyChunks =
          new AdvancedScanner.NearbyChunks(tertiaryLongOpenHashSet2, chunkPos.x, chunkPos.z);
      this.applyAdvancedScanner(nearbyChunks);
    }
  }

  private void getChunkManager(ClientWorld clientWorld, long longValue) {
    StructureBlockClassifier.ensureInitialized();
    if (this.secondaryCount >= 0) {
      int intValue = this.secondaryCount + 1 + 1 + 1;
      for (int index = 0; index <= intValue; index++) {
        if (System.nanoTime() >= longValue) {
          return;
        }
        for (int index2 = this.count - index; index2 <= this.count + index; index2++) {
          for (int index3 = this.primaryCount - index;
              index3 <= this.primaryCount + index;
              index3++) {
            if (Math.max(Math.abs(index2 - this.count), Math.abs(index3 - this.primaryCount))
                == index) {
              long longValue2 = ChunkPos.toLong(index2, index3);
              if (!this.longOpenHashSet.contains(longValue2)) {
                WorldChunk worldChunk2 =
                    clientWorld.getChunkManager().getWorldChunk(index2, index3);
                if (worldChunk2 != null) {
                  ChunkSection[] sectionArray = worldChunk2.getSectionArray();
                  PalettedContainer[] sections2 = new PalettedContainer[sectionArray.length];
                  for (int index4 = 0; index4 < sectionArray.length; index4++) {
                    if (sectionArray[index4] != null && !sectionArray[index4].isEmpty()) {
                      sections2[index4] = sectionArray[index4].getBlockStateContainer().copy();
                    }
                  }
                  this.longOpenHashSet.add(longValue2);
                  AdvancedScanner.ChunkSnapshot chunkSnapshot =
                      new AdvancedScanner.ChunkSnapshot(index2, index3, sections2);
                  this.applyAdvancedScanner(chunkSnapshot);
                  if (System.nanoTime() >= longValue) {
                    return;
                  }
                }
              }
            }
          }
        }
      }
    }
  }

  private static StructureBlockClassifier.BlockReader computeBlockReader(
      final ClientWorld val$level) {
    return new StructureBlockClassifier.BlockReader() {
      private int count = -940374445;
      private int primaryCount = 1313946227;
      private WorldChunk worldChunk;

      @Override
      public BlockState state(int intValue, int y, int intValue2) {
        StructureBlockClassifier.ensureInitialized();
        int count2 = intValue >> 4;
        int primaryCount2 = intValue2 >> 4;
        if (count2 != this.count || primaryCount2 != this.primaryCount) {
          this.count = count2;
          this.primaryCount = primaryCount2;
          this.worldChunk = val$level.getChunkManager().getWorldChunk(count2, primaryCount2);
        }
        if (this.worldChunk == null) {
          return null;
        }
        int sectionIndex = this.worldChunk.getSectionIndex(y);
        return sectionIndex >= 0 && sectionIndex < this.worldChunk.countVerticalSections()
            ? this.worldChunk
                .getSection(sectionIndex)
                .getBlockState(intValue & -1505762157, y & 1053249903, intValue2 & 1053249903)
            : Blocks.VOID_AIR.getDefaultState();
      }
    };
  }

  private void computeTimestamp(StructureBlockClassifier.ClusterResult clusterResult) {
    StructureBlockClassifier.ensureInitialized();
    switch (clusterResult.status()) {
      case CLEAN:
      case ALERT:
      case MISPREDICTED:
      case HIDDEN:
        LongOpenHashSet secondaryLongOpenHashSet2 = this.secondaryLongOpenHashSet;
        long longValue = clusterResult.owner();
        byte byteValue = clusterResult.kind();
        if (!secondaryLongOpenHashSet2.add(computeTimestamp(longValue, byteValue))) {
          return;
        }
        switch (clusterResult.status()) {
          case CLEAN:
          case ALERT:
            this.tertiaryCount++;
            break;
          case MISPREDICTED:
            this.quaternaryCount++;
            break;
          default:
            this.quinaryCount++;
        }
        int intValue = this.tertiaryCount + this.quaternaryCount;
        if (!this.quaternaryEnabled && intValue >= 40 && this.quaternaryCount > 0.5 * intValue) {
          this.quaternaryEnabled = true;
          this.senaryEnabled = true;
          this.strings.add(
              "Ores do not match seed "
                  + this.seed
                  + ". Advanced alerts are off until you change the seed.");
        }
        if (!this.quinaryEnabled && this.quinaryCount >= 10 && this.quinaryCount > intValue) {
          this.quinaryEnabled = true;
          this.strings.add(
              "This server hides ores with anti-xray. Advanced Scanner can't check them.");
        }
        return;
    }
  }

  private void applyAdvancedScanner(Object value2) {
    StructureBlockClassifier.ensureInitialized();
    if (!this.primaryEnabled && !this.enabled) {
      this.objects.add(value2);
      LockSupport.unpark(this.thread);
    }
  }

  private void clear() {
    StructureBlockClassifier.ensureInitialized();
    this.objects.clear();
    if (!this.octonaryEnabled) {
      this.octonaryEnabled = true;
      this.long2ObjectOpenHashMap.clear();
      this.longArrayFifoQueue.clear();
      this.primaryLongOpenHashSet.clear();
      this.long2LongOpenHashMap.clear();
      this.longOpenHashSet.clear();
      this.tertiaryLongOpenHashSet = new LongOpenHashSet();
    }
  }

  private void clearForObjects() {
    SeedWorldgen seedWorldgen = null;
    Throwable throwable = null;
    try {
      seedWorldgen = SeedWorldgen.computeSeedWorldgen(this.seed);
      this.getSecondaryCount(seedWorldgen);
    } catch (Throwable failure) {
      throwable = failure;
    } finally {
      this.primaryEnabled = true;
      this.objects.clear();
    }
    if (throwable != null) {
      try {
        this.objectsConcurrentLinkedQueue.add(
            (seedWorldgen == null
                    ? "Advanced Scanner can't work out this world: "
                    : "Advanced Scanner stopped: ")
                + throwable);
      } catch (Throwable failure2) {
      }
    }
  }

  private void getSecondaryCount(SeedWorldgen seedWorldgen) {
    TerrainPredictor terrainPredictor = new TerrainPredictor(seedWorldgen);
    StructureBlockClassifier.ensureInitialized();
    boolean flag = false;
    while (!this.enabled) {
      Object value2;
      while ((value2 = this.objects.poll()) != null) {
        if (value2 instanceof AdvancedScanner.NearbyChunks nearbyChunks) {
          terrainPredictor.getPackedX(nearbyChunks.chunks(), nearbyChunks.x(), nearbyChunks.z());
        } else if (value2 instanceof AdvancedScanner.ChunkSnapshot chunkSnapshot) {
          terrainPredictor.remove(
              SurfaceBlockClassifier.isAir(
                  chunkSnapshot.x(), chunkSnapshot.z(), chunkSnapshot.sections()));
        }
      }
      if (terrainPredictor.matchesState()) {
        LockSupport.parkNanos(50000000L);
      } else {
        TerrainPredictor.ChunkClusters chunkClusters = terrainPredictor.step();
        if (chunkClusters != null) {
          this.objectsConcurrentLinkedQueue.add(chunkClusters);
        }
        if (!flag && terrainPredictor.getSecondaryCount() >= 20) {
          flag = true;
          if (terrainPredictor.getTertiaryCount() * 2 > terrainPredictor.getSecondaryCount()) {
            this.objectsConcurrentLinkedQueue.add(
                "The terrain here does not match seed " + this.seed + ". Check the seed.");
          }
        }
      }
    }
  }

  @Environment(EnvType.CLIENT)
  private record ChunkSnapshot(int x, int z, PalettedContainer<BlockState>[] sections) {}

  @Environment(EnvType.CLIENT)
  private record NearbyChunks(LongOpenHashSet chunks, int x, int z) {}

  @Environment(EnvType.CLIENT)
  public record ScanResult(
      long chunk,
      int blocks,
      long[] anchors,
      List<StructureBlockClassifier.ClusterResult> verdicts) {
    public boolean flagged() {
      StructureBlockClassifier.ensureInitialized();
      return this.anchors.length > 0;
    }
  }
}
