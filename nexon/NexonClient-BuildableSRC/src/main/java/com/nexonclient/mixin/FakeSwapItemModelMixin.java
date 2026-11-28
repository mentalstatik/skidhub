package com.nexonclient.mixin;

import com.nexonclient.render.FakeSwaps;
import net.minecraft.client.item.ItemModelManager;
import net.minecraft.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

@Mixin({ItemModelManager.class})
public class FakeSwapItemModelMixin {
   @ModifyVariable(
      method = {"update"},
      at = {@At("HEAD")},
      argsOnly = true,
      require = 0
   )
   private ItemStack nexon$swapStack(ItemStack stack) {
      ItemStack to = FakeSwaps.itemFor(stack);
      return to == null ? stack : to;
   }
}
