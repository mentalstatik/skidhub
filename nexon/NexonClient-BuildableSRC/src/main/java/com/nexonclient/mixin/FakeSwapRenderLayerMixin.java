package com.nexonclient.mixin;

import com.nexonclient.render.FakeSwaps;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.client.render.BlockRenderLayer;
import net.minecraft.client.render.BlockRenderLayers;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({BlockRenderLayers.class})
public class FakeSwapRenderLayerMixin {
   private static boolean nexon$resolving = false;

   @Inject(
      method = {"getBlockLayer"},
      at = {@At("HEAD")},
      cancellable = true,
      require = 0
   )
   private static void nexon$swapLayer(BlockState state, CallbackInfoReturnable<BlockRenderLayer> cir) {
      if (!nexon$resolving) {
         Block to = FakeSwaps.blockFor(state);
         if (to != null) {
            nexon$resolving = true;

            try {
               cir.setReturnValue(BlockRenderLayers.getBlockLayer(to.getDefaultState()));
            } finally {
               nexon$resolving = false;
            }
         }
      }
   }
}
