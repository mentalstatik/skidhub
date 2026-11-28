package water.client.module.features;

import dev.wateroffline.OfflineSupport;
import it.unimi.dsi.fastutil.longs.LongOpenHashSet;
import java.awt.Color;
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.client.network.ClientPlayNetworkHandler;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.state.property.Properties;
import net.minecraft.util.math.BlockPos.Mutable;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.Heightmap.Type;
import net.minecraft.world.chunk.ChunkSection;
import net.minecraft.world.chunk.WorldChunk;
import water.client.internal.ByteChunkConfidence;
import water.client.internal.ChunkAlertRenderer;
import water.client.internal.ChunkPatchDetector;
import water.client.internal.ChunkScoreFlags;
import water.client.internal.NativeChunkScanner;
import water.client.internal.RemoteScanBridge;
import water.client.internal.SettingValue;
import water.client.internal.StorageChunkScore;
import water.client.module.FeatureCategory;
import water.client.module.FeatureModule;

public final class ByteChunkBetaModule extends FeatureModule {
  private final SettingValue<Integer> sensitivitySetting =
      new SettingValue<>("Sensitivity", 15, 1, 30);
  private final SettingValue<Boolean> autoSmartSetting = new SettingValue<>("Auto Smart", true);
  private final SettingValue<Integer> rangeSetting = new SettingValue<>("Range", 10, 2, 16);
  private final SettingValue<Integer> holeDistanceSetting =
      new SettingValue<>("Hole distance", 1, 0, 3);
  private final SettingValue<Color> gridColorSetting =
      new SettingValue<>("Grid Color", new Color(255, 255, 0));
  private final SettingValue<Boolean> tracersSetting = new SettingValue<>("Tracers", true);
  private final SettingValue<Integer> alphaSetting = new SettingValue<>("Alpha", 80, 0, 255);
  private final SettingValue<Integer> lineAlphaSetting =
      new SettingValue<>("Line Alpha", 255, 0, 255);
  private final SettingValue<Integer> maxAreaChunksSetting =
      new SettingValue<>("Max area chunks", 6, 1, 12);
  private final ChunkAlertRenderer chunkAlertRenderer = new ChunkAlertRenderer();
  private final Map<Long, ByteChunkBetaModule.ChunkFeatures> chunkFeaturessByLong = new HashMap<>();
  private final ArrayDeque<Long> longValues = new ArrayDeque<>();
  private final LongOpenHashSet longOpenHashSet = new LongOpenHashSet();
  private ClientWorld clientWorld;
  private WorldChunk worldChunk;
  private int count;
  private int kelp;
  private int mature;
  private int sea;
  private int grass;
  private int primaryCount;
  private int secondaryCount;
  private final int[] countArray = new int[768];
  private boolean enabled;
  private long timestamp = Long.MIN_VALUE;
  private long pos = Long.MIN_VALUE;
  private long posTimestamp = Long.MIN_VALUE;
  private double distance;
  private double primaryDistance;
  private int tertiaryCount;
  private int quaternaryCount = -1;
  private int quinaryCount = -1;
  private int senaryCount = -1;
  private int septenaryCount = -1;
  private boolean primaryEnabled;
  private boolean secondaryEnabled;
  private final WorldChunk[] worldChunkArray = new WorldChunk[9];

  public ByteChunkBetaModule() {
    super("Byte Chunk Beta", FeatureCategory.RENDER);
    this.addSetting(this.autoSmartSetting);
    this.addSetting(this.sensitivitySetting);
    this.addSetting(this.rangeSetting);
    this.addSetting(this.holeDistanceSetting);
    this.addSetting(this.gridColorSetting);
    this.addSetting(this.alphaSetting);
    this.addSetting(this.lineAlphaSetting);
    this.addSetting(this.maxAreaChunksSetting);
    this.addSetting(this.tracersSetting);
  }

  @Override
  public void onEnable() {
    OfflineSupport.notifyUnavailable(this.getName());
  }

  @Override
  public void onDisable() {
    this.clear();
    this.chunkAlertRenderer.close();
  }

