package water.client.internal;

import java.util.Set;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.client.render.BlockRenderLayer;
import net.minecraft.client.render.BlockRenderLayers;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.registry.tag.BlockTags;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.ChunkSectionPos;
import net.minecraft.world.BlockRenderView;
import water.client.module.FeatureModule;

public final class TerrainWaveBlocks {
  private static final Set<Block> BLOCKS;
  private static final Set<Block> BLOCKSSet =
      Set.of(
          Blocks.WEEPING_VINES,
          Blocks.WEEPING_VINES_PLANT,
          Blocks.CAVE_VINES,
          Blocks.CAVE_VINES_PLANT,
          Blocks.HANGING_ROOTS,
          Blocks.SPORE_BLOSSOM,
          Blocks.PALE_HANGING_MOSS);
  private static final Set<Block> primaryBLOCKS =
      Set.of(
          Blocks.MANGROVE_PROPAGULE, Blocks.CHORUS_FLOWER, Blocks.AZALEA, Blocks.FLOWERING_AZALEA);

  private TerrainWaveBlocks() {}

  public static VertexConsumer getBlockState(
      VertexConsumer vertexConsumer2,
      BlockState state,
      BlockPos blockPos,
      BlockRenderView blockRenderView) {
    return getBlockState(
        vertexConsumer2, state, blockPos, blockRenderView, BlockRenderLayers.getBlockLayer(state));
  }

  public static VertexConsumer getBlockState(
      VertexConsumer vertexConsumer2,
      BlockState blockState,
      BlockPos blockPos,
      BlockRenderView blockRenderView,
      BlockRenderLayer blockRenderLayer) {
    if (blockRenderLayer != BlockRenderLayer.SOLID && blockRenderLayer != BlockRenderLayer.CUTOUT) {
      return vertexConsumer2;
    } else {
      int intValue = isIn(blockState);
      if (intValue == 0) {
        return vertexConsumer2;
      } else {
        float localCoord = ChunkSectionPos.getLocalCoord(blockPos.getY());
        if (intValue == 2) {
          return new TerrainWaveBlocks.WaveVertexConsumer(vertexConsumer2, 253, 0, localCoord);
        } else if (intValue == 4) {
          return new TerrainWaveBlocks.WaveVertexConsumer(vertexConsumer2, 252, 0, localCoord);
        } else if (intValue == 1) {
          BlockState blockState2 = blockRenderView.getBlockState(blockPos.down());
          boolean flag = isIn(blockState2) != 1;
          return new TerrainWaveBlocks.WaveVertexConsumer(
              vertexConsumer2, 254, flag ? 1 : 0, localCoord);
        } else {
          BlockState blockState3 = blockRenderView.getBlockState(blockPos.up());
          boolean flag2 = isIn(blockState3) != 3;
          return new TerrainWaveBlocks.WaveVertexConsumer(
              vertexConsumer2, 254, flag2 ? 2 : 0, localCoord);
        }
      }
    }
  }

  private static int isIn(BlockState blockState) {
    Block block = blockState.getBlock();
    if (primaryBLOCKS.contains(block)) {
      return 0;
    } else if (blockState.isIn(BlockTags.LEAVES)) {
      return 2;
    } else if (block == Blocks.VINE) {
      return 4;
    } else if (BLOCKSSet.contains(block)) {
      return 3;
    } else if (BLOCKS.contains(block)) {
      return 1;
    } else {
      return !blockState.isIn(BlockTags.SMALL_FLOWERS)
              && !blockState.isIn(BlockTags.CROPS)
              && !blockState.isIn(BlockTags.SAPLINGS)
              && !blockState.isIn(BlockTags.FLOWERS)
          ? 0
          : 1;
    }
  }

