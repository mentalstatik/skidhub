package water.client.module.features;

import java.awt.Color;
import java.util.ArrayDeque;
import java.util.Map;
import java.util.Objects;
import java.util.Queue;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.client.render.Camera;
import net.minecraft.client.render.RenderLayers;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.VertexConsumerProvider.Immediate;
import net.minecraft.client.util.BufferAllocator;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.client.util.math.MatrixStack.Entry;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.BlockPos.Mutable;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.chunk.ChunkSection;
import net.minecraft.world.chunk.WorldChunk;
import org.lwjgl.opengl.GL11;
import water.client.internal.SettingValue;
import water.client.internal.StorageRenderer;
import water.client.module.FeatureCategory;
import water.client.module.FeatureModule;

public final class HoleESPModule extends FeatureModule {
  private final SettingValue<Double> fillAlphaSetting =
      new SettingValue<>("Fill Alpha", 60.0, 0.0, 255.0);
  private final SettingValue<Color> colorSetting =
      new SettingValue<>("Color", new Color(255, 100, 0));
  private final SettingValue<Double> rangeSetting = new SettingValue<>("Range", 64.0, 16.0, 128.0);
  private final SettingValue<Boolean> gradientFillSetting =
      new SettingValue<>("Gradient Fill", true);
  private final Map<Long, HoleESPModule.HoleKey> holeKeysByLong = new ConcurrentHashMap<>();
  private final Queue<Long> longValues = new ArrayDeque<>();
  private final Set<Long> longValuesSet = ConcurrentHashMap.newKeySet();
  private final Set<HoleESPModule.Hole> holes = ConcurrentHashMap.newKeySet();
  private ExecutorService executorService;
  private ClientWorld clientWorld;
  private static final long o = 500L;

  public HoleESPModule() {
    super("Hole ESP", FeatureCategory.RENDER);
    this.addSetting(this.fillAlphaSetting);
    this.addSetting(this.colorSetting);
    this.addSetting(this.rangeSetting);
    this.addSetting(this.gradientFillSetting);
  }

  @Override
  public void onEnable() {
    this.clientWorld = instance.world;
    this.ensureExecutor();
    this.clear();
  }

  @Override
  public void onDisable() {
    this.resetExecutorService();
    this.clear();
    this.clientWorld = null;
  }

  @Override
  public void onTick() {
    if (instance.world != null && instance.player != null) {
      if (instance.world != this.clientWorld) {
        this.clientWorld = instance.world;
        this.clear();
      }
      this.ensureExecutor();
      this.updateChunks();
    }
  }

  @Override
  public void onRender(MatrixStack matrixStack, float floatValue) {
    if (instance.world != null && instance.player != null && !this.holes.isEmpty()) {
      Camera camera = StorageRenderer.getCamera();
      if (camera != null) {
        Vec3d methods = StorageRenderer.getMethods(camera);
        double value = this.fillAlphaSetting.getValue();
        int intValue = this.clamp(value);
        boolean value2 = this.gradientFillSetting.getValue();
        BufferAllocator buffer = new BufferAllocator(2097152);
        Immediate immediate = VertexConsumerProvider.immediate(buffer);
        VertexConsumer buffer2 = immediate.getBuffer(RenderLayers.debugFilledBox());
        Entry matrix = matrixStack.peek();
        boolean flag = false;
        for (HoleESPModule.Hole hole : this.holes) {
          hole.matchesState();
          Box box2 = hole.box;
          if (StorageRenderer.matchesDistance(
              box2.minX, box2.minY, box2.minZ, box2.maxX, box2.maxY, box2.maxZ)) {
            Color value3 = this.colorSetting.getValue();
            Color red = this.getRed(value3, intValue);
            Box box3 =
                new Box(
                    box2.minX - methods.x,
                    box2.minY - methods.y,
                    box2.minZ - methods.z,
                    box2.maxX - methods.x,
                    box2.maxY - methods.y,
                    box2.maxZ - methods.z);
            if (value2) {
              this.lerp(buffer2, matrix, box3, value3, intValue);
            } else {
              this.applyHoleESPModule(buffer2, matrix, box3, this.getAlpha(red));
            }
            flag = true;
          }
        }
        if (!flag) {
          buffer.close();
        } else {
          boolean flag2 = GL11.glIsEnabled(2929);
          GL11.glDisable(2929);
          GL11.glDepthMask(false);
          try {
            immediate.draw();
          } finally {
            GL11.glDepthMask(true);
            if (flag2) {
              GL11.glEnable(2929);
            }
            buffer.close();
          }
        }
      }
    }
  }

