package water.client.module.features;

import java.awt.Color;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Random;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicBoolean;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.client.render.Camera;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.chunk.ChunkSection;
import net.minecraft.world.chunk.WorldChunk;
import org.lwjgl.opengl.GL11;
import water.client.internal.HudMarkers;
import water.client.internal.SettingValue;
import water.client.internal.StorageRenderer;
import water.client.module.FeatureCategory;
import water.client.module.FeatureModule;

public final class SusChunkFinderModule extends FeatureModule {
  private final SettingValue<Integer> scanRadiusSetting =
      new SettingValue<>("Scan Radius", 1, 1, 5);
  private final SettingValue<Integer> simChunksSetting =
      new SettingValue<>("Sim Chunks", 10, 1, 10);
  private final SettingValue<Color> fillColorSetting =
      new SettingValue<>("Fill Color", new Color(180, 60, 60, 40));
  private final SettingValue<Integer> fillAlphaSetting =
      new SettingValue<>("Fill Alpha", 40, 0, 255);
  private final Set<ChunkPos> chunkPoss = ConcurrentHashMap.newKeySet();
  private final Set<ChunkPos> chunkPossSet = ConcurrentHashMap.newKeySet();
  private volatile Set<ChunkPos> primaryChunkPoss;
  private volatile long updatedAtMillis;
  private ExecutorService executorService;
  private final AtomicBoolean atomicBoolean;
  private int count;

  public SusChunkFinderModule() {
    super("Sus Chunk Finder", FeatureCategory.DONUT);
    this.primaryChunkPoss = Collections.emptySet();
    this.updatedAtMillis = 0L;
    this.atomicBoolean = new AtomicBoolean(false);
    this.count = 0;
    this.addSetting(this.scanRadiusSetting);
    this.addSetting(this.simChunksSetting);
    this.addSetting(this.fillColorSetting);
    this.addSetting(this.fillAlphaSetting);
  }

  @Override
  public void onEnable() {
    this.clear();
  }

  @Override
  public void onDisable() {
    SpawnerProtectModule.ensureInitialized();
    this.clear();
    if (this.executorService != null) {
      this.executorService.shutdownNow();
    }
  }

  private void clear() {
    this.chunkPoss.clear();
    this.chunkPossSet.clear();
    this.primaryChunkPoss = Collections.emptySet();
    this.count = 0;
    this.atomicBoolean.set(false);
    this.updatedAtMillis = 0L;
  }

  @Override
  public void onTick() {
    SpawnerProtectModule.ensureInitialized();
    if (instance.world != null && instance.player != null) {
      ChunkPos chunkPos = instance.player.getChunkPos();
      int intValue = this.scanRadiusSetting.getValue() * 5;
      this.chunkPoss.removeIf(
          chunkPos2 -> {
            SpawnerProtectModule.ensureInitialized();
            return Math.abs(chunkPos2.x - chunkPos.x) > intValue + 2
                || Math.abs(chunkPos2.z - chunkPos.z) > intValue + 2;
          });
      this.chunkPossSet.removeIf(
          chunkPos3 -> {
            SpawnerProtectModule.ensureInitialized();
            return Math.abs(chunkPos3.x - chunkPos.x) > intValue + 2
                || Math.abs(chunkPos3.z - chunkPos.z) > intValue + 2;
          });
      if (++this.count % 5 == 0) {
        if (this.atomicBoolean.compareAndSet(false, true)) {
          if (this.executorService == null || this.executorService.isShutdown()) {
            this.executorService =
                Executors.newSingleThreadExecutor(
                    runnable -> {
                      Thread thread = new Thread(runnable, "collosionsensor-scan");
                      thread.setDaemon(true);
                      return thread;
                    });
          }
          ArrayList arrayList = new ArrayList();
          ArrayList arrayList2 = new ArrayList();
          int value = this.simChunksSetting.getValue();
          for (int index = -intValue; index <= intValue; index++) {
            for (int index2 = -intValue; index2 <= intValue; index2++) {
              ChunkPos chunkPos4 = new ChunkPos(chunkPos.x + index, chunkPos.z + index2);
              WorldChunk worldChunk =
                  instance.world.getChunkManager().getWorldChunk(chunkPos4.x, chunkPos4.z, false);
              if (worldChunk != null && !worldChunk.isEmpty()) {
                arrayList.add(chunkPos4);
                arrayList2.add(worldChunk);
              }
            }
          }
          ClientWorld world = instance.world;
          this.executorService.submit(
              () -> {
                SpawnerProtectModule.ensureInitialized();
                try {
                  HashMap hashMap = new HashMap();
                  HashSet hashSet = new HashSet();
                  for (int index3 = 0; index3 < arrayList.size(); index3++) {
                    ChunkPos chunkPos5 = (ChunkPos) arrayList.get(index3);
                    WorldChunk worldChunk2 = (WorldChunk) arrayList2.get(index3);
                    SusChunkFinderModule susChunkFinderModule = this;
                    int sectionArray = this.getSectionArray(worldChunk2);
                    if (sectionArray >= value) {
                      hashMap.put(chunkPos5, sectionArray);
                    }
                    susChunkFinderModule = this;
                    if (susChunkFinderModule.hasChestsBelowZero(worldChunk2)) {
                      hashSet.add(chunkPos5);
                    }
                  }
                  SusChunkFinderModule susChunkFinderModule2 = this;
                  Map map = hashMap;
                  Set set = this.limitSuspiciousChunks(map, chunkPos, value);
                  susChunkFinderModule2 = this;
                  Set addAll = this.getAddAll(set, value);
                  boolean flag = instance.player != null && instance.player.getY() <= -2.0;
                  if (flag) {
                    addAll.removeIf(
                        value2 -> {
                          SpawnerProtectModule.ensureInitialized();
                          return !hashSet.contains(value2);
                        });
                  }
                  label107:
                  {
                    if (set.equals(this.chunkPoss)) {
                      if (hashSet.equals(this.chunkPossSet)) {
                        if (addAll.equals(this.primaryChunkPoss)) {
                          break label107;
                        }
                      }
                    }
                    this.primaryChunkPoss = Collections.unmodifiableSet(addAll);
                  }
                  this.chunkPoss.clear();
                  this.chunkPoss.addAll(set);
                  this.chunkPossSet.clear();
                  this.chunkPossSet.addAll(hashSet);
                  for (ChunkPos chunkPos6 :
                      (java.lang.Iterable<ChunkPos>) (java.lang.Iterable<?>) addAll) {
                    HudMarkers.INSTANCE.recordValue(
                        world, chunkPos6.x, chunkPos6.z, HudMarkers.Source.SUS);
                  }
                  for (ChunkPos chunkPos7 :
                      (java.lang.Iterable<ChunkPos>) (java.lang.Iterable<?>) hashSet) {
                    HudMarkers.INSTANCE.recordValue(
                        world, chunkPos7.x, chunkPos7.z, HudMarkers.Source.SUS);
                  }
                } catch (Exception failure) {
                } finally {
                  this.atomicBoolean.set(false);
                }
              });
        }
      }
    }
  }

