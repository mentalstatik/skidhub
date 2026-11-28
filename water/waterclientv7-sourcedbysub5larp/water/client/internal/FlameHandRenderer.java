package water.client.internal;

import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.platform.DepthTestFunction;
import com.mojang.blaze3d.systems.CommandEncoder;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.textures.GpuTexture;
import com.mojang.blaze3d.textures.GpuTextureView;
import com.mojang.blaze3d.textures.TextureFormat;
import com.mojang.blaze3d.vertex.VertexFormat.DrawMode;
import java.nio.ByteBuffer;
import java.util.OptionalDouble;
import java.util.OptionalInt;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gl.Framebuffer;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.gl.UniformType;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.util.Identifier;
import org.lwjgl.system.MemoryUtil;
import water.client.legacy.module.NameTagsModule;
import water.client.legacy.module.ShaderHandsModule;
import water.client.module.FeatureModule;

public final class FlameHandRenderer {
  private static final Identifier pipelineEffectsHandsFlameTrailIdentifier;
  private static final Identifier pipelineEffectsHandsFlameCompositeIdentifier;
  private static final Identifier pipelineEffectsHandsFlameRestoreIdentifier;
  private static final Identifier effectsHandsFlameFullscreenIdentifier;
  private static final Identifier effectsHandsFlameTrailIdentifier;
  private static final Identifier effectsHandsFlameCompositeIdentifier;
  private static final Identifier effectsHandsFlameRestoreIdentifier;
  private static boolean enabled;
  private static float amount = 0.85F;
  private static float primaryAmount;
  private static float secondaryAmount = 0.65F;
  private static float tertiaryAmount = 0.95F;
  private static float quaternaryAmount = 0.9F;
  private static int count;
  private static int primaryCount;
  private static boolean primaryEnabled;
  private static boolean secondaryEnabled;
  private static RenderPipeline handsFlameDataRenderPipeline;
  private static RenderPipeline primaryHandsFlameDataRenderPipeline;
  private static RenderPipeline sceneSamplerRenderPipeline;
  private static GpuBuffer gpuBuffer;
  private static GpuBuffer buffer;
  private static ByteBuffer source;
  private static GpuTexture handsFlameBeforeGpuTexture;
  private static GpuTexture handsFlameSceneGpuTexture;
  private static GpuTexture handsFlameHandTempGpuTexture;
  private static GpuTexture handsFlameTrailAGpuTexture;
  private static GpuTexture handsFlameTrailBGpuTexture;
  private static GpuTextureView gpuTextureView;
  private static GpuTextureView primaryGpuTextureView;
  private static GpuTextureView secondaryGpuTextureView;
  private static GpuTextureView quaternaryGpuTextureView;
  private static GpuTextureView quinaryGpuTextureView;
  private static final GpuTexture[] GPU_TEXTURE_ARRAY = new GpuTexture[2];
  private static final GpuTexture[] GPU_TEXTURE_ARRAYGpuTextureArray = new GpuTexture[2];
  private static final GpuTextureView[] GPU_TEXTURE_VIEW_ARRAY = new GpuTextureView[2];
  private static final GpuTextureView[] GPU_TEXTURE_VIEW_ARRAYGpuTextureViewArray =
      new GpuTextureView[2];
  private static boolean tertiaryEnabled = true;
  private static boolean quaternaryEnabled;
  private static int secondaryCount;
  private static int tertiaryCount = -1;
  private static int width = -1;
  private static int height = -1;
  private static int quaternaryCount = -1;
  private static int quinaryCount = -1;
  private static TextureFormat format;
  private static FlameHandRenderer.CaptureBounds captureBounds;
  private static boolean quinaryEnabled;
  private static final float[] AMOUNT_ARRAY = new float[512];
  private static GpuTexture texture;
  private static GpuTextureView tertiaryGpuTextureView;
  private static long updatedAtNanos;
  private static float quinaryAmount;
  private static float senaryAmount;
  private static float septenaryAmount = -1.0F;
  private static float octonaryAmount;
  private static float nonaryAmount;

  private FlameHandRenderer() {}

  public static void resetGpuTextureView() {
    IrisCompatibility.ensureInitialized();
    resetSecondaryCount();
    resetTertiaryGpuTextureView();
    if (gpuBuffer != null) {
      gpuBuffer.close();
    }
    if (buffer != null) {
      buffer.close();
    }
    if (source != null) {
      MemoryUtil.memFree(source);
    }
    Object value = null;
    gpuBuffer = (GpuBuffer) value;
    Object value2 = null;
    buffer = (GpuBuffer) value2;
    Object value3 = null;
    source = (ByteBuffer) value3;
    Object value4 = null;
    handsFlameDataRenderPipeline = (RenderPipeline) value4;
    Object value5 = null;
    primaryHandsFlameDataRenderPipeline = (RenderPipeline) value5;
    Object value6 = null;
    sceneSamplerRenderPipeline = (RenderPipeline) value6;
    quaternaryEnabled = false;
    FeatureModule.ensureInitialized();
  }

  private static float max(float floatValue, float rainGradient, float floatValue2) {
    return Math.max(rainGradient, Math.min(floatValue2, floatValue));
  }

  private static Identifier of(String path) {
    return Identifier.of("waterclient", path);
  }

  private static int computeCount(int intValue, int intValue2) {
    return intValue >>> intValue2 & 0xFF;
  }

  public static void updateAmount(
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      float floatValue5,
      int intValue,
      int primaryCount2,
      boolean primaryEnabled2,
      boolean secondaryEnabled2) {
    amount = max(floatValue, 0.0F, 2.0F);
    primaryAmount = max(floatValue2, 0.0F, 2.0F);
    secondaryAmount = max(floatValue3, 0.0F, 2.0F);
    IrisCompatibility.ensureInitialized();
    tertiaryAmount = max(floatValue4, 0.1F, 2.5F);
    quaternaryAmount = max(floatValue5, 0.0F, 2.0F);
    count = Math.max(0, Math.min(2, intValue));
    primaryCount = primaryCount2;
    primaryEnabled = primaryEnabled2;
    secondaryEnabled = secondaryEnabled2;
  }

