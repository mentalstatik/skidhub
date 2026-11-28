package water.client.module.features;

import java.awt.Color;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicBoolean;
import net.minecraft.block.Block;
import net.minecraft.block.Blocks;
import net.minecraft.client.render.Camera;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.s2c.play.BlockUpdateS2CPacket;
import net.minecraft.network.packet.s2c.play.ChunkDataS2CPacket;
import net.minecraft.network.packet.s2c.play.ChunkDeltaUpdateS2CPacket;
import net.minecraft.registry.Registries;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.chunk.ChunkSection;
import net.minecraft.world.chunk.WorldChunk;
import water.client.internal.BlockSelectionSetting;
import water.client.internal.SettingValue;
import water.client.internal.StorageRenderer;
import water.client.module.FeatureCategory;
import water.client.module.FeatureModule;
import water.client.module.ModuleManager;

public final class ExtraESPModule extends FeatureModule {
  private final BlockSelectionSetting blocksSetting =
      new BlockSelectionSetting("Blocks", Blocks.SPAWNER);
  private final SettingValue<Boolean> notifySetting = new SettingValue<>("Notify", true);
  private final SettingValue<Boolean> tracersSetting = new SettingValue<>("Tracers", true);
  private final SettingValue<Double> tracerWidthSetting =
      new SettingValue<>("Tracer Width", 0.8, 0.1, 4.0);
  private final SettingValue<Double> opacitySetting =
      new SettingValue<>("Opacity", 190.0, 0.0, 255.0);
  private final SettingValue<Double> fillAlphaSetting =
      new SettingValue<>("Fill Alpha", 35.0, 0.0, 255.0);
  private final Map<Long, Set<BlockPos>> blockPossByLong = new ConcurrentHashMap<>();
  private final Map<BlockPos, Block> blocksByBlockPos = new ConcurrentHashMap<>();
  private final Map<Long, Long> longValuesByLong = new ConcurrentHashMap<>();
  private final Map<Block, Color> colorsByBlock = new ConcurrentHashMap<>();
  private volatile Set<Block> blocks = Collections.emptySet();
  private long timestamp = -1L;
  private int count;
  private boolean enabled = true;
  private ChunkPos chunkPos;
  private int primaryCount = -1;
  private final List<ExtraESPModule.Marker> markers = new ArrayList<>();
  private final ExecutorService executorService =
      Executors.newFixedThreadPool(
          Math.max(2, Math.min(4, Runtime.getRuntime().availableProcessors())),
          runnable -> {
            Thread thread = new Thread(runnable, "extraESP-scan");
            thread.setDaemon(true);
            thread.setPriority(5);
            return thread;
          });
  private final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
  private final Set<Long> longValues = Collections.synchronizedSet(new HashSet<>());
  private int secondaryCount;
  private int tertiaryCount = Integer.MIN_VALUE;
  private int quaternaryCount = Integer.MIN_VALUE;

  public ExtraESPModule() {
    super("Extra ESP", FeatureCategory.RENDER);
    this.addSetting(this.blocksSetting);
    this.addSetting(this.notifySetting);
    this.addSetting(this.tracersSetting);
    this.addSetting(this.tracerWidthSetting);
    this.addSetting(this.opacitySetting);
    this.addSetting(this.fillAlphaSetting);
  }

  @Override
  public void onEnable() {
    this.clear();
    this.timestamp = -1L;
    this.enabled = true;
    this.count = 0;
    this.secondaryCount = 0;
    this.chunkPos = null;
    this.primaryCount = -1;
    this.tertiaryCount = Integer.MIN_VALUE;
    this.quaternaryCount = Integer.MIN_VALUE;
  }

  @Override
  public void onDisable() {
    this.clear();
    this.chunkPos = null;
    this.primaryCount = -1;
  }

  @Override
  public void onTick() {
    if (instance.world != null && instance.player != null) {
      this.copyOf();
      if (this.blocks.isEmpty()) {
        this.clear();
      } else {
        this.count++;
        if (this.enabled || this.count % 120 == 0) {
          this.longValues.clear();
          this.enabled = false;
        }
        if (++this.secondaryCount >= 1 && !this.atomicBoolean.get()) {
          this.secondaryCount = 0;
          this.startScan();
        }
      }
    }
  }

