package water.client.module.features;

import it.unimi.dsi.fastutil.longs.Long2BooleanOpenHashMap;
import it.unimi.dsi.fastutil.longs.Long2IntMap.Entry;
import it.unimi.dsi.fastutil.longs.Long2IntOpenHashMap;
import it.unimi.dsi.fastutil.longs.LongArrayFIFOQueue;
import it.unimi.dsi.fastutil.longs.LongIterator;
import it.unimi.dsi.fastutil.longs.LongOpenHashSet;
import java.awt.Color;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.TreeMap;
import java.util.TreeSet;
import java.util.function.LongConsumer;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.Camera;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.s2c.play.BlockUpdateS2CPacket;
import net.minecraft.network.packet.s2c.play.ChunkDataS2CPacket;
import net.minecraft.network.packet.s2c.play.ChunkDeltaUpdateS2CPacket;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.chunk.ChunkSection;
import net.minecraft.world.chunk.WorldChunk;
import water.client.WaterRuntime;
import water.client.internal.ChunkAlertRenderer;
import water.client.internal.ChunkLightScanner;
import water.client.internal.ChunkLightSimulation;
import water.client.internal.HudMarkers;
import water.client.internal.ModeSetting;
import water.client.internal.OriginalLightChunkModule;
import water.client.internal.ScannerWorldChecks;
import water.client.internal.SettingValue;
import water.client.internal.StorageRenderer;
import water.client.module.FeatureCategory;
import water.client.module.FeatureModule;

@Environment(EnvType.CLIENT)
public class FutureDebugV2Module extends FeatureModule {
  private final ModeSetting methodSetting = new ModeSetting("Method", "Light", "Light");
  private final SettingValue<Integer> simulationDistanceSetting =
      new SettingValue<>("Simulation Distance", 4, 2, 16);
  private final SettingValue<Integer> simulationSensitivitySetting =
      new SettingValue<>("Sensitivity", 3, 1, 20);
  private final SettingValue<Integer> lightSensitivitySetting =
      new SettingValue<>("Sensitivity", 6, 1, 10);
  private final SettingValue<Boolean> smartCheckSetting = new SettingValue<>("Smart Check", true);
  private final SettingValue<Boolean> smartCaculateSetting =
      new SettingValue<>("Smart Caculate", false);
  private final SettingValue<Color> chunkColorSetting =
      new SettingValue<>("Chunk Color", new Color(1627325444, true));
  private final SettingValue<Integer> chunkAlphaSetting =
      new SettingValue<>("Chunk Alpha", 96, 0, 255);
  private final SettingValue<Boolean> tracersSetting = new SettingValue<>("Tracers", true);
  private int cachedSensitivity;
  private final ChunkAlertRenderer chunkAlertRenderer = new ChunkAlertRenderer();
  private final ChunkLightSimulation chunkLightSimulation = new ChunkLightSimulation();
  private final ChunkLightScanner chunkLightScanner = new ChunkLightScanner();
  private final Long2IntOpenHashMap neighborhoodHeat = new Long2IntOpenHashMap();
  private final Long2IntOpenHashMap ungrownNeighborhoodCounts = new Long2IntOpenHashMap();
  private final Long2IntOpenHashMap selfHeatByChunk = new Long2IntOpenHashMap();
  private final Long2IntOpenHashMap tertiaryLong2IntOpenHashMap = new Long2IntOpenHashMap();
  private final Long2IntOpenHashMap amethystBlocksByChunk = new Long2IntOpenHashMap();
  private final Long2IntOpenHashMap heatFootprintSizes = new Long2IntOpenHashMap();
  private final Long2IntOpenHashMap lockedGroups = new Long2IntOpenHashMap();
  private final Long2BooleanOpenHashMap ungrownByChunk = new Long2BooleanOpenHashMap();
  private final Long2BooleanOpenHashMap sectionFlagsByChunk = new Long2BooleanOpenHashMap();
  private LongOpenHashSet displayedChunks = new LongOpenHashSet();
  private boolean cachedSmartCheck;
  private final LongOpenHashSet scannedChunks = new LongOpenHashSet();
  private final LongArrayFIFOQueue scanQueue = new LongArrayFIFOQueue();
  private final LongOpenHashSet queuedChunks = new LongOpenHashSet();
  private Long2IntOpenHashMap visibleChunkScores = new Long2IntOpenHashMap();
  private boolean rebuildPending = true;
  private int publishTicks;
  private ClientWorld scanWorld;
  private int cachedSimulationDistance;
  private long lastCenterChunk = Long.MIN_VALUE;
  private int rescanTicks;

  private long lastFailureLogNanos;
  private long lastScanLogNanos;
  private volatile long scanGeneration;

  private void logScannerFailure(String text, Throwable throwable) {
    long lastFailureLogNanos2 = System.nanoTime();
    if (lastFailureLogNanos2 - this.lastFailureLogNanos >= 10000000000L) {
      this.lastFailureLogNanos = lastFailureLogNanos2;
      WaterRuntime.logger.error("{} scanner failure during {}", this.getName(), text, throwable);
    }
  }

  public FutureDebugV2Module() {
    this("Future Debug V2");
  }

