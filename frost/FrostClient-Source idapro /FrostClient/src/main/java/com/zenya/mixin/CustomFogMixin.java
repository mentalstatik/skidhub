package com.zenya.mixin;

import com.zenya.module.modules.render.WorldFog;
import net.minecraft.block.enums.CameraSubmersionType;
import net.minecraft.client.render.Camera;
import net.minecraft.client.render.RenderTickCounter;
import net.minecraft.client.render.fog.FogRenderer;
import net.minecraft.client.world.ClientWorld;
import org.joml.Vector4f;
import org.spongepowered.asm.mixin.*;
import org.spongepowered.asm.mixin.injection.*;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import org.spongepowered.asm.mixin.injection.invoke.arg.Args;

@Mixin(FogRenderer.class)
public abstract class CustomFogMixin {
  @Unique private boolean frost$custom;

  @Inject(
      method =
          "applyFog(Lnet/minecraft/client/render/Camera;ILnet/minecraft/client/render/RenderTickCounter;FLnet/minecraft/client/world/ClientWorld;)Lorg/joml/Vector4f;",
      at = @At("HEAD"))
  private void frost$prepare(
      Camera camera,
      int distance,
      RenderTickCounter ticks,
      float sky,
      ClientWorld world,
      CallbackInfoReturnable<Vector4f> ci) {
    frost$custom = WorldFog.active() && camera.getSubmersionType() == CameraSubmersionType.NONE;
  }

  @ModifyArgs(
      method =
          "applyFog(Lnet/minecraft/client/render/Camera;ILnet/minecraft/client/render/RenderTickCounter;FLnet/minecraft/client/world/ClientWorld;)Lorg/joml/Vector4f;",
      at =
          @At(
              value = "INVOKE",
              target =
                  "Lnet/minecraft/client/render/fog/FogRenderer;applyFog(Ljava/nio/ByteBuffer;ILorg/joml/Vector4f;FFFFFF)V"))
  private void frost$distances(Args args) {
    if (!frost$custom) return;
    var s = WorldFog.INSTANCE;
    s.update(args.get(2), args.get(3), args.get(4));
    float start = s.smoothStart(), end = s.smoothEnd();
    ((Vector4f) args.get(2)).set(s.smoothColor());
    args.set(3, start);
    args.set(4, end);
    args.set(5, start);
    args.set(6, end);
    args.set(7, end);
    args.set(8, end);
  }
}
