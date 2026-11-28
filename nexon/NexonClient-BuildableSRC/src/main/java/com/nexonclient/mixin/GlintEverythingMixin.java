package com.nexonclient.mixin;

import com.nexonclient.modules.visuals.CustomGlintModule;
import net.minecraft.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({ItemStack.class})
public class GlintEverythingMixin {
   @Inject(
      method = {"hasGlint()Z"},
      at = {@At("HEAD")},
      cancellable = true,
      require = 0
   )
   private void nexon$glintEverything(CallbackInfoReturnable<Boolean> cir) {
      if (CustomGlintModule.forceGlint() && !((ItemStack)(Object)this).isEmpty()) {
         cir.setReturnValue(true);
      }
   }
}
