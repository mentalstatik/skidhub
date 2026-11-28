package water.client.module.features;

import java.awt.Color;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicBoolean;
import net.minecraft.client.render.Camera;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.LightType;
import net.minecraft.world.chunk.WorldChunk;
import org.lwjgl.opengl.GL11;
import water.client.internal.SettingValue;
import water.client.internal.StorageRenderer;
import water.client.module.FeatureCategory;
import water.client.module.FeatureModule;

public final class LightDebugModule extends FeatureModule {
  private final SettingValue<Integer> minLightSetting = new SettingValue<>("Min Light", 0, 0, 15);
  private final SettingValue<Integer> maxLightSetting = new SettingValue<>("Max Light", 7, 0, 15);
  private final SettingValue<Integer> minYSetting = new SettingValue<>("Min Y", -51, -64, 20);
  private final SettingValue<Integer> maxYSetting = new SettingValue<>("Max Y", 20, -64, 20);
  private final SettingValue<Color> colorLowSetting =
      new SettingValue<>("Color Low", new Color(50, 200, 50, 60));
  private final SettingValue<Color> colorHighSetting =
      new SettingValue<>("Color High", new Color(255, 50, 50, 60));
  private final Map<ChunkPos, List<LightDebugModule.LightSource>> lightSourcesByChunkPos =
      new ConcurrentHashMap<>();
  private ChunkPos chunkPos = null;
  private int count = 0;
  private ExecutorService executorService;
  private final AtomicBoolean atomicBoolean = new AtomicBoolean(false);

  public LightDebugModule() {
    super("LightDebug", FeatureCategory.RENDER);
    this.addSetting(this.minLightSetting);
    this.addSetting(this.maxLightSetting);
    this.addSetting(this.minYSetting);
    this.addSetting(this.maxYSetting);
    this.addSetting(this.colorLowSetting);
    this.addSetting(this.colorHighSetting);
  }

  @Override
  public void onEnable() {
    this.lightSourcesByChunkPos.clear();
    this.chunkPos = null;
    this.count = 0;
    this.atomicBoolean.set(false);
  }

  @Override
  public void onDisable() {
    this.lightSourcesByChunkPos.clear();
    if (this.executorService != null) {
      this.executorService.shutdownNow();
    }
  }

