package water.client.module.features;

import java.awt.Color;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import net.minecraft.block.Block;
import net.minecraft.block.Blocks;
import net.minecraft.client.render.Camera;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.item.ItemStack;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.s2c.play.BlockUpdateS2CPacket;
import net.minecraft.network.packet.s2c.play.ChunkDataS2CPacket;
import net.minecraft.network.packet.s2c.play.ChunkDeltaUpdateS2CPacket;
import net.minecraft.registry.Registries;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.chunk.ChunkSection;
import net.minecraft.world.chunk.WorldChunk;
import water.client.internal.BlockSelectionSetting;
import water.client.internal.NotificationManager;
import water.client.internal.SettingValue;
import water.client.internal.StorageRenderer;
import water.client.module.FeatureCategory;
import water.client.module.FeatureModule;

public final class BlockESPModule extends FeatureModule {
  private final BlockSelectionSetting blocksSetting =
      new BlockSelectionSetting("Blocks", Blocks.SPAWNER);
  private final SettingValue<Boolean> notificationSetting =
      new SettingValue<>("Notification", true);
  private final SettingValue<Boolean> tracersSetting = new SettingValue<>("Tracers", true);
  private final SettingValue<Double> tracerWeightSetting =
      new SettingValue<>("Tracer Weight", 1.0, 0.1, 5.0);
  private final SettingValue<Boolean> filledSetting = new SettingValue<>("Filled", true);
  private final SettingValue<Double> opacitySetting =
      new SettingValue<>("Opacity", 220.0, 0.0, 255.0);
  private final SettingValue<Double> fillAlphaSetting =
      new SettingValue<>("Fill Alpha", 100.0, 0.0, 255.0);
  private final SettingValue<Integer> maxRenderSetting =
      new SettingValue<>("Max Render", 500, 10, 2000);
  private final Map<Long, Set<BlockPos>> blockPossByLong = new ConcurrentHashMap<>();
  private final Map<BlockPos, Block> blocksByBlockPos = new ConcurrentHashMap<>();
  private final Map<Long, Long> longValuesByLong = new ConcurrentHashMap<>();
  private final ArrayDeque<Long> longValues = new ArrayDeque<>();
  private final Set<Long> longValuesSet = new HashSet<>();
  private final Object object = new Object();
  private final ConcurrentHashMap<Block, Color> colorsByBlock = new ConcurrentHashMap<>();
  private volatile Set<Block> blocks = Collections.emptySet();
  private long timestamp = -1L;
  private int count = 0;
  private boolean enabled = true;
  private ChunkPos chunkPos;
  private int primaryCount = -1;
  private final List<BlockESPModule.Marker> markers = new ArrayList<>();

  public BlockESPModule() {
    super("Block ESP", FeatureCategory.RENDER);
    this.addSetting(this.blocksSetting);
    this.addSetting(this.notificationSetting);
    this.addSetting(this.tracersSetting);
    this.addSetting(this.tracerWeightSetting);
    this.addSetting(this.filledSetting);
    this.addSetting(this.opacitySetting);
    this.addSetting(this.fillAlphaSetting);
    this.addSetting(this.maxRenderSetting);
  }