  private void applyHoleESPModule(VertexConsumer vertexConsumer, Entry matrix, Box box2, int argb) {
    float x = (float) box2.minX;
    float y = (float) box2.minY;
    float z = (float) box2.minZ;
    float x2 = (float) box2.maxX;
    float y2 = (float) box2.maxY;
    float z2 = (float) box2.maxZ;
    this.applyHoleESPModule(vertexConsumer, matrix, x, y, z, x2, y, z, x2, y, z2, x, y, z2, argb);
    this.applyHoleESPModule(
        vertexConsumer, matrix, x, y2, z, x, y2, z2, x2, y2, z2, x2, y2, z, argb);
    this.applyHoleESPModule(vertexConsumer, matrix, x, y, z, x, y2, z, x2, y2, z, x2, y, z, argb);
    this.applyHoleESPModule(
        vertexConsumer, matrix, x, y, z2, x2, y, z2, x2, y2, z2, x, y2, z2, argb);
    this.applyHoleESPModule(vertexConsumer, matrix, x, y, z, x, y, z2, x, y2, z2, x, y2, z, argb);
    this.applyHoleESPModule(
        vertexConsumer, matrix, x2, y, z, x2, y2, z, x2, y2, z2, x2, y, z2, argb);
  }

  private void lerp(
      VertexConsumer vertexConsumer, Entry matrix, Box box2, Color color, int intValue) {
    double value = Math.max(0.001, box2.maxY - box2.minY);
    int intValue2 = Math.max(1, MathHelper.ceil(value));
    int intValue3 = Math.max(6, Math.round(intValue * 0.18F));
    float x = (float) box2.minX;
    float z = (float) box2.minZ;
    float x2 = (float) box2.maxX;
    float z2 = (float) box2.maxZ;
    int argb = 0;
    int argb2 = 0;
    for (int index = 0; index < intValue2; index++) {
      double delta = (double) index / intValue2;
      double delta2 = (double) (index + 1) / intValue2;
      float y = (float) MathHelper.lerp(delta, box2.minY, box2.maxY);
      float y2 = (float) MathHelper.lerp(delta2, box2.minY, box2.maxY);
      float floatValue = 1.0F - (float) index / Math.max(1, intValue2 - 1);
      float floatValue2 = 1.0F - (float) (index + 1) / Math.max(1, intValue2);
      int intValue4 = Math.max(intValue3, Math.round(intValue * floatValue));
      Color red = this.getRed(color, intValue4);
      int alpha = this.getAlpha(red);
      int intValue5 = Math.max(intValue3, Math.round(intValue * floatValue2));
      Color red2 = this.getRed(color, intValue5);
      int alpha2 = this.getAlpha(red2);
      if (index == 0) {
        argb2 = alpha;
      }
      if (index == intValue2 - 1) {
        argb = alpha2;
      }
      this.applyHoleESPModule(
          vertexConsumer, matrix, x, y, z, x, y2, z, x2, y2, z, x2, y, z, alpha, alpha2);
      this.applyHoleESPModule(
          vertexConsumer, matrix, x, y, z2, x2, y, z2, x2, y2, z2, x, y2, z2, alpha, alpha2);
      this.applyHoleESPModule(
          vertexConsumer, matrix, x, y, z, x, y, z2, x, y2, z2, x, y2, z, alpha, alpha2);
      this.applyHoleESPModule(
          vertexConsumer, matrix, x2, y, z, x2, y2, z, x2, y2, z2, x2, y, z2, alpha, alpha2);
    }
    this.applyHoleESPModule(
        vertexConsumer,
        matrix,
        x,
        (float) box2.maxY,
        z,
        x,
        (float) box2.maxY,
        z2,
        x2,
        (float) box2.maxY,
        z2,
        x2,
        (float) box2.maxY,
        z,
        argb);
    this.applyHoleESPModule(
        vertexConsumer,
        matrix,
        x,
        (float) box2.minY,
        z,
        x2,
        (float) box2.minY,
        z,
        x2,
        (float) box2.minY,
        z2,
        x,
        (float) box2.minY,
        z2,
        argb2);
  }

