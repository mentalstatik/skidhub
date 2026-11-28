package com.nexonclient.mixin;

import com.nexonclient.modules.render.NameTagsModule;
import net.minecraft.entity.Entity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({Entity.class})
public abstract class NameTagsMixin {
   @Inject(
      method = {"isSneaky()Z"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void nexon$seeThroughNames(CallbackInfoReturnable<Boolean> cir) {
      if (NameTagsModule.shouldSeeThrough((Entity)(Object)this)) {
         cir.setReturnValue(false);
      }
   }

   @Inject(
      method = {"shouldRenderName()Z"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void nexon$hideVanillaNames(CallbackInfoReturnable<Boolean> cir) {
      if (NameTagsModule.shouldHideVanillaTag((Entity)(Object)this)) {
         cir.setReturnValue(false);
      }
   }
}
