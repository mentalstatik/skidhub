package com.nexonclient.mixin;

import com.nexonclient.modules.visuals.CustomSkyModule;
import net.minecraft.client.option.CloudRenderMode;
import net.minecraft.client.render.FrameGraphBuilder;
import net.minecraft.client.render.WorldRenderer;
import net.minecraft.util.math.Vec3d;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(
   value = {WorldRenderer.class},
   priority = 100,
   remap = false
)
public abstract class CloudsMixin {
   @Inject(
      method = {"method_62204(Lnet/minecraft/class_9909;Lnet/minecraft/class_4063;Lnet/minecraft/class_243;JFIF)V"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void nexon$noClouds(
      FrameGraphBuilder graph, CloudRenderMode status, Vec3d camera, long time, float tickDelta, int color, float height, CallbackInfo ci
   ) {
      if (CustomSkyModule.coversClouds()) {
         ci.cancel();
      }
   }
}
