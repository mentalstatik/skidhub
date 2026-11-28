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
import net.minecraft.block.ShulkerBoxBlock;
import net.minecraft.client.render.Camera;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.s2c.play.BlockUpdateS2CPacket;
import net.minecraft.network.packet.s2c.play.ChunkDataS2CPacket;
import net.minecraft.network.packet.s2c.play.ChunkDeltaUpdateS2CPacket;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.chunk.ChunkSection;
import net.minecraft.world.chunk.WorldChunk;
import water.client.internal.BlockSelectionSetting;
import water.client.internal.SettingValue;
import water.client.internal.StorageRenderer;
import water.client.internal.StorageTracerRenderer;
import water.client.module.FeatureCategory;
import water.client.module.FeatureModule;
import water.client.module.ModuleManager;

public final class StorageESPModule extends FeatureModule {
  public static StorageESPModule INSTANCE;
  private final SettingValue<Integer> alphaSetting = new SettingValue<>("Alpha", 125, 0, 255);
  private final SettingValue<Boolean> tracersSetting = new SettingValue<>("Tracers", false);
  private final SettingValue<Double> tracerWidthSetting =
      new SettingValue<>("Tracer Width", 0.5, 0.1, 6.0);
  private final SettingValue<Integer> tracerAlphaSetting =
      new SettingValue<>("Tracer Alpha", 125, 0, 255);
  private final BlockSelectionSetting blocksSetting = new BlockSelectionSetting("Blocks");
  private final Map<Block, Color> colorsByBlock = new ConcurrentHashMap<>();
  private final Map<Long, Set<BlockPos>> blockPossByLong = new ConcurrentHashMap<>();
  private final Map<BlockPos, Block> blocksByBlockPos = new ConcurrentHashMap<>();
  private final Set<BlockPos> blockPoss = ConcurrentHashMap.newKeySet();
  private final Set<Long> longValues = ConcurrentHashMap.newKeySet();
  private final ArrayDeque<Long> longValuesArrayDeque = new ArrayDeque<>();
  private final Set<Long> longValuesSet = new HashSet<>();
  private final Object object = new Object();
  private volatile Set<Block> blocks = Collections.emptySet();
  private long timestamp = -1L;
  private int count;
  private boolean enabled = true;
  private ChunkPos chunkPos;
  private int primaryCount = -1;
  private ClientWorld clientWorld;
  private StorageRenderer.Batch batch;
  private StorageTracerRenderer storageTracerRenderer;
  private static final List<Block> BLOCKS;

  public StorageESPModule() {
    super("Storage ESP", FeatureCategory.RENDER);
    INSTANCE = this;
    this.blocksSetting.setValue(new LinkedHashSet<>(BLOCKS));
    this.colorsByBlock.put(Blocks.CHEST, new Color(10246912));
    this.colorsByBlock.put(Blocks.TRAPPED_CHEST, new Color(13130496));
    this.colorsByBlock.put(Blocks.ENDER_CHEST, new Color(7667967));
    this.colorsByBlock.put(Blocks.SPAWNER, new Color(9076390));
    this.colorsByBlock.put(Blocks.SHULKER_BOX, new Color(8781982));
    this.colorsByBlock.put(Blocks.FURNACE, new Color(8224125));
    this.colorsByBlock.put(Blocks.BARREL, new Color(16747660));
    this.colorsByBlock.put(Blocks.ENCHANTING_TABLE, new Color(5263615));
    this.colorsByBlock.put(Blocks.PISTON, new Color(2351616));
    this.addSetting(this.alphaSetting);
    this.addSetting(this.tracersSetting);
    this.addSetting(this.tracerWidthSetting);
    this.addSetting(this.tracerAlphaSetting);
    this.addSetting(this.blocksSetting);
  }

  @Override
  public void onEnable() {
    this.clear();
    this.timestamp = -1L;
    this.updateClientWorld(null);
    this.batch = StorageRenderer.getBatchForStorageRenderer();
    this.storageTracerRenderer = new StorageTracerRenderer();
  }

