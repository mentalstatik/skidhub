package water.client.module.features;

import java.awt.Color;
import java.util.ArrayList;
import java.util.Map;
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

public final class FutureDebugModule extends FeatureModule {
  private final SettingValue<Integer> scanRadiusSetting =
      new SettingValue<>("Scan Radius", 1, 1, 5);
  private final SettingValue<Boolean> smartCheckSetting = new SettingValue<>("Smart Check", true);
  private final SettingValue<Integer> sensitivitySetting =
      new SettingValue<>("Sensitivity", 5, 1, 10);
  private final SettingValue<Color> fillColorSetting =
      new SettingValue<>("Fill Color", new Color(180, 60, 60, 40));
  private final SettingValue<Integer> fillAlphaSetting =
      new SettingValue<>("Fill Alpha", 40, 0, 255);
  private static final int[][] COUNT_ARRAY_ARRAY =
      new int[][] {
        {5, 9}, {6, 3}, {6, 3}, {7, 6}, {7, 7}, {5, 5}, {6, 2}, {1, 9}, {8, 5}, {8, 8}, {10, 6},
        {13, 6}, {5, 6}, {12, 9}, {7, 9}
      };
  private final Map<Long, Long> longValuesByLong = new ConcurrentHashMap<>();
  private final Set<ChunkPos> chunkPoss = ConcurrentHashMap.newKeySet();
  private ExecutorService executorService;
  private final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
  private int count;

  private static int[] computeCountArray(long longValue) {
    long longValue2 = longValue * -7046029254386353131L;
    longValue2 ^= longValue2 >>> 32;
    return COUNT_ARRAY_ARRAY[Math.floorMod(longValue2, COUNT_ARRAY_ARRAY.length)];
  }

  public FutureDebugModule() {
    super("FutureDebug", FeatureCategory.DONUT);
    this.count = 0;
    this.addSetting(this.scanRadiusSetting);
    this.addSetting(this.smartCheckSetting);
    this.addSetting(this.sensitivitySetting);
    this.addSetting(this.fillColorSetting);
    this.addSetting(this.fillAlphaSetting);
  }

  @Override
  public void onEnable() {
    this.longValuesByLong.clear();
    this.chunkPoss.clear();
    this.count = 0;
    this.atomicBoolean.set(false);
  }

  @Override
  public void onDisable() {
    this.longValuesByLong.clear();
    SpawnerProtectModule.ensureInitialized();
    this.chunkPoss.clear();
    if (this.executorService != null) {
      this.executorService.shutdownNow();
    }
  }