  public static void getFramebuffer() {
    int intValue = secondaryCount;
    IrisCompatibility.ensureInitialized();
    secondaryCount = 0;
    tertiaryCount = -1;
    if (intValue > 0 && canMainHandStack()) {
      Framebuffer framebuffer = MinecraftClient.getInstance().getFramebuffer();
      if (canColorAttachment(framebuffer)) {
        int textureHeight = framebuffer.textureHeight;
        int textureWidth = framebuffer.textureWidth;
        if (canDevice(textureWidth, textureHeight)) {
          try {
            int textureHeight2 = framebuffer.textureHeight;
            int textureWidth2 = framebuffer.textureWidth;
            FlameHandRenderer.CaptureBounds captureBounds2 =
                computeCaptureBounds(textureWidth2, textureHeight2);
            clearColorTexture(captureBounds2);
            boolean flag =
                enabled
                    && (!primaryEnabled
                        || !MinecraftClient.getInstance().player.getMainHandStack().isEmpty()
                        || !MinecraftClient.getInstance().player.getOffHandStack().isEmpty());
            CommandEncoder commandEncoder = RenderSystem.getDevice().createCommandEncoder();
            GpuTexture colorAttachment = framebuffer.getColorAttachment();
            commandEncoder.copyTextureToTexture(
                colorAttachment,
                handsFlameHandTempGpuTexture,
                0,
                captureBounds2.x,
                captureBounds2.y,
                captureBounds2.x,
                captureBounds2.y,
                captureBounds2.width,
                captureBounds2.height);
            if (flag) {
              boolean flag2 = matchesState();
              float floatValue = flag2 ? getSenaryAmount() : 0.0F;
              int textureHeight3 = framebuffer.textureHeight;
              int textureWidth3 = framebuffer.textureWidth;
              computeCount(textureWidth3, textureHeight3, true, floatValue);
              commandEncoder.writeToBuffer(gpuBuffer.slice(0L, source.remaining()), source);
              int index = -1;
              for (int index2 = 0; index2 < Math.min(intValue, 2); index2++) {
                if (GPU_TEXTURE_VIEW_ARRAY[index2] != null
                    && GPU_TEXTURE_VIEW_ARRAYGpuTextureViewArray[index2] != null) {
                  if (flag2) {
                    GpuTextureView gpuTextureView2 =
                        GPU_TEXTURE_VIEW_ARRAYGpuTextureViewArray[index2];
                    GpuTextureView gpuTextureView3 = GPU_TEXTURE_VIEW_ARRAY[index2];
                    GpuTextureView gpuTextureView4 = secondaryGpuTextureView;
                    GpuTextureView gpuTextureView5 = secondaryGpuTextureView;
                    GpuTextureView gpuTextureView7 = gpuTextureView2;
                    gpuTextureView2 = gpuTextureView3;
                    gpuTextureView3 = gpuTextureView5;
                    renderTrail(
                        commandEncoder,
                        gpuTextureView7,
                        gpuTextureView2,
                        gpuTextureView5,
                        gpuTextureView4);
                    resetTertiaryEnabled();
                  }
                  index = index2;
                }
              }
              if (index >= 0) {
                GpuTextureView gpuTextureView10 = GPU_TEXTURE_VIEW_ARRAYGpuTextureViewArray[index];
                GpuTextureView gpuTextureView11 = GPU_TEXTURE_VIEW_ARRAY[index];
                GpuTextureView gpuTextureView12 = secondaryGpuTextureView;
                GpuTextureView gpuTextureView13 = secondaryGpuTextureView;
                GpuTextureView gpuTextureView14 = secondaryGpuTextureView;
                CommandEncoder commandEncoder2 = commandEncoder;
                renderComposite(
                    commandEncoder,
                    framebuffer,
                    gpuTextureView10,
                    gpuTextureView11,
                    gpuTextureView14,
                    gpuTextureView13,
                    gpuTextureView12);
                GpuTextureView gpuTextureView19 = secondaryGpuTextureView;
                commandEncoder2 = commandEncoder;
                restoreProtectedNameTags(commandEncoder, framebuffer, gpuTextureView19);
              }
            }
          } catch (Throwable failure) {
            resetGpuBuffer(failure);
          }
          return;
        }
      }
    }
  }

  private static void clearColorTexture(FlameHandRenderer.CaptureBounds captureBounds2) {
    IrisCompatibility.ensureInitialized();
    if (!captureBounds2.equals(captureBounds)) {
      captureBounds = captureBounds2;
      clearColorTexture();
    }
  }

  public static boolean canMainHandStack() {
    IrisCompatibility.ensureInitialized();
    if (quinaryEnabled) {
      return false;
    } else {
      MinecraftClient instance = MinecraftClient.getInstance();
      if (instance == null || instance.player == null || instance.world == null) {
        return false;
      } else {
        return !ShaderHandsModule.canINSTANCEForFlameSettingBooleanSetting()
            ? false
            : enabled
                && (!primaryEnabled
                    || !instance.player.getMainHandStack().isEmpty()
                    || !instance.player.getOffHandStack().isEmpty());
      }
    }
  }

  private static boolean canDevice(int width2, int height2) {
    IrisCompatibility.ensureInitialized();
    if (handsFlameDataRenderPipeline == null
        || primaryHandsFlameDataRenderPipeline == null
        || sceneSamplerRenderPipeline == null
        || gpuBuffer == null
        || buffer == null
        || source == null) {
      initPipelines();
    }
    getDevice(width2, height2);
    return handsFlameDataRenderPipeline != null
        && primaryHandsFlameDataRenderPipeline != null
        && sceneSamplerRenderPipeline != null
        && gpuBuffer != null
        && buffer != null
        && source != null
        && handsFlameBeforeGpuTexture != null
        && handsFlameSceneGpuTexture != null
        && handsFlameTrailAGpuTexture != null
        && handsFlameTrailBGpuTexture != null
        && gpuTextureView != null
        && primaryGpuTextureView != null
        && quaternaryGpuTextureView != null
        && quinaryGpuTextureView != null;
  }

