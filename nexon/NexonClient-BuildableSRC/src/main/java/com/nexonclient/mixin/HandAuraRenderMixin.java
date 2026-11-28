package com.nexonclient.mixin;

import com.nexonclient.modules.render.HandAuraModule;
import net.minecraft.client.render.GameRenderer;
import net.minecraft.client.render.RenderTickCounter;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({GameRenderer.class})
public class HandAuraRenderMixin {
   @Inject(
      method = {"renderWorld(Lnet/minecraft/client/render/RenderTickCounter;)V"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/render/command/RenderDispatcher;render()V"
      )},
      require = 0
   )
   private void nexon$handAuraBegin(RenderTickCounter tick, CallbackInfo ci) {
      HandAuraModule.begin();
   }

   @Inject(
      method = {"renderWorld(Lnet/minecraft/client/render/RenderTickCounter;)V"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/render/command/RenderDispatcher;render()V",
         shift = Shift.AFTER
      )},
      require = 0
   )
   private void nexon$handAuraEnd(RenderTickCounter tick, CallbackInfo ci) {
      HandAuraModule.end();
   }

   @Inject(
      method = {"renderWorld(Lnet/minecraft/client/render/RenderTickCounter;)V"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/render/VertexConsumerProvider$Immediate;draw()V",
         shift = Shift.AFTER
      )},
      require = 0
   )
   private void nexon$handAuraDraw(RenderTickCounter tick, CallbackInfo ci) {
      HandAuraModule.drawGlow();
   }
}