  protected FutureDebugV2Module(String moduleName) {
    super(moduleName, FeatureCategory.RENDER);
    if (moduleName.equals("OG Light Chunk")) {
      this.addSetting(this.lightSensitivitySetting);
    } else {
      for (SettingValue settingValue :
          new SettingValue[] {
            this.simulationDistanceSetting,
            this.simulationSensitivitySetting,
            this.smartCaculateSetting,
            this.chunkColorSetting,
            this.chunkAlphaSetting,
            this.tracersSetting
          }) {
        this.addSetting(settingValue);
      }
    }
  }

  @Override
  public void onEnable() {
    this.scanGeneration++;
    this.resetScanState();
    this.scanWorld = MinecraftClient.getInstance().world;
    this.enqueueLoadedChunks();
  }

  @Override
  public void onDisable() {
    this.scanGeneration++;
    this.resetScanState();
    this.scanWorld = null;
    this.chunkAlertRenderer.close();
  }

  private void resetScanState() {
    this.chunkAlertRenderer.clear();
    this.cachedSensitivity = this.getSensitivity();
    this.neighborhoodHeat.clear();
    this.ungrownNeighborhoodCounts.clear();
    this.selfHeatByChunk.clear();
    this.tertiaryLong2IntOpenHashMap.clear();
    this.amethystBlocksByChunk.clear();
    this.heatFootprintSizes.clear();
    this.lockedGroups.clear();
    this.ungrownByChunk.clear();
    this.sectionFlagsByChunk.clear();
    this.displayedChunks.clear();
    this.cachedSmartCheck = this.smartCheckSetting.getValue();
    this.scannedChunks.clear();
    this.lastCenterChunk = Long.MIN_VALUE;
    this.rescanTicks = 0;
    this.scanQueue.clear();
    this.queuedChunks.clear();
    this.visibleChunkScores = new Long2IntOpenHashMap();
    this.rebuildPending = true;
    this.cachedSimulationDistance = this.simulationDistanceSetting.getValue();
  }

  private ChunkPos getScanCenter() {
    if (this instanceof OriginalLightChunkModule) {
      Camera camera = StorageRenderer.getCamera();
      if (camera != null) {
        Vec3d methods = StorageRenderer.getMethods(camera);
        return new ChunkPos((int) Math.floor(methods.x / 16.0), (int) Math.floor(methods.z / 16.0));
      }
    }
    return instance.player.getChunkPos();
  }

  private void enqueueLoadedChunks() {
    LongOpenHashSet longOpenHashSet2 =
        this instanceof OriginalLightChunkModule ? this.scannedChunks : null;
    this.enqueueLoadedChunks(longOpenHashSet2);
  }

  private void enqueueLoadedChunks(LongOpenHashSet longOpenHashSet2) {
    MinecraftClient instance2 = MinecraftClient.getInstance();
    if (instance2.world != null && instance2.player != null) {
      int intValue =
          this instanceof OriginalLightChunkModule ? 8 : instance2.options.getClampedViewDistance();
      ChunkPos scanCenter = this.getScanCenter();
      for (int index = 0; index <= intValue; index++) {
        for (int index2 = -index; index2 <= index; index2++) {
          for (int index3 = -index; index3 <= index; index3++) {
            int chunkZ;
            int chunkX;
            if (Math.max(Math.abs(index2), Math.abs(index3)) == index
                && ScannerWorldChecks.isChunkLoaded(
                    instance2.world, chunkX = scanCenter.x + index2, chunkZ = scanCenter.z + index3)
                && (!this.scannedChunks.contains(ChunkPos.toLong(chunkX, chunkZ))
                    || longOpenHashSet2 != null
                        && longOpenHashSet2.contains(ChunkPos.toLong(chunkX, chunkZ)))) {
              long longValue = ChunkPos.toLong(chunkX, chunkZ);
              this.enqueueChunk(longValue);
            }
          }
        }
      }
    }
  }

  private void enqueueChunk(long pos) {
    if (this instanceof OriginalLightChunkModule && instance.player != null) {
      ChunkPos scanCenter = this.getScanCenter();
      if (Math.abs(ChunkPos.getPackedX(pos) - scanCenter.x) > 8
          || Math.abs(ChunkPos.getPackedZ(pos) - scanCenter.z) > 8) {
        return;
      }
    }
    if (this.queuedChunks.add(pos)) {
      this.scanQueue.enqueue(pos);
    }
  }

  public void handleServerPacket(ClientWorld clientWorld, Packet<?> packet) {
    if (packet instanceof ChunkDataS2CPacket
        || packet instanceof BlockUpdateS2CPacket
        || packet instanceof ChunkDeltaUpdateS2CPacket) {
      MinecraftClient instance2 = MinecraftClient.getInstance();
      long scanGeneration2 = this.scanGeneration;
      Packet packet2 = packet;
      ClientWorld clientWorld2 = clientWorld;
      instance2.execute(
          () -> {
            if (scanGeneration2 == this.scanGeneration
                && this.isEnabled()
                && clientWorld2 == instance2.world) {
              try {
                this.applyServerPacket(clientWorld2, packet2);
              } catch (Throwable failure) {
                this.logScannerFailure("packet", failure);
                this.rebuildPending = true;
              }
            }
          });
    }
  }