  private static void resetTertiaryGpuTextureView() {
    IrisCompatibility.ensureInitialized();
    if (tertiaryGpuTextureView != null) {
      tertiaryGpuTextureView.close();
      Object value = null;
      tertiaryGpuTextureView = (GpuTextureView) value;
    }
    if (texture != null) {
      texture.close();
      Object value2 = null;
      texture = (GpuTexture) value2;
    }
  }

  private static void computeCount(int intValue, int intValue2, boolean flag, float floatValue) {
    int intValue3 = primaryCount;
    float floatValue2 = GlStateSnapshot.computeCountForGlStateSnapshot(intValue3) / 255.0F;
    float septenaryAmount2 = computeCount(intValue3, 16) / 255.0F;
    IrisCompatibility.ensureInitialized();
    float octonaryAmount2 = computeCount(intValue3, 8) / 255.0F;
    float nonaryAmount2 = computeCount(intValue3, 0) / 255.0F;
    if (septenaryAmount < 0.0F) {
      septenaryAmount = septenaryAmount2;
      octonaryAmount = octonaryAmount2;
      nonaryAmount = nonaryAmount2;
    } else {
      float floatValue3 = 1.0F - (float) Math.exp(-floatValue * 10.0F);
      septenaryAmount = (septenaryAmount + (septenaryAmount2 - septenaryAmount) * floatValue3);
      octonaryAmount = (octonaryAmount + (octonaryAmount2 - octonaryAmount) * floatValue3);
      nonaryAmount = (nonaryAmount + (nonaryAmount2 - nonaryAmount) * floatValue3);
    }
    source.clear();
    source.putFloat(septenaryAmount);
    source.putFloat(octonaryAmount);
    source.putFloat(nonaryAmount);
    source.putFloat(floatValue);
    source.putFloat(amount);
    source.putFloat(primaryAmount);
    source.putFloat(secondaryAmount);
    source.putFloat(tertiaryAmount);
    source.putFloat(quaternaryAmount);
    source.putFloat(getAmount());
    source.putFloat(count + (primaryEnabled ? 10.0F : 0.0F) + (flag ? 20.0F : 0.0F));
    source.putFloat(floatValue2);
    source.putFloat(intValue);
    source.putFloat(intValue2);
    source.putFloat(1.0F / Math.max(intValue, 1));
    source.putFloat(1.0F / Math.max(intValue2, 1));
    boolean flag2 = secondaryEnabled && ClientPaletteBuffer.getCount() >= 2;
    if (flag2) {
      float floatValue4 = ClientPaletteBuffer.getIntensity() * 20.0F;
      int amount2 = ClientPaletteBuffer.computeAmount(floatValue4 + 0.75F);
      applyFlameHandRenderer(amount2);
      amount2 = ClientPaletteBuffer.computeAmount(floatValue4 + 0.5F);
      applyFlameHandRenderer(amount2);
      amount2 = ClientPaletteBuffer.computeAmount(floatValue4 + 0.25F);
      applyFlameHandRenderer(amount2);
      amount2 = ClientPaletteBuffer.computeAmount(floatValue4);
      applyFlameHandRenderer(amount2);
    } else {
      for (int index = 0; index < 16; index++) {
        source.putFloat(0.0F);
      }
    }
    source.flip();
  }

  public static boolean isQuaternaryEnabled() {
    return quaternaryEnabled;
  }

  private static float getSenaryAmount() {
    return senaryAmount;
  }

  private static void resetTertiaryEnabled() {
    IrisCompatibility.ensureInitialized();
    tertiaryEnabled = (!tertiaryEnabled);
  }

  private static void restoreProtectedNameTags(
      CommandEncoder commandEncoder, Framebuffer framebuffer, GpuTextureView gpuTextureView2) {
    int instance = NameTagsModule.getINSTANCE(AMOUNT_ARRAY);
    IrisCompatibility.ensureInitialized();
    float windowAndFramebufferWidth = DragCoordinates.getWindowAndFramebufferWidth();
    float windowAndFramebufferHeight = DragCoordinates.getWindowAndFramebufferHeight();
    if (instance > 0
        && !(windowAndFramebufferWidth <= 0.0F)
        && !(windowAndFramebufferHeight <= 0.0F)
        && sceneSamplerRenderPipeline != null) {
      float floatValue = framebuffer.textureWidth / windowAndFramebufferWidth;
      float floatValue2 = framebuffer.textureHeight / windowAndFramebufferHeight;
      try (RenderPass renderPass =
          commandEncoder.createRenderPass(
              () -> "waterclient:hands_flame_restore_nametags",
              framebuffer.getColorAttachmentView(),
              OptionalInt.empty(),
              null,
              OptionalDouble.empty())) {
        renderPass.setPipeline(sceneSamplerRenderPipeline);
        renderPass.setVertexBuffer(0, buffer);
        renderPass.bindTexture(
            "SceneSampler",
            gpuTextureView2,
            RenderSystem.getSamplerCache().get(FilterMode.NEAREST));
        for (int index = 0; index < instance; index++) {
          int index2 = index * 4;
          int x2 = Math.max(0, (int) Math.floor(AMOUNT_ARRAY[index2] * floatValue));
          int intValue = Math.max(0, (int) Math.floor(AMOUNT_ARRAY[index2 + 1] * floatValue2));
          int intValue2 =
              Math.min(
                  framebuffer.textureWidth,
                  (int) Math.ceil((AMOUNT_ARRAY[index2] + AMOUNT_ARRAY[index2 + 2]) * floatValue));
          int intValue3 =
              Math.min(
                  framebuffer.textureHeight,
                  (int)
                      Math.ceil(
                          (AMOUNT_ARRAY[index2 + 1] + AMOUNT_ARRAY[index2 + 3]) * floatValue2));
          if (intValue2 > x2 && intValue3 > intValue) {
            renderPass.enableScissor(
                x2, framebuffer.textureHeight - intValue3, intValue2 - x2, intValue3 - intValue);
            renderPass.draw(0, 6);
          }
        }
      }
    }
  }

