package dev.nova.client.mixin.visual;

import dev.nova.client.config.NovaSettings;
import java.util.List;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.block.BlockState;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.block.BlockRenderManager;
import net.minecraft.client.render.model.BlockModelPart;
import net.minecraft.client.render.model.BlockStateModel;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.BlockRenderView;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Environment(EnvType.CLIENT)
@Mixin(BlockRenderManager.class)
public abstract class BlockRenderManagerRenderBlockMixin {
   @Inject(method = "renderBlock", at = @At("HEAD"), cancellable = true)
   private void onRenderBlock(
      BlockState var1, BlockPos var2, BlockRenderView var3, MatrixStack var4, VertexConsumer var5, boolean var6, List<BlockModelPart> var7, CallbackInfo var8
   ) {
      BlockState var9 = NovaSettings.A(var1);
      if (var9 != null) {
         BlockRenderManager var10 = (BlockRenderManager)(Object)this;
         BlockStateModel var11 = var10.getModels().getModel(var9);
         List var12 = var11.getParts(Random.create(var9.getRenderingSeed(var2)));
         var10.renderBlock(var9, var2, var3, var4, var5, var6, var12);
         var8.cancel();
      }
   }

   @Inject(method = "getModel", at = @At("HEAD"), cancellable = true)
   private void onGetModel(BlockState var1, CallbackInfoReturnable<BlockStateModel> var2) {
      BlockState var3 = NovaSettings.A(var1);
      if (var3 != null) {
         BlockRenderManager var4 = (BlockRenderManager)(Object)this;
         var2.setReturnValue(var4.getModels().getModel(var3));
      }
   }

   @ModifyVariable(method = "renderDamage", at = @At("HEAD"), argsOnly = true)
   private BlockState onRenderDamage(BlockState var1) {
      BlockState var2 = NovaSettings.A(var1);
      return var2 == null ? var1 : var2;
   }

   @ModifyVariable(method = "renderBlockAsEntity", at = @At("HEAD"), argsOnly = true)
   private BlockState onRenderBlockAsEntity(BlockState var1) {
      BlockState var2 = NovaSettings.A(var1);
      return var2 == null ? var1 : var2;
   }
}
