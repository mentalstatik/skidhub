package water.client.mixin;

import com.mojang.blaze3d.buffers.GpuBufferSlice;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gl.Framebuffer;
import net.minecraft.client.render.Camera;
import net.minecraft.client.render.RenderTickCounter;
import net.minecraft.client.render.WorldRenderer;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.client.util.memory.ObjectAllocator;
import net.minecraft.util.math.MathHelper;
import org.joml.Matrix4f;
import org.joml.Vector4f;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import water.client.internal.BatchedBlurRenderer;
import water.client.internal.CustomSkyRenderer;
import water.client.internal.DragManager;
import water.client.internal.EventBus;
import water.client.internal.FogBlurRenderer;
import water.client.internal.SharedGuiCompositor;
import water.client.internal.TerrainWaveRenderer;
import water.client.internal.WorldFinishRenderer;
import water.client.internal.WorldProjection;
import water.client.internal.WorldRenderEvent;
import water.client.legacy.module.AmbienceModule;
import water.client.legacy.module.ChinaHatModule;
import water.client.legacy.module.FogBlurModule;
import water.client.legacy.module.HitBubblesModule;
import water.client.legacy.module.JumpCircleModule;
import water.client.legacy.module.KillEffectModule;

@org.spongepowered.asm.mixin.Mixin(WorldRenderer.class)
public abstract class WorldRendererCaptureFogBlurFallbackMixin {
  @Shadow @Final private MinecraftClient client;
  @Unique private static final Matrix4f waterclient_skyViewProj = new Matrix4f();

  @Inject(method = "render", at = @At("HEAD"), require = 0)
  private void waterclient_captureFogBlurFallback(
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
    if (this.client != null && this.client.world != null && this.client.player != null) {
      this.applyAmbienceFog(vector4f);
      if (vector4f != null) {
        FogBlurRenderer.isFinite(vector4f.x, vector4f.y, vector4f.z);
        BatchedBlurRenderer.isFinite(vector4f.x, vector4f.y, vector4f.z);
      }
      FogBlurRenderer.resetPrimaryEnabled();
      TerrainWaveRenderer.getDevice();
    }
  }

  @Inject(method = "render", at = @At("RETURN"), require = 0)
  private void waterclient_worldRenderEvent(
      ObjectAllocator objectAllocator,
      RenderTickCounter renderTickCounter,
      boolean flag,
      Camera camera,
      Matrix4f mat,
      Matrix4f mat2,
      Matrix4f matrix4f,
      GpuBufferSlice gpuBufferSlice,
      Vector4f vector4f,
      boolean flag2,
      CallbackInfo callbackInfo) {
    if (this.client != null && this.client.world != null && this.client.player != null) {
      MatrixStack matrixStack = new MatrixStack();
      matrixStack.multiplyPositionMatrix(new Matrix4f(mat));
      WorldProjection.set(mat2, mat, camera.getCameraPos());
      SharedGuiCompositor.snapshotWorldDepth();
      this.applyCustomSky(mat, mat2);
      this.applyFogBlur();
      WorldFinishRenderer.capture(AmbienceModule.isInstance(), camera, mat, mat2);
      WorldRenderEvent worldRenderEvent =
          new WorldRenderEvent(
              matrixStack,
              renderTickCounter.getTickProgress(true),
              camera,
              new Matrix4f(mat),
              new Matrix4f(mat2));
      EventBus.getINSTANCE().isEnabled(worldRenderEvent);
      this.applyHitBubbles(camera, mat, mat2);
      this.applyJumpCircleDistortion(camera, mat, mat2);
      DragManager.getINSTANCE().getResetPrimaryDragSpring(this.client.getFramebuffer());
      this.renderChinaHat(worldRenderEvent);
    }
  }