  private void clear() {
    this.chunkFeaturessByLong.clear();
    this.longValues.clear();
    this.longOpenHashSet.clear();
    this.worldChunk = null;
    this.clientWorld = instance.world;
    this.timestamp = Long.MIN_VALUE;
    this.pos = Long.MIN_VALUE;
    this.posTimestamp = Long.MIN_VALUE;
    this.distance = this.primaryDistance = 0.0;
    this.primaryCount = 0;
    this.quaternaryCount = this.quinaryCount = this.senaryCount = this.septenaryCount = -1;
    this.primaryEnabled = !this.autoSmartSetting.getValue();
    this.secondaryEnabled = false;
    this.secondaryCount = 0;
    this.chunkAlertRenderer.clear();
  }

  @Override
  public void onTick() {
    if (this.clientWorld != instance.world) {
      this.clear();
    }
    if (this.clientWorld != null && instance.player != null) {
      long pos2 = instance.player.getChunkPos().toLong();
      if (this.secondaryEnabled && this.posTimestamp != Long.MIN_VALUE) {
        int intValue =
            Math.max(
                Math.abs(ChunkPos.getPackedX(pos2) - ChunkPos.getPackedX(this.posTimestamp)),
                Math.abs(ChunkPos.getPackedZ(pos2) - ChunkPos.getPackedZ(this.posTimestamp)));
        if (intValue >= Math.max(4, this.rangeSetting.getValue() / 2)) {
          this.chunkFeaturessByLong.clear();
          this.longValues.clear();
          this.worldChunk = null;
          this.secondaryEnabled = false;
          this.secondaryCount = 0;
          this.timestamp = Long.MIN_VALUE;
          this.pos = Long.MIN_VALUE;
          this.getRotationVec(pos2);
          this.primaryCount = 0;
        }
      }
      if (this.pos != Long.MIN_VALUE && pos2 != this.pos) {
        double doubleValue = ChunkPos.getPackedX(pos2) - ChunkPos.getPackedX(this.pos);
        double doubleValue2 = ChunkPos.getPackedZ(pos2) - ChunkPos.getPackedZ(this.pos);
        double doubleValue3 = Math.hypot(doubleValue, doubleValue2);
        if (doubleValue3 > 0.0) {
          this.distance = doubleValue / doubleValue3;
          this.primaryDistance = doubleValue2 / doubleValue3;
        }
      }
      boolean flag = pos2 != this.timestamp || this.tertiaryCount != this.rangeSetting.getValue();
      boolean flag2 = this.primaryEnabled != this.autoSmartSetting.getValue();
      boolean flag3 =
          !this.autoSmartSetting.getValue()
              && this.quaternaryCount != this.sensitivitySetting.getValue();
      if (flag2
          || flag3
          || this.quinaryCount != this.rangeSetting.getValue()
          || this.senaryCount != this.holeDistanceSetting.getValue()
          || this.septenaryCount != this.maxAreaChunksSetting.getValue()) {
        this.secondaryEnabled = false;
        this.longOpenHashSet.clear();
        this.primaryEnabled = this.autoSmartSetting.getValue();
        this.quaternaryCount = this.sensitivitySetting.getValue();
        this.quinaryCount = this.rangeSetting.getValue();
        this.senaryCount = this.holeDistanceSetting.getValue();
        this.septenaryCount = this.maxAreaChunksSetting.getValue();
        if (this.worldChunk == null && this.longValues.isEmpty()) {
          this.select();
        }
      }
      if (!this.secondaryEnabled) {
        if (flag || ++this.primaryCount >= 200) {
          if (this.pos == Long.MIN_VALUE) {
            this.getRotationVec(pos2);
          }
          this.timestamp = pos2;
          this.tertiaryCount = this.rangeSetting.getValue();
          this.primaryCount = 0;
          this.refill();
        }
        if (ChunkScoreFlags.canCountArray(0)) {
          long longValue = System.nanoTime() + 1000000L;
          boolean flag4 = false;
          int index = 0;
          while (System.nanoTime() < longValue
              && index < 2
              && (this.worldChunk != null || !this.longValues.isEmpty())) {
            if (this.worldChunk == null && !this.longValues.isEmpty()) {
              long pos3 = this.longValues.removeFirst();
              this.worldChunk =
                  this.clientWorld
                      .getChunkManager()
                      .getWorldChunk(ChunkPos.getPackedX(pos3), ChunkPos.getPackedZ(pos3));
              this.count = this.kelp = this.mature = this.sea = this.grass = 0;
              Arrays.fill(this.countArray, 0);
              this.enabled = false;
              if (this.worldChunk != null) {
                for (int index2 = -1; index2 <= 1; index2++) {
                  for (int index3 = -1; index3 <= 1; index3++) {
                    this.worldChunkArray[(index2 + 1) * 3 + index3 + 1] =
                        this.clientWorld
                            .getChunkManager()
                            .getWorldChunk(
                                this.worldChunk.getPos().x + index2,
                                this.worldChunk.getPos().z + index3);
                  }
                }
              }
            }
            if (this.worldChunk != null) {
              ChunkPos pos4 = this.worldChunk.getPos();
              if (this.clientWorld.getChunkManager().getWorldChunk(pos4.x, pos4.z)
                  != this.worldChunk) {
                this.worldChunk = null;
                return;
              }
              ChunkSection[] sectionArray = this.worldChunk.getSectionArray();
              if (this.count < sectionArray.length) {
                while (this.count < sectionArray.length && System.nanoTime() < longValue) {
                  ChunkSection chunkSection = sectionArray[this.count++];
                  if (!chunkSection.isEmpty() && chunkSection.hasAny(ByteChunkBetaModule::isOf)) {
                    for (int index4 = 0; index4 < 16; index4++) {
                      for (int index5 = 0; index5 < 16; index5++) {
                        for (int index6 = 0; index6 < 16; index6++) {
                          BlockState blockState =
                              chunkSection.getBlockState(index4, index5, index6);
                          if (blockState.isOf(Blocks.KELP)) {
                            this.kelp++;
                            if (blockState.get(Properties.AGE_25) >= 23) {
                              this.mature++;
                            }
                          } else if (blockState.isOf(Blocks.SEAGRASS)
                              || blockState.isOf(Blocks.TALL_SEAGRASS)) {
                            this.sea++;
                          } else if (blockState.isOf(Blocks.SHORT_GRASS)
                              || blockState.isOf(Blocks.TALL_GRASS)) {
                            this.grass++;
                          }
                        }
                      }
                    }
                  }
                }
              }
              if (this.count >= sectionArray.length) {
                try {
                  ClientPlayNetworkHandler networkHandler = instance.getNetworkHandler();
                  String text = networkHandler == null ? null : networkHandler.getBrand();
                  if (text != null && text.contains("DonutFolia")) {
                  } else {
                  }
                  int activity2;
                  Map map;
                  Long longValue2;
                  ByteChunkBetaModule.ChunkFeatures chunkFeatures;
                  int future2;
                  boolean ungrown2;
                  boolean hole2;
                  label155:
                  {
                    long[] timestampArrayForNativeChunkScanner =
                        NativeChunkScanner.getTimestampArrayForNativeChunkScanner();
                    activity2 = StorageChunkScore.getBlockEntities(this.worldChunk);
                    map = this.chunkFeaturessByLong;
                    longValue2 = pos4.toLong();
                    future2 = (int) timestampArrayForNativeChunkScanner[0];
                    ungrown2 = timestampArrayForNativeChunkScanner[1] != 0L;
                    if (!this.enabled) {
                      WorldChunk worldChunk2 = this.worldChunk;
                      if (!this.canSampleHeightmap(worldChunk2)) {
                        hole2 = false;
                        break label155;
                      }
                    }
                    hole2 = true;
                  }
                  chunkFeatures =
                      new ByteChunkBetaModule.ChunkFeatures(
                          this.kelp,
                          this.mature,
                          this.sea,
                          this.grass,
                          future2,
                          activity2,
                          ungrown2,
                          hole2);
                  map.put(longValue2, chunkFeatures);
                  this.worldChunk = null;
                  flag4 = true;
                  index++;
                  this.secondaryCount++;
                } catch (RemoteScanBridge.ScanUnavailableException failure) {
                  this.longValues.addLast(pos4.toLong());
                  this.worldChunk = null;
                  index++;
                }
              }
            }
          }
          if (flag4
              && this.worldChunk == null
              && !this.secondaryEnabled
              && this.chunkFeaturessByLong.size() >= 12
              && (this.longValues.isEmpty() || this.secondaryCount >= 12)) {
            this.secondaryCount = 0;
            this.select();
          }
        }
      }
    }
  }

