package water.client.module.features;

import java.awt.Color;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.block.entity.MobSpawnerBlockEntity;
import net.minecraft.client.render.Camera;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.text.Text;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.chunk.WorldChunk;
import water.client.internal.ColoredWorldMesh;
import water.client.internal.ScannerAlertSounds;
import water.client.internal.SettingValue;
import water.client.internal.StorageRenderer;
import water.client.module.FeatureCategory;
import water.client.module.FeatureModule;

public final class SpawnerNotifierModule extends FeatureModule {
  private final SettingValue<Color> colorSetting =
      new SettingValue<>("Color", new Color(255, 80, 80));
  private final CopyOnWriteArrayList<BlockPos> blockPoss = new CopyOnWriteArrayList<>();
  public static SpawnerNotifierModule INSTANCE;
  private ColoredWorldMesh coloredWorldMesh;
  private final Set<BlockPos> blockPossSet = ConcurrentHashMap.newKeySet();
  private long updatedAtMillis = 0L;
  private int count = 0;
  private static final long o = 5000L;

  public SpawnerNotifierModule() {
    super("Spawner Notifier", FeatureCategory.RENDER);
    this.addSetting(this.colorSetting);
    INSTANCE = this;
  }

  @Override
  public void onEnable() {
    this.blockPoss.clear();
    this.blockPossSet.clear();
    this.count = 0;
  }

  @Override
  public void onDisable() {
    if (this.coloredWorldMesh != null) {
      this.coloredWorldMesh.close();
      this.coloredWorldMesh = null;
    }
    this.blockPoss.clear();
    this.blockPossSet.clear();
  }

  @Override
  public void onTick() {
    if (instance.world != null && instance.player != null) {
      this.count++;
      if (this.count % 40 == 0) {
        this.count = 0;
        ChunkPos chunkPos = instance.player.getChunkPos();
        int intValue = Math.min(instance.options.getClampedViewDistance(), 8);
        ArrayList arrayList = new ArrayList();
        for (int index = -intValue; index <= intValue; index++) {
          for (int index2 = -intValue; index2 <= intValue; index2++) {
            WorldChunk worldChunk =
                instance
                    .world
                    .getChunkManager()
                    .getWorldChunk(chunkPos.x + index, chunkPos.z + index2, false);
            if (worldChunk != null) {
              for (BlockEntity blockEntity : worldChunk.getBlockEntities().values()) {
                if (blockEntity instanceof MobSpawnerBlockEntity mobSpawnerBlockEntity) {
                  BlockPos pos = mobSpawnerBlockEntity.getPos();
                  arrayList.add(pos);
                  if (!this.blockPossSet.contains(pos)) {
                    this.blockPossSet.add(pos);
                    long updatedAtMillis2 = System.currentTimeMillis();
                    if (updatedAtMillis2 - this.updatedAtMillis > o) {
                      this.updatedAtMillis = updatedAtMillis2;
                      ScannerAlertSounds.getSoundManager(1.0F);
                    }
                    int x = pos.getX();
                    int z = pos.getZ();
                    int y = pos.getY();
                    String string =
                        "§a[SpawnerNotifier] §fSpawner found at §e" + x + ", " + y + ", " + z;
                    for (int index3 = 0; index3 < 4; index3++) {
                      instance.inGameHud.getChatHud().addMessage(Text.literal(string));
                    }
                  }
                }
              }
            }
          }
        }
        this.blockPossSet.retainAll(new HashSet(arrayList));
        this.blockPoss.clear();
        this.blockPoss.addAll(arrayList);
      }
    }
  }

  @Override
  public void onRender(MatrixStack matrixStack, float floatValue) {
    if (instance.world != null && instance.player != null && !this.blockPoss.isEmpty()) {
      Camera camera = StorageRenderer.getCamera();
      if (camera != null) {
        Vec3d methods = StorageRenderer.getMethods(camera);
        var arrayList = new ArrayList<>(this.blockPoss);
        matrixStack.push();
        if (this.coloredWorldMesh == null) {
          this.coloredWorldMesh = new ColoredWorldMesh(false);
        }
        this.coloredWorldMesh.begin(matrixStack);
        try {
          for (BlockPos blockPos :
              (java.lang.Iterable<BlockPos>) (java.lang.Iterable<?>) arrayList) {
            double doubleValue = blockPos.getX() + 0.5 - methods.x;
            double doubleValue2 = blockPos.getY() + 0.5 - methods.y;
            double doubleValue3 = blockPos.getZ() + 0.5 - methods.z;
            this.getRed(doubleValue, doubleValue2, doubleValue3);
          }
        } finally {
          this.coloredWorldMesh.flush(false);
          matrixStack.pop();
        }
      }
    }
  }

  private void getRed(double doubleValue, double doubleValue2, double doubleValue3) {
    Color value = this.colorSetting.getValue();
    double doubleValue4 = doubleValue2 + 1024.0;
    int alpha = value.getAlpha();
    this.coloredWorldMesh.box(
        doubleValue - 2.0,
        doubleValue2,
        doubleValue3 - 2.0,
        doubleValue + 2.0,
        doubleValue4,
        doubleValue3 + 2.0,
        new Color(value.getRed(), value.getGreen(), value.getBlue(), alpha / 8));
    this.coloredWorldMesh.box(
        doubleValue - 1.0,
        doubleValue2,
        doubleValue3 - 1.0,
        doubleValue + 1.0,
        doubleValue4,
        doubleValue3 + 1.0,
        new Color(value.getRed(), value.getGreen(), value.getBlue(), alpha / 3));
    this.coloredWorldMesh.box(
        doubleValue - 0.4,
        doubleValue2,
        doubleValue3 - 0.4,
        doubleValue + 0.4,
        doubleValue4,
        doubleValue3 + 0.4,
        new Color(value.getRed(), value.getGreen(), value.getBlue(), alpha));
  }
}
