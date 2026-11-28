package water.client.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.fabricmc.fabric.impl.client.indigo.renderer.render.AbstractTerrainRenderContext;
import net.fabricmc.fabric.impl.client.indigo.renderer.render.BlockRenderInfo;
import net.minecraft.client.render.BlockRenderLayer;
import net.minecraft.client.render.VertexConsumer;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import water.client.internal.TerrainWaveBlocks;

@org.spongepowered.asm.mixin.Mixin(
    targets = "net/fabricmc/fabric/impl/client/indigo/renderer/render/AbstractTerrainRenderContext",
    remap = false)
public abstract class AbstractTerrainRenderContextMixin {
  @Shadow(remap = false)
  @Final
  protected BlockRenderInfo blockInfo;

  @WrapOperation(
      method = "bufferQuad",
      at =
          @At(
              value = "INVOKE",
              target =
                  "Lnet/fabricmc/fabric/impl/client/indigo/renderer/render/AbstractTerrainRenderContext;getVertexConsumer(Lnet/minecraft/client/render/BlockRenderLayer;)Lnet/minecraft/client/render/VertexConsumer;"),
      require = 0)
  private VertexConsumer waterclient_tagIndigoVertices(
      AbstractTerrainRenderContext abstractTerrainRenderContext,
      BlockRenderLayer blockRenderLayer,
      Operation<VertexConsumer> operation) {
    VertexConsumer vertexConsumer = operation.call(abstractTerrainRenderContext, blockRenderLayer);
    try {
      if (this.blockInfo != null
          && this.blockInfo.blockState != null
          && this.blockInfo.blockPos != null
          && this.blockInfo.blockView != null) {
        return TerrainWaveBlocks.getBlockState(
            vertexConsumer,
            this.blockInfo.blockState,
            this.blockInfo.blockPos,
            this.blockInfo.blockView,
            blockRenderLayer);
      }
    } catch (Throwable failure) {
    }
    return vertexConsumer;
  }

  @Unique
  private static Throwable computeThrowable(Throwable throwable) {
    return throwable;
  }
}