  private void applyCustomSky(Matrix4f right, Matrix4f matrix4f) {
    AmbienceModule instance = AmbienceModule.isInstance();
    if (instance != null && instance.isEnabledForCustomSkySetting()) {
      CustomSkyRenderer.initializeForCustomSkyRenderer();
      waterclient_skyViewProj.set(matrix4f).mul(right);
      float intensity = (float) (System.currentTimeMillis() % 20000000L / 1000.0);
      int primarySkyColor = instance.getPrimarySkyColor();
      int skyColor2 = instance.getSkyColor2();
      CustomSkyRenderer.apply(
          this.client.getFramebuffer(),
          waterclient_skyViewProj,
          intensity,
          instance.isForSkyTypeSetting(),
          (primarySkyColor >> 16 & 0xFF) / 255.0F,
          (primarySkyColor >> 8 & 0xFF) / 255.0F,
          (primarySkyColor & 0xFF) / 255.0F,
          (skyColor2 >> 16 & 0xFF) / 255.0F,
          (skyColor2 >> 8 & 0xFF) / 255.0F,
          (skyColor2 & 0xFF) / 255.0F,
          instance.isForSkyColorSetting(),
          instance.getFloatForSkyBrightnessLevelSetting());
    } else {
      if (CustomSkyRenderer.matchesState()) {
        CustomSkyRenderer.resetGpuTextureView();
      }
    }
  }

  private void applyFogBlur() {
    FogBlurModule instanceForINSTANCE = FogBlurModule.getINSTANCEForINSTANCE();
    if (instanceForINSTANCE != null && instanceForINSTANCE.isEnabled()) {
      instanceForINSTANCE.getFloat(this.client.getFramebuffer());
    }
  }

  private void applyHitBubbles(Camera camera, Matrix4f matrix4f, Matrix4f matrix4f2) {
    HitBubblesModule instanceForINSTANCE = HitBubblesModule.getINSTANCEForINSTANCE();
    if (instanceForINSTANCE != null && instanceForINSTANCE.isEnabled()) {
      instanceForINSTANCE.getFloat(this.client.getFramebuffer(), matrix4f, matrix4f2, camera);
    }
  }

  private void applyJumpCircleDistortion(Camera camera, Matrix4f right, Matrix4f matrix4f) {
    JumpCircleModule instanceForINSTANCE = JumpCircleModule.getINSTANCEForINSTANCE();
    if (instanceForINSTANCE != null && instanceForINSTANCE.isEnabled()) {
      Framebuffer framebuffer = this.client.getFramebuffer();
      instanceForINSTANCE.getFloat(framebuffer, right, matrix4f, camera);
    }
  }

  private void renderChinaHat(WorldRenderEvent worldRenderEvent) {
    ChinaHatModule instanceForINSTANCE = ChinaHatModule.getINSTANCEForINSTANCE();
    if (instanceForINSTANCE != null && instanceForINSTANCE.isEnabled()) {
      instanceForINSTANCE.getCamera(worldRenderEvent);
    }
  }

  private void applyAmbienceFog(Vector4f vector4f) {
    if (vector4f != null) {
      AmbienceModule instance = AmbienceModule.isInstance();
      float floatValue = KillEffectModule.clampForChangeSaturationSetting();
      if (instance != null && instance.isEnabled()) {
        floatValue *= instance.clamp();
      }
      if (Float.isFinite(floatValue) && !(Math.abs(floatValue - 1.0F) <= 5.0E-4F)) {
        float x = vector4f.x;
        float y = vector4f.y;
        float z = vector4f.z;
        float floatValue2 = x * 0.2126F + y * 0.7152F + z * 0.0722F;
        vector4f.set(
            MathHelper.clamp(floatValue2 + (x - floatValue2) * floatValue, 0.0F, 1.0F),
            MathHelper.clamp(floatValue2 + (y - floatValue2) * floatValue, 0.0F, 1.0F),
            MathHelper.clamp(floatValue2 + (z - floatValue2) * floatValue, 0.0F, 1.0F),
            vector4f.w);
      }
    }
  }
}
