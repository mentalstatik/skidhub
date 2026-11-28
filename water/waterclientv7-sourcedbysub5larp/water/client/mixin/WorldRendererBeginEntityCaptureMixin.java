package water.client.mixin;

import com.mojang.blaze3d.buffers.GpuBufferSlice;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.Camera;
import net.minecraft.client.render.GameRenderer;
import net.minecraft.client.render.RenderTickCounter;
import net.minecraft.client.render.WorldRenderer;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.client.util.memory.ObjectAllocator;
import org.joml.Matrix4f;
import org.joml.Vector4f;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import water.client.internal.AlternateEventManager;
import water.client.internal.AlternateWorldRenderEvent;
import water.client.internal.EntityCaptureRenderer;
import water.client.internal.GlStateTracker;
import water.client.internal.WorldGeometryRenderEvent;
import water.client.internal.WorldRenderBuffers;

@Environment(EnvType.CLIENT)
@org.spongepowered.asm.mixin.Mixin(WorldRenderer.class)
public class WorldRendererBeginEntityCaptureMixin {
  @Inject(method = "render", at = @At("HEAD"))
  private void beginEntityCapture(
      ObjectAllocator objectAllocator,
      RenderTickCounter renderTickCounter,
      boolean flag,
      Camera camera,
      Matrix4f matrix4f,
      Matrix4f matrix4f2,
      Matrix4f matrix4f3,
      GpuBufferSlice gpuBufferSlice,
      Vector4f vector4f,
      boolean flag2,
      CallbackInfo callbackInfo) {
    EntityCaptureRenderer.getINSTANCE()
        .isClosed(
            ((net.minecraft.client.render.WorldRenderer)
                (net.minecraft.client.render.WorldRenderer)
                    (net.minecraft.client.render.WorldRenderer)
                        (net.minecraft.client.render.WorldRenderer) (Object) this),
            renderTickCounter,
            camera);
  }

  @Inject(method = "render", at = @At("RETURN"))
  private void publishWorldRenderEvent(
      ObjectAllocator objectAllocator,
      RenderTickCounter renderTickCounter,
      boolean flag,
      Camera camera,
      Matrix4f mat,
      Matrix4f matrix4f,
      Matrix4f mat2,
      GpuBufferSlice gpuBufferSlice,
      Vector4f vector4f,
      boolean flag2,
      CallbackInfo callbackInfo) {
    MatrixStack matrixStack = new MatrixStack();
    Matrix4f mat3 = new Matrix4f(mat);
    matrixStack.multiplyPositionMatrix(new Matrix4f(mat3));
    AlternateEventManager.computeGetClass(
        new AlternateWorldRenderEvent(matrixStack, renderTickCounter.getTickProgress(true)));
    EntityCaptureRenderer.getINSTANCE().draw();
    MinecraftClient instance = MinecraftClient.getInstance();
    if (instance != null) {
      GameRenderer gameRenderer = instance.gameRenderer;
      if (gameRenderer != null && camera != null) {
        GlStateTracker.Snapshot integer = GlStateTracker.getInteger();
        try {
          WorldRenderBuffers tickProgress =
              WorldRenderBuffers.getTickProgress(instance, renderTickCounter, camera, mat, mat2);
          float floatValue = tickProgress.tickDelta();
          try {
            AlternateEventManager.computeGetClass(
                new WorldGeometryRenderEvent(instance, gameRenderer, tickProgress, floatValue));
          } finally {
            try {
              tickProgress.flush();
            } finally {
              tickProgress.close();
            }
          }
        } finally {
          GlStateTracker.bindBuffer(integer);
        }
      }
    }
  }
}