  @Override
  public void onPacketReceive(Packet<?> packet) {
    if (instance.world != null) {
      if (packet instanceof ChunkDataS2CPacket chunkDataS2CPacket) {
        this.remove(
            ChunkPos.toLong(chunkDataS2CPacket.getChunkX(), chunkDataS2CPacket.getChunkZ()));
      } else if (packet instanceof ChunkDeltaUpdateS2CPacket chunkDeltaUpdateS2CPacket) {
        chunkDeltaUpdateS2CPacket.visitUpdates(
            (pos, blockState) -> this.remove(new ChunkPos(pos).toLong()));
      } else if (packet instanceof BlockUpdateS2CPacket blockUpdateS2CPacket) {
        this.remove(new ChunkPos(blockUpdateS2CPacket.getPos()).toLong());
      }
    }
  }

  @Override
  public void onRender(MatrixStack matrixStack, float floatValue) {
    if (instance.world != null && instance.player != null && !this.blockPossByLong.isEmpty()) {
      var blocks2 = this.blocks;
      if (!blocks2.isEmpty()) {
        Camera camera = StorageRenderer.getCamera();
        if (camera != null) {
          Vec3d methods = StorageRenderer.getMethods(camera);
          StorageRenderer.normalize(camera);
          FreecamModule.isEnabled(methods, floatValue);
          Vec3d vec3d = StorageRenderer.normalize(StorageRenderer.getCamera()).multiply(0.1);
          double x = instance.player.getX();
          double z = instance.player.getZ();
          float floatValue2 = this.tracerWidthSetting.getValue().floatValue();
          this.markers.clear();
          for (Set set : this.blockPossByLong.values()) {
            for (BlockPos blockPos : (java.lang.Iterable<BlockPos>) (java.lang.Iterable<?>) set) {
              double doubleValue = blockPos.getX() - x;
              double doubleValue2 = blockPos.getZ() - z;
              if (!((doubleValue * doubleValue + doubleValue2 * doubleValue2) > 73984.0)) {
                Block block2 = this.blocksByBlockPos.get(blockPos);
                if (block2 != null && blocks2.contains(block2)) {
                  this.markers.add(
                      new ExtraESPModule.Marker(
                          blockPos.getX() - methods.x,
                          blockPos.getY() - methods.y,
                          blockPos.getZ() - methods.z,
                          (doubleValue * doubleValue + doubleValue2 * doubleValue2),
                          block2));
                }
              }
            }
          }
          if (!this.markers.isEmpty()) {
            this.markers.sort(Comparator.comparingDouble(marker -> marker.tertiaryDistance));
            int intValue = Math.min(this.markers.size(), 5000);
            int intValue2 = (int) Math.round(this.opacitySetting.getValue());
            int intValue4 = max(intValue2);
            intValue2 = (int) Math.round(this.fillAlphaSetting.getValue());
            int intValue6 = max(intValue2);
            if (this.tracersSetting.getValue() || intValue4 > 0) {
              StorageRenderer.RenderContext renderContext =
                  StorageRenderer.computeRenderContext(matrixStack);
              for (int index = intValue - 1; index >= 0; index--) {
                ExtraESPModule.Marker marker2 = this.markers.get(index);
                Block block3 = marker2.block;
                Color red = this.getRed(block3, intValue4);
                renderContext.addOutlineBox(
                    marker2.distance + 0.0,
                    marker2.primaryDistance + 0.0,
                    marker2.secondaryDistance + 0.0,
                    marker2.distance + 1.0 - 0.0,
                    marker2.primaryDistance + 1.0 - 0.0,
                    marker2.secondaryDistance + 1.0 - 0.0,
                    red);
                if (this.tracersSetting.getValue()) {
                  Block block4 = marker2.block;
                  Color red2 = this.getRed(block4, 255);
                  Vec3d vec3d2 =
                      new Vec3d(
                          marker2.distance + 0.5,
                          marker2.primaryDistance + 0.5,
                          marker2.secondaryDistance + 0.5);
                  renderContext.addTracer(red2, vec3d, vec3d2, floatValue2);
                }
              }
              renderContext.getPositionMatrix();
            }
            if (intValue6 > 0) {
              StorageRenderer.RenderContext renderContext2 =
                  StorageRenderer.computeRenderContext(matrixStack);
              for (int index2 = intValue - 1; index2 >= 0; index2--) {
                ExtraESPModule.Marker marker3 = this.markers.get(index2);
                double doubleValue3 = marker3.distance + 0.0;
                double doubleValue4 = marker3.primaryDistance + 0.0;
                double doubleValue5 = marker3.secondaryDistance + 0.0;
                double doubleValue6 = marker3.distance + 1.0 - 0.0;
                double doubleValue7 = marker3.primaryDistance + 1.0 - 0.0;
                double doubleValue8 = marker3.secondaryDistance + 1.0 - 0.0;
                Block block5 = marker3.block;
                renderContext2.addFilledBox(
                    doubleValue3,
                    doubleValue4,
                    doubleValue5,
                    doubleValue6,
                    doubleValue7,
                    doubleValue8,
                    this.getRed(block5, intValue6));
              }
              renderContext2.getPositionMatrix();
            }
          }
        }
      }
    }
  }

