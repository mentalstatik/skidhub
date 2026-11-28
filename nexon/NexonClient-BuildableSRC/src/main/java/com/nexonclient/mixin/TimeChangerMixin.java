package com.nexonclient.mixin;

import com.nexonclient.modules.render.TimeChangerModule;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.world.World;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({World.class})
public abstract class TimeChangerMixin {
   @Inject(
      method = {"getTimeOfDay"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void legion$time(CallbackInfoReturnable<Long> cir) {
      if ((Object)this instanceof ClientWorld) {
         long t = TimeChangerModule.forced();
         if (t >= 0L) {
            cir.setReturnValue(t);
         }
      }
   }
}
