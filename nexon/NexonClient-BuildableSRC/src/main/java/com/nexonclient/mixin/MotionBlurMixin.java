package com.nexonclient.mixin;

import com.nexonclient.modules.visuals.MotionBlurModule;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gl.PostEffectProcessor;
import net.minecraft.client.render.DefaultFramebufferSet;
import net.minecraft.client.render.GameRenderer;
import net.minecraft.client.render.RenderTickCounter;
import net.minecraft.client.util.memory.ObjectPool;
import net.minecraft.util.Identifier;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({GameRenderer.class})
public class MotionBlurMixin {
   @Shadow
   @Final
   private MinecraftClient client;
   @Shadow
   @Final
   private ObjectPool pool;

   @Inject(
      method = {"render(Lnet/minecraft/client/render/RenderTickCounter;Z)V"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/render/GameRenderer;renderWorld(Lnet/minecraft/client/render/RenderTickCounter;)V",
         shift = Shift.AFTER
      )},
      require = 0
   )
   private void nexon$motionBlur(RenderTickCounter tickCounter, boolean tick, CallbackInfo ci) {
      Identifier id = MotionBlurModule.activeEffect();
      if (id != null && this.client.world != null) {
         try {
            PostEffectProcessor effect = this.client.getShaderLoader().loadPostEffect(id, DefaultFramebufferSet.MAIN_ONLY);
            if (effect != null) {
               effect.render(this.client.getFramebuffer(), this.pool);
            }
         } catch (RuntimeException var6) {
         }
      }
   }
}
