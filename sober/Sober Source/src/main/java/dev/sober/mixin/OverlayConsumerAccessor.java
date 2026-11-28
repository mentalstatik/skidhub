package dev.sober.mixin;

import net.minecraft.client.render.OverlayVertexConsumer;
import net.minecraft.client.render.VertexConsumer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(OverlayVertexConsumer.class)
public interface OverlayConsumerAccessor {
   @Accessor("delegate")
   VertexConsumer sober$delegate();
}
