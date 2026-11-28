package com.zenya.mixin;

import com.zenya.module.modules.render.AspectRatio;
import net.minecraft.client.render.GameRenderer;
import org.joml.Matrix4f;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.*;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(GameRenderer.class)
public abstract class AspectRatioMixin {
  @Inject(method = "getBasicProjectionMatrix", at = @At("RETURN"))
  private void frost$aspect(float fov, CallbackInfoReturnable<Matrix4f> ci) {
    var s = AspectRatio.INSTANCE;
    if (s != null && s.isEnabled() && net.minecraft.client.MinecraftClient.getInstance().world != null && !s.fullScreen()) {
      var matrix = ci.getReturnValue();
      matrix.m00(matrix.m11() / s.ratio.getValue());
    }
  }

  @ModifyArg(method = "renderWorld", at = @At(value = "INVOKE",
      target = "Lnet/minecraft/client/render/ProjectionMatrix3;set(IIF)Lcom/mojang/blaze3d/buffers/GpuBufferSlice;"), index = 0)
  private int frost$heldAspect(int width) {
    var s = AspectRatio.INSTANCE;
    if (s == null || !s.isEnabled() || s.applyTo.is("World") || s.fullScreen()) return width;
    return Math.max(1, Math.round(net.minecraft.client.MinecraftClient.getInstance().getWindow().getFramebufferHeight() * s.ratio.getValue()));
  }

}
