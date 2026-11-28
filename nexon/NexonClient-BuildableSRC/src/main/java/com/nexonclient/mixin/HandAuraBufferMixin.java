package com.nexonclient.mixin;

import com.nexonclient.modules.render.HandAuraModule;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.VertexConsumerProvider.Immediate;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({Immediate.class})
public class HandAuraBufferMixin {
   @Inject(
      method = {"getBuffer(Lnet/minecraft/client/render/RenderLayer;)Lnet/minecraft/client/render/VertexConsumer;"},
      at = {@At("RETURN")},
      cancellable = true,
      require = 0
   )
   private void nexon$handAuraWrap(RenderLayer layer, CallbackInfoReturnable<VertexConsumer> cir) {
      VertexConsumer wrapped = HandAuraModule.wrap(cir.getReturnValue(), layer, this);
      if (wrapped != cir.getReturnValue()) {
         cir.setReturnValue(wrapped);
      }
   }
}