  private void applyServerPacket(ClientWorld scanWorld2, Packet packet) {
    if (scanWorld2 == instance.world && scanWorld2 != null) {
      if (scanWorld2 != this.scanWorld) {
        this.resetScanState();
        this.scanWorld = scanWorld2;
        this.enqueueLoadedChunks();
      }
      if (packet instanceof ChunkDataS2CPacket chunkDataS2CPacket) {
        long longValue =
            ChunkPos.toLong(chunkDataS2CPacket.getChunkX(), chunkDataS2CPacket.getChunkZ());
        this.enqueueChunk(longValue);
      } else if (packet instanceof BlockUpdateS2CPacket blockUpdateS2CPacket) {
        long longValue2 =
            ChunkPos.toLong(
                blockUpdateS2CPacket.getPos().getX() >> 4,
                blockUpdateS2CPacket.getPos().getZ() >> 4);
        this.enqueueChunk(longValue2);
      } else if (packet instanceof ChunkDeltaUpdateS2CPacket chunkDeltaUpdateS2CPacket) {
        chunkDeltaUpdateS2CPacket.visitUpdates(
            (blockPos, blockState) -> {
              long longValue3 = ChunkPos.toLong(blockPos.getX() >> 4, blockPos.getZ() >> 4);
              this.enqueueChunk(longValue3);
            });
      }
    }
  }

  @Override
  public void onPacketReceive(Packet<?> packet) {
    this.handleServerPacket(MinecraftClient.getInstance().world, packet);
  }

  @Override
  public void onTick() {
    try {
      this.tickScanner();
    } catch (Throwable failure) {
      this.logScannerFailure("tick", failure);
      this.rebuildPending = true;
      this.rescanTicks = 60;
    }
  }

  private void tickScanner() {
    MinecraftClient instance2 = MinecraftClient.getInstance();
    ClientWorld world = instance2.world;
    if (world != this.scanWorld) {
      this.resetScanState();
      this.scanWorld = world;
      this.enqueueLoadedChunks();
    }
    if (world != null) {
      long lastCenterChunk2;
      if (instance2.player != null
          && ((lastCenterChunk2 = this.getScanCenter().toLong()) != this.lastCenterChunk
              || ++this.rescanTicks >= (this instanceof OriginalLightChunkModule ? 200 : 60))) {
        this.lastCenterChunk = lastCenterChunk2;
        this.rescanTicks = 0;
        this.refreshLoaded(world);
      }
      boolean flag = this.cachedSmartCheck != this.smartCheckSetting.getValue();
      boolean flag2 = this.cachedSensitivity != this.getSensitivity();
      if (flag) {
        this.resetScanState();
        this.enqueueLoadedChunks();
      } else if (flag2 && this instanceof OriginalLightChunkModule) {
        this.resetScanState();
        this.enqueueLoadedChunks();
      }
      this.cachedSensitivity = this.getSensitivity();
      if (this.simulationDistanceSetting.getValue() != this.cachedSimulationDistance) {
        this.resetScanState();
        this.enqueueLoadedChunks();
      }
      long longValue = System.nanoTime() + 12000000L;
      int index = 0;
      boolean flag3 = false;
      while (!this.scanQueue.isEmpty()
          && index++ < (this instanceof OriginalLightChunkModule ? 1 : 96)
          && System.nanoTime() < longValue) {
        long pos = this.scanQueue.dequeueLong();
        this.queuedChunks.remove(pos);
        if (this instanceof OriginalLightChunkModule) {
          ChunkPos scanCenter = this.getScanCenter();
          if (Math.abs(ChunkPos.getPackedX(pos) - scanCenter.x) > 8
              || Math.abs(ChunkPos.getPackedZ(pos) - scanCenter.z) > 8) {
            index--;
            continue;
          }
        }
        int packedX = ChunkPos.getPackedX(pos);
        int intValue;
        if (ScannerWorldChecks.isChunkLoaded(world, packedX, intValue = ChunkPos.getPackedZ(pos))) {
          try {
            WorldChunk chunk = world.getChunk(packedX, intValue);
            this.updateChunk(pos, chunk, world);
          } catch (Throwable failure) {
            String text = "chunk " + packedX + "," + intValue;
            this.logScannerFailure(text, failure);
            this.scannedChunks.remove(pos);
            continue;
          }
          this.scannedChunks.add(pos);
          this.rebuildPending = true;
          flag3 = true;
        }
      }
      if (flag3 || this.publishTicks >= 10) {
        this.rebuildLockedGroups();
      }
      this.publishTicks++;
      if (this.rebuildPending && this.scanQueue.isEmpty() || this.publishTicks >= 40) {
        this.visibleChunkScores = this.computeVisible();
        this.displayedChunks = new LongOpenHashSet(this.visibleChunkScores.keySet());
        LongOpenHashSet longOpenHashSet2 = this.displayedChunks;
        Long2IntOpenHashMap septenaryLong2IntOpenHashMap2 = this.visibleChunkScores;
        ChunkPos chunkPos = instance2.player.getChunkPos();
        this.displayedChunks =
            limitDisplayed(longOpenHashSet2, septenaryLong2IntOpenHashMap2, chunkPos);
        this.chunkAlertRenderer.publish(world, this.displayedChunks, HudMarkers.Source.FUTURE);
        this.rebuildPending = false;
        this.publishTicks = 0;
      }
    }
  }