  @Override
  public void onDisable() {
    this.clear();
    this.updateClientWorld(null);
    if (this.batch != null) {
      this.batch.close();
      this.batch = null;
    }
    if (this.storageTracerRenderer != null) {
      this.storageTracerRenderer.close();
      this.storageTracerRenderer = null;
    }
  }

  @Override
  public void onTick() {
    if (instance.world != null && instance.player != null) {
      if (instance.world != this.clientWorld) {
        this.clear();
        this.updateClientWorld(instance.world);
      }
      this.copyOf();
      if (this.blocks.isEmpty()) {
        this.clear();
      } else {
        this.count++;
        ChunkPos chunkPos2 = instance.player.getChunkPos();
        this.getCount();
        boolean flag = this.enabled || this.count % 200 == 0;
        if (flag
            || this.count % 20 == 0
            || this.chunkPos == null
            || !this.chunkPos.equals(chunkPos2)
            || 16 != this.primaryCount) {
          this.rebuildQueue(flag);
          this.enabled = false;
          this.chunkPos = chunkPos2;
          this.primaryCount = 16;
        }
        long longValue = System.nanoTime() + 10000000L;
        for (int index = 0; index < 96 && System.nanoTime() < longValue; index++) {
          Long pos;
          synchronized (this.object) {
            pos = this.longValuesArrayDeque.poll();
            if (pos != null) {
              this.longValuesSet.remove(pos);
            }
          }
          if (pos == null) {
            break;
          }
          WorldChunk worldChunk =
              instance
                  .world
                  .getChunkManager()
                  .getWorldChunk(ChunkPos.getPackedX(pos), ChunkPos.getPackedZ(pos), false);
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
        long pos = ChunkPos.toLong(chunkDataS2CPacket.getChunkX(), chunkDataS2CPacket.getChunkZ());
        this.getChunkPos(pos);
      } else if (packet instanceof ChunkDeltaUpdateS2CPacket chunkDeltaUpdateS2CPacket) {
        chunkDeltaUpdateS2CPacket.visitUpdates(
            (pos2, blockState) -> {
              Block block = blockState.getBlock();
              this.getChunkPos(pos2, block);
            });
      } else if (packet instanceof BlockUpdateS2CPacket blockUpdateS2CPacket) {
        BlockPos pos3 = blockUpdateS2CPacket.getPos();
        Block block2 = blockUpdateS2CPacket.getState().getBlock();
        this.getChunkPos(pos3, block2);
      }
    }
  }

  @Override
  public void onRender(MatrixStack matrixStack, float floatValue) {
    if (instance.world != null && instance.player != null && !this.blocksByBlockPos.isEmpty()) {
      if (this.batch == null) {
        this.batch = StorageRenderer.getBatchForStorageRenderer();
      }
      if (this.storageTracerRenderer == null) {
        this.storageTracerRenderer = new StorageTracerRenderer();
      }
      Camera camera = StorageRenderer.getCamera();
      if (camera != null) {
        Vec3d methods = StorageRenderer.getMethods(camera);
        Vec3d vec =
            new Vec3d(instance.player.getX(), instance.player.getY(), instance.player.getZ());
        List list = new ArrayList<>(this.blocksByBlockPos.keySet());
        list.removeIf(
            value ->
                ((net.minecraft.util.math.BlockPos) value).toCenterPos().squaredDistanceTo(vec)
                    > 65536.0);
        list.sort(
            Comparator.comparingDouble(
                value2 ->
                    ((net.minecraft.util.math.BlockPos) value2)
                        .toCenterPos()
                        .squaredDistanceTo(vec)));
        list.removeIf(
            value3 -> {
              Object value4 = this.blocksByBlockPos.get(value3);
              Block block = (Block) value4;
              return this.computeColor(block) == null;
            });
        if (list.size() > 10000) {
          list = list.subList(0, 10000);
        }
        if (this.tracersSetting.getValue() && this.tracerAlphaSetting.getValue() > 0) {
          this.storageTracerRenderer.begin(matrixStack);
          int index = 0;
          for (BlockPos blockPos : (java.lang.Iterable<BlockPos>) (java.lang.Iterable<?>) list) {
            if (index > 0 && index % 256 == 0) {
              this.storageTracerRenderer.flush();
              this.storageTracerRenderer.begin(matrixStack);
            }
            Object value5 = this.blocksByBlockPos.get(blockPos);
            Block block2 = (Block) value5;
            Color color = this.computeColor(block2);
            if (color != null) {
              this.storageTracerRenderer.addStorageTracer(
                  new Vec3d(
                      blockPos.getX() + 0.5 - methods.x,
                      blockPos.getY() + 0.45 - methods.y,
                      blockPos.getZ() + 0.5 - methods.z),
                  new Color(
                      color.getRed(),
                      color.getGreen(),
                      color.getBlue(),
                      this.tracerAlphaSetting.getValue()),
                  this.tracerWidthSetting.getValue().floatValue());
              index++;
            }
          }
          this.storageTracerRenderer.flush();
        }
        this.batch.begin(matrixStack);
        int index2 = 0;
        for (BlockPos blockPos2 : (java.lang.Iterable<BlockPos>) (java.lang.Iterable<?>) list) {
          Object value6 = this.blocksByBlockPos.get(blockPos2);
          Block block3 = (Block) value6;
          Color color2 = this.computeColor(block3);
          if (color2 != null) {
            if (index2 >= 10000) {
              break;
            }
            if (index2 > 0 && index2 % 256 == 0) {
              this.batch.flushFill();
              this.batch.begin(matrixStack);
            }
            index2++;
            double doubleValue = blockPos2.getX() - methods.x;
            double doubleValue2 = blockPos2.getY() - methods.y;
            double doubleValue3 = blockPos2.getZ() - methods.z;
            this.batch.addFilledBox(
                doubleValue + 0.1,
                doubleValue2 + 0.05,
                doubleValue3 + 0.1,
                doubleValue + 0.9,
                doubleValue2 + 0.85,
                doubleValue3 + 0.9,
                new Color(
                    color2.getRed(),
                    color2.getGreen(),
                    color2.getBlue(),
                    this.alphaSetting.getValue()));
          }
        }
        this.batch.flushFill();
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

  private void rebuildQueue(boolean flag) {
    ChunkPos chunkPos2 = instance.player.getChunkPos();
    this.getCount();
    ArrayList arrayList = new ArrayList();
    HashSet hashSet = new HashSet();
    for (int index = -16; index <= 16; index++) {
      for (int index2 = -16; index2 <= 16; index2++) {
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
                value -> {
                  int intValue =
                      ((net.minecraft.world.chunk.WorldChunk) value).getPos().x - chunkPos2.x;
                  int intValue2 =
                      ((net.minecraft.world.chunk.WorldChunk) value).getPos().z - chunkPos2.z;
                  return intValue * intValue + intValue2 * intValue2;
                }));
    synchronized (this.object) {
      this.longValuesArrayDeque.removeIf(longValue -> !hashSet.contains(longValue));
      this.longValuesSet.retainAll(hashSet);
      for (WorldChunk worldChunk2 :
          (java.lang.Iterable<WorldChunk>) (java.lang.Iterable<?>) arrayList) {
        long longValue2 = worldChunk2.getPos().toLong();
        if ((flag || !this.longValues.contains(longValue2)) && this.longValuesSet.add(longValue2)) {
          this.longValuesArrayDeque.addLast(longValue2);
        }
      }
    }
    for (Long pos : new ArrayList<>(this.longValues)) {
      int intValue3 = Math.abs(ChunkPos.getPackedX(pos) - chunkPos2.x);
      int intValue4 = Math.abs(ChunkPos.getPackedZ(pos) - chunkPos2.z);
      if (Math.max(intValue3, intValue4) >= 24) {
        long longValue3 = pos;
        this.remove(longValue3);
      }
    }
  }

  private void getChunkPos(long pos) {
    if (instance.player != null) {
      ChunkPos chunkPos2 = instance.player.getChunkPos();
      if (Math.abs(ChunkPos.getPackedX(pos) - chunkPos2.x) <= 16
          && Math.abs(ChunkPos.getPackedZ(pos) - chunkPos2.z) <= 16) {
        synchronized (this.object) {
          if (this.longValuesSet.add(pos)) {
            this.longValuesArrayDeque.addLast(pos);
          }
        }
      }
    }
  }

  private void getChunkPos(BlockPos pos, Block block) {
    if (this.blocks.contains(block)) {
      long pos2 = new ChunkPos(pos).toLong();
      this.getChunkPos(pos2);
    }
  }

  private void scanChunk(WorldChunk worldChunk) {
    var blocks2 = this.blocks;
    if (!blocks2.isEmpty()) {
      ChunkPos pos = worldChunk.getPos();
      long longValue = pos.toLong();
      var set = this.blockPossByLong.get(longValue);
      HashSet hashSet = new HashSet();
      int bottomSectionCoord = instance.world.getBottomSectionCoord();
      ChunkSection[] sectionArray = worldChunk.getSectionArray();
      for (int index = 0; index < sectionArray.length; index++) {
        ChunkSection chunkSection = sectionArray[index];
        if (chunkSection != null
            && !chunkSection.isEmpty()
            && chunkSection
                .getBlockStateContainer()
                .hasAny(blockState -> blocks2.contains(blockState.getBlock()))) {
          int intValue = (bottomSectionCoord + index) * 16;
          for (int index2 = 0; index2 < 16; index2++) {
            for (int index3 = 0; index3 < 16; index3++) {
              for (int index4 = 0; index4 < 16; index4++) {
                Block block = chunkSection.getBlockState(index2, index4, index3).getBlock();
                if (blocks2.contains(block)) {
                  BlockPos blockPos =
                      new BlockPos(
                          pos.getStartX() + index2, intValue + index4, pos.getStartZ() + index3);
                  hashSet.add(blockPos);
                  this.blocksByBlockPos.put(blockPos, block);
                  this.applyStorageESPModule(blockPos);
                }
              }
            }
          }
        }
      }
      if (set != null) {
        hashSet.addAll(set);
      }
      this.longValues.add(longValue);
      if (!hashSet.isEmpty()) {
        this.blockPossByLong.put(longValue, hashSet);
      }
    }
  }

  private int getCount() {
    return 16;
  }

  private void applyStorageESPModule(BlockPos blockPos) {
    if (this.blockPoss.contains(blockPos) || this.blockPoss.size() < 10000) {
      this.blockPoss.add(blockPos);
    }
  }

  private void remove(long longValue) {
    this.longValues.remove(longValue);
    var set = this.blockPossByLong.remove(longValue);
    if (set != null) {
      for (BlockPos blockPos : (java.lang.Iterable<BlockPos>) (java.lang.Iterable<?>) set) {
        this.blocksByBlockPos.remove(blockPos);
        this.blockPoss.remove(blockPos);
      }
    }
  }

  private void clear() {
    this.blockPossByLong.clear();
    this.blocksByBlockPos.clear();
    this.blockPoss.clear();
    this.longValues.clear();
    synchronized (this.object) {
      this.longValuesArrayDeque.clear();
      this.longValuesSet.clear();
    }
  }

  private void updateClientWorld(ClientWorld clientWorld2) {
    this.clientWorld = clientWorld2;
    this.count = 0;
    this.enabled = true;
    this.chunkPos = null;
    this.primaryCount = -1;
  }

  private Color computeColor(Block block) {
    if (block != null && this.blocks.contains(block)) {
      Color color = this.colorsByBlock.get(block);
      if (color != null) {
        return color;
      } else if (block instanceof ShulkerBoxBlock) {
        return this.colorsByBlock.get(Blocks.SHULKER_BOX);
      } else if (block == Blocks.BLAST_FURNACE || block == Blocks.SMOKER) {
        return this.colorsByBlock.get(Blocks.FURNACE);
      } else {
        return block == Blocks.STICKY_PISTON
            ? this.colorsByBlock.get(Blocks.PISTON)
            : new Color(8224125);
      }
    } else {
      return null;
    }
  }

  public Map<Block, Color> copyOfForBlocksSetting() {
    this.copyOf();
    LinkedHashMap linkedHashMap = new LinkedHashMap();
    for (Block block : this.blocksSetting.getValue()) {
      Color color = this.computeColor(block);
      if (color != null) {
        linkedHashMap.put(block, color);
      }
    }
    return linkedHashMap;
  }

  public void setBlocks(Set<Block> set) {
    this.blocksSetting.setValue(new LinkedHashSet<>(set));
    this.enabled = true;
    ModuleManager.INSTANCE.write();
  }

  public void resetTertiaryEnabled(Block val$block, Color color) {
    if (val$block != null) {
      this.colorsByBlock.put(val$block, color);
      ModuleManager.INSTANCE.write();
    }
  }

  public Map<Block, Color> getMap() {
    return new LinkedHashMap<>(this.colorsByBlock);
  }

  public void applyStorageESPModule(Map<Block, Color> map) {
    this.colorsByBlock.putAll(map);
  }

  static {
    Block[] blockArray;
    Block[] blockArray2 = blockArray = new Block[32];
    blockArray[0] = Blocks.CHEST;
    blockArray2[1] = Blocks.TRAPPED_CHEST;
    blockArray2[2] = Blocks.ENDER_CHEST;
    blockArray2[3] = Blocks.SHULKER_BOX;
    blockArray2[4] = Blocks.WHITE_SHULKER_BOX;
    blockArray2[5] = Blocks.ORANGE_SHULKER_BOX;
    blockArray2[6] = Blocks.MAGENTA_SHULKER_BOX;
    blockArray2[7] = Blocks.LIGHT_BLUE_SHULKER_BOX;
    blockArray2[8] = Blocks.YELLOW_SHULKER_BOX;
    blockArray2[9] = Blocks.LIME_SHULKER_BOX;
    blockArray2[10] = Blocks.PINK_SHULKER_BOX;
    blockArray2[11] = Blocks.GRAY_SHULKER_BOX;
    blockArray2[12] = Blocks.LIGHT_GRAY_SHULKER_BOX;
    blockArray2[13] = Blocks.CYAN_SHULKER_BOX;
    blockArray2[14] = Blocks.PURPLE_SHULKER_BOX;
    blockArray2[15] = Blocks.BLUE_SHULKER_BOX;
    blockArray2[16] = Blocks.BROWN_SHULKER_BOX;
    blockArray2[17] = Blocks.GREEN_SHULKER_BOX;
    blockArray2[18] = Blocks.RED_SHULKER_BOX;
    blockArray2[19] = Blocks.BLACK_SHULKER_BOX;
    blockArray2[20] = Blocks.BARREL;
    blockArray2[21] = Blocks.FURNACE;
    blockArray2[22] = Blocks.BLAST_FURNACE;
    blockArray2[23] = Blocks.SMOKER;
    blockArray2[24] = Blocks.SPAWNER;
    blockArray2[25] = Blocks.ENCHANTING_TABLE;
    blockArray2[26] = Blocks.PISTON;
    blockArray2[27] = Blocks.STICKY_PISTON;
    blockArray2[28] = Blocks.HOPPER;
    blockArray2[29] = Blocks.DROPPER;
    blockArray2[30] = Blocks.DISPENSER;
    blockArray2[31] = Blocks.BREWING_STAND;
    BLOCKS = List.of(blockArray2);
  }
}
