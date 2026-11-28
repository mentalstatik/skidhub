package water.client.mixin;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.mojang.blaze3d.buffers.GpuBufferSlice;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.GameRenderer;
import net.minecraft.client.render.ProjectionMatrix3;
import net.minecraft.client.render.RenderTickCounter;
import net.minecraft.client.util.math.MatrixStack;
import org.joml.Matrix4f;
import org.joml.Matrix4fc;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import water.client.internal.ClickGuiInput;
import water.client.internal.ClientPaletteBuffer;
import water.client.internal.FreezeProfiler;
import water.client.internal.GuiCaptureHooks;
import water.client.internal.GuiMotionBlur;
import water.client.internal.HandOutlineRenderer;
import water.client.internal.HealthFocusCapture;
import water.client.internal.LegacyClickGuiScreen;
import water.client.internal.RenderCompatibility;
import water.client.internal.SharedGuiCompositor;
import water.client.internal.ThemeSettings;
import water.client.internal.WorldFinishRenderer;
import water.client.legacy.module.AmbienceModule;
import water.client.legacy.module.AspectRatioModule;
import water.client.legacy.module.CameraSettingsModule;
import water.client.legacy.module.KillEffectModule;
import water.client.legacy.module.NoRenderModule;
import water.client.module.features.MusicHUDModule;
import water.client.module.features.ViewBobbingModule;

@org.spongepowered.asm.mixin.Mixin(GameRenderer.class)
public abstract class GameRendererPrimeRenderCompatibilityMixin {
  @Shadow @Final private MinecraftClient client;

  @Inject(method = "render", at = @At("HEAD"), require = 0)
  private void waterclient_primeRenderCompatibility(
      RenderTickCounter renderTickCounter, boolean flag, CallbackInfo callbackInfo) {
    ClickGuiInput.resetEnabled();
    WorldFinishRenderer.resetEnabled();
    FreezeProfiler.startWatchdogAndNanoTime();
    ThemeSettings.getFloat();
    ClientPaletteBuffer.computeAmount();
    RenderCompatibility.canPropertyForRenderCompatibility();
  }

  @Inject(
      method = "render",
      at =
          @At(
              value = "INVOKE",
              target =
                  "Lnet/minecraft/client/gui/render/GuiRenderer;render(Lcom/mojang/blaze3d/buffers/GpuBufferSlice;)V",
              shift = Shift.BEFORE),
      require = 0)
  private void waterclient_preGuiRender(
      RenderTickCounter renderTickCounter, boolean flag, CallbackInfo callbackInfo) {
    if (this.client != null && this.client.player != null && this.client.world != null) {
      WorldFinishRenderer.composite();
      this.waterclient_applyWorldSaturation();
      LegacyClickGuiScreen.ensureInitialized();
    }
  }

  @Inject(
      method = "render",
      at =
          @At(
              value = "INVOKE",
              target =
                  "Lnet/minecraft/client/gui/render/GuiRenderer;render(Lcom/mojang/blaze3d/buffers/GpuBufferSlice;)V",
              shift = Shift.AFTER),
      require = 0)
  private void waterclient_postGuiRender(
      RenderTickCounter renderTickCounter, boolean flag, CallbackInfo callbackInfo) {
    if (SharedGuiCompositor.matchesStateForSharedGuiCompositor()) {
      LegacyClickGuiScreen.tertiaryInitialize();
      if (GuiCaptureHooks.canCaptureActive()) {
        GuiCaptureHooks.getCaptureScale();
        GuiCaptureHooks.getCaptureBlurRadius();
        SharedGuiCompositor.composite();
      }
    } else {
      LegacyClickGuiScreen.quaternaryInitialize();
    }
    HealthFocusCapture.captureIfRequested();
    MusicHUDModule.renderHudForLogger();
  }

  @Inject(method = "close", at = @At("RETURN"), require = 0)
  private void waterclient_closeMotionBlur(CallbackInfo callbackInfo) {
    WorldFinishRenderer.resetEnabledForSimpleFramebuffer();
    GuiMotionBlur.applyGuiMotionBlur();
    SharedGuiCompositor.computeSimpleFramebuffer();
    HandOutlineRenderer.resetSimpleFramebuffer();
  }

