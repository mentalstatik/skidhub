package water.client.mixin;

import com.mojang.blaze3d.buffers.GpuBufferSlice;
import net.minecraft.client.render.Camera;
import net.minecraft.client.render.FrameGraphBuilder;
import net.minecraft.client.render.RenderTickCounter;
import net.minecraft.client.render.WorldRenderer;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.client.util.memory.ObjectAllocator;
import org.joml.Matrix4f;
import org.joml.Vector4f;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import water.client.internal.StorageRenderer;
import water.client.internal.WorldToScreen;
import water.client.module.ModuleManager;
import water.client.module.features.NoRenderModule;

@org.spongepowered.asm.mixin.Mixin(WorldRenderer.class)
public class WorldRendererSkipWeatherPassMixin {
  @Unique private static final Matrix4f capturedMatrix = new Matrix4f();
  @Unique private static boolean hasCapturedMatrix;
  @Unique private static float capturedTickDelta = 1.0F;

  @Inject(method = "render", at = @At("HEAD"))
  private void captureRenderState(
      ObjectAllocator objectAllocator,
      RenderTickCounter renderTickCounter,
      boolean flag,
      Camera camera,
      Matrix4f right,
      Matrix4f matrix4f,
      Matrix4f matrix4f2,
      GpuBufferSlice gpuBufferSlice,
      Vector4f vector4f,
      boolean flag2,
      CallbackInfo callbackInfo) {
    capturedMatrix.set(right);
    WorldToScreen.matMatrix4F.set(right);
    WorldToScreen.primaryMat.set(right);
    WorldToScreen.mat.set(matrix4f);
    StorageRenderer.set(right, matrix4f, camera.getCameraPos());
    hasCapturedMatrix = true;
    capturedTickDelta = renderTickCounter.getTickProgress(false);
  }

  @Inject(method = "render", at = @At("RETURN"))
  private void onRender(CallbackInfo callbackInfo) {
    if (hasCapturedMatrix) {
      MatrixStack matrixStack = new MatrixStack();
      matrixStack.multiplyPositionMatrix(capturedMatrix);
      ModuleManager.INSTANCE.isEnabled(matrixStack, capturedTickDelta);
    }
  }

  @Inject(method = "renderWeather", at = @At("HEAD"), cancellable = true)
  private void water$skipWeatherPass(
      FrameGraphBuilder frameGraphBuilder,
      GpuBufferSlice gpuBufferSlice,
      CallbackInfo callbackInfo) {
    if (NoRenderModule.isEnabledAndEnabledForRainSetting()) {
      callbackInfo.cancel();
    }
  }
}
