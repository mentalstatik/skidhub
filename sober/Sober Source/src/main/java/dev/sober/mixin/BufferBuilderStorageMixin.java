package dev.sober.mixin;

import dev.sober.SoberClient;
import dev.sober.sky.GlintCover;
import java.util.SequencedMap;
import net.minecraft.client.render.BufferBuilderStorage;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.VertexConsumerProvider.Immediate;
import net.minecraft.client.util.BufferAllocator;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(BufferBuilderStorage.class)
public abstract class BufferBuilderStorageMixin {
   @Shadow
   @Final
   private Immediate entityVertexConsumers;

   @Inject(method = "<init>", at = @At("TAIL"), require = 0)
   private void sober$glintBuffers(int threads, CallbackInfo ci) {
      try {
         SequencedMap<RenderLayer, BufferAllocator> buffers = (((ImmediateAccessor)(Object)this.entityVertexConsumers)).sober$layerBuffers();

         for (RenderLayer layer : GlintCover.layers()) {
            buffers.putIfAbsent(layer, new BufferAllocator(layer.getExpectedBufferSize()));
         }
      } catch (RuntimeException e) {
         SoberClient.LOG.warn("Could not reserve buffers for the covering glint", e);
      }
   }
}