  @Override
  public void onTick() {
    if (instance.world != null && instance.player != null) {
      ChunkPos chunkPos2 = instance.player.getChunkPos();
      boolean flag = !chunkPos2.equals(this.chunkPos);
      this.chunkPos = chunkPos2;
      if (++this.count % 10 == 0 || flag) {
        if (this.atomicBoolean.compareAndSet(false, true)) {
          if (this.executorService == null || this.executorService.isShutdown()) {
            this.executorService =
                Executors.newSingleThreadExecutor(
                    runnable -> {
                      Thread thread = new Thread(runnable, "lightdebug-scan");
                      thread.setDaemon(true);
                      return thread;
                    });
          }
          int value = this.minLightSetting.getValue();
          int value2 = this.maxLightSetting.getValue();
          int intValue = Math.min(this.minYSetting.getValue(), this.maxYSetting.getValue());
          int intValue2 = Math.max(this.minYSetting.getValue(), this.maxYSetting.getValue());
          ArrayList arrayList = new ArrayList();
          ArrayList arrayList2 = new ArrayList();
          for (int index = -3; index <= 3; index++) {
            for (int index2 = -3; index2 <= 3; index2++) {
              ChunkPos chunkPos3 = new ChunkPos(chunkPos2.x + index, chunkPos2.z + index2);
              WorldChunk worldChunk =
                  instance.world.getChunkManager().getWorldChunk(chunkPos3.x, chunkPos3.z, false);
              if (worldChunk != null && !worldChunk.isEmpty()) {
                arrayList.add(chunkPos3);
                arrayList2.add(worldChunk);
              }
            }
          }
          var set = this.lightSourcesByChunkPos.keySet();
          set.removeIf(
              chunkPos4 ->
                  Math.abs(chunkPos4.x - chunkPos2.x) > 4
                      || Math.abs(chunkPos4.z - chunkPos2.z) > 4);
          this.executorService.submit(
              () -> {
                try {
                  for (int index3 = 0; index3 < arrayList.size(); index3++) {
                    ChunkPos chunkPos5 = (ChunkPos) arrayList.get(index3);
                    WorldChunk worldChunk2 = (WorldChunk) arrayList2.get(index3);
                    List lightLevel =
                        this.getLightLevel(chunkPos5, value, value2, intValue, intValue2);
                    if (lightLevel.isEmpty()) {
                      this.lightSourcesByChunkPos.remove(chunkPos5);
                    } else {
                      this.lightSourcesByChunkPos.put(chunkPos5, lightLevel);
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

  private List getLightLevel(
      ChunkPos chunkPos2, int intValue, int intValue2, int intValue3, int intValue4) {
    ArrayList arrayList = new ArrayList();
    int intValue5 = chunkPos2.x << 4;
    int intValue6 = chunkPos2.z << 4;
    for (int index = intValue3; index <= intValue4; index++) {
      for (int index2 = 0; index2 < 16; index2++) {
        for (int index3 = 0; index3 < 16; index3++) {
          BlockPos pos = new BlockPos(intValue5 + index2, index, intValue6 + index3);
          int lightLevel = instance.world.getLightLevel(LightType.BLOCK, pos);
          if (lightLevel >= intValue && lightLevel <= intValue2) {
            arrayList.add(new LightDebugModule.LightSource(pos, lightLevel));
          }
        }
      }
    }
    return arrayList;
  }

  @Override
  public void onRender(MatrixStack matrixStack, float floatValue) {
    if (instance.world != null && instance.player != null) {
      if (!this.lightSourcesByChunkPos.isEmpty()) {
        Camera camera = StorageRenderer.getCamera();
        if (camera != null) {
          Vec3d methods = StorageRenderer.getMethods(camera);
          int value = this.maxLightSetting.getValue();
          int value2 = this.minLightSetting.getValue();
          matrixStack.push();
          GL11.glDisable(2929);
          try {
            StorageRenderer.RenderContext renderContext =
                StorageRenderer.computeRenderContext(matrixStack);
            int index = 0;
            label66:
            for (List list : this.lightSourcesByChunkPos.values()) {
              for (LightDebugModule.LightSource lightSource :
                  (java.lang.Iterable<LightDebugModule.LightSource>) (java.lang.Iterable<?>) list) {
                if (index++ >= 50000) {
                  break label66;
                }
                Color red = this.getRed(lightSource.count, value2, value);
                double doubleValue = lightSource.blockPos.getX() - methods.x;
                double doubleValue2 = lightSource.blockPos.getY() - methods.y;
                double doubleValue3 = lightSource.blockPos.getZ() - methods.z;
                renderContext.addFilledBox(
                    doubleValue,
                    doubleValue2,
                    doubleValue3,
                    doubleValue + 1.0,
                    doubleValue2 + 1.0,
                    doubleValue3 + 1.0,
                    red);
              }
            }
            renderContext.getPositionMatrix();
          } finally {
            GL11.glEnable(2929);
            matrixStack.pop();
          }
        }
      }
    }
  }

  private Color getRed(int intValue, int intValue2, int intValue3) {
    float floatValue = Math.max(1, intValue3 - intValue2);
    float floatValue2 = Math.max(0.0F, Math.min(1.0F, (intValue - intValue2) / floatValue));
    Color value = this.colorLowSetting.getValue();
    Color value2 = this.colorHighSetting.getValue();
    int intValue4 = (int) (value.getRed() + (value2.getRed() - value.getRed()) * floatValue2);
    int intValue5 = (int) (value.getGreen() + (value2.getGreen() - value.getGreen()) * floatValue2);
    int intValue6 = (int) (value.getBlue() + (value2.getBlue() - value.getBlue()) * floatValue2);
    int intValue7 = (int) (value.getAlpha() + (value2.getAlpha() - value.getAlpha()) * floatValue2);
    return new Color(intValue4, intValue5, intValue6, intValue7);
  }

  private static final class LightSource {
    final BlockPos blockPos;
    final int count;

    LightSource(BlockPos blockPos2, int count2) {
      this.blockPos = blockPos2;
      this.count = count2;
    }
  }
}