  @Override
  public void onEnable() {
    this.clear();
    this.timestamp = -1L;
    this.enabled = true;
    this.count = 0;
    this.chunkPos = null;
    this.primaryCount = -1;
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
        ChunkPos chunkPos2 = instance.player.getChunkPos();
        int clampedViewDistance = this.getClampedViewDistance();
        boolean flag = this.enabled || this.count % 200 == 0;
        if (flag
            || this.chunkPos == null
            || !this.chunkPos.equals(chunkPos2)
            || this.primaryCount != clampedViewDistance) {
          this.rebuildLoadedChunkQueue(flag);
          this.enabled = false;
          this.chunkPos = chunkPos2;
          this.primaryCount = clampedViewDistance;
        }
        for (int index = 0; index < 6; index++) {
          Long pos;
          synchronized (this.object) {
            pos = this.longValues.poll();
            if (pos != null) {
              this.longValuesSet.remove(pos);
            }
          }
          if (pos == null) {
            break;
          }
          int packedX = ChunkPos.getPackedX(pos);
          int packedZ = ChunkPos.getPackedZ(pos);
          WorldChunk worldChunk =
              instance.world.getChunkManager().getWorldChunk(packedX, packedZ, false);
          if (worldChunk != null) {
            this.scanChunk(worldChunk);
          }
        }
      }
    }
  }

  @Override
  public void onPacketReceive(Packet<?> packet) {
    if (instance.world != null) {
      if (packet instanceof ChunkDataS2CPacket chunkDataS2CPacket) {
        long longValue =
            ChunkPos.toLong(chunkDataS2CPacket.getChunkX(), chunkDataS2CPacket.getChunkZ());
        this.addFirst(longValue);
      } else if (packet instanceof ChunkDeltaUpdateS2CPacket chunkDeltaUpdateS2CPacket) {
        chunkDeltaUpdateS2CPacket.visitUpdates(
            (pos, blockState) -> {
              long longValue2 = new ChunkPos(pos).toLong();
              this.addFirst(longValue2);
            });
      } else if (packet instanceof BlockUpdateS2CPacket blockUpdateS2CPacket) {
        long longValue3 = new ChunkPos(blockUpdateS2CPacket.getPos()).toLong();
        this.addFirst(longValue3);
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
          int intValue = (int) Math.round(this.opacitySetting.getValue());
          int intValue2 = max(intValue);
          int intValue3 = (int) Math.round(this.fillAlphaSetting.getValue());
          int intValue4 = max(intValue3);
          int value = this.maxRenderSetting.getValue();
          double clampedViewDistanceForBlockESPModule =
              this.getClampedViewDistanceForBlockESPModule();
          double x = instance.player.getX();
          double y = instance.player.getY();
          double z = instance.player.getZ();
          this.markers.clear();
          for (Set set : this.blockPossByLong.values()) {
            for (BlockPos blockPos : (java.lang.Iterable<BlockPos>) (java.lang.Iterable<?>) set) {
              double squaredDistance = blockPos.getSquaredDistance(x, y, z);
              if (!(squaredDistance > clampedViewDistanceForBlockESPModule)) {
                Block block = this.blocksByBlockPos.get(blockPos);
                if (block != null && blocks2.contains(block)) {
                  var markers2 = this.markers;
                  double doubleValue = blockPos.getX() - methods.x;
                  double doubleValue2 = blockPos.getY() - methods.y;
                  double doubleValue3 = blockPos.getZ() - methods.z;
                  markers2.add(
                      new BlockESPModule.Marker(
                          doubleValue,
                          doubleValue2,
                          doubleValue3,
                          this.getRed(block),
                          squaredDistance));
                }
              }
            }
          }
          if (!this.markers.isEmpty()) {
            this.markers.sort(Comparator.comparingDouble(marker -> marker.tertiaryDistance));
            int intValue5 = Math.min(value, this.markers.size());
            StorageRenderer.RenderContext renderContext =
                StorageRenderer.computeRenderContext(matrixStack);
            for (int index = intValue5 - 1; index >= 0; index--) {
              BlockESPModule.Marker marker2 = this.markers.get(index);
              Color color2 = getRed(marker2.color, intValue2);
              Color color3 = getRed(marker2.color, 255);
              getRed(marker2.color, 70);
              getRed(marker2.color, 145);
              renderContext.addOutlineBox(
                  marker2.distance + 0.0625,
                  marker2.primaryDistance + 0.0625,
                  marker2.secondaryDistance + 0.0625,
                  marker2.distance + 1.0 - 0.0625,
                  marker2.primaryDistance + 1.0 - 0.0625,
                  marker2.secondaryDistance + 1.0 - 0.0625,
                  color2);
              if (this.tracersSetting.getValue()) {
                Vec3d vec3d2 =
                    new Vec3d(
                        marker2.distance + 0.5,
                        marker2.primaryDistance + 0.5,
                        marker2.secondaryDistance + 0.5);
                renderContext.addTracer(
                    color3, vec3d, vec3d2, this.tracerWeightSetting.getValue().floatValue());
              }
            }
            renderContext.getPositionMatrix();
            if (this.filledSetting.getValue() && intValue4 > 0) {
              StorageRenderer.RenderContext renderContext2 =
                  StorageRenderer.computeRenderContext(matrixStack);
              for (int index2 = intValue5 - 1; index2 >= 0; index2--) {
                BlockESPModule.Marker marker3 = this.markers.get(index2);
                renderContext2.addFilledBox(
                    marker3.distance + 0.0625,
                    marker3.primaryDistance + 0.0625,
                    marker3.secondaryDistance + 0.0625,
                    marker3.distance + 1.0 - 0.0625,
                    marker3.primaryDistance + 1.0 - 0.0625,
                    marker3.secondaryDistance + 1.0 - 0.0625,
                    getRed(marker3.color, intValue4));
              }
              renderContext2.getPositionMatrix();
            }
          }
        }
      }
    }
  }

  private static int max(int intValue) {
    return Math.max(0, Math.min(255, intValue));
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

  public boolean isBlocks(Block val$block) {
    this.copyOf();
    return this.blocksSetting.matchesBlock(val$block);
  }

  public int getBlocks() {
    this.copyOf();
    return this.blocksSetting.getCount();
  }

  public Set<Block> getSet() {
    return new LinkedHashSet<>(this.blocksSetting.unmodifiableSet());
  }

  public boolean isNotification() {
    return this.notificationSetting.getValue();
  }

  public void setNotification(boolean value) {
    this.notificationSetting.setValue(value);
  }

  public boolean isTracers() {
    return this.tracersSetting.getValue();
  }

  public void setTracers(boolean value) {
    this.tracersSetting.setValue(value);
  }

  public void setValue(Set<Block> set) {
    this.blocksSetting.setValue();
    for (Block block : set) {
      this.blocksSetting.remove(block);
    }
    this.enabled = true;
  }

  public void clear(Map<Block, Color> map) {
    this.colorsByBlock.clear();
    this.colorsByBlock.putAll(map);
  }

  public Map<Block, Color> getMap() {
    return new LinkedHashMap<>(this.colorsByBlock);
  }

  private void rebuildLoadedChunkQueue(boolean flag) {
    if (instance.world != null && instance.player != null) {
      int clampedViewDistance = this.getClampedViewDistance();
      ChunkPos chunkPos2 = instance.player.getChunkPos();
      ArrayList arrayList = new ArrayList();
      HashSet hashSet = new HashSet();
      for (int index = -clampedViewDistance; index <= clampedViewDistance; index++) {
        for (int index2 = -clampedViewDistance; index2 <= clampedViewDistance; index2++) {
          WorldChunk worldChunk =
              instance
                  .world
                  .getChunkManager()
                  .getWorldChunk(chunkPos2.x + index, chunkPos2.z + index2, false);
          if (worldChunk != null) {
            arrayList.add(worldChunk);
            hashSet.add(worldChunk.getPos().toLong());
          }
        }
      }
      ((java.util.List) arrayList)
          .sort(
              Comparator.comparingInt(
                  value ->
                      this.computeCount(
                          chunkPos2, ((net.minecraft.world.chunk.WorldChunk) value).getPos())));
      synchronized (this.object) {
        this.longValues.removeIf(longValue -> !hashSet.contains(longValue));
        this.longValuesSet.retainAll(hashSet);
        for (WorldChunk worldChunk2 :
            (java.lang.Iterable<WorldChunk>) (java.lang.Iterable<?>) arrayList) {
          long longValue2 = worldChunk2.getPos().toLong();
          if ((flag || !this.blockPossByLong.containsKey(longValue2))
              && this.longValuesSet.add(longValue2)) {
            this.longValues.addLast(longValue2);
          }
        }
      }
      this.getPackedX(chunkPos2, clampedViewDistance);
    }
  }

  private void addFirst(long longValue) {
    synchronized (this.object) {
      if (this.longValuesSet.contains(longValue)) {
        this.longValues.remove(longValue);
        this.longValues.addFirst(longValue);
      } else if (this.longValuesSet.add(longValue)) {
        this.longValues.addFirst(longValue);
      }
    }
  }

  private void scanChunk(WorldChunk worldChunk) {
    var blocks2 = this.blocks;
    if (!blocks2.isEmpty()) {
      int bottomY = instance.world.getBottomY();
      int intValue = instance.world.getBottomY() + instance.world.getHeight();
      int bottomSectionCoord = instance.world.getBottomSectionCoord();
      ChunkPos pos = worldChunk.getPos();
      long longValue = pos.toLong();
      var set = this.blockPossByLong.get(longValue);
      HashSet hashSet = new HashSet();
      Block block = null;
      BlockPos blockPos = null;
      ChunkSection[] sectionArray = worldChunk.getSectionArray();
      for (int index = 0; index < sectionArray.length; index++) {
        ChunkSection chunkSection = sectionArray[index];
        if (chunkSection != null && !chunkSection.isEmpty()) {
          int intValue2 = (bottomSectionCoord + index) * 16;
          if (intValue2 + 16 > bottomY
              && intValue2 < intValue
              && chunkSection
                  .getBlockStateContainer()
                  .hasAny(blockState -> blocks2.contains(blockState.getBlock()))) {
            for (int index2 = 0; index2 < 16; index2++) {
              for (int index3 = 0; index3 < 16; index3++) {
                for (int index4 = 0; index4 < 16; index4++) {
                  Block block2 = chunkSection.getBlockState(index2, index4, index3).getBlock();
                  if (blocks2.contains(block2)) {
                    BlockPos blockPos2 =
                        new BlockPos(
                            pos.getStartX() + index2, intValue2 + index4, pos.getStartZ() + index3);
                    hashSet.add(blockPos2);
                    this.blocksByBlockPos.put(blockPos2, block2);
                    if (block == null && (set == null || !set.contains(blockPos2))) {
                      block = block2;
                      blockPos = blockPos2;
                    }
                  }
                }
              }
            }
          }
        }
      }
      if (set != null) {
        for (BlockPos blockPos3 : (java.lang.Iterable<BlockPos>) (java.lang.Iterable<?>) set) {
          if (!hashSet.contains(blockPos3)) {
            this.blocksByBlockPos.remove(blockPos3);
          }
        }
      }
      if (hashSet.isEmpty()) {
        this.remove(longValue);
        this.longValuesByLong.remove(longValue);
      } else {
        this.blockPossByLong.put(longValue, hashSet);
        if (block != null) {
          this.getX(longValue, block, blockPos);
        }
      }
    }
  }

  private void getX(long longValue, Block block, BlockPos blockPos) {
    if (this.notificationSetting.getValue() && instance.player != null) {
      long longValue2 = System.currentTimeMillis();
      long orDefault = this.longValuesByLong.getOrDefault(longValue, 0L);
      if (longValue2 - orDefault >= 750L) {
        this.longValuesByLong.put(longValue, longValue2);
        NotificationManager INSTANCE = NotificationManager.INSTANCE;
        String text = this.getString(block) + " found";
        int x = blockPos.getX();
        int z = blockPos.getZ();
        int y = blockPos.getY();
        String text2 = "X " + x + "  Y " + y + "  Z " + z;
        ItemStack itemStack = this.computeItemStack(block);
        INSTANCE.copy(text, text2, itemStack, this.getRed(block).getRGB());
        instance.world.playSound(
            instance.player,
            instance.player.getX(),
            instance.player.getY(),
            instance.player.getZ(),
            SoundEvents.ENTITY_EXPERIENCE_ORB_PICKUP,
            SoundCategory.MASTER,
            0.6F,
            0.95F);
      }
    }
  }

  private ItemStack computeItemStack(Block block) {
    ItemStack itemStack = new ItemStack(block.asItem());
    return itemStack.isEmpty() ? ItemStack.EMPTY : itemStack;
  }

  private int computeCount(ChunkPos chunkPos2, ChunkPos chunkPos3) {
    int intValue = chunkPos3.x - chunkPos2.x;
    int intValue2 = chunkPos3.z - chunkPos2.z;
    return intValue * intValue + intValue2 * intValue2;
  }

  private int getClampedViewDistance() {
    return instance.options.getClampedViewDistance();
  }

  private double getClampedViewDistanceForBlockESPModule() {
    double doubleValue = this.getClampedViewDistance() * 16.0 + 16.0;
    return doubleValue * doubleValue;
  }

  private void getPackedX(ChunkPos chunkPos2, int intValue) {
    ArrayList arrayList = new ArrayList();
    for (Long pos : this.blockPossByLong.keySet()) {
      ChunkPos chunkPos3 = new ChunkPos(ChunkPos.getPackedX(pos), ChunkPos.getPackedZ(pos));
      if (Math.abs(chunkPos3.x - chunkPos2.x) > intValue
          || Math.abs(chunkPos3.z - chunkPos2.z) > intValue) {
        arrayList.add(pos);
      }
    }
    for (Long longValue : (java.lang.Iterable<Long>) (java.lang.Iterable<?>) arrayList) {
      long longValue2 = longValue;
      this.remove(longValue2);
      this.longValuesByLong.remove(longValue);
    }
  }

  private void remove(long longValue) {
    var set = this.blockPossByLong.remove(longValue);
    if (set != null) {
      set.forEach(this.blocksByBlockPos::remove);
    }
  }

  private Color getRed(Block value) {
    Color color2 = this.colorsByBlock.get(value);
    if (color2 != null) {
      return new Color(color2.getRed(), color2.getGreen(), color2.getBlue(), 255);
    } else {
      Identifier id = Registries.BLOCK.getId(value);
      String text = id == null ? "" : id.getPath();
      if (value == Blocks.SPAWNER) {
        return new Color(138, 126, 166, 255);
      } else if (text.contains("diamond")) {
        return new Color(0, 255, 255, 255);
      } else if (text.contains("ancient_debris")) {
        return new Color(196, 120, 72, 255);
      } else if (text.contains("emerald")) {
        return new Color(0, 255, 127, 255);
      } else if (text.contains("gold")) {
        return new Color(255, 215, 0, 255);
      } else if (text.contains("iron")) {
        return new Color(213, 213, 213, 255);
      } else if (text.contains("redstone")) {
        return new Color(255, 70, 70, 255);
      } else {
        return text.contains("lapis") ? new Color(70, 110, 255, 255) : new Color(255, 255, 0, 255);
      }
    }
  }

  private static Color getRed(Color color2, int intValue) {
    return new Color(color2.getRed(), color2.getGreen(), color2.getBlue(), intValue);
  }

  private String getString(Block value) {
    try {
      return value.getName().getString();
    } catch (Exception failure) {
      Identifier id = Registries.BLOCK.getId(value);
      return id == null ? "Block" : id.toString();
    }
  }

  private void clear() {
    this.blockPossByLong.clear();
    this.blocksByBlockPos.clear();
    this.longValuesByLong.clear();
    synchronized (this.object) {
      this.longValues.clear();
      this.longValuesSet.clear();
    }
  }

  private static final class Marker {
    final double distance;
    final double primaryDistance;
    final double secondaryDistance;
    final Color color;
    final double tertiaryDistance;

    Marker(
        double distance2,
        double primaryDistance2,
        double secondaryDistance2,
        Color color2,
        double tertiaryDistance2) {
      this.distance = distance2;
      this.primaryDistance = primaryDistance2;
      this.secondaryDistance = secondaryDistance2;
      this.color = color2;
      this.tertiaryDistance = tertiaryDistance2;
    }
  }
}