  private boolean canSet(Mutable mutable, int x, int y, int z) {
    WorldChunk pos2 = this.getPos(x, z);
    return pos2 != null && pos2.getBlockState(mutable.set(x, y, z)).isOpaqueFullCube();
  }

  private WorldChunk getPos(int intValue, int intValue2) {
    int intValue3 = (intValue >> 4) - this.worldChunk.getPos().x;
    int intValue4 = (intValue2 >> 4) - this.worldChunk.getPos().z;
    return Math.abs(intValue3) <= 1 && Math.abs(intValue4) <= 1
        ? this.worldChunkArray[(intValue3 + 1) * 3 + intValue4 + 1]
        : null;
  }

  private static boolean isOf(BlockState blockState) {
    return blockState.isOf(Blocks.KELP)
        || blockState.isOf(Blocks.SEAGRASS)
        || blockState.isOf(Blocks.TALL_SEAGRASS)
        || blockState.isOf(Blocks.SHORT_GRASS)
        || blockState.isOf(Blocks.TALL_GRASS);
  }

  private boolean canSet(Mutable mutable, int x, int y, int z, int intValue, int intValue2) {
    int intValue3 = x - 1;
    int x2 = intValue3;
    if (this.canSet(mutable, x2, y, z)) {
      intValue3 = x + intValue;
      int x3 = intValue3;
      if (this.canSet(mutable, x3, y, z)) {
        if (this.canSet(mutable, x, y, (z - 1))) {
          if (this.canSet(mutable, x, y, (z + intValue2))) {
            for (int index = 0; index < intValue; index++) {
              for (int index2 = 0; index2 < intValue2; index2++) {
                int intValue4 = x + index;
                int intValue5 = z + index2;
                WorldChunk pos2 = this.getPos(intValue4, intValue5);
                if (pos2 == null
                    || !pos2.getBlockState(mutable.set(x + index, y, z + index2)).isAir()) {
                  return false;
                }
              }
            }
            int index3 = 0;
            while (true) {
              if (index3 >= intValue) {
                index3 = 0;
                while (true) {
                  if (index3 >= intValue2) {
                    return true;
                  }
                  intValue3 = x - 1;
                  int z2 = z + index3;
                  int x4 = intValue3;
                  if (!this.canSet(mutable, x4, y, z2)) {
                    break;
                  }
                  intValue3 = x + intValue;
                  int z3 = z + index3;
                  int x5 = intValue3;
                  if (!this.canSet(mutable, x5, y, z3)) {
                    break;
                  }
                  index3++;
                }
                return false;
              }
              intValue3 = x + index3;
              int x6 = intValue3;
              if (!this.canSet(mutable, x6, y, (z - 1))) {
                break;
              }
              intValue3 = x + index3;
              int x7 = intValue3;
              if (!this.canSet(mutable, x7, y, (z + intValue2))) {
                break;
              }
              index3++;
            }
            return false;
          }
        }
      }
    }
    return false;
  }