  private void copyOf() {
    long valueForValue = this.blocksSetting.getValueForValue();
    if (valueForValue != this.timestamp) {
      this.timestamp = valueForValue;
      this.blocks = Set.copyOf(this.blocksSetting.unmodifiableSet());
      this.clear();
      this.enabled = true;
    }
  }

  private void startScan() {
    if (this.atomicBoolean.compareAndSet(false, true)) {
      if (instance.world != null && instance.player != null) {
        ChunkPos chunkPos2 = instance.player.getChunkPos();
        if (Math.abs(chunkPos2.x - this.tertiaryCount) > 1
            || Math.abs(chunkPos2.z - this.quaternaryCount) > 1) {
          this.longValues.clear();
          this.tertiaryCount = chunkPos2.x;
          this.quaternaryCount = chunkPos2.z;
        }
        this.chunkPos = chunkPos2;
        this.primaryCount = 20;
        ArrayList arrayList = new ArrayList();
        HashSet hashSet = new HashSet();
        try {
          for (int index = chunkPos2.x - 20; index <= chunkPos2.x + 20; index++) {
            for (int index2 = chunkPos2.z - 20; index2 <= chunkPos2.z + 20; index2++) {
              WorldChunk worldChunk =
                  instance.world.getChunkManager().getWorldChunk(index, index2, false);
              if (worldChunk != null) {
                long longValue = worldChunk.getPos().toLong();
                hashSet.add(longValue);
                if (!this.longValues.contains(longValue)) {
                  arrayList.add(worldChunk);
                }
              }
            }
          }
        } catch (Throwable failure) {
          this.atomicBoolean.set(false);
          return;
        }
        this.remove(hashSet);
        this.getPackedX(chunkPos2);
        if (arrayList.isEmpty()) {
          this.atomicBoolean.set(false);
        } else {
          ((java.util.List) arrayList)
              .sort(
                  Comparator.comparingInt(
                      value ->
                          this.computeCount(
                              chunkPos2, ((net.minecraft.world.chunk.WorldChunk) value).getPos())));
          this.executorService.execute(
              () -> {
                try {
                  for (WorldChunk worldChunk2 :
                      (java.lang.Iterable<WorldChunk>) (java.lang.Iterable<?>) arrayList) {
                    this.scanChunk(worldChunk2);
                    this.longValues.add(worldChunk2.getPos().toLong());
                  }
                } finally {
                  this.atomicBoolean.set(false);
                }
              });
        }
      } else {
        this.atomicBoolean.set(false);
      }
    }
  }