  private static void getDevice(int width2, int height2) {
    IrisCompatibility.ensureInitialized();
    if (handsFlameBeforeGpuTexture == null || width2 != width || height2 != height) {
      resetSecondaryCount();
      int width3 = Math.max(1, width2 / 3);
      int height3 = Math.max(1, height2 / 3);
      handsFlameBeforeGpuTexture =
          createTexture("waterclient:hands_flame_before", width2, height2, 7);
      handsFlameSceneGpuTexture =
          createTexture("waterclient:hands_flame_scene", width2, height2, 5);
      handsFlameHandTempGpuTexture =
          createTexture("waterclient:hands_flame_hand_temp", width2, height2, 5);
      handsFlameTrailAGpuTexture =
          createTexture("waterclient:hands_flame_trail_a", width3, height3, 13);
      handsFlameTrailBGpuTexture =
          createTexture("waterclient:hands_flame_trail_b", width3, height3, 13);
      gpuTextureView = RenderSystem.getDevice().createTextureView(handsFlameBeforeGpuTexture);
      primaryGpuTextureView = RenderSystem.getDevice().createTextureView(handsFlameSceneGpuTexture);
      secondaryGpuTextureView =
          RenderSystem.getDevice().createTextureView(handsFlameHandTempGpuTexture);
      quaternaryGpuTextureView =
          RenderSystem.getDevice().createTextureView(handsFlameTrailAGpuTexture);
      quinaryGpuTextureView =
          RenderSystem.getDevice().createTextureView(handsFlameTrailBGpuTexture);
      CommandEncoder commandEncoder = RenderSystem.getDevice().createCommandEncoder();
      commandEncoder.clearColorTexture(handsFlameTrailAGpuTexture, 0);
      commandEncoder.clearColorTexture(handsFlameTrailBGpuTexture, 0);
      tertiaryEnabled = true;
      width = width2;
      height = height2;
    }
  }

  private static boolean ensureBlackTexture() {
    IrisCompatibility.ensureInitialized();
    if (texture != null && tertiaryGpuTextureView != null) {
      return true;
    }
    texture =
        RenderSystem.getDevice()
            .createTexture(
                () -> "waterclient:hands_flame_black", 13, TextureFormat.RGBA8, 1, 1, 1, 1);
    tertiaryGpuTextureView = RenderSystem.getDevice().createTextureView(texture);
    RenderSystem.getDevice().createCommandEncoder().clearColorTexture(texture, 0);
    return tertiaryGpuTextureView != null;
  }

  private static void ensureIrisDepthTextures(Framebuffer framebuffer) {
    IrisCompatibility.ensureInitialized();
    GpuTexture depthAttachment = framebuffer.getDepthAttachment();
    TextureFormat format2 = depthAttachment.getFormat();
    if (GPU_TEXTURE_ARRAY[0] == null
        || framebuffer.textureWidth != quaternaryCount
        || framebuffer.textureHeight != quinaryCount
        || format2 != format) {
      resetSecondaryCountForFlameHandRenderer();
      for (int index = 0; index < 2; index++) {
        GPU_TEXTURE_ARRAY[index] =
            RenderSystem.getDevice()
                .createTexture(
                    () -> "waterclient:hands_flame_iris_depth_before",
                    5,
                    format2,
                    framebuffer.textureWidth,
                    framebuffer.textureHeight,
                    1,
                    1);
        GPU_TEXTURE_ARRAYGpuTextureArray[index] =
            RenderSystem.getDevice()
                .createTexture(
                    () -> "waterclient:hands_flame_iris_depth_after",
                    5,
                    format2,
                    framebuffer.textureWidth,
                    framebuffer.textureHeight,
                    1,
                    1);
        GPU_TEXTURE_VIEW_ARRAY[index] =
            RenderSystem.getDevice().createTextureView(GPU_TEXTURE_ARRAY[index]);
        GPU_TEXTURE_VIEW_ARRAYGpuTextureViewArray[index] =
            RenderSystem.getDevice().createTextureView(GPU_TEXTURE_ARRAYGpuTextureArray[index]);
      }
      quaternaryCount = framebuffer.textureWidth;
      quinaryCount = framebuffer.textureHeight;
      format = format2;
    }
  }

