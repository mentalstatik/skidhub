package dev.nova.client.mixin.visual;

import dev.nova.client.config.NovaSettings;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.block.BlockState;
import net.minecraft.client.render.block.BlockModels;
import net.minecraft.client.render.model.BlockStateModel;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Environment(EnvType.CLIENT)
@Mixin(BlockModels.class)
public abstract class BlockModelsGetModelMixin {
   @Inject(method = "getModel", at = @At("HEAD"), cancellable = true)
   private void onGetModel(BlockState var1, CallbackInfoReturnable<BlockStateModel> var2) {
      BlockState var3 = NovaSettings.A(var1);
      if (var3 != null) {
         BlockModels var4 = (BlockModels)(Object)this;
         var2.setReturnValue(var4.getModel(var3));
      }
   }
}
