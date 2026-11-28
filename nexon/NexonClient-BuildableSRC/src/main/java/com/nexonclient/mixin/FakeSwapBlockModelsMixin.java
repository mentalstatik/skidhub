package com.nexonclient.mixin;

import com.nexonclient.render.FakeSwaps;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.client.render.block.BlockModels;
import net.minecraft.client.render.model.BlockStateModel;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({BlockModels.class})
public class FakeSwapBlockModelsMixin {
   private static boolean nexon$resolving = false;

   @Inject(
      method = {"getModel"},
      at = {@At("HEAD")},
      cancellable = true,
      require = 0
   )
   private void nexon$swapModel(BlockState state, CallbackInfoReturnable<BlockStateModel> cir) {
      if (!nexon$resolving) {
         Block to = FakeSwaps.blockFor(state);
         if (to != null) {
            nexon$resolving = true;

            try {
               cir.setReturnValue(((BlockModels)(Object)this).getModel(to.getDefaultState()));
            } finally {
               nexon$resolving = false;
            }
         }
      }
   }
}