  private void refill() {
    ChunkPos chunkPos = instance.player.getChunkPos();
    int value = this.rangeSetting.getValue();
    var set = this.chunkFeaturessByLong.keySet();
    set.removeIf(
        longValue ->
            Math.abs(ChunkPos.getPackedX(longValue) - chunkPos.x) > value
                || Math.abs(ChunkPos.getPackedZ(longValue) - chunkPos.z) > value
                || this.clientWorld
                        .getChunkManager()
                        .getWorldChunk(
                            ChunkPos.getPackedX(longValue), ChunkPos.getPackedZ(longValue))
                    == null);
    this.longValues.removeIf(
        pos2 ->
            Math.abs(ChunkPos.getPackedX(pos2) - chunkPos.x) > value
                || Math.abs(ChunkPos.getPackedZ(pos2) - chunkPos.z) > value
                || this.clientWorld
                        .getChunkManager()
                        .getWorldChunk(ChunkPos.getPackedX(pos2), ChunkPos.getPackedZ(pos2))
                    == null);
    var hashSet = new HashSet<>(this.longValues);
    for (int index = 0; index <= value; index++) {
      for (int index2 = -index; index2 <= index; index2++) {
        for (int index3 = -index; index3 <= index; index3++) {
          if (Math.max(Math.abs(index2), Math.abs(index3)) == index) {
            long longValue2 = ChunkPos.toLong(chunkPos.x + index2, chunkPos.z + index3);
            if (!this.chunkFeaturessByLong.containsKey(longValue2)
                && this.clientWorld
                        .getChunkManager()
                        .getWorldChunk(chunkPos.x + index2, chunkPos.z + index3)
                    != null
                && hashSet.add(longValue2)
                && (this.worldChunk == null || this.worldChunk.getPos().toLong() != longValue2)) {
              this.longValues.addLast(longValue2);
            }
          }
        }
      }
    }
    if (!this.secondaryEnabled && this.worldChunk == null && this.longValues.isEmpty()) {
      this.select();
    }
  }