  private void refreshLoaded(ClientWorld clientWorld) {
    LongIterator iterator = this.lockedGroups.keySet().iterator();
    while (iterator.hasNext()) {
      long pos = iterator.nextLong();
      if (!ScannerWorldChecks.isChunkLoaded(
          clientWorld, ChunkPos.getPackedX(pos), ChunkPos.getPackedZ(pos))) {
        iterator.remove();
      }
    }
    LongIterator iterator2 = this.scannedChunks.iterator();
    while (iterator2.hasNext()) {
      long pos2 = iterator2.nextLong();
      int packedX = ChunkPos.getPackedX(pos2);
      int intValue;
      if (!ScannerWorldChecks.isChunkLoaded(
          clientWorld, packedX, intValue = ChunkPos.getPackedZ(pos2))) {
        int intValue2 = this.selfHeatByChunk.remove(pos2);
        this.tertiaryLong2IntOpenHashMap.remove(pos2);
        this.amethystBlocksByChunk.remove(pos2);
        if (intValue2 > 0) {
          int orDefault = this.heatFootprintSizes.getOrDefault(pos2, 2);
          LongConsumer longConsumer =
              longValue -> {
                Long2IntOpenHashMap long2IntOpenHashMap2 = this.neighborhoodHeat;
                subtractHeat(long2IntOpenHashMap2, longValue, intValue2);
              };
          visitHeatFootprint(packedX, intValue, orDefault, longConsumer);
        }
        this.heatFootprintSizes.remove(pos2);
        if (this.ungrownByChunk.remove(pos2)) {
          int cachedSimulationDistance2 = this.cachedSimulationDistance;
          LongConsumer longConsumer2 =
              longValue3 -> {
                Long2IntOpenHashMap primaryLong2IntOpenHashMap2 = this.ungrownNeighborhoodCounts;
                subtractHeat(primaryLong2IntOpenHashMap2, longValue3, 1);
              };
          visitSimulationNeighborhood(packedX, intValue, cachedSimulationDistance2, longConsumer2);
        }
        this.sectionFlagsByChunk.remove(pos2);
        iterator2.remove();
        this.rebuildPending = true;
      }
    }
    Object value2 = null;
    this.enqueueLoadedChunks((LongOpenHashSet) value2);
  }

  private void updateChunk(long pos, WorldChunk worldChunk, ClientWorld clientWorld) {
    FutureDebugV2Module.ChunkHeat pos2 = this.analyzeChunkHeat(worldChunk, clientWorld);
    int value2 = this.simulationDistanceSetting.getValue();
    int packedX = ChunkPos.getPackedX(pos);
    int packedZ = ChunkPos.getPackedZ(pos);
    int orDefault = this.selfHeatByChunk.getOrDefault(pos, 0);
    int orDefault2 = this.heatFootprintSizes.getOrDefault(pos, 0);
    boolean orDefault3 = this.ungrownByChunk.getOrDefault(pos, false);
    if (orDefault > 0) {
      int intValue = orDefault2 == 0 ? 2 : orDefault2;
      LongConsumer longConsumer =
          longValue -> {
            Long2IntOpenHashMap long2IntOpenHashMap2 = this.neighborhoodHeat;
            subtractHeat(long2IntOpenHashMap2, longValue, orDefault);
          };
      visitHeatFootprint(packedX, packedZ, intValue, longConsumer);
    }
    if (orDefault3) {
      LongConsumer longConsumer2 =
          longValue3 -> {
            Long2IntOpenHashMap primaryLong2IntOpenHashMap2 = this.ungrownNeighborhoodCounts;
            subtractHeat(primaryLong2IntOpenHashMap2, longValue3, 1);
          };
      visitSimulationNeighborhood(packedX, packedZ, value2, longConsumer2);
    }
    this.sectionFlagsByChunk.put(pos, canSectionArray(worldChunk));
    this.selfHeatByChunk.put(pos, pos2.selfHeat());
    this.amethystBlocksByChunk.put(pos, pos2.amethystBlocks());
    this.ungrownByChunk.put(pos, pos2.hasUngrown());
    if (pos2.hasUngrown()) {
      LongConsumer longConsumer3 =
          longValue5 -> this.ungrownNeighborhoodCounts.addTo(longValue5, 1);
      visitSimulationNeighborhood(packedX, packedZ, value2, longConsumer3);
    }
    if (pos2.selfHeat() > 0) {
      if (orDefault2 == 0) {
        orDefault2 = pos2.selfHeat() >= 55 ? 3 : 2;
        this.heatFootprintSizes.put(pos, orDefault2);
      }
      LongConsumer longConsumer4 =
          longValue6 -> this.neighborhoodHeat.addTo(longValue6, pos2.selfHeat());
      visitHeatFootprint(packedX, packedZ, orDefault2, longConsumer4);
    }
  }