  private boolean hasChestsBelowZero(WorldChunk worldChunk) {
    int index = 0;
    SpawnerProtectModule.ensureInitialized();
    ChunkSection[] sectionArray = worldChunk.getSectionArray();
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
  public void onTick() {
    SpawnerProtectModule.ensureInitialized();
    if (instance.world != null && instance.player != null) {
      ChunkPos chunkPos = instance.player.getChunkPos();
      int intValue = this.scanRadiusSetting.getValue() * 5;
      this.chunkPoss.removeIf(
          chunkPos2 -> {
            SpawnerProtectModule.ensureInitialized();
            return Math.abs(chunkPos2.x - chunkPos.x) <= 1
                && Math.abs(chunkPos2.z - chunkPos.z) <= 1;
          });
      if (++this.count % 5 == 0) {
        if (this.atomicBoolean.compareAndSet(false, true)) {
          if (this.executorService == null || this.executorService.isShutdown()) {
            this.executorService =
                Executors.newSingleThreadExecutor(
                    runnable -> {
                      Thread thread = new Thread(runnable, "futuredebug-scan");
                      thread.setDaemon(true);
                      return thread;
                    });
          }
          ArrayList arrayList = new ArrayList();
          ArrayList arrayList2 = new ArrayList();
          for (int index = -intValue; index <= intValue; index++) {
            for (int index2 = -intValue; index2 <= intValue; index2++) {
              ChunkPos chunkPos3 = new ChunkPos(chunkPos.x + index, chunkPos.z + index2);
              WorldChunk worldChunk =
                  instance.world.getChunkManager().getWorldChunk(chunkPos3.x, chunkPos3.z, false);
              if (worldChunk != null && !worldChunk.isEmpty()) {
                arrayList.add(chunkPos3);
                arrayList2.add(worldChunk);
              }
            }
          }
          long longValue = System.currentTimeMillis();
          ClientWorld world = instance.world;
          this.executorService.submit(
              () -> {
                SpawnerProtectModule.ensureInitialized();
                try {
                  for (int index3 = 0; index3 < arrayList.size(); index3++) {
                    ChunkPos chunkPos4 = (ChunkPos) arrayList.get(index3);
                    WorldChunk worldChunk2 = (WorldChunk) arrayList2.get(index3);
                    long longValue2 = chunkPos4.toLong();
                    if (!this.longValuesByLong.containsKey(longValue2)) {
                      FutureDebugModule futureDebugModule = this;
                      if (futureDebugModule.canPackedX(chunkPos4)) {
                        futureDebugModule = this;
                        if (futureDebugModule.isOf(worldChunk2)) {
                          this.longValuesByLong.put(longValue2, longValue);
                          int[] intValues = computeCountArray(longValue2);
                          int intValue2 = -((intValues[0] - 1) / 2);
                          int intValue3 = -((intValues[1] - 1) / 2);
                          for (int index4 = 0; index4 < intValues[0]; index4++) {
                            for (int index5 = 0; index5 < intValues[1]; index5++) {
                              HudMarkers.INSTANCE.recordValue(
                                  world,
                                  chunkPos4.x + intValue2 + index4,
                                  chunkPos4.z + intValue3 + index5,
                                  HudMarkers.Source.FUTURE);
                            }
                          }
                        }
                      }
                    }
                    if (this.hasChestsBelowZero(worldChunk2)) {
                      this.chunkPoss.add(chunkPos4);
                    }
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

  @Override
  public void onRender(MatrixStack matrixStack, float floatValue) {
    SpawnerProtectModule.ensureInitialized();
    if (instance.world != null && instance.player != null) {
      if (!this.longValuesByLong.isEmpty() || !this.chunkPoss.isEmpty()) {
        Camera camera = StorageRenderer.getCamera();
        if (camera != null) {
          Vec3d cameraPos = camera.getCameraPos();
          Color value = this.fillColorSetting.getValue();
          long longValue = System.currentTimeMillis();
          double doubleValue = 63.0 - cameraPos.y;
          double doubleValue2 = 63.1 - cameraPos.y;
          matrixStack.push();
          GL11.glDisable(2929);
          StorageRenderer.RenderContext renderContext =
              StorageRenderer.computeRenderContext(matrixStack);
          for (long pos : this.longValuesByLong.keySet()) {
            int packedX = ChunkPos.getPackedX(pos);
            int packedZ = ChunkPos.getPackedZ(pos);
            int[] intValues = computeCountArray(pos);
            int intValue = intValues[0];
            int intValue2 = intValues[1];
            int intValue3 = -((intValue - 1) / 2);
            int intValue4 = -((intValue2 - 1) / 2);
            for (int index = 0; index < intValue; index++) {
              for (int index2 = 0; index2 < intValue2; index2++) {
                int intValue5 = packedX + intValue3 + index;
                int intValue6 = packedZ + intValue4 + index2;
                int intValue7 = index + index2 * intValue;
                float floatValue2 =
                    Math.min(
                        1.0F,
                        Math.max(
                            0.0F,
                            (float) (longValue - this.longValuesByLong.get(pos) - intValue7 * 220L)
                                / 1000.0F));
                if (!(floatValue2 <= 0.0F)) {
                  float floatValue3 = 1.0F - (float) Math.pow(1.0F - floatValue2, 3.0);
                  double doubleValue3 = (intValue5 << 4) + 8.0 - cameraPos.x;
                  double doubleValue4 = (intValue6 << 4) + 8.0 - cameraPos.z;
                  double doubleValue5 = (16.0 * (0.04 + 0.96 * floatValue3)) * 0.5;
                  Color color =
                      new Color(
                          value.getRed(),
                          value.getGreen(),
                          value.getBlue(),
                          Math.max(
                              0,
                              Math.min(
                                  255,
                                  Math.round(
                                      this.fillAlphaSetting.getValue().intValue() * floatValue3))));
                  renderContext.addFilledBox(
                      doubleValue3 - doubleValue5,
                      doubleValue,
                      doubleValue4 - doubleValue5,
                      doubleValue3 + doubleValue5,
                      doubleValue2,
                      doubleValue4 + doubleValue5,
                      color);
                }
              }
            }
          }
          renderContext.getPositionMatrix();
          GL11.glEnable(2929);
          matrixStack.pop();
        }
      }
    }
  }

  private boolean canPackedX(ChunkPos chunkPos) {
    SpawnerProtectModule.ensureInitialized();
    for (long pos : this.longValuesByLong.keySet()) {
      int packedX = ChunkPos.getPackedX(pos);
      int packedZ = ChunkPos.getPackedZ(pos);
      if (Math.abs(packedX - chunkPos.x) <= 7 && Math.abs(packedZ - chunkPos.z) <= 7) {
        return false;
      }
    }
    return true;
  }

  private int getCount() {
    return (int) (40.0 - (this.sensitivitySetting.getValue() - 1) * 3.5555555555555554);
  }

  private float getAmount() {
    return 0.01F - (this.sensitivitySetting.getValue() - 1) * 8.8888896E-4F;
  }

  private int getCountForSensitivitySetting() {
    return (int) (15.0 - (this.sensitivitySetting.getValue() - 1) * 1.3333333333333333);
  }

  private float getAmountForSensitivitySetting() {
    return 0.35F + (this.sensitivitySetting.getValue() - 1) * 0.05F;
  }

  private float getAmountForFutureDebugModule() {
    return 7.0F + (this.sensitivitySetting.getValue() - 1) * 0.5555556F;
  }

  private boolean isOf(WorldChunk worldChunk) {
    ChunkSection[] sectionArray = worldChunk.getSectionArray();
    int bottomY = worldChunk.getBottomY();
    int index = 0;
    int index2 = 0;
    SpawnerProtectModule.ensureInitialized();
    int index3 = 0;
    int index4 = 0;
    int index5 = 0;
    int intValue = 0;
    int intValue2 = 0;
    int intValue3 = 0;
    ArrayList arrayList = new ArrayList();
    byte[][][] bytesArrayArray = new byte[16][384][16];
    for (int index6 = 0; index6 < sectionArray.length; index6++) {
      int intValue4 = bottomY + index6 * 16;
      if (intValue4 <= 64 && intValue4 + 16 >= -64) {
        ChunkSection chunkSection = sectionArray[index6];
        if (chunkSection != null && !chunkSection.isEmpty()) {
          for (int index7 = 0; index7 < 16; index7++) {
            for (int index8 = 0; index8 < 16; index8++) {
              int intValue5 = intValue4 + index8;
              if (intValue5 >= -64 && intValue5 <= 64) {
                int index9 = intValue5 + 64;
                if (index9 >= 0 && index9 < 384) {
                  for (int index10 = 0; index10 < 16; index10++) {
                    BlockState blockState = chunkSection.getBlockState(index7, index8, index10);
                    if (blockState.isOf(Blocks.BUDDING_AMETHYST)) {
                      return false;
                    }
                    if (this.isOf(blockState)) {
                      bytesArrayArray[index7][index9][index10] = 1;
                      index++;
                      intValue += index7;
                      intValue2 += intValue5;
                      intValue3 += index10;
                      arrayList.add(new int[] {index7, intValue5, index10});
                    } else if (blockState.isOf(Blocks.CALCITE)) {
                      bytesArrayArray[index7][index9][index10] = 2;
                      index2++;
                    } else if (blockState.isOf(Blocks.SMOOTH_BASALT)) {
                      bytesArrayArray[index7][index9][index10] = 3;
                      index3++;
                    } else if (!blockState.isAir()
                        && !blockState.isOf(Blocks.CAVE_AIR)
                        && !blockState.isOf(Blocks.VOID_AIR)) {
                      bytesArrayArray[index7][index9][index10] = 5;
                    } else {
                      bytesArrayArray[index7][index9][index10] = 4;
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
      return false;
    }
    if (!this.smartCheckSetting.getValue()) {
      return index >= this.getCount();
    }
    int MAX_VALUE = Integer.MAX_VALUE;
    int MIN_VALUE = Integer.MIN_VALUE;
    for (int[] intValues : (java.lang.Iterable<int[]>) (java.lang.Iterable<?>) arrayList) {
      if (intValues[1] < MAX_VALUE) {
        MAX_VALUE = intValues[1];
      }
      if (intValues[1] > MIN_VALUE) {
        MIN_VALUE = intValues[1];
      }
    }
    float floatValue = index / (256.0F * Math.max(1, MIN_VALUE - MAX_VALUE + 1));
    float floatValue2 = (float) intValue / index;
    float floatValue3 = (float) intValue2 / index;
    float floatValue4 = (float) intValue3 / index;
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
    floatValue5 /= index;
    int[] intValues3 = new int[] {1, -1, 0, 0, 0, 0};
    int[] intValues4 = new int[] {0, 0, 1, -1, 0, 0};
    int[] intValues5 = new int[] {0, 0, 0, 0, 1, -1};
    for (int[] intValues6 : (java.lang.Iterable<int[]>) (java.lang.Iterable<?>) arrayList) {
      int intValue6 = intValues6[0];
      int intValue7 = intValues6[1] + 64;
      int intValue8 = intValues6[2];
      for (int index11 = 0; index11 < 6; index11++) {
        int index12 = intValue6 + intValues3[index11];
        int index13 = intValue7 + intValues4[index11];
        int index14 = intValue8 + intValues5[index11];
        if (index12 >= 0
            && index12 <= 15
            && index13 >= 0
            && index13 < 384
            && index14 >= 0
            && index14 <= 15) {
          byte byteValue = bytesArrayArray[index12][index13][index14];
          if (byteValue == 4) {
            index4++;
          } else if (byteValue >= 2) {
            index5++;
          }
        }
      }
    }
    int intValue9 = index4 + index5;
    float floatValue9 = intValue9 > 0 ? (float) index4 / intValue9 : 0.0F;
    if (index >= this.getCount()) {
      if (floatValue >= this.getAmount()) {
        int intValue10 = index2 + index3;
        if (intValue10 >= this.getCountForSensitivitySetting()) {
          if (floatValue5 <= this.getAmountForFutureDebugModule()) {
            if (floatValue9 <= this.getAmountForSensitivitySetting()) {
              return true;
            }
          }
        }
      }
    }
    return false;
  }

  private boolean isOf(BlockState blockState) {
    SpawnerProtectModule.ensureInitialized();
    return blockState.isOf(Blocks.AMETHYST_CLUSTER)
        || blockState.isOf(Blocks.LARGE_AMETHYST_BUD)
        || blockState.isOf(Blocks.MEDIUM_AMETHYST_BUD)
        || blockState.isOf(Blocks.SMALL_AMETHYST_BUD)
        || blockState.isOf(Blocks.AMETHYST_BLOCK);
  }
}