  @ModifyReturnValue(method = "getFov", at = @At("RETURN"), require = 0)
  private float waterclient_killZoomFov(float floatValue) {
    float instanceForZoomEffectSetting = KillEffectModule.isInstanceForZoomEffectSetting();
    return instanceForZoomEffectSetting == 1.0F
        ? floatValue
        : floatValue * instanceForZoomEffectSetting;
  }

  @ModifyReturnValue(method = "getFov", at = @At("RETURN"), require = 0)
  private float waterclient_cameraZoomFov(float floatValue) {
    float enabledForINSTANCE = CameraSettingsModule.isEnabledForINSTANCE();
    return enabledForINSTANCE == 1.0F ? floatValue : floatValue * enabledForINSTANCE;
  }

  @ModifyReturnValue(method = "getBasicProjectionMatrix", at = @At("RETURN"), require = 0)
  private Matrix4f waterclient_aspectRatioProjection(Matrix4f mat) {
    AspectRatioModule instanceForINSTANCE = AspectRatioModule.getINSTANCEForINSTANCE();
    return instanceForINSTANCE != null && instanceForINSTANCE.isEnabled() && mat != null
        ? AspectRatioModule.getWindow((Matrix4fc) mat)
        : mat;
  }

  @WrapOperation(
      method = "renderWorld",
      at =
          @At(
              value = "INVOKE",
              target =
                  "Lnet/minecraft/client/render/ProjectionMatrix3;set(IIF)Lcom/mojang/blaze3d/buffers/GpuBufferSlice;"),
      require = 0)
  private GpuBufferSlice waterclient_handAspectRatio(
      ProjectionMatrix3 projectionMatrix3,
      int intValue,
      int intValue2,
      float floatValue,
      Operation<GpuBufferSlice> operation) {
    int intValue3 = Math.max(1, Math.round(AspectRatioModule.isEnabled(intValue, intValue2)));
    return operation.call(projectionMatrix3, intValue3, intValue2, floatValue);
  }

  @ModifyReturnValue(method = "getBasicProjectionMatrix", at = @At("RETURN"), require = 0)
  private Matrix4f waterclient_killCameraShake(Matrix4f mat) {
    if (mat == null) {
      return mat;
    }
    float instanceForCameraShakeSetting = KillEffectModule.isInstanceForCameraShakeSetting();
    return instanceForCameraShakeSetting == 0.0F
        ? mat
        : new Matrix4f(mat).rotateZ((float) Math.toRadians(instanceForCameraShakeSetting));
  }

  @Inject(method = "tiltViewWhenHurt", at = @At("HEAD"), cancellable = true, require = 0)
  private void waterclient_noRenderCameraShake(
      MatrixStack matrixStack, float floatValue, CallbackInfo callbackInfo) {
    if (NoRenderModule.isElements("Тряска камеры")) {
      callbackInfo.cancel();
    }
  }

  @Inject(method = "bobView", at = @At("HEAD"), cancellable = true, require = 0)
  private void waterclient_noRenderViewBobbing(
      MatrixStack matrixStack, float floatValue, CallbackInfo callbackInfo) {
    if (ViewBobbingModule.isEnabledForViewBobbingModule()
        || !ViewBobbingModule.isEnabledForINSTANCE()
            && NoRenderModule.isElements("Покачивание камеры")) {
      callbackInfo.cancel();
    }
  }

  private void waterclient_applyWorldSaturation() {
    float floatValue = KillEffectModule.clampForChangeSaturationSetting();
    AmbienceModule instance = AmbienceModule.isInstance();
    if (instance != null && instance.isEnabled()) {
      floatValue *= instance.clamp();
    }
    if (Float.isFinite(floatValue) && !(Math.abs(floatValue - 1.0F) <= 5.0E-4F)) {
      Math.clamp(floatValue, 0.0F, 2.0F);
    }
  }
}
