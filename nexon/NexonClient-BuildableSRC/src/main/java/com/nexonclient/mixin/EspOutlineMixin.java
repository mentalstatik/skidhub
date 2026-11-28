package com.nexonclient.mixin;

import com.nexonclient.render.EspOutlines;
import net.minecraft.entity.Entity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({Entity.class})
public abstract class EspOutlineMixin {
   @Inject(
      method = {"isGlowing()Z"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void nexon$espGlow(CallbackInfoReturnable<Boolean> cir) {
      if (EspOutlines.color((Entity)(Object)this) >= 0) {
         cir.setReturnValue(true);
      }
   }

   @Inject(
      method = {"getTeamColorValue()I"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void nexon$espColor(CallbackInfoReturnable<Integer> cir) {
      int c = EspOutlines.color((Entity)(Object)this);
      if (c >= 0) {
         cir.setReturnValue(c);
      }
   }
}