  private void applyHoleESPModule(
      VertexConsumer vertexConsumer,
      Entry matrix,
      float x,
      float y,
      float z,
      float x2,
      float y2,
      float z2,
      float x3,
      float y3,
      float z3,
      float x4,
      float y4,
      float z4,
      int argb,
      int argb2) {
    vertexConsumer.vertex(matrix, x, y, z).color(argb);
    vertexConsumer.vertex(matrix, x2, y2, z2).color(argb2);
    vertexConsumer.vertex(matrix, x3, y3, z3).color(argb2);
    vertexConsumer.vertex(matrix, x4, y4, z4).color(argb);
  }

  private void applyHoleESPModule(
      VertexConsumer vertexConsumer,
      Entry matrix,
      float x,
      float y,
      float z,
      float x2,
      float y2,
      float z2,
      float x3,
      float y3,
      float z3,
      float x4,
      float y4,
      float z4,
      int argb) {
    vertexConsumer.vertex(matrix, x, y, z).color(argb);
    vertexConsumer.vertex(matrix, x2, y2, z2).color(argb);
    vertexConsumer.vertex(matrix, x3, y3, z3).color(argb);
    vertexConsumer.vertex(matrix, x4, y4, z4).color(argb);
  }

  private void updateChunks() {
    if (instance.world != null && instance.player != null) {
      for (HoleESPModule.HoleKey holeKey : this.holeKeysByLong.values()) {
        holeKey.enabled = false;
      }
      int intValue = Math.max(1, this.clamp() / 16);
      int x = instance.player.getChunkPos().x;
      int z = instance.player.getChunkPos().z;
      for (int index = x - intValue; index <= x + intValue; index++) {
        for (int index2 = z - intValue; index2 <= z + intValue; index2++) {
          WorldChunk worldChunk =
              instance.world.getChunkManager().getWorldChunk(index, index2, false);
          if (worldChunk != null) {
            long longValue = ChunkPos.toLong(index, index2);
            HoleESPModule.HoleKey holeKey2 = this.holeKeysByLong.get(longValue);
            if (holeKey2 != null) {
              holeKey2.enabled = true;
            } else if (this.longValuesSet.add(longValue)) {
              this.longValues.add(longValue);
            }
          }
        }
      }
      this.processChunkQueue();
      this.holeKeysByLong.entrySet().removeIf(entry -> !entry.getValue().enabled);
      var set = this.holeKeysByLong.keySet();
      this.holes.removeIf(hole -> !this.canCenter(hole.box, set));
    }
  }

  private boolean canCenter(Box box2, Set<Long> set) {
    int chunkX = (int) Math.floor(box2.getCenter().x) >> 4;
    int chunkZ = (int) Math.floor(box2.getCenter().z) >> 4;
    return set.contains(ChunkPos.toLong(chunkX, chunkZ));
  }

  private void processChunkQueue() {
    if (this.executorService != null && instance.world != null) {
      int index = 0;
      while (!this.longValues.isEmpty() && index < 200) {
        Long pos = this.longValues.poll();
        if (pos != null) {
          this.longValuesSet.remove(pos);
          int packedX = ChunkPos.getPackedX(pos);
          int packedZ = ChunkPos.getPackedZ(pos);
          WorldChunk worldChunk =
              instance.world.getChunkManager().getWorldChunk(packedX, packedZ, false);
          if (worldChunk != null) {
            this.holeKeysByLong.put(pos, new HoleESPModule.HoleKey(packedX, packedZ));
            this.executorService.execute(
                () -> {
                  this.getBottomY(worldChunk);
                });
            index++;
          }
        }
      }
    }
  }

  private void getBottomY(WorldChunk worldChunk) {
    ClientWorld world = instance.world;
    if (world != null && world == this.clientWorld && this.isEnabled()) {
      ChunkSection[] sectionArray = worldChunk.getSectionArray();
      int bottomY = world.getBottomY();
      int intValue = world.getBottomY() + world.getHeight();
      int intValue2 = bottomY;
      for (ChunkSection chunkSection : sectionArray) {
        if (chunkSection != null && !chunkSection.isEmpty()) {
          for (int index = 0; index < 16; index++) {
            for (int index2 = 0; index2 < 16; index2++) {
              for (int index3 = 0; index3 < 16; index3++) {
                int intValue3 = intValue2 + index3;
                if (intValue3 > bottomY && intValue3 < intValue) {
                  BlockPos blockPos =
                      new BlockPos(
                          worldChunk.getPos().getStartX() + index2,
                          intValue3,
                          worldChunk.getPos().getStartZ() + index);
                  this.getY(blockPos);
                  this.getYForHoles(blockPos);
                }
              }
            }
          }
        }
        intValue2 += 16;
      }
    }
  }