  static {
    Block[] blockArray;
    Block[] blockArray2 = blockArray = new Block[39];
    blockArray[0] = Blocks.SHORT_GRASS;
    blockArray2[1] = Blocks.TALL_GRASS;
    blockArray2[2] = Blocks.FERN;
    blockArray2[3] = Blocks.LARGE_FERN;
    blockArray2[4] = Blocks.DEAD_BUSH;
    blockArray2[5] = Blocks.BUSH;
    blockArray2[6] = Blocks.SHORT_DRY_GRASS;
    blockArray2[7] = Blocks.TALL_DRY_GRASS;
    blockArray2[8] = Blocks.FIREFLY_BUSH;
    blockArray2[9] = Blocks.SUGAR_CANE;
    blockArray2[10] = Blocks.BAMBOO;
    blockArray2[11] = Blocks.BAMBOO_SAPLING;
    blockArray2[12] = Blocks.SEAGRASS;
    blockArray2[13] = Blocks.TALL_SEAGRASS;
    blockArray2[14] = Blocks.KELP;
    blockArray2[15] = Blocks.KELP_PLANT;
    blockArray2[16] = Blocks.SWEET_BERRY_BUSH;
    blockArray2[17] = Blocks.NETHER_WART;
    blockArray2[18] = Blocks.CRIMSON_ROOTS;
    blockArray2[19] = Blocks.WARPED_ROOTS;
    blockArray2[20] = Blocks.NETHER_SPROUTS;
    blockArray2[21] = Blocks.CRIMSON_FUNGUS;
    blockArray2[22] = Blocks.WARPED_FUNGUS;
    blockArray2[23] = Blocks.BROWN_MUSHROOM;
    blockArray2[24] = Blocks.RED_MUSHROOM;
    blockArray2[25] = Blocks.TWISTING_VINES;
    blockArray2[26] = Blocks.TWISTING_VINES_PLANT;
    blockArray2[27] = Blocks.SMALL_DRIPLEAF;
    blockArray2[28] = Blocks.MELON_STEM;
    blockArray2[29] = Blocks.PUMPKIN_STEM;
    blockArray2[30] = Blocks.ATTACHED_MELON_STEM;
    blockArray2[31] = Blocks.ATTACHED_PUMPKIN_STEM;
    blockArray2[32] = Blocks.TORCHFLOWER_CROP;
    blockArray2[33] = Blocks.PITCHER_CROP;
    blockArray2[34] = Blocks.PITCHER_PLANT;
    blockArray2[35] = Blocks.SUNFLOWER;
    blockArray2[36] = Blocks.LILAC;
    blockArray2[37] = Blocks.ROSE_BUSH;
    blockArray2[38] = Blocks.PEONY;
    BLOCKS = Set.of(blockArray2);
  }

  public static void ensureInitialized() {}

  public static final class WaveVertexConsumer implements VertexConsumer {
    private final VertexConsumer vertexConsumer;
    private final int alpha;
    private final int count;
    private final float amount;
    private boolean enabled;

    private WaveVertexConsumer(
        VertexConsumer vertexConsumer2, int alpha2, int count2, float amount2) {
      this.vertexConsumer = vertexConsumer2;
      this.alpha = alpha2;
      this.count = count2;
      this.amount = amount2;
    }

    @Override
    public VertexConsumer color(int argb) {
      TerrainWaveBlocks.ensureInitialized();
      int argb2;
      if (this.enabled) {
        argb2 = argb & 16777215;
        argb2 |= this.alpha << 24;
      } else {
        argb2 = argb;
      }
      this.vertexConsumer.color(argb2);
      return this;
    }

    @Override
    public VertexConsumer color(int red, int green, int blue, int alpha2) {
      TerrainWaveBlocks.ensureInitialized();
      int alpha3;
      if (this.enabled) {
        alpha3 = this.alpha;
      } else {
        alpha3 = alpha2;
      }
      this.vertexConsumer.color(red, green, blue, alpha3);
      FeatureModule.ensureInitialized();
      return this;
    }

    @Override
    public VertexConsumer texture(float u, float v) {
      this.vertexConsumer.texture(u, v);
      return this;
    }

    @Override
    public VertexConsumer overlay(int u, int v) {
      this.vertexConsumer.overlay(u, v);
      return this;
    }

    @Override
    public VertexConsumer vertex(float x, float y, float z) {
      TerrainWaveBlocks.ensureInitialized();
      float floatValue = y - this.amount;
      boolean flag;
      switch (this.count) {
        case 1:
          flag = floatValue >= 0.5F;
          break;
        case 2:
          flag = floatValue <= 0.5F;
          break;
        default:
          flag = true;
      }
      this.enabled = flag;
      this.vertexConsumer.vertex(x, y, z);
      return this;
    }

    @Override
    public VertexConsumer lineWidth(float width) {
      this.vertexConsumer.lineWidth(width);
      return this;
    }

    @Override
    public VertexConsumer normal(float x, float y, float z) {
      this.vertexConsumer.normal(x, y, z);
      return this;
    }

    @Override
    public VertexConsumer light(int u, int v) {
      this.vertexConsumer.light(u, v);
      return this;
    }
  }
}
