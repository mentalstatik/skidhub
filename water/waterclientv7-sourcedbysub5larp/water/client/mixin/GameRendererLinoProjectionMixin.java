package water.client.mixin;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.mojang.blaze3d.buffers.GpuBufferSlice;
import net.minecraft.client.render.GameRenderer;
import net.minecraft.client.render.ProjectionMatrix3;
import org.joml.Matrix4f;
import org.spongepowered.asm.mixin.injection.At;
import water.client.module.features.LinoZoomModule;

@org.spongepowered.asm.mixin.Mixin(GameRenderer.class)
public class GameRendererLinoProjectionMixin {
  @WrapMethod(method = "getBasicProjectionMatrix")
  private Matrix4f water$linoProjection(float floatValue, Operation<Matrix4f> operation) {
    return LinoZoomModule.getWindow(operation.call(floatValue));
  }

  @WrapOperation(
      method = "renderWorld",
      at =
          @At(
              value = "INVOKE",
              target =
                  "Lnet/minecraft/client/render/ProjectionMatrix3;set(IIF)Lcom/mojang/blaze3d/buffers/GpuBufferSlice;"))
  private GpuBufferSlice water$linoHandProjection(
      ProjectionMatrix3 projectionMatrix3,
      int intValue,
      int intValue2,
      float floatValue,
      Operation<GpuBufferSlice> operation) {
    return operation.call(
        projectionMatrix3, LinoZoomModule.isEnabled(intValue, intValue2), intValue2, floatValue);
  }
}