  private void getY(BlockPos blockPos) {
    if (this.canBlockStateWithBlockPos(blockPos)) {
      BlockPos blockPos2 = blockPos.up();
      if (!this.canBlockStateWithBlockPos(blockPos2)) {
        Mutable blockPos3 = blockPos.mutableCopy();
        while (true) {
          if (!this.canBlockStateWithBlockPos(blockPos3)) {
            int intValue = blockPos.getY() - blockPos3.getY();
            if (intValue < this.getCount()) {
              return;
            }
            Box box2 =
                new Box(
                    blockPos.getX(),
                    blockPos3.getY() + 1,
                    blockPos.getZ(),
                    blockPos.getX() + 1,
                    blockPos.getY() + 1,
                    blockPos.getZ() + 1);
            if (!this.matchesBox(box2)) {
              this.holes.add(new HoleESPModule.Hole(box2, intValue, true));
            }
            return;
          }
          blockPos3.move(Direction.DOWN);
        }
      }
    }
  }

  private void getYForHoles(BlockPos blockPos) {
    if (this.canBlockStateAndEast(blockPos)) {
      BlockPos blockPos2 = blockPos.up();
      if (!this.canBlockStateAndEast(blockPos2)) {
        Mutable blockPos3 = blockPos.mutableCopy();
        while (true) {
          if (!this.canBlockStateAndEast(blockPos3)) {
            int intValue = blockPos.getY() - blockPos3.getY();
            if (intValue >= this.getCount()) {
              Box box2 =
                  new Box(
                      blockPos.getX(),
                      blockPos3.getY() + 1,
                      blockPos.getZ(),
                      blockPos.getX() + 3,
                      blockPos.getY() + 1,
                      blockPos.getZ() + 1);
              if (!this.matchesBox(box2)) {
                this.holes.add(new HoleESPModule.Hole(box2, intValue, false));
              }
            }
            break;
          }
          blockPos3.move(Direction.DOWN);
        }
      }
    }
    if (this.canBlockStateAndSouth(blockPos)) {
      BlockPos blockPos4 = blockPos.up();
      if (!this.canBlockStateAndSouth(blockPos4)) {
        Mutable blockPos5 = blockPos.mutableCopy();
        while (true) {
          if (!this.canBlockStateAndSouth(blockPos5)) {
            int intValue2 = blockPos.getY() - blockPos5.getY();
            if (intValue2 >= this.getCount()) {
              Box box3 =
                  new Box(
                      blockPos.getX(),
                      blockPos5.getY() + 1,
                      blockPos.getZ(),
                      blockPos.getX() + 1,
                      blockPos.getY() + 1,
                      blockPos.getZ() + 3);
              if (!this.matchesBox(box3)) {
                this.holes.add(new HoleESPModule.Hole(box3, intValue2, false));
              }
            }
            break;
          }
          blockPos5.move(Direction.DOWN);
        }
      }
    }
  }

  private boolean matchesBox(Box box2) {
    for (HoleESPModule.Hole hole : this.holes) {
      if (hole.box.equals(box2) || hole.box.intersects(box2)) {
        return true;
      }
    }
    return false;
  }