  private static void renderTrail(
      CommandEncoder commandEncoder,
      GpuTextureView gpuTextureView2,
      GpuTextureView gpuTextureView3,
      GpuTextureView gpuTextureView4,
      GpuTextureView gpuTextureView5) {
    GpuTextureView gpuTextureView6 =
        GlassHandRenderer.canColorAttachmentViewForSecondarySimpleFramebuffer();
    IrisCompatibility.ensureInitialized();
    GpuTextureView gpuTextureView7 =
        GlassHandRenderer.canColorAttachmentViewForTertiarySimpleFramebuffer();
    if (gpuTextureView6 == null || gpuTextureView7 == null) {
      if (!ensureBlackTexture()) {
        return;
      }
      gpuTextureView6 = tertiaryGpuTextureView;
      gpuTextureView7 = tertiaryGpuTextureView;
    }
    try (RenderPass renderPass =
        commandEncoder.createRenderPass(
            () -> "waterclient:hands_flame_trail",
            getGpuTextureView(),
            OptionalInt.empty(),
            null,
            OptionalDouble.empty())) {
      renderPass.setPipeline(handsFlameDataRenderPipeline);
      renderPass.setVertexBuffer(0, buffer);
      renderPass.bindTexture(
          "BeforeSampler", gpuTextureView4, RenderSystem.getSamplerCache().get(FilterMode.LINEAR));
      renderPass.bindTexture(
          "AfterSampler", gpuTextureView5, RenderSystem.getSamplerCache().get(FilterMode.LINEAR));
      renderPass.bindTexture(
          "PrevTrailSampler",
          getGpuTextureViewForQuinaryGpuTextureView(),
          RenderSystem.getSamplerCache().get(FilterMode.LINEAR));
      renderPass.bindTexture(
          "DepthSampler", gpuTextureView2, RenderSystem.getSamplerCache().get(FilterMode.NEAREST));
      renderPass.bindTexture(
          "NoHandDepthSampler",
          gpuTextureView3,
          RenderSystem.getSamplerCache().get(FilterMode.NEAREST));
      renderPass.bindTexture(
          "BoundsTexL", gpuTextureView6, RenderSystem.getSamplerCache().get(FilterMode.NEAREST));
      renderPass.bindTexture(
          "BoundsTexR", gpuTextureView7, RenderSystem.getSamplerCache().get(FilterMode.NEAREST));
      renderPass.setUniform("HandsFlameData", gpuBuffer.slice());
      renderPass.draw(0, 6);
    }
  }

  private static FlameHandRenderer.CaptureBounds computeCaptureBounds(int width2, int height2) {
    return new FlameHandRenderer.CaptureBounds(0, 0, width2, height2);
  }

  private static boolean matchesState() {
    IrisCompatibility.ensureInitialized();
    long updatedAtNanos2 = System.nanoTime();
    if (updatedAtNanos != 0L) {
      float floatValue = (float) (updatedAtNanos2 - updatedAtNanos) / 1.0E9F;
      quinaryAmount = (quinaryAmount + max(floatValue, 0.0F, 0.1F));
    }
    updatedAtNanos = updatedAtNanos2;
    if (quinaryAmount >= 0.008333334F) {
      senaryAmount = Math.min(quinaryAmount, 0.05F);
      quinaryAmount = 0.0F;
      return true;
    } else {
      return false;
    }
  }

  private static void resetSecondaryCount() {
    IrisCompatibility.ensureInitialized();
    if (gpuTextureView != null) {
      gpuTextureView.close();
    }
    if (primaryGpuTextureView != null) {
      primaryGpuTextureView.close();
    }
    if (secondaryGpuTextureView != null) {
      secondaryGpuTextureView.close();
    }
    if (quaternaryGpuTextureView != null) {
      quaternaryGpuTextureView.close();
    }
    if (quinaryGpuTextureView != null) {
      quinaryGpuTextureView.close();
    }
    if (handsFlameBeforeGpuTexture != null) {
      handsFlameBeforeGpuTexture.close();
    }
    if (handsFlameSceneGpuTexture != null) {
      handsFlameSceneGpuTexture.close();
    }
    if (handsFlameHandTempGpuTexture != null) {
      handsFlameHandTempGpuTexture.close();
    }
    if (handsFlameTrailAGpuTexture != null) {
      handsFlameTrailAGpuTexture.close();
    }
    if (handsFlameTrailBGpuTexture != null) {
      handsFlameTrailBGpuTexture.close();
    }
    resetSecondaryCountForFlameHandRenderer();
    Object value = null;
    gpuTextureView = (GpuTextureView) value;
    Object value2 = null;
    primaryGpuTextureView = (GpuTextureView) value2;
    Object value3 = null;
    secondaryGpuTextureView = (GpuTextureView) value3;
    Object value4 = null;
    quaternaryGpuTextureView = (GpuTextureView) value4;
    Object value5 = null;
    quinaryGpuTextureView = (GpuTextureView) value5;
    Object value6 = null;
    handsFlameBeforeGpuTexture = (GpuTexture) value6;
    Object value7 = null;
    handsFlameSceneGpuTexture = (GpuTexture) value7;
    Object value8 = null;
    handsFlameHandTempGpuTexture = (GpuTexture) value8;
    Object value9 = null;
    handsFlameTrailAGpuTexture = (GpuTexture) value9;
    Object value10 = null;
    handsFlameTrailBGpuTexture = (GpuTexture) value10;
    width = -1;
    height = -1;
    Object value11 = null;
    captureBounds = (FlameHandRenderer.CaptureBounds) value11;
  }

  private static void applyFlameHandRenderer(int intValue) {
    source.putFloat((intValue >> 16 & 0xFF) / 255.0F);
    source.putFloat((intValue >> 8 & 0xFF) / 255.0F);
    source.putFloat((intValue & 0xFF) / 255.0F);
    source.putFloat(1.0F);
  }