  private int getSensitivity() {
    return this instanceof OriginalLightChunkModule
        ? this.lightSensitivitySetting.getValue()
        : this.simulationSensitivitySetting.getValue();
  }

  private int getAmethystThreshold() {
    return 55 - 5 * Math.max(1, Math.min(10, this.lightSensitivitySetting.getValue()));
  }

  private void rebuildLockedGroups() {
    this.lockedGroups.clear();
    if (this instanceof OriginalLightChunkModule) {
      if (instance.world != null && instance.player != null) {
        ChunkPos scanCenter = this.getScanCenter();
        int x = scanCenter.x;
        int z = scanCenter.z;
        ArrayList arrayList = new ArrayList();
        for (long longValue : this.amethystBlocksByChunk.keySet()) {
          arrayList.add(longValue);
        }
        arrayList.sort(
            Comparator.<Long>comparingInt(key -> this.amethystBlocksByChunk.get(key))
                .reversed()
                .thenComparingLong(Long::longValue));
        ArrayList arrayList2 = new ArrayList();
        for (long pos : (java.lang.Iterable<Long>) (java.lang.Iterable<?>) arrayList) {
          if (this.amethystBlocksByChunk.get(pos) >= this.getAmethystThreshold()) {
            int packedX = ChunkPos.getPackedX(pos);
            int packedZ = ChunkPos.getPackedZ(pos);
            if (Math.abs(packedX - x) <= 8
                && Math.abs(packedZ - z) <= 8
                && instance.world.getChunkManager().isChunkLoaded(packedX, packedZ)) {
              arrayList2.add(pos);
            }
          }
        }
        long MIN_VALUE = Long.MIN_VALUE;
        int intValue = -1;
        int MAX_VALUE = Integer.MAX_VALUE;
        double POSITIVE_INFINITY = Double.POSITIVE_INFINITY;
        for (int index = 0; index < arrayList2.size(); index++) {
          for (int index2 = index + 1; index2 < arrayList2.size(); index2++) {
            long pos2 = (Long) arrayList2.get(index);
            long pos3 = (Long) arrayList2.get(index2);
            int packedX2 = ChunkPos.getPackedX(pos2);
            int packedZ2 = ChunkPos.getPackedZ(pos2);
            int packedX3 = ChunkPos.getPackedX(pos3);
            int packedZ3 = ChunkPos.getPackedZ(pos3);
            int intValue2 = packedX2 - packedX3;
            int intValue3 = packedZ2 - packedZ3;
            if (Math.abs(intValue2) <= 8 && Math.abs(intValue3) <= 8) {
              long longValue2 =
                  ChunkPos.toLong(
                      Math.floorDiv(packedX2 + packedX3, 2), Math.floorDiv(packedZ2 + packedZ3, 2));
              int intValue4 =
                  Math.min(
                      this.amethystBlocksByChunk.get(pos2), this.amethystBlocksByChunk.get(pos3));
              int intValue5 = intValue2 * intValue2 + intValue3 * intValue3;
              double doubleValue =
                  Math.pow((packedX2 + packedX3) * 0.5 - x, 2.0)
                      + Math.pow((packedZ2 + packedZ3) * 0.5 - z, 2.0);
              if (doubleValue < POSITIVE_INFINITY
                  || doubleValue == POSITIVE_INFINITY
                      && (intValue4 > intValue
                          || intValue4 == intValue
                              && (intValue5 < MAX_VALUE
                                  || intValue5 == MAX_VALUE && longValue2 < MIN_VALUE))) {
                MIN_VALUE = longValue2;
                intValue = intValue4;
                MAX_VALUE = intValue5;
                POSITIVE_INFINITY = doubleValue;
              }
            }
          }
        }
        if (MIN_VALUE != Long.MIN_VALUE) {
          this.lockedGroups.put(MIN_VALUE, 5);
        }
        if (System.nanoTime() - this.lastScanLogNanos >= 10000000000L) {
          this.lastScanLogNanos = System.nanoTime();
          int intValue6 = 0;
          for (int intValue7 : this.amethystBlocksByChunk.values()) {
            intValue6 = Math.max(intValue6, intValue7);
          }
          WaterRuntime.logger.info(
              "OG scan: center={},{} scanned={} pending={} maxCandidates={} threshold={}"
                  + " eligible={} marked={}",
              x,
              z,
              this.scannedChunks.size(),
              this.scanQueue.size(),
              intValue6,
              this.getAmethystThreshold(),
              arrayList2.size(),
              MIN_VALUE != Long.MIN_VALUE);
        }
      }
    } else if (instance.world != null) {
      int intValue8 = 18 - Math.max(2, Math.min(16, this.simulationDistanceSetting.getValue()));
      Long2IntOpenHashMap long2IntOpenHashMap2 = new Long2IntOpenHashMap();
      LongOpenHashSet longOpenHashSet2 = new LongOpenHashSet();
      for (long pos4 : this.selfHeatByChunk.keySet()) {
        int packedX4 = ChunkPos.getPackedX(pos4);
        int packedZ4 = ChunkPos.getPackedZ(pos4);
        if (ScannerWorldChecks.isChunkLoaded(instance.world, packedX4, packedZ4)) {
          int incr =
              this.selfHeatByChunk.get(pos4) > 0 ? this.tertiaryLong2IntOpenHashMap.get(pos4) : 0;
          if (incr > 0) {
            LongConsumer longConsumer = longValue3 -> long2IntOpenHashMap2.addTo(longValue3, incr);
            visitSimulationNeighborhood(packedX4, packedZ4, intValue8, longConsumer);
          }
          if (this.ungrownByChunk.get(pos4)) {
            LongConsumer longConsumer2 = longOpenHashSet2::add;
            visitSimulationNeighborhood(packedX4, packedZ4, intValue8, longConsumer2);
          }
        }
      }
      for (long pos5 : long2IntOpenHashMap2.keySet()) {
        int intValue9 = long2IntOpenHashMap2.get(pos5);
        int packedX5 = ChunkPos.getPackedX(pos5);
        int packedZ5 = ChunkPos.getPackedZ(pos5);
        if (intValue9 >= this.simulationSensitivitySetting.getValue()
            && !longOpenHashSet2.contains(pos5)
            && ScannerWorldChecks.isChunkLoaded(instance.world, packedX5, packedZ5)) {
          boolean flag = true;
          if (this.smartCaculateSetting.getValue()) {
            label189:
            for (int index3 = -intValue8; index3 <= intValue8; index3++) {
              for (int index4 = -intValue8; index4 <= intValue8; index4++) {
                if (long2IntOpenHashMap2.get(ChunkPos.toLong(packedX5 + index3, packedZ5 + index4))
                    > intValue9) {
                  flag = false;
                  break label189;
                }
              }
            }
          }
          if (flag) {
            int index5 = 0;
            for (int index6 = -1; index6 <= 1; index6++) {
              for (int index7 = -1; index7 <= 1; index7++) {
                if ((index6 != 0 || index7 != 0)
                    && this.scannedChunks.contains(
                        ChunkPos.toLong(packedX5 + index6, packedZ5 + index7))) {
                  index5++;
                }
              }
            }
            if (index5 >= 3) {
              this.lockedGroups.put(pos5, 1);
            }
          }
        }
      }
    }
  }