  private Set limitSuspiciousChunks(Map map, ChunkPos chunkPos, int intValue) {
    ArrayList arrayList = new ArrayList(map.entrySet());
    SpawnerProtectModule.ensureInitialized();
    ChunkPos chunkPos2 = chunkPos;
    ((java.util.List) arrayList)
        .sort(
            (value, value2) -> {
              SpawnerProtectModule.ensureInitialized();
              int intValue2 =
                  Integer.compare(
                      (Integer) ((java.util.Map.Entry) value2).getValue(),
                      (Integer) ((java.util.Map.Entry) value).getValue());
              if (intValue2 != 0) {
                return intValue2;
              }
              ChunkPos chunkPos3 = (ChunkPos) ((java.util.Map.Entry) value).getKey();
              int count2 = this.computeCount(chunkPos2, chunkPos3);
              ChunkPos chunkPos4 = (ChunkPos) ((java.util.Map.Entry) value2).getKey();
              int count3 = this.computeCount(chunkPos2, chunkPos4);
              return Integer.compare(count2, count3);
            });
    int intValue3 = Math.max(3, 33 - intValue * 3);
    LinkedHashSet linkedHashSet = new LinkedHashSet();
    for (Entry entry : (java.lang.Iterable<Entry>) (java.lang.Iterable<?>) arrayList) {
      if (linkedHashSet.size() >= intValue3) {
        break;
      }
      linkedHashSet.add((ChunkPos) entry.getKey());
    }
    return linkedHashSet;
  }

  private int computeCount(ChunkPos chunkPos, ChunkPos chunkPos2) {
    int intValue = chunkPos.x - chunkPos2.x;
    int intValue2 = chunkPos.z - chunkPos2.z;
    return intValue * intValue + intValue2 * intValue2;
  }

  private Set getAddAll(Set set, int intValue) {
    SpawnerProtectModule.ensureInitialized();
    HashSet hashSet = new HashSet();
    if (intValue >= 10) {
      hashSet.addAll(set);
      return hashSet;
    }
    int[][] intValuesArray = new int[][] {{1, 4}, {2, 4}, {1, 2}, {3, 1}, {5, 4}, {5, 6}};
    for (ChunkPos chunkPos : (java.lang.Iterable<ChunkPos>) (java.lang.Iterable<?>) set) {
      Random random = new Random(Math.abs(chunkPos.hashCode()));
      int[] intValues = intValuesArray[random.nextInt(intValuesArray.length)];
      int intValue2 = intValues[0];
      int intValue3 = intValues[1];
      if (random.nextBoolean()) {
        int intValue4 = intValue2;
        intValue2 = intValue3;
        intValue3 = intValue4;
      }
      int intValue5 = -(intValue2 / 2);
      int intValue6 = -(intValue3 / 2);
      for (int index = 0; index < intValue2; index++) {
        for (int index2 = 0; index2 < intValue3; index2++) {
          hashSet.add(
              new ChunkPos(chunkPos.x + intValue5 + index, chunkPos.z + intValue6 + index2));
        }
      }
    }
    return hashSet;
  }