  private boolean canBlock(BlockState blockState) {
    return blockState.getBlock() == Blocks.OAK_LEAVES
        || blockState.getBlock() == Blocks.SPRUCE_LEAVES
        || blockState.getBlock() == Blocks.BIRCH_LEAVES
        || blockState.getBlock() == Blocks.JUNGLE_LEAVES
        || blockState.getBlock() == Blocks.ACACIA_LEAVES
        || blockState.getBlock() == Blocks.DARK_OAK_LEAVES
        || blockState.getBlock() == Blocks.CHERRY_LEAVES
        || blockState.getBlock() == Blocks.MANGROVE_LEAVES
        || blockState.getBlock() == Blocks.AZALEA_LEAVES
        || blockState.getBlock() == Blocks.FLOWERING_AZALEA_LEAVES
        || blockState.getBlock() == Blocks.GLASS
        || blockState.getBlock() == Blocks.GLASS_PANE
        || blockState.getBlock() == Blocks.VINE
        || blockState.getBlock() == Blocks.CAVE_VINES
        || blockState.getBlock() == Blocks.CAVE_VINES_PLANT
        || blockState.getBlock() == Blocks.WEEPING_VINES
        || blockState.getBlock() == Blocks.WEEPING_VINES_PLANT
        || blockState.getBlock() == Blocks.TWISTING_VINES
        || blockState.getBlock() == Blocks.TWISTING_VINES_PLANT
        || blockState.getBlock() == Blocks.GLOW_LICHEN
        || blockState.getBlock() == Blocks.HANGING_ROOTS
        || blockState.getBlock() == Blocks.SPORE_BLOSSOM
        || blockState.getBlock() == Blocks.BAMBOO
        || blockState.getBlock() == Blocks.BAMBOO_SAPLING
        || blockState.getBlock() == Blocks.KELP
        || blockState.getBlock() == Blocks.KELP_PLANT
        || blockState.getBlock() == Blocks.SEAGRASS
        || blockState.getBlock() == Blocks.TALL_SEAGRASS
        || blockState.getBlock() == Blocks.SHORT_GRASS
        || blockState.getBlock() == Blocks.TALL_GRASS
        || blockState.getBlock() == Blocks.FERN
        || blockState.getBlock() == Blocks.LARGE_FERN
        || blockState.getBlock() == Blocks.SUGAR_CANE
        || blockState.getBlock() == Blocks.DEAD_BUSH
        || blockState.getBlock() == Blocks.SWEET_BERRY_BUSH;
  }

  private boolean canBlockState(BlockPos blockPos) {
    if (instance.world == null) {
      return false;
    }
    BlockState blockState = instance.world.getBlockState(blockPos);
    if (!blockState.isAir()) {
      if (!this.canBlock(blockState)) {
        return true;
      }
    }
    return false;
  }

  private boolean canBlockStateWithBlockPos(BlockPos blockPos) {
    if (this.canBlockStateForWorld(blockPos)) {
      BlockPos blockPos2 = blockPos.north();
      if (this.canBlockState(blockPos2)) {
        BlockPos blockPos3 = blockPos.south();
        if (this.canBlockState(blockPos3)) {
          BlockPos blockPos4 = blockPos.east();
          if (this.canBlockState(blockPos4)) {
            BlockPos blockPos5 = blockPos.west();
            if (this.canBlockState(blockPos5)) {
              return true;
            }
          }
        }
      }
    }
    return false;
  }