  private static void visitHeatFootprint(
      int intValue, int intValue2, int intValue3, LongConsumer longConsumer) {
    int intValue4 = -(intValue3 / 2);
    for (int index = 0; index < intValue3; index++) {
      for (int index2 = 0; index2 < intValue3; index2++) {
        longConsumer.accept(
            ChunkPos.toLong(intValue + intValue4 + index, intValue2 + intValue4 + index2));
      }
    }
  }

  private static void visitSimulationNeighborhood(
      int intValue, int intValue2, int intValue3, LongConsumer longConsumer) {
    for (int index = -intValue3; index <= intValue3; index++) {
      for (int index2 = -intValue3; index2 <= intValue3; index2++) {
        longConsumer.accept(ChunkPos.toLong(intValue + index, intValue2 + index2));
      }
    }
  }

  private static void subtractHeat(
      Long2IntOpenHashMap long2IntOpenHashMap2, long longValue, int intValue) {
    int v = long2IntOpenHashMap2.get(longValue) - intValue;
    if (v > 0) {
      long2IntOpenHashMap2.put(longValue, v);
    } else {
      long2IntOpenHashMap2.remove(longValue);
    }
  }

  private static boolean canSectionArray(WorldChunk worldChunk) {
    ChunkSection[] sectionArray = worldChunk.getSectionArray();
    int bottomSectionCoord = worldChunk.getBottomSectionCoord();
    for (int index = 0; index < sectionArray.length; index++) {
      ChunkSection chunkSection = sectionArray[index];
      int intValue;
      if (chunkSection != null
          && !chunkSection.isEmpty()
          && (intValue = bottomSectionCoord + index << 4) + 15 >= -16
          && intValue <= 30) {
        if (intValue >= -16 && intValue + 15 <= 30) {
          return true;
        }
        for (int index2 = 0; index2 < 16; index2++) {
          int intValue2 = intValue + index2;
          if (intValue2 >= -16 && intValue2 <= 30) {
            for (int index3 = 0; index3 < 16; index3++) {
              for (int index4 = 0; index4 < 16; index4++) {
                if (!chunkSection.getBlockState(index3, index2, index4).isAir()) {
                  return true;
                }
              }
            }
          }
        }
      }
    }
    return false;
  }