  private static void initPipelines() {
    try {
      RenderPipeline pipeline =
          RenderPipeline.builder()
              .withLocation(pipelineEffectsHandsFlameTrailIdentifier)
              .withVertexShader(effectsHandsFlameFullscreenIdentifier)
              .withFragmentShader(effectsHandsFlameTrailIdentifier)
              .withVertexFormat(VertexFormats.EMPTY, DrawMode.TRIANGLES)
              .withUniform("HandsFlameData", UniformType.UNIFORM_BUFFER)
              .withSampler("BeforeSampler")
              .withSampler("AfterSampler")
              .withSampler("PrevTrailSampler")
              .withSampler("DepthSampler")
              .withSampler("NoHandDepthSampler")
              .withSampler("BoundsTexL")
              .withSampler("BoundsTexR")
              .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
              .withDepthWrite(false)
              .withCull(false)
              .build();
      handsFlameDataRenderPipeline = RenderPipelines.register(pipeline);
      RenderPipeline pipeline2 =
          RenderPipeline.builder()
              .withLocation(pipelineEffectsHandsFlameCompositeIdentifier)
              .withVertexShader(effectsHandsFlameFullscreenIdentifier)
              .withFragmentShader(effectsHandsFlameCompositeIdentifier)
              .withVertexFormat(VertexFormats.EMPTY, DrawMode.TRIANGLES)
              .withUniform("HandsFlameData", UniformType.UNIFORM_BUFFER)
              .withSampler("SceneSampler")
              .withSampler("BeforeSampler")
              .withSampler("AfterSampler")
              .withSampler("TrailSampler")
              .withSampler("DepthSampler")
              .withSampler("NoHandDepthSampler")
              .withBlend(BlendFunction.TRANSLUCENT)
              .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
              .withDepthWrite(false)
              .withCull(false)
              .build();
      primaryHandsFlameDataRenderPipeline = RenderPipelines.register(pipeline2);
      RenderPipeline pipeline3 =
          RenderPipeline.builder()
              .withLocation(pipelineEffectsHandsFlameRestoreIdentifier)
              .withVertexShader(effectsHandsFlameFullscreenIdentifier)
              .withFragmentShader(effectsHandsFlameRestoreIdentifier)
              .withVertexFormat(VertexFormats.EMPTY, DrawMode.TRIANGLES)
              .withSampler("SceneSampler")
              .withoutBlend()
              .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
              .withDepthWrite(false)
              .withCull(false)
              .build();
      sceneSamplerRenderPipeline = RenderPipelines.register(pipeline3);
      source = MemoryUtil.memAlloc(128);
      gpuBuffer =
          RenderSystem.getDevice().createBuffer(() -> "waterclient:hands_flame_uniform", 136, 128L);
      ByteBuffer data = MemoryUtil.memAlloc(4);
      data.putInt(0);
      data.flip();
      buffer =
          RenderSystem.getDevice()
              .createBuffer(() -> "waterclient:hands_flame_dummy_vertex", 40, data);
      MemoryUtil.memFree(data);
    } catch (Throwable failure) {
      resetGpuBuffer(failure);
    }
  }

  private static void resetSecondaryCountForFlameHandRenderer() {
    IrisCompatibility.ensureInitialized();
    for (int index = 0; index < 2; index++) {
      if (GPU_TEXTURE_VIEW_ARRAY[index] != null) {
        GPU_TEXTURE_VIEW_ARRAY[index].close();
      }
      if (GPU_TEXTURE_VIEW_ARRAYGpuTextureViewArray[index] != null) {
        GPU_TEXTURE_VIEW_ARRAYGpuTextureViewArray[index].close();
      }
      if (GPU_TEXTURE_ARRAY[index] != null) {
        GPU_TEXTURE_ARRAY[index].close();
      }
      if (GPU_TEXTURE_ARRAYGpuTextureArray[index] != null) {
        GPU_TEXTURE_ARRAYGpuTextureArray[index].close();
      }
      GPU_TEXTURE_VIEW_ARRAY[index] = null;
      GPU_TEXTURE_VIEW_ARRAYGpuTextureViewArray[index] = null;
      GPU_TEXTURE_ARRAY[index] = null;
      GPU_TEXTURE_ARRAYGpuTextureArray[index] = null;
    }
    secondaryCount = 0;
    tertiaryCount = -1;
    quaternaryCount = -1;
    quinaryCount = -1;
    Object value = null;
    format = (TextureFormat) value;
  }

  private static void renderComposite(
      CommandEncoder commandEncoder,
      Framebuffer framebuffer,
      GpuTextureView gpuTextureView2,
      GpuTextureView gpuTextureView3,
      GpuTextureView gpuTextureView4,
      GpuTextureView gpuTextureView5,
      GpuTextureView gpuTextureView6) {
    IrisCompatibility.ensureInitialized();
    try (RenderPass renderPass =
        commandEncoder.createRenderPass(
            () -> "waterclient:hands_flame_composite",
            framebuffer.getColorAttachmentView(),
            OptionalInt.empty(),
            null,
            OptionalDouble.empty())) {
      renderPass.setPipeline(primaryHandsFlameDataRenderPipeline);
      renderPass.setVertexBuffer(0, buffer);
      renderPass.bindTexture(
          "SceneSampler", gpuTextureView6, RenderSystem.getSamplerCache().get(FilterMode.LINEAR));
      renderPass.bindTexture(
          "BeforeSampler", gpuTextureView4, RenderSystem.getSamplerCache().get(FilterMode.LINEAR));
      renderPass.bindTexture(
          "AfterSampler", gpuTextureView5, RenderSystem.getSamplerCache().get(FilterMode.LINEAR));
      renderPass.bindTexture(
          "TrailSampler",
          getGpuTextureViewForQuinaryGpuTextureView(),
          RenderSystem.getSamplerCache().get(FilterMode.LINEAR));
      renderPass.bindTexture(
          "DepthSampler", gpuTextureView2, RenderSystem.getSamplerCache().get(FilterMode.NEAREST));
      renderPass.bindTexture(
          "NoHandDepthSampler",
          gpuTextureView3,
          RenderSystem.getSamplerCache().get(FilterMode.NEAREST));
      renderPass.setUniform("HandsFlameData", gpuBuffer.slice());
      renderPass.draw(0, 6);
    }
  }

  private static GpuTextureView getGpuTextureView() {
    return tertiaryEnabled ? quinaryGpuTextureView : quaternaryGpuTextureView;
  }

  private static GpuTextureView getGpuTextureViewForQuinaryGpuTextureView() {
    return tertiaryEnabled ? quaternaryGpuTextureView : quinaryGpuTextureView;
  }