  private boolean canBlockStateAndEast(BlockPos blockPos) {
    if (this.canBlockStateForWorld(blockPos)) {
      BlockPos blockPos2 = blockPos.east();
      BlockPos blockPos3 = blockPos2;
      if (this.canBlockStateForWorld(blockPos3)) {
        blockPos2 = blockPos.east(2);
        BlockPos blockPos4 = blockPos2;
        if (this.canBlockStateForWorld(blockPos4)) {
          BlockPos blockPos5 = blockPos.north();
          if (this.canBlockState(blockPos5)) {
            BlockPos blockPos6 = blockPos.south();
            if (this.canBlockState(blockPos6)) {
              BlockPos blockPos7 = blockPos.west();
              if (this.canBlockState(blockPos7)) {
                BlockPos blockPos8 = blockPos.east(3);
                if (this.canBlockState(blockPos8)) {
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

  private boolean canBlockStateAndSouth(BlockPos blockPos) {
    if (this.canBlockStateForWorld(blockPos)) {
      BlockPos blockPos2 = blockPos.south();
      BlockPos blockPos3 = blockPos2;
      if (this.canBlockStateForWorld(blockPos3)) {
        blockPos2 = blockPos.south(2);
        BlockPos blockPos4 = blockPos2;
        if (this.canBlockStateForWorld(blockPos4)) {
          BlockPos blockPos5 = blockPos.east();
          if (this.canBlockState(blockPos5)) {
            BlockPos blockPos6 = blockPos.west();
            if (this.canBlockState(blockPos6)) {
              BlockPos blockPos7 = blockPos.north();
              if (this.canBlockState(blockPos7)) {
                BlockPos blockPos8 = blockPos.south(3);
                if (this.canBlockState(blockPos8)) {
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

  private boolean canBlockStateForWorld(BlockPos blockPos) {
    if (instance.world == null) {
      return false;
    }
    BlockState blockState = instance.world.getBlockState(blockPos);
    if (!blockState.isAir()) {
      return false;
    }
    BlockState blockState2 = instance.world.getBlockState(blockPos.down());
    BlockState blockState3 = instance.world.getBlockState(blockPos.up());
    if (!this.canBlockWithBlockState(blockState2)) {
      if (!this.canBlockWithBlockState(blockState3)) {
        if (!this.canBlockAndBlock(blockState2)) {
          if (!this.canBlockAndBlock(blockState3)) {
            return true;
          }
        }
      }
    }
    return false;
  }

  private boolean canBlockWithBlockState(BlockState blockState) {
    return blockState.getBlock() == Blocks.KELP
        || blockState.getBlock() == Blocks.KELP_PLANT
        || blockState.getBlock() == Blocks.SEAGRASS
        || blockState.getBlock() == Blocks.TALL_SEAGRASS
        || blockState.getBlock() == Blocks.VINE
        || blockState.getBlock() == Blocks.CAVE_VINES
        || blockState.getBlock() == Blocks.CAVE_VINES_PLANT
        || blockState.getBlock() == Blocks.WEEPING_VINES
        || blockState.getBlock() == Blocks.WEEPING_VINES_PLANT
        || blockState.getBlock() == Blocks.TWISTING_VINES
        || blockState.getBlock() == Blocks.TWISTING_VINES_PLANT
        || blockState.getBlock() == Blocks.GLOW_LICHEN
        || blockState.getBlock() == Blocks.HANGING_ROOTS
        || blockState.getBlock() == Blocks.SPORE_BLOSSOM;
  }

  private boolean canBlockAndBlock(BlockState blockState) {
    return blockState.getBlock() == Blocks.RAIL
        || blockState.getBlock() == Blocks.POWERED_RAIL
        || blockState.getBlock() == Blocks.DETECTOR_RAIL
        || blockState.getBlock() == Blocks.ACTIVATOR_RAIL
        || blockState.getBlock() == Blocks.OAK_FENCE
        || blockState.getBlock() == Blocks.DARK_OAK_FENCE
        || blockState.getBlock() == Blocks.SPRUCE_FENCE
        || blockState.getBlock() == Blocks.COBWEB;
  }

  private void clear() {
    this.holeKeysByLong.clear();
    this.longValues.clear();
    this.longValuesSet.clear();
    this.holes.clear();
  }

  private void ensureExecutor() {
    if (this.executorService == null || this.executorService.isShutdown()) {
      this.executorService =
          Executors.newFixedThreadPool(
              2,
              runnable -> {
                Thread thread = new Thread(runnable, "water-hole-esp");
                thread.setDaemon(true);
                return thread;
              });
    }
  }

  private void resetExecutorService() {
    ExecutorService executorService2 = this.executorService;
    this.executorService = null;
    if (executorService2 != null) {
      executorService2.shutdown();
      try {
        if (!executorService2.awaitTermination(o, TimeUnit.MILLISECONDS)) {
          executorService2.shutdownNow();
        }
      } catch (InterruptedException failure) {
        executorService2.shutdownNow();
        Thread.currentThread().interrupt();
      }
    }
  }

  private int clamp() {
    return MathHelper.clamp((int) Math.round(this.rangeSetting.getValue()), 16, 128);
  }

  private int getCount() {
    return 7;
  }

  private int clamp(double doubleValue) {
    return MathHelper.clamp((int) Math.round(doubleValue), 0, 255);
  }

  private Color getRed(Color color, int value) {
    return new Color(
        color.getRed(), color.getGreen(), color.getBlue(), MathHelper.clamp(value, 0, 255));
  }

  private int getAlpha(Color color) {
    return color.getAlpha() << 24 | color.getRed() << 16 | color.getGreen() << 8 | color.getBlue();
  }

  private static final class Hole {
    private final Box box;
    private final int count;
    private final boolean enabled;
    private final long updatedAtMillis;

    private Hole(Box box2, int count2, boolean enabled2) {
      this.box = box2;
      this.count = count2;
      this.enabled = enabled2;
      this.updatedAtMillis = System.currentTimeMillis();
    }

    private boolean matchesState() {
      return true;
    }

    @Override
    public boolean equals(Object value) {
      if (this == value) {
        return true;
      } else {
        return value instanceof HoleESPModule.Hole hole
            ? Objects.equals(this.box, hole.box)
            : false;
      }
    }

    @Override
    public int hashCode() {
      return Objects.hash(this.box);
    }
  }

  private static final class HoleKey {
    private final int count;
    private final int primaryCount;
    private boolean enabled;

    private HoleKey(int count2, int primaryCount2) {
      this.count = count2;
      this.primaryCount = primaryCount2;
      this.enabled = true;
    }
  }
}