  private void select() {
    HashMap<Long, Double> hashMap = new HashMap<>();
    HashSet<Long> hashSet = new HashSet<>();
    int intValue =
        this.autoSmartSetting.getValue()
            ? Math.min(
                58, 22 + (int) Math.round(this.sensitivitySetting.getValue().intValue() * 1.1))
            : Math.min(
                62, 18 + (int) Math.round(this.sensitivitySetting.getValue().intValue() * 1.25));
    for (Entry entry : this.chunkFeaturessByLong.entrySet()) {
      long pos2 = (Long) entry.getKey();
      ByteChunkBetaModule.ChunkFeatures chunkFeatures =
          (ByteChunkBetaModule.ChunkFeatures) entry.getValue();
      int packedX = ChunkPos.getPackedX(pos2);
      int packedZ = ChunkPos.getPackedZ(pos2);
      int packedX2 = ChunkPos.getPackedX(this.pos);
      int packedZ2 = ChunkPos.getPackedZ(this.pos);
      if (this.pos == Long.MIN_VALUE
          || Math.max(Math.abs((packedX - packedX2)), Math.abs((packedZ - packedZ2))) > 1) {
        double doubleValue =
            (packedX - packedX2) * this.distance + (packedZ - packedZ2) * this.primaryDistance;
        if (!(doubleValue < 0.0)
            && this.clientWorld.getChunkManager().getWorldChunk(packedX, packedZ) != null) {
          ByteChunkBetaModule.ChunkFeatures chunkFeatures2 = this.chunkFeaturessByLong.get(pos2);
          boolean flag =
              this.holeDistanceSetting.getValue() > 0
                  && chunkFeatures2 != null
                  && chunkFeatures2.hole();
          if (!flag) {
            double doubleValue2 = 0.0;
            int index = 0;
            int index2 = 0;
            double[] doubleValues = new double[24];
            for (int index3 = -2; index3 <= 2; index3++) {
              for (int index4 = -2; index4 <= 2; index4++) {
                if (index3 != 0 || index4 != 0) {
                  ByteChunkBetaModule.ChunkFeatures chunkFeatures3 =
                      this.chunkFeaturessByLong.get(
                          ChunkPos.toLong(packedX + index3, packedZ + index4));
                  if (chunkFeatures3 != null
                      && this.clientWorld
                              .getChunkManager()
                              .getWorldChunk(packedX + index3, packedZ + index4)
                          != null) {
                    doubleValues[index++] = chunkFeatures3.vegetation();
                    if (!chunkFeatures3.hole() && chunkFeatures3.future() > 0) {
                      index2++;
                      doubleValue2 +=
                          Math.min(8, chunkFeatures3.future())
                              * (chunkFeatures3.ungrown() ? 0.5 : 1.0)
                              / (1.0 + Math.abs(index3) + Math.abs(index4));
                    }
                  }
                }
              }
            }
            Arrays.sort(doubleValues, 0, index);
            double doubleValue3 = index == 0 ? 0.0 : doubleValues[(index - 1) * 3 / 4];
            double doubleValue4 = chunkFeatures.vegetation();
            int intValue2 = chunkFeatures.future();
            boolean flag2 = chunkFeatures.ungrown();
            double distance2 =
                ByteChunkConfidence.computeDistance(
                    doubleValue4, doubleValue3, intValue2, flag2, doubleValue2, index2, index);
            if (chunkFeatures.activity() > 0) {
              int index5 = 0;
              for (int index6 = -2; index6 <= 2; index6++) {
                for (int index7 = -2; index7 <= 2; index7++) {
                  ByteChunkBetaModule.ChunkFeatures chunkFeatures4 =
                      this.chunkFeaturessByLong.get(
                          ChunkPos.toLong(packedX + index6, packedZ + index7));
                  if (chunkFeatures4 != null && chunkFeatures4.activity() >= 4) {
                    index5++;
                  }
                }
              }
              if (chunkFeatures.activity() >= 8 || index5 >= 2) {
                distance2 =
                    Math.max(
                        distance2,
                        Math.min(92.0, 26.0 + chunkFeatures.activity() * 2.6 + index5 * 4));
              }
            }
            double doubleValue5 = Math.max(0.0, chunkFeatures.vegetation() - doubleValue3);
            boolean flag3 =
                index >= 4
                    && chunkFeatures.kelp() >= 8
                    && chunkFeatures.mature() * 2 >= chunkFeatures.kelp()
                    && doubleValue5 >= 1.0;
            if (flag3) {
              distance2 =
                  Math.max(
                      distance2,
                      Math.min(
                          72.0,
                          24.0
                              + doubleValue5 * 5.0
                              + Math.min(24.0, chunkFeatures.mature() * 0.8)));
            }
            boolean flag4 =
                flag3
                    || chunkFeatures.activity() >= 8
                    || chunkFeatures.future() >= 2
                    || index2 >= 2 && doubleValue2 >= 1.5
                    || chunkFeatures.future() >= 1 && doubleValue5 >= 1.0 && index2 >= 1;
            if (distance2 >= 18.0 && flag4) {
              double doubleValue6 =
                  Math.min(18.0, doubleValue2 * 2.2)
                      + Math.min(12.0, index2 * 3.0)
                      + Math.min(8.0, doubleValue5 * 2.0);
              hashMap.put(pos2, distance2 + doubleValue6 + Math.min(6.0, doubleValue * 0.35));
              if (distance2 >= intValue) {
                hashSet.add(pos2);
              }
            }
          }
        }
      }
    }
    if (this.autoSmartSetting.getValue() && !this.longOpenHashSet.isEmpty()) {
      Set<Long> set = hashMap.keySet();
      set.removeIf(this::canPackedX);
      hashSet.removeIf(this::canPackedX);
    }
    if (this.autoSmartSetting.getValue() && this.sensitivitySetting.getValue() > 3) {
      hashSet.removeIf(
          longValue -> {
            ByteChunkBetaModule.ChunkFeatures chunkFeatures5 =
                this.chunkFeaturessByLong.get(longValue);
            if (chunkFeatures5 == null
                || chunkFeatures5.future() < 4 && !(hashMap.getOrDefault(longValue, 0.0) >= 62.0)) {
              int packedX3 = ChunkPos.getPackedX(longValue);
              int packedZ3 = ChunkPos.getPackedZ(longValue);
              int index8 = 0;
              for (long pos3 :
                  (java.lang.Iterable<Long>) (java.lang.Iterable<?>) hashMap.keySet()) {
                if (pos3 != longValue
                    && Math.max(
                            Math.abs(ChunkPos.getPackedX(pos3) - packedX3),
                            Math.abs(ChunkPos.getPackedZ(pos3) - packedZ3))
                        <= 2) {
                  index8++;
                }
              }
              return index8 == 0;
            } else {
              return false;
            }
          });
    }
    if (!hashSet.isEmpty()) {
      Set set2 =
          ChunkPatchDetector.strongestPatch(
              hashMap, hashSet, Math.min(8, this.maxAreaChunksSetting.getValue()));
      if (!set2.isEmpty()) {
        this.longOpenHashSet.clear();
        this.longOpenHashSet.addAll(set2);
        this.secondaryEnabled = true;
        this.posTimestamp = this.pos;
      }
    }
  }