  public static void canMainHandStackAndFramebuffer() {
    IrisCompatibility.ensureInitialized();
    if (canMainHandStack()) {
      Framebuffer framebuffer = MinecraftClient.getInstance().getFramebuffer();
      if (canColorAttachment(framebuffer)) {
        int textureHeight = framebuffer.textureHeight;
        int textureWidth = framebuffer.textureWidth;
        if (canDevice(textureWidth, textureHeight)) {
          try {
            int textureHeight2 = framebuffer.textureHeight;
            int textureWidth2 = framebuffer.textureWidth;
            FlameHandRenderer.CaptureBounds captureBounds2 =
                computeCaptureBounds(textureWidth2, textureHeight2);
            clearColorTexture(captureBounds2);
            if (!GlassHandRenderer.canColorAttachmentView()) {
              CommandEncoder commandEncoder = RenderSystem.getDevice().createCommandEncoder();
              GpuTexture colorAttachment = framebuffer.getColorAttachment();
              commandEncoder.copyTextureToTexture(
                  colorAttachment,
                  handsFlameHandTempGpuTexture,
                  0,
                  captureBounds2.x,
                  captureBounds2.y,
                  captureBounds2.x,
                  captureBounds2.y,
                  captureBounds2.width,
                  captureBounds2.height);
            }
            quaternaryEnabled = true;
          } catch (Throwable failure) {
            resetGpuBuffer(failure);
          }
          return;
        }
      }
    }
  }

  public static void canMainHandStackAndCanColorAttachment() {
    IrisCompatibility.ensureInitialized();
    quaternaryEnabled = false;
    if (canMainHandStack()) {
      Framebuffer framebuffer = MinecraftClient.getInstance().getFramebuffer();
      if (canColorAttachment(framebuffer)) {
        int textureHeight = framebuffer.textureHeight;
        int textureWidth = framebuffer.textureWidth;
        if (canDevice(textureWidth, textureHeight)) {
          try {
            int textureHeight2 = framebuffer.textureHeight;
            int textureWidth2 = framebuffer.textureWidth;
            FlameHandRenderer.CaptureBounds captureBounds2 =
                computeCaptureBounds(textureWidth2, textureHeight2);
            clearColorTexture(captureBounds2);
            CommandEncoder commandEncoder = RenderSystem.getDevice().createCommandEncoder();
            GpuTexture colorAttachment = framebuffer.getColorAttachment();
            commandEncoder.copyTextureToTexture(
                colorAttachment,
                handsFlameBeforeGpuTexture,
                0,
                captureBounds2.x,
                captureBounds2.y,
                captureBounds2.x,
                captureBounds2.y,
                captureBounds2.width,
                captureBounds2.height);
          } catch (Throwable failure) {
            resetGpuBuffer(failure);
          }
        }
      }
    }
  }

  public static void canMainHandStackForPlayer() {
    IrisCompatibility.ensureInitialized();
    if (quaternaryEnabled) {
      quaternaryEnabled = false;
      if (canMainHandStack()) {
        Framebuffer framebuffer = MinecraftClient.getInstance().getFramebuffer();
        if (canColorAttachment(framebuffer)) {
          int textureHeight = framebuffer.textureHeight;
          int textureWidth = framebuffer.textureWidth;
          if (canDevice(textureWidth, textureHeight)) {
            try {
              int textureHeight2 = framebuffer.textureHeight;
              int textureWidth2 = framebuffer.textureWidth;
              FlameHandRenderer.CaptureBounds captureBounds2 =
                  computeCaptureBounds(textureWidth2, textureHeight2);
              clearColorTexture(captureBounds2);
              boolean flag =
                  enabled
                      && (!primaryEnabled
                          || !MinecraftClient.getInstance().player.getMainHandStack().isEmpty()
                          || !MinecraftClient.getInstance().player.getOffHandStack().isEmpty());
              CommandEncoder commandEncoder = RenderSystem.getDevice().createCommandEncoder();
              if (flag) {
                GpuTextureView gpuTextureView2 =
                    GlassHandRenderer.canColorAttachmentViewForSenarySimpleFramebuffer();
                GpuTextureView depthAttachmentView = GlassHandRenderer.getDepthAttachmentView();
                boolean flag2 =
                    gpuTextureView2 != null && depthAttachmentView != null && ensureBlackTexture();
                GpuTextureView gpuTextureView3 = flag2 ? tertiaryGpuTextureView : gpuTextureView;
                GpuTextureView gpuTextureView4 = flag2 ? gpuTextureView2 : secondaryGpuTextureView;
                GpuTextureView gpuTextureView5 =
                    flag2 ? depthAttachmentView : framebuffer.getDepthAttachmentView();
                boolean flag3 = matchesState();
                float floatValue = flag3 ? getSenaryAmount() : 0.0F;
                int textureHeight3 = framebuffer.textureHeight;
                int textureWidth3 = framebuffer.textureWidth;
                computeCount(textureWidth3, textureHeight3, false, floatValue);
                commandEncoder.writeToBuffer(gpuBuffer.slice(0L, source.remaining()), source);
                if (flag3) {
                  renderTrail(
                      commandEncoder,
                      gpuTextureView5,
                      gpuTextureView5,
                      gpuTextureView3,
                      gpuTextureView4);
                  resetTertiaryEnabled();
                }
                GpuTexture colorAttachment = framebuffer.getColorAttachment();
                commandEncoder.copyTextureToTexture(
                    colorAttachment,
                    handsFlameSceneGpuTexture,
                    0,
                    captureBounds2.x,
                    captureBounds2.y,
                    captureBounds2.x,
                    captureBounds2.y,
                    captureBounds2.width,
                    captureBounds2.height);
                GpuTextureView gpuTextureView6 = primaryGpuTextureView;
                renderComposite(
                    commandEncoder,
                    framebuffer,
                    gpuTextureView5,
                    gpuTextureView5,
                    gpuTextureView3,
                    gpuTextureView4,
                    gpuTextureView6);
              }
            } catch (Throwable failure) {
              resetGpuBuffer(failure);
            }
            return;
          }
        }
      }
    }
  }