  private FutureDebugV2Module.ChunkHeat analyzeChunkHeat(
      WorldChunk worldChunk, ClientWorld clientWorld) {
    if (this instanceof OriginalLightChunkModule) {
      int luminance = this.chunkLightSimulation.getLuminance(clientWorld, worldChunk);
      this.chunkLightScanner.canLightingProvider(clientWorld, worldChunk);
      int amethystBlocks2 = Math.max(luminance, 1);
      return new FutureDebugV2Module.ChunkHeat(
          amethystBlocks2 >= this.getAmethystThreshold() ? 100 : 0, false, amethystBlocks2);
    }
    ChunkLightSimulation.LightCluster sectionArray =
        this.chunkLightSimulation.getSectionArray(clientWorld, worldChunk);
    this.tertiaryLong2IntOpenHashMap.put(worldChunk.getPos().toLong(), sectionArray.cells());
    if (sectionArray.cells() == 0) {
      return new FutureDebugV2Module.ChunkHeat(0, false, sectionArray.amethystBlocks());
    }
    int selfHeat2 =
        Math.min(
            100,
            Math.max(
                4,
                (int)
                    Math.round(
                        sectionArray.cells() * (5.0 + sectionArray.compactness())
                            + Math.sqrt(sectionArray.amethystBlocks()) * 2.5)));
    if (!this.smartCheckSetting.getValue()) {
      return new FutureDebugV2Module.ChunkHeat(selfHeat2, false, sectionArray.amethystBlocks());
    }
    int intValue =
        Math.min(
            45,
            sectionArray.storageBlocks() * 18
                + sectionArray.utilityBlocks() * 7
                + sectionArray.artificialLights() * 3);
    int selfHeat3 =
        Math.min(
            100,
            (int)
                Math.round(
                    selfHeat2 * 0.62
                        + intValue
                        + Math.min(12.0, Math.sqrt(sectionArray.amethystBlocks()) * 1.2)
                        + sectionArray.compactness() * 8.0));
    return new FutureDebugV2Module.ChunkHeat(selfHeat3, false, sectionArray.amethystBlocks());
  }

  private Long2IntOpenHashMap computeVisible() {
    Long2IntOpenHashMap long2IntOpenHashMap2 = new Long2IntOpenHashMap();
    for (Entry entry : this.lockedGroups.long2IntEntrySet()) {
      long longKey = entry.getLongKey();
      int intValue = entry.getIntValue();
      int packedX = ChunkPos.getPackedX(longKey);
      int packedZ = ChunkPos.getPackedZ(longKey);
      LongConsumer longConsumer = longValue -> long2IntOpenHashMap2.put(longValue, 100 + intValue);
      visitHeatFootprint(packedX, packedZ, intValue, longConsumer);
    }
    return long2IntOpenHashMap2;
  }

  private static LongOpenHashSet limitDisplayed(
      LongOpenHashSet longOpenHashSet2,
      Long2IntOpenHashMap long2IntOpenHashMap2,
      ChunkPos chunkPos) {
    if (longOpenHashSet2.size() <= 64) {
      return longOpenHashSet2;
    }
    ArrayList arrayList = new ArrayList(longOpenHashSet2.size());
    LongIterator iterator = longOpenHashSet2.iterator();
    while (iterator.hasNext()) {
      long longValue = iterator.next();
      arrayList.add(longValue);
    }
    arrayList.sort(
        Comparator.<Long>comparingInt(
                longValue2 -> long2IntOpenHashMap2.getOrDefault(longValue2.longValue(), 0))
            .reversed()
            .thenComparingInt(
                pos ->
                    Math.max(
                        Math.abs(ChunkPos.getPackedX(pos) - chunkPos.x),
                        Math.abs(ChunkPos.getPackedZ(pos) - chunkPos.z)))
            .thenComparingLong(Long::longValue));
    LongOpenHashSet longOpenHashSet3 = new LongOpenHashSet(64);
    for (int index = 0; index < 64; index++) {
      longOpenHashSet3.add((Long) arrayList.get(index));
    }
    return longOpenHashSet3;
  }

  @Override
  public void onRender(MatrixStack matrixStack, float floatValue) {
    try {
      this.renderScanner(matrixStack);
    } catch (Throwable failure) {
      this.logScannerFailure("render", failure);
      this.chunkAlertRenderer.clear();
      this.rebuildPending = true;
    }
  }

  private void renderScanner(MatrixStack matrixStack) {
    if (this instanceof OriginalLightChunkModule) {
      this.getScanCenter(matrixStack);
    } else if (instance.world != null && !this.lockedGroups.isEmpty()) {
      Camera camera = StorageRenderer.getCamera();
      if (camera != null) {
        Vec3d methods = StorageRenderer.getMethods(camera);
        Color color =
            new Color(255, 0, 0, Math.max(0, Math.min(255, this.chunkAlphaSetting.getValue())));
        StorageRenderer.RenderContext renderContext =
            StorageRenderer.computeRenderContext(matrixStack);
        TreeMap treeMap = new TreeMap();
        for (long pos : this.lockedGroups.keySet()) {
          int packedX = ChunkPos.getPackedX(pos);
          int packedZ = ChunkPos.getPackedZ(pos);
          if (ScannerWorldChecks.isChunkLoaded(instance.world, packedX, packedZ)) {
            ((java.util.TreeSet) treeMap.computeIfAbsent(packedZ, value2 -> new TreeSet<>()))
                .add(packedX);
          }
        }
        ArrayList arrayList = new ArrayList();
        for (java.util.Map.Entry entry :
            (java.lang.Iterable<java.util.Map.Entry>) (java.lang.Iterable<?>) treeMap.entrySet()) {
          int MIN_VALUE = Integer.MIN_VALUE;
          int MIN_VALUE2 = Integer.MIN_VALUE;
          for (int intValue :
              (java.lang.Iterable<Integer>) (java.lang.Iterable<?>) ((TreeSet) entry.getValue())) {
            if (MIN_VALUE == Integer.MIN_VALUE) {
              MIN_VALUE = intValue;
              MIN_VALUE2 = intValue + 1;
            } else if (intValue == MIN_VALUE2) {
              MIN_VALUE2++;
            } else {
              int minZ2 = (Integer) entry.getKey();
              set(arrayList, MIN_VALUE, MIN_VALUE2, minZ2);
              MIN_VALUE = intValue;
              MIN_VALUE2 = intValue + 1;
            }
          }
          if (MIN_VALUE != Integer.MIN_VALUE) {
            int minZ3 = (Integer) entry.getKey();
            set(arrayList, MIN_VALUE, MIN_VALUE2, minZ3);
          }
        }
        for (FutureDebugV2Module.ChunkRegion chunkRegion :
            (java.lang.Iterable<FutureDebugV2Module.ChunkRegion>)
                (java.lang.Iterable<?>) arrayList) {
          renderContext.addFilledBox(
              chunkRegion.minX * 16.0 - methods.x,
              63.0 - methods.y,
              chunkRegion.minZ * 16.0 - methods.z,
              chunkRegion.maxX * 16.0 - methods.x,
              63.1 - methods.y,
              chunkRegion.maxZ * 16.0 - methods.z,
              color);
        }
        renderContext.getPositionMatrix();
      }
    }
  }

