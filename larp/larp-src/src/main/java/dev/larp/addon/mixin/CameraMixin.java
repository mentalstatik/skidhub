package dev.larp.addon.mixin;

import dev.larp.addon.hook.MixinHooks;
import net.minecraft.client.render.Camera;
import net.minecraft.entity.Entity;
import net.minecraft.world.World;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({Camera.class})
public class CameraMixin {
   public CameraMixin() {
   }

   @Inject(
      method = {"update"},
      at = {@At("TAIL")}
   )
   private void h(World var1, Entity var2, boolean var3, boolean var4, float var5, CallbackInfo var6) {
      MixinHooks.h((Camera)(Object)this, var5);
   }

   @Inject(
      method = {"clipToSpace"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void i(float var1, CallbackInfoReturnable<Float> var2) {
      MixinHooks.i(var1, var2);
   }
}
