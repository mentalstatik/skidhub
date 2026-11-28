package water.client.mixin;

import java.util.List;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.block.BlockRenderManager;
import net.minecraft.client.render.model.BlockModelPart;
import net.minecraft.client.render.model.BlockStateModel;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.BlockRenderView;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import water.client.module.features.FakeSpawnerModule;

@org.spongepowered.asm.mixin.Mixin(BlockRenderManager.class)
public class BlockRenderManagerMixin {
  @Inject(method = "renderBlock", at = @At("HEAD"), cancellable = true)
  private void water$renderSelectedBlocksAsSpawner(
      BlockState blockState,
      BlockPos pos,
      BlockRenderView world,
      MatrixStack matrices,
      VertexConsumer vertexConsumer,
      boolean cull,
      List<BlockModelPart> list,
      CallbackInfo callbackInfo) {
    if (FakeSpawnerModule.isBlocks(blockState)) {
      FakeSpawnerModule.applyFakeSpawnerModule(pos);
      BlockRenderManager blockRenderManager =
          ((net.minecraft.client.render.block.BlockRenderManager)
              (net.minecraft.client.render.block.BlockRenderManager)
                  (net.minecraft.client.render.block.BlockRenderManager)
                      (net.minecraft.client.render.block.BlockRenderManager) (Object) this);
      BlockState defaultState = Blocks.SPAWNER.getDefaultState();
      BlockStateModel model = blockRenderManager.getModel(defaultState);
      var parts = model.getParts(Random.create(pos.asLong()));
      blockRenderManager.renderBlock(
          defaultState, pos, world, matrices, vertexConsumer, cull, parts);
      callbackInfo.cancel();
    }
  }
}