  private static GpuTexture createTexture(String text, int width2, int height2, int usage) {
    return RenderSystem.getDevice()
        .createTexture(() -> text, usage, TextureFormat.RGBA8, width2, height2, 1, 1);
  }

  public static void clearColorTexture(boolean enabled2) {
    IrisCompatibility.ensureInitialized();
    if (enabled != enabled2) {
      enabled = enabled2;
      if (!enabled2) {
        clearColorTexture();
        secondaryCount = 0;
        tertiaryCount = -1;
      }
    }
  }

  private static void resetGpuBuffer(Throwable throwable) {
    quinaryEnabled = true;
    ClientLog.logger.error("Hands flame renderer failed; disabling effect", throwable);
    resetGpuTextureView();
  }

  public static void canMainHandStackAndCanDevice() {
    IrisCompatibility.ensureInitialized();
    tertiaryCount = -1;
    if (canMainHandStack()) {
      Framebuffer framebuffer = MinecraftClient.getInstance().getFramebuffer();
      if (canColorAttachment(framebuffer)) {
        int textureHeight = framebuffer.textureHeight;
        int textureWidth = framebuffer.textureWidth;
        if (canDevice(textureWidth, textureHeight)) {
          try {
            int textureHeight2 = framebuffer.textureHeight;
            int textureWidth2 = framebuffer.textureWidth;
            FlameHandRenderer.CaptureBounds captureBounds2 =
                computeCaptureBounds(textureWidth2, textureHeight2);
            clearColorTexture(captureBounds2);
            ensureIrisDepthTextures(framebuffer);
            if (secondaryCount >= 2) {
              return;
            }
            tertiaryCount = secondaryCount;
            CommandEncoder commandEncoder = RenderSystem.getDevice().createCommandEncoder();
            GpuTexture depthAttachment = framebuffer.getDepthAttachment();
            GpuTexture target = GPU_TEXTURE_ARRAY[tertiaryCount];
            commandEncoder.copyTextureToTexture(
                depthAttachment,
                target,
                0,
                captureBounds2.x,
                captureBounds2.y,
                captureBounds2.x,
                captureBounds2.y,
                captureBounds2.width,
                captureBounds2.height);
          } catch (Throwable failure) {
            tertiaryCount = -1;
            resetGpuBuffer(failure);
          }
          return;
        }
      }
    }
  }

  public static void getFramebufferAndCanColorAttachment() {
    int index = tertiaryCount;
    IrisCompatibility.ensureInitialized();
    tertiaryCount = -1;
    if (index >= 0 && index < 2) {
      Framebuffer framebuffer = MinecraftClient.getInstance().getFramebuffer();
      if (canColorAttachment(framebuffer) && GPU_TEXTURE_ARRAYGpuTextureArray[index] != null) {
        try {
          int textureHeight = framebuffer.textureHeight;
          int textureWidth = framebuffer.textureWidth;
          FlameHandRenderer.CaptureBounds captureBounds2 =
              computeCaptureBounds(textureWidth, textureHeight);
          CommandEncoder commandEncoder = RenderSystem.getDevice().createCommandEncoder();
          GpuTexture depthAttachment = framebuffer.getDepthAttachment();
          GpuTexture target = GPU_TEXTURE_ARRAYGpuTextureArray[index];
          commandEncoder.copyTextureToTexture(
              depthAttachment,
              target,
              0,
              captureBounds2.x,
              captureBounds2.y,
              captureBounds2.x,
              captureBounds2.y,
              captureBounds2.width,
              captureBounds2.height);
          secondaryCount = Math.max(secondaryCount, index + 1);
        } catch (Throwable failure) {
          resetGpuBuffer(failure);
        }
      }
    }
  }

  public static void clearColorTexture() {
    IrisCompatibility.ensureInitialized();
    quaternaryEnabled = false;
    if (handsFlameTrailAGpuTexture != null && handsFlameTrailBGpuTexture != null) {
      try {
        CommandEncoder commandEncoder = RenderSystem.getDevice().createCommandEncoder();
        commandEncoder.clearColorTexture(handsFlameTrailAGpuTexture, 0);
        commandEncoder.clearColorTexture(handsFlameTrailBGpuTexture, 0);
      } catch (Throwable failure) {
        resetGpuBuffer(failure);
      }
    }
  }

  private static float getAmount() {
    return (float) (System.nanoTime() % 180000000000L) / 1.0E9F;
  }

  private static boolean canColorAttachment(Framebuffer framebuffer) {
    IrisCompatibility.ensureInitialized();
    return framebuffer != null
        && framebuffer.getColorAttachment() != null
        && framebuffer.getColorAttachmentView() != null
        && framebuffer.getDepthAttachmentView() != null
        && framebuffer.textureWidth > 0
        && framebuffer.textureHeight > 0;
  }

  static {
    pipelineEffectsHandsFlameTrailIdentifier = of("pipeline/effects/hands_flame_trail");
    pipelineEffectsHandsFlameCompositeIdentifier = of("pipeline/effects/hands_flame_composite");
    pipelineEffectsHandsFlameRestoreIdentifier = of("pipeline/effects/hands_flame_restore");
    effectsHandsFlameFullscreenIdentifier = of("effects/hands_flame/fullscreen");
    effectsHandsFlameTrailIdentifier = of("effects/hands_flame/trail");
    effectsHandsFlameCompositeIdentifier = of("effects/hands_flame/composite");
    effectsHandsFlameRestoreIdentifier = of("effects/hands_flame/restore");
    primaryCount = GlStateSnapshot.computeCount(255, 255, 255, 230);
  }

  public record CaptureBounds(int x, int y, int width, int height) {
    public int x() {
      return this.x;
    }

    public int y() {
      return this.y;
    }

    public int width() {
      return this.width;
    }

    public int height() {
      return this.height;
    }
  }
}
