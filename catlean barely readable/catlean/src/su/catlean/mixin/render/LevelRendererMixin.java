package su.catlean.mixin.render;

import com.mojang.blaze3d.buffers.GpuBufferSlice;
import com.mojang.blaze3d.framegraph.FrameGraphBuilder;
import net.minecraft.client.renderer.LevelRenderer;
import org.joml.Vector4f;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import su.catlean.event.events.render.WeatherRenderEvent;
import su.catlean.event.events.world.ApplyFogEvent;

@Mixin({LevelRenderer.class})
public class LevelRendererMixin {
   public LevelRendererMixin() {
   }

   @ModifyVariable(
      method = {"render(Lcom/mojang/blaze3d/resource/GraphicsResourceAllocator;Lnet/minecraft/client/DeltaTracker;ZLnet/minecraft/client/renderer/state/level/CameraRenderState;Lorg/joml/Matrix4fc;Lcom/mojang/blaze3d/buffers/GpuBufferSlice;Lorg/joml/Vector4f;Z)V"},
      at = @At("HEAD"),
      argsOnly = true,
      index = 7
   )
   private Vector4f getFogColorHook(Vector4f var1) {
      return ApplyFogEvent.INSTANCE.call() ? ApplyFogEvent.INSTANCE.getColorVec() : var1;
   }

   @Inject(
      method = {"addWeatherPass(Lcom/mojang/blaze3d/framegraph/FrameGraphBuilder;Lcom/mojang/blaze3d/buffers/GpuBufferSlice;)V"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void renderWeatherHook(FrameGraphBuilder var1, GpuBufferSlice var2, CallbackInfo var3) {
      if (WeatherRenderEvent.INSTANCE.call()) {
         var3.cancel();
      }
   }
}