  private boolean canPackedX(long pos2) {
    int packedX = ChunkPos.getPackedX(pos2);
    int packedZ = ChunkPos.getPackedZ(pos2);
    for (long pos3 : this.longOpenHashSet) {
      if (Math.max(
              Math.abs(packedX - ChunkPos.getPackedX(pos3)),
              Math.abs(packedZ - ChunkPos.getPackedZ(pos3)))
          <= 2) {
        return true;
      }
    }
    return false;
  }

  private void getRotationVec(long pos2) {
    this.pos = pos2;
    Vec3d rotationVec = instance.player.getRotationVec(1.0F);
    double doubleValue = Math.hypot(rotationVec.x, rotationVec.z);
    if (doubleValue > 0.001) {
      this.distance = rotationVec.x / doubleValue;
      this.primaryDistance = rotationVec.z / doubleValue;
    } else {
      this.distance = 0.0;
      this.primaryDistance = 1.0;
    }
  }

  private boolean canSampleHeightmap(WorldChunk worldChunk2) {
    Mutable mutable = new Mutable();
    for (int index = 1; index < 15; index++) {
      for (int index2 = 1; index2 < 15; index2++) {
        int intValue = worldChunk2.sampleHeightmap(Type.MOTION_BLOCKING_NO_LEAVES, index, index2);
        int intValue2 =
            Math.min(
                Math.min(
                    worldChunk2.sampleHeightmap(Type.MOTION_BLOCKING_NO_LEAVES, index - 1, index2),
                    worldChunk2.sampleHeightmap(Type.MOTION_BLOCKING_NO_LEAVES, index + 1, index2)),
                Math.min(
                    worldChunk2.sampleHeightmap(Type.MOTION_BLOCKING_NO_LEAVES, index, index2 - 1),
                    worldChunk2.sampleHeightmap(
                        Type.MOTION_BLOCKING_NO_LEAVES, index, index2 + 1)));
        if (intValue2 - intValue >= 7) {
          int x = worldChunk2.getPos().getStartX() + index;
          int z = worldChunk2.getPos().getStartZ() + index2;
          for (int[] intValues : new int[][] {{1, 1}, {1, 2}, {2, 1}, {2, 2}, {3, 3}}) {
            int index3 = 0;
            for (int index4 = intValue + 1; index4 < intValue2 && index3 < 7; index4++) {
              int intValue3 = intValues[0];
              int intValue4 = intValues[1];
              int y = index4;
              if (!this.canSet(mutable, x, y, z, intValue3, intValue4)) {
                break;
              }
              index3++;
            }
            if (index3 >= 7) {
              return true;
            }
          }
        }
      }
    }
    return false;
  }

  @Override
  public void onRender(MatrixStack matrixStack, float floatValue) {
    if (instance.world != null) {
      int value = this.alphaSetting.getValue();
      int intValue = Math.max(this.lineAlphaSetting.getValue(), Math.min(255, value + 120));
      this.chunkAlertRenderer.drawGrid(
          matrixStack,
          this.longOpenHashSet,
          value << 24 | this.gridColorSetting.getValue().getRGB() & 16777215,
          intValue,
          this.tracersSetting.getValue() && value > 0);
    }
  }

  private record ChunkFeatures(
      int kelp,
      int mature,
      int sea,
      int grass,
      int future,
      int activity,
      boolean ungrown,
      boolean hole) {
    double vegetation() {
      return Math.min(4.0, this.kelp / 8.0)
          + (this.kelp >= 4 ? 4.0 * this.mature / this.kelp : 0.0)
          + Math.min(1.5, this.sea / 32.0)
          + Math.min(1.5, this.grass / 32.0);
    }
  }
}