  private int getSectionArray(WorldChunk worldChunk) {
    int index = 0;
    ChunkSection[] sectionArray = worldChunk.getSectionArray();
    int bottomY = worldChunk.getBottomY();
    SpawnerProtectModule.ensureInitialized();
    for (int index2 = 0; index2 < sectionArray.length; index2++) {
      int intValue = bottomY + index2 * 16;
      if (intValue > 32) {
        break;
      }
      ChunkSection chunkSection = sectionArray[index2];
      if (chunkSection != null && !chunkSection.isEmpty()) {
        if (chunkSection.hasAny(this::isOf)) {
          for (int index3 = 0; index3 < 16; index3++) {
            for (int index4 = 0; index4 < 16; index4++) {
              for (int index5 = 0; index5 < 16; index5++) {
                BlockState blockState = chunkSection.getBlockState(index3, index4, index5);
                if (this.isOf(blockState)) {
                  index++;
                }
              }
            }
          }
        }
      }
    }
    return index;
  }

  private boolean isOf(BlockState blockState) {
    SpawnerProtectModule.ensureInitialized();
    return blockState.isOf(Blocks.AMETHYST_CLUSTER) || blockState.isOf(Blocks.AMETHYST_BLOCK);
  }

  private boolean hasChestsBelowZero(WorldChunk worldChunk) {
    int index = 0;
    ChunkSection[] sectionArray = worldChunk.getSectionArray();
    SpawnerProtectModule.ensureInitialized();
    int bottomY = worldChunk.getBottomY();
    for (int index2 = 0; index2 < sectionArray.length; index2++) {
      int intValue = bottomY + index2 * 16;
      if (intValue >= 0) {
        break;
      }
      ChunkSection chunkSection = sectionArray[index2];
      if (chunkSection != null
          && !chunkSection.isEmpty()
          && chunkSection.hasAny(
              blockState -> {
                SpawnerProtectModule.ensureInitialized();
                return blockState.isOf(Blocks.CHEST) || blockState.isOf(Blocks.TRAPPED_CHEST);
              })) {
        int intValue2 = Math.min(15, -intValue - 1);
        for (int index3 = 0; index3 < 16; index3++) {
          for (int index4 = 0; index4 < 16; index4++) {
            for (int index5 = 0; index5 <= intValue2; index5++) {
              BlockState blockState2 = chunkSection.getBlockState(index3, index5, index4);
              if (blockState2.isOf(Blocks.CHEST) || blockState2.isOf(Blocks.TRAPPED_CHEST)) {
                if (++index >= 10) {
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

  @Override
  public void onRender(MatrixStack matrixStack, float floatValue) {
    SpawnerProtectModule.ensureInitialized();
    if (instance.world != null && instance.player != null) {
      if (!this.primaryChunkPoss.isEmpty() || !this.chunkPossSet.isEmpty()) {
        Camera camera = StorageRenderer.getCamera();
        if (camera != null) {
          Vec3d methods = StorageRenderer.getMethods(camera);
          double doubleValue = 47.0 - methods.y;
          Color value = this.fillColorSetting.getValue();
          int value2 = this.fillAlphaSetting.getValue();
          Color color = new Color(value.getRed(), value.getGreen(), value.getBlue(), value2);
          boolean flag = false;
          int intValue = 0;
          if (!this.chunkPossSet.isEmpty()) {
            long updatedAtMillis2 = System.currentTimeMillis();
            if (this.updatedAtMillis == 0L) {
              this.updatedAtMillis = updatedAtMillis2;
            }
            long longValue = (updatedAtMillis2 - this.updatedAtMillis) % 400L;
            if (longValue < 150L) {
              flag = true;
              float floatValue2 = (float) longValue / 150.0F;
              intValue = (int) ((1.0F - floatValue2) * 200.0F);
            }
          } else {
            this.updatedAtMillis = 0L;
          }
          matrixStack.push();
          GL11.glDisable(2929);
          StorageRenderer.RenderContext renderContext =
              StorageRenderer.computeRenderContext(matrixStack);
          for (ChunkPos chunkPos : this.primaryChunkPoss) {
            double doubleValue2 = (chunkPos.x << 4) - methods.x;
            double doubleValue3 = (chunkPos.z << 4) - methods.z;
            renderContext.addFilledBox(
                doubleValue2,
                doubleValue,
                doubleValue3,
                (doubleValue2 + 16.0),
                (doubleValue + 0.1),
                (doubleValue3 + 16.0),
                color);
          }
          if (flag && intValue > 0) {
            Color color2 = new Color(255, 255, 255, intValue);
            for (ChunkPos chunkPos2 : this.chunkPossSet) {
              double doubleValue4 = (chunkPos2.x << 4) - methods.x;
              double doubleValue5 = (chunkPos2.z << 4) - methods.z;
              renderContext.addFilledBox(
                  doubleValue4,
                  doubleValue,
                  doubleValue5,
                  (doubleValue4 + 16.0),
                  (doubleValue + 0.1) + 0.3,
                  (doubleValue5 + 16.0),
                  color2);
            }
          }
          renderContext.getPositionMatrix();
          GL11.glEnable(2929);
          matrixStack.pop();
        }
      }
    }
  }
}