  private void scanChunk(WorldChunk worldChunk) {
    var blocks2 = this.blocks;
    if (!blocks2.isEmpty() && instance.world != null) {
      int bottomSectionCoord = instance.world.getBottomSectionCoord();
      ChunkPos pos = worldChunk.getPos();
      long longValue = pos.toLong();
      var set = this.blockPossByLong.get(longValue);
      HashSet hashSet = new HashSet();
      Block block2 = null;
      BlockPos blockPos = null;
      ChunkSection[] sectionArray = worldChunk.getSectionArray();
      for (int index = 0; index < sectionArray.length; index++) {
        ChunkSection chunkSection = sectionArray[index];
        if (chunkSection != null && !chunkSection.isEmpty()) {
          int intValue = (bottomSectionCoord + index) * 16;
          if (intValue + 16 > -63
              && intValue <= -10
              && chunkSection
                  .getBlockStateContainer()
                  .hasAny(blockState -> blocks2.contains(blockState.getBlock()))) {
            for (int index2 = 0; index2 < 16; index2++) {
              for (int index3 = 0; index3 < 16; index3++) {
                for (int index4 = 0; index4 < 16; index4++) {
                  int intValue2 = intValue + index4;
                  if (intValue2 >= -63 && intValue2 <= -10) {
                    Block block3 = chunkSection.getBlockState(index2, index4, index3).getBlock();
                    if (blocks2.contains(block3)) {
                      BlockPos blockPos2 =
                          new BlockPos(
                              pos.getStartX() + index2, intValue2, pos.getStartZ() + index3);
                      hashSet.add(blockPos2);
                      this.blocksByBlockPos.put(blockPos2, block3);
                      if (block2 == null && (set == null || !set.contains(blockPos2))) {
                        block2 = block3;
                        blockPos = blockPos2;
                      }
                    }
                  }
                }
              }
            }
          }
        }
      }
      if (set != null && !hashSet.isEmpty()) {
        for (BlockPos blockPos3 : (java.lang.Iterable<BlockPos>) (java.lang.Iterable<?>) set) {
          if (!hashSet.contains(blockPos3)) {
            this.blocksByBlockPos.remove(blockPos3);
          }
        }
      }
      if (!hashSet.isEmpty()) {
        this.blockPossByLong.put(longValue, hashSet);
        if (block2 != null) {
          this.maybeNotify(longValue, block2, blockPos);
        }
      }
    }
  }

  private void maybeNotify(long longValue, Block value, BlockPos blockPos) {
    if (this.notifySetting.getValue() && instance.player != null && blockPos != null) {
      long longValue2 = System.currentTimeMillis();
      long orDefault = this.longValuesByLong.getOrDefault(longValue, 0L);
      if (longValue2 - orDefault >= 900L) {
        this.longValuesByLong.put(longValue, longValue2);
        Identifier id = Registries.BLOCK.getId(value);
        String string = id != null ? id.toString() : "unknown";
        BlockPos blockPos2 = blockPos;
        instance.execute(
            () -> {
              if (instance.player != null) {
                instance.player.sendMessage(
                    Text.literal("[Chunk] ")
                        .formatted(Formatting.GRAY)
                        .append(Text.literal(string).formatted(Formatting.WHITE))
                        .append(Text.literal(" at (").formatted(Formatting.GRAY))
                        .append(
                            Text.literal(
                                    blockPos2.getX()
                                        + ", "
                                        + blockPos2.getY()
                                        + ", "
                                        + blockPos2.getZ())
                                .formatted(Formatting.WHITE))
                        .append(Text.literal(")").formatted(Formatting.GRAY)),
                    false);
              }
            });
      }
    }
  }

  private void clear() {
    this.blockPossByLong.clear();
    this.blocksByBlockPos.clear();
    this.longValuesByLong.clear();
    this.longValues.clear();
  }

  private void remove(long longValue) {
    this.longValues.remove(longValue);
  }

