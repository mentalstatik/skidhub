package dev.sober.mixin;

import net.minecraft.client.render.VertexConsumer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(targets = "net/minecraft/client/render/VertexConsumers$Dual")
public interface DualConsumerAccessor {
   @Accessor("first")
   VertexConsumer sober$first();

   @Accessor("second")
   VertexConsumer sober$second();
}
