package water.client.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import java.util.List;
import net.minecraft.block.BlockState;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.block.BlockRenderManager;
import net.minecraft.client.render.chunk.SectionBuilder;
import net.minecraft.client.render.model.BlockModelPart;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.BlockRenderView;
import org.spongepowered.asm.mixin.injection.At;
import water.client.internal.TerrainWaveBlocks;

@org.spongepowered.asm.mixin.Mixin(SectionBuilder.class)
public class SectionBuilderMixin {
  @WrapOperation(
      method = "build",
      at =
          @At(
              value = "INVOKE",
              target =
                  "Lnet/minecraft/client/render/block/BlockRenderManager;renderBlock(Lnet/minecraft/block/BlockState;Lnet/minecraft/util/math/BlockPos;Lnet/minecraft/world/BlockRenderView;Lnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/VertexConsumer;ZLjava/util/List;)V"),
      require = 0)
  private void waterclient_tagWavingVertices(
      BlockRenderManager blockRenderManager,
      BlockState state,
      BlockPos blockPos,
      BlockRenderView blockRenderView,
      MatrixStack matrixStack,
      VertexConsumer vertexConsumer,
      boolean flag,
      List<BlockModelPart> list,
      Operation<Void> operation) {
    VertexConsumer vertexConsumer2;
    try {
      vertexConsumer2 =
          TerrainWaveBlocks.getBlockState(vertexConsumer, state, blockPos, blockRenderView);
    } catch (Throwable failure) {
      vertexConsumer2 = vertexConsumer;
    }
    operation.call(
        blockRenderManager,
        state,
        blockPos,
        blockRenderView,
        matrixStack,
        vertexConsumer2,
        flag,
        list);
  }
}