  private void remove(Set set) {
    ArrayList arrayList = new ArrayList();
    for (Long longValue : this.blockPossByLong.keySet()) {
      if (!set.contains(longValue)) {
        arrayList.add(longValue);
      }
    }
    for (Long longValue2 : (java.lang.Iterable<Long>) (java.lang.Iterable<?>) arrayList) {
      long longValue3 = longValue2;
      this.removeForBlockPossByLong(longValue3);
      this.longValuesByLong.remove(longValue2);
      this.longValues.remove(longValue2);
    }
  }

  private void getPackedX(ChunkPos chunkPos2) {
    ArrayList arrayList = new ArrayList();
    for (Long pos : this.blockPossByLong.keySet()) {
      ChunkPos chunkPos3 = new ChunkPos(ChunkPos.getPackedX(pos), ChunkPos.getPackedZ(pos));
      if (Math.abs(chunkPos3.x - chunkPos2.x) > 20 || Math.abs(chunkPos3.z - chunkPos2.z) > 20) {
        arrayList.add(pos);
      }
    }
    for (Long longValue : (java.lang.Iterable<Long>) (java.lang.Iterable<?>) arrayList) {
      long longValue2 = longValue;
      this.removeForBlockPossByLong(longValue2);
      this.longValuesByLong.remove(longValue);
    }
  }

  private void removeForBlockPossByLong(long longValue) {
    var set = this.blockPossByLong.remove(longValue);
    if (set != null) {
      set.forEach(this.blocksByBlockPos::remove);
    }
  }

  private Color getRed(Block value, int intValue) {
    Color color = this.colorsByBlock.get(value);
    if (color != null) {
      return new Color(color.getRed(), color.getGreen(), color.getBlue(), intValue);
    } else {
      Identifier id = Registries.BLOCK.getId(value);
      String text = id == null ? "" : id.getPath();
      if (value == Blocks.SPAWNER) {
        return new Color(138, 126, 166, intValue);
      } else if (text.contains("diamond")) {
        return new Color(0, 255, 255, intValue);
      } else if (text.contains("ancient_debris")) {
        return new Color(196, 120, 72, intValue);
      } else if (text.contains("emerald")) {
        return new Color(0, 255, 127, intValue);
      } else if (text.contains("gold")) {
        return new Color(255, 215, 0, intValue);
      } else if (text.contains("iron")) {
        return new Color(213, 213, 213, intValue);
      } else if (text.contains("redstone")) {
        return new Color(255, 70, 70, intValue);
      } else if (text.contains("lapis")) {
        return new Color(70, 110, 255, intValue);
      } else if (text.contains("chest")) {
        return new Color(210, 140, 60, intValue);
      } else {
        return text.contains("barrel")
            ? new Color(200, 130, 100, intValue)
            : new Color(177, 92, 255, intValue);
      }
    }
  }

  public void clear(Map<Block, Color> map) {
    this.colorsByBlock.clear();
    for (Entry entry : map.entrySet()) {
      if (entry.getKey() != null && entry.getValue() != null) {
        this.colorsByBlock.put((Block) entry.getKey(), (Color) entry.getValue());
      }
    }
    ModuleManager.INSTANCE.write();
  }

  public Map<Block, Color> getMap() {
    return new LinkedHashMap<>(this.colorsByBlock);
  }

  private int computeCount(ChunkPos chunkPos2, ChunkPos chunkPos3) {
    int intValue = chunkPos3.x - chunkPos2.x;
    int intValue2 = chunkPos3.z - chunkPos2.z;
    return intValue * intValue + intValue2 * intValue2;
  }

  private static int max(int intValue) {
    return Math.max(0, Math.min(255, intValue));
  }

  private static final class Marker {
    final double distance;
    final double primaryDistance;
    final double secondaryDistance;
    final double tertiaryDistance;
    final Block block;

    Marker(
        double distance2,
        double primaryDistance2,
        double secondaryDistance2,
        double tertiaryDistance2,
        Block block2) {
      this.distance = distance2;
      this.primaryDistance = primaryDistance2;
      this.secondaryDistance = secondaryDistance2;
      this.tertiaryDistance = tertiaryDistance2;
      this.block = block2;
    }
  }
}
