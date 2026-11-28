package dev.sober.mixin;

import java.util.SequencedMap;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.VertexConsumerProvider.Immediate;
import net.minecraft.client.util.BufferAllocator;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(Immediate.class)
public interface ImmediateAccessor {
   @Accessor("layerBuffers")
   SequencedMap<RenderLayer, BufferAllocator> sober$layerBuffers();
}