  private static void set(ArrayList arrayList, int minX2, int maxX2, int minZ2) {
    for (int index = arrayList.size() - 1; index >= 0; index--) {
      FutureDebugV2Module.ChunkRegion chunkRegion =
          (FutureDebugV2Module.ChunkRegion) arrayList.get(index);
      if (chunkRegion.minX == minX2 && chunkRegion.maxX == maxX2 && chunkRegion.maxZ == minZ2) {
        arrayList.set(
            index, new FutureDebugV2Module.ChunkRegion(minX2, chunkRegion.minZ, maxX2, minZ2 + 1));
        return;
      }
    }
    arrayList.add(new FutureDebugV2Module.ChunkRegion(minX2, minZ2, maxX2, minZ2 + 1));
  }

  private void getScanCenter(MatrixStack matrixStack) {
    if (instance.world != null && instance.player != null) {
      Camera camera = StorageRenderer.getCamera();
      if (camera != null) {
        Vec3d methods = StorageRenderer.getMethods(camera);
        StorageRenderer.RenderContext renderContext =
            StorageRenderer.computeRenderContext(matrixStack);
        int index = 0;
        for (Entry entry : this.lockedGroups.long2IntEntrySet()) {
          long longKey = entry.getLongKey();
          int packedX = ChunkPos.getPackedX(longKey);
          int packedZ = ChunkPos.getPackedZ(longKey);
          if (instance.world.getChunkManager().isChunkLoaded(packedX, packedZ)) {
            if (++index > 16) {
              break;
            }
            int intValue = Math.max(1, entry.getIntValue());
            int intValue2 = intValue * 16;
            int intValue3 = (packedX - intValue / 2) * 16;
            int intValue4 = (packedZ - intValue / 2) * 16;
            for (int index2 = 0; index2 < intValue2; index2++) {
              for (int index3 = 0; index3 < intValue2; index3++) {
                int intValue5 = intValue3 + index2;
                int intValue6 = intValue4 + index3;
                float floatValue =
                    Math.min(
                            Math.min(index2, intValue2 - 1 - index2),
                            Math.min(index3, intValue2 - 1 - index3))
                        / Math.max(1.0F, (intValue2 - 1) / 2.0F);
                int intValue7 = Math.round(10.0F + 245.0F * (float) Math.pow(floatValue, 0.85));
                Color color = new Color(intValue7, intValue7, 51, 76);
                renderContext.addFilledBox(
                    intValue5 - methods.x,
                    -30.0 - methods.y,
                    intValue6 - methods.z,
                    intValue5 + 1 - methods.x,
                    -22.0 - methods.y,
                    intValue6 + 1 - methods.z,
                    color);
              }
            }
          }
        }
        renderContext.getPositionMatrix();
      }
    }
  }

  private record ChunkHeat(int selfHeat, boolean hasUngrown, int amethystBlocks) {}

  private record ChunkRegion(int minX, int minZ, int maxX, int maxZ) {
    boolean touches(FutureDebugV2Module.ChunkRegion chunkRegion) {
      int intValue = Math.min(this.maxX, chunkRegion.maxX) - Math.max(this.minX, chunkRegion.minX);
      int intValue2 = Math.min(this.maxZ, chunkRegion.maxZ) - Math.max(this.minZ, chunkRegion.minZ);
      return intValue >= 0 && intValue2 >= 0 && (intValue > 0 || intValue2 > 0);
    }

    FutureDebugV2Module.ChunkRegion merge(FutureDebugV2Module.ChunkRegion chunkRegion) {
      return new FutureDebugV2Module.ChunkRegion(
          Math.min(this.minX, chunkRegion.minX),
          Math.min(this.minZ, chunkRegion.minZ),
          Math.max(this.maxX, chunkRegion.maxX),
          Math.max(this.maxZ, chunkRegion.maxZ));
    }
  }
}
