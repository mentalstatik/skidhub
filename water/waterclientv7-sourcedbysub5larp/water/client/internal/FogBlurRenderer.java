package water.client.internal;

import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderPipeline.Builder;
import com.mojang.blaze3d.platform.DepthTestFunction;
import com.mojang.blaze3d.systems.CommandEncoder;
import com.mojang.blaze3d.systems.GpuDevice;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.GpuTexture;
import com.mojang.blaze3d.textures.GpuTextureView;
import com.mojang.blaze3d.textures.TextureFormat;
import com.mojang.blaze3d.vertex.VertexFormat.DrawMode;
import java.nio.ByteBuffer;
import java.util.OptionalInt;
import net.minecraft.block.enums.CameraSubmersionType;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gl.Framebuffer;
import net.minecraft.client.gl.GpuSampler;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.gl.SimpleFramebuffer;
import net.minecraft.client.gl.UniformType;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.util.Identifier;
import org.lwjgl.system.MemoryStack;

public final class FogBlurRenderer {
  private static final Identifier pipelinePostFogblurKawaseDownIdentifier;
  private static final Identifier pipelinePostFogblurKawaseUpIdentifier;
  private static final Identifier pipelinePostFogblurCompositeIdentifier;
  private static final Identifier postFogblurKawaseIdentifier;
  private static final Identifier uiKawaseDownIdentifier;
  private static final Identifier uiKawaseUpIdentifier;
  private static final Identifier postFogblurCompositeIdentifier;
  private static float intensity = 0.55F;
  private static float intensityAmount = 0.65F;
  private static float primaryIntensity = 0.78F;
  private static float secondaryIntensity = 0.0F;
  private static float tertiaryIntensity = 0.0F;
  private static float quaternaryIntensity = 0.0F;
  private static float quinaryIntensity = 0.0F;
  private static RenderPipeline kawaseParamsRenderPipeline;
  private static RenderPipeline primaryKawaseParamsRenderPipeline;
  private static RenderPipeline postFogblurFogblurRenderPipeline;
  private static GpuBuffer buffer;
  private static GpuBuffer bufferGpuBuffer;
  private static GpuTexture gpuTexture;
  private static GpuTextureView gpuTextureView;
  private static GpuTexture primaryGpuTexture;
  private static GpuTextureView primaryGpuTextureView;
  private static final SimpleFramebuffer[] SIMPLE_FRAMEBUFFER_ARRAY = new SimpleFramebuffer[4];
  private static final SimpleFramebuffer[] SIMPLE_FRAMEBUFFER_ARRAYSimpleFramebufferArray =
      new SimpleFramebuffer[4];
  private static int width = -1;
  private static int height = -1;
  private static int count = -1;
  private static int primaryCount = -1;
  private static int secondaryCount;
  private static boolean enabled;
  private static GpuTexture secondaryGpuTexture;
  private static GpuTextureView secondaryGpuTextureView;
  private static int tertiaryCount = -1;
  private static int quaternaryCount = -1;
  private static boolean primaryEnabled;

  private FogBlurRenderer() {}

  public static void resetGpuTextureView() {
    resetSecondaryGpuTextureView();
  }

  private static float max(float floatValue, float rainGradient, float floatValue2) {
    return Math.max(rainGradient, Math.min(floatValue2, floatValue));
  }

  public static void getColorAttachment(
      Framebuffer framebuffer, float floatValue, float floatValue2) {
    if (!enabled
        && framebuffer != null
        && framebuffer.getColorAttachment() != null
        && framebuffer.getColorAttachmentView() != null
        && framebuffer.getDepthAttachment() != null) {
      if (framebuffer.textureWidth > 0 && framebuffer.textureHeight > 0) {
        init();
        if (kawaseParamsRenderPipeline != null
            && primaryKawaseParamsRenderPipeline != null
            && postFogblurFogblurRenderPipeline != null
            && buffer != null
            && bufferGpuBuffer != null) {
          int intValue = clamp(floatValue);
          int textureHeight = framebuffer.textureHeight;
          int textureWidth = framebuffer.textureWidth;
          if (ensureTargets(textureWidth, textureHeight, intValue)) {
            try {
              CommandEncoder commandEncoder = RenderSystem.getDevice().createCommandEncoder();
              commandEncoder.copyTextureToTexture(
                  framebuffer.getColorAttachment(),
                  gpuTexture,
                  0,
                  0,
                  0,
                  0,
                  0,
                  framebuffer.textureWidth,
                  framebuffer.textureHeight);
              commandEncoder.copyTextureToTexture(
                  framebuffer.getDepthAttachment(),
                  primaryGpuTexture,
                  0,
                  0,
                  0,
                  0,
                  0,
                  framebuffer.textureWidth,
                  framebuffer.textureHeight);
              float floatValue3 = max((0.85F + floatValue * 0.06F), 0.85F, 2.0F);
              int textureHeight2 = framebuffer.textureHeight;
              int textureWidth2 = framebuffer.textureWidth;
              GpuTextureView gpuTextureView2 = gpuTextureView;
              GpuTextureView gpuTextureView3 = gpuTextureView2;
              GpuTextureView gpuTextureView5 =
                  getRenderKawasePass(
                      gpuTextureView2, textureWidth2, textureHeight2, intValue, floatValue3);
              float floatValue4 = getViewDistance();
              if (canCamera()) {
                float floatValue5 = Math.min(floatValue4, 32.0F);
                floatValue2 *= floatValue5 / floatValue4;
                floatValue4 = floatValue5;
              }
              float floatValue6 = Math.max(1.0F, floatValue4 * 0.96F);
              float floatValue8 = max(floatValue2, 1.0F, floatValue6);
              float floatValue9 = max((32.0F + floatValue * 1.8F), 36.0F, 72.0F);
              float floatValue10 = floatValue8 / floatValue4;
              float intensity2 = max(floatValue10, 0.0F, 0.995F);
              float floatValue11 = (floatValue8 + floatValue9) / floatValue4;
              float intensity3 = max(floatValue11, (intensity2 + 0.002F), 1.0F);
              float intensity4 = max(1.0F, 0.0F, 1.0F);
              GpuTextureView gpuTextureView6 =
                  primaryEnabled && secondaryGpuTextureView != null
                      ? secondaryGpuTextureView
                      : primaryGpuTextureView;
              gpuTextureView3 = framebuffer.getColorAttachmentView();
              composite(
                  gpuTextureView3,
                  gpuTextureView5,
                  gpuTextureView6,
                  intensity4,
                  floatValue4,
                  intensity2,
                  intensity3);
            } catch (Throwable failure) {
              enabled = true;
              resetSecondaryGpuTextureView();
              resetBuffer();
              resetBufferGpuBuffer();
            }
          }
        }
      }
    }
  }

  private static Identifier of(String path) {
    return Identifier.of("waterclient", path);
  }

  private static void init() {
    if (!enabled) {
      try {
        if (kawaseParamsRenderPipeline == null) {
          RenderPipeline pipeline =
              RenderPipeline.builder()
                  .withLocation(pipelinePostFogblurKawaseDownIdentifier)
                  .withVertexShader(postFogblurKawaseIdentifier)
                  .withFragmentShader(uiKawaseDownIdentifier)
                  .withVertexFormat(VertexFormats.EMPTY, DrawMode.TRIANGLES)
                  .withUniform("KawaseParams", UniformType.UNIFORM_BUFFER)
                  .withSampler("Sampler0")
                  .withBlend(BlendFunction.TRANSLUCENT)
                  .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
                  .withDepthWrite(false)
                  .withCull(false)
                  .build();
          kawaseParamsRenderPipeline = RenderPipelines.register(pipeline);
        }
        if (primaryKawaseParamsRenderPipeline == null) {
          RenderPipeline pipeline2 =
              RenderPipeline.builder()
                  .withLocation(pipelinePostFogblurKawaseUpIdentifier)
                  .withVertexShader(postFogblurKawaseIdentifier)
                  .withFragmentShader(uiKawaseUpIdentifier)
                  .withVertexFormat(VertexFormats.EMPTY, DrawMode.TRIANGLES)
                  .withUniform("KawaseParams", UniformType.UNIFORM_BUFFER)
                  .withSampler("Sampler0")
                  .withBlend(BlendFunction.TRANSLUCENT)
                  .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
                  .withDepthWrite(false)
                  .withCull(false)
                  .build();
          primaryKawaseParamsRenderPipeline = RenderPipelines.register(pipeline2);
        }
        if (postFogblurFogblurRenderPipeline == null) {
          Builder builder =
              RenderPipeline.builder().withLocation(pipelinePostFogblurCompositeIdentifier);
          RenderPipeline pipeline3 =
              builder
                  .withVertexShader(of("post/fogblur/fogblur"))
                  .withFragmentShader(postFogblurCompositeIdentifier)
                  .withVertexFormat(VertexFormats.EMPTY, DrawMode.TRIANGLES)
                  .withUniform("FogBlurData", UniformType.UNIFORM_BUFFER)
                  .withSampler("BlurSampler")
                  .withSampler("DepthSampler")
                  .withBlend(BlendFunction.TRANSLUCENT)
                  .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
                  .withDepthWrite(false)
                  .withCull(false)
                  .build();
          postFogblurFogblurRenderPipeline = RenderPipelines.register(pipeline3);
        }
        if (buffer == null || buffer.isClosed() || buffer.size() < 48L) {
          resetBuffer();
          buffer =
              RenderSystem.getDevice()
                  .createBuffer(() -> "waterclient:fog_blur_uniforms", 136, 48L);
        }
        if (bufferGpuBuffer == null || bufferGpuBuffer.isClosed() || bufferGpuBuffer.size() < 48L) {
          resetBufferGpuBuffer();
          bufferGpuBuffer =
              RenderSystem.getDevice()
                  .createBuffer(() -> "waterclient:fog_blur_kawase_uniforms", 136, 48L);
        }
      } catch (Throwable failure) {
        enabled = true;
        Object value = null;
        kawaseParamsRenderPipeline = (RenderPipeline) value;
        Object value2 = null;
        primaryKawaseParamsRenderPipeline = (RenderPipeline) value2;
        Object value3 = null;
        postFogblurFogblurRenderPipeline = (RenderPipeline) value3;
        resetBuffer();
        resetBufferGpuBuffer();
      }
    }
  }

  public static void resetPrimaryEnabled() {
    primaryEnabled = false;
  }

  private static void composite(
      GpuTextureView colorAttachment,
      GpuTextureView gpuTextureView2,
      GpuTextureView gpuTextureView3,
      float intensity2,
      float intensity3,
      float intensity4,
      float intensity5) {
    if (colorAttachment != null
        && gpuTextureView2 != null
        && gpuTextureView3 != null
        && !(intensity2 <= 0.0F)) {
      CommandEncoder commandEncoder = RenderSystem.getDevice().createCommandEncoder();
      writeToBuffer(commandEncoder, intensity2, intensity3, intensity4, intensity5);
      try (RenderPass renderPass =
          commandEncoder.createRenderPass(
              () -> "waterclient:fog_blur_composite", colorAttachment, OptionalInt.empty())) {
        renderPass.setPipeline(postFogblurFogblurRenderPipeline);
        renderPass.setUniform("FogBlurData", buffer);
        renderPass.bindTexture(
            "BlurSampler", gpuTextureView2, GuiSamplers.getDeviceForGpuSampler());
        renderPass.bindTexture("DepthSampler", gpuTextureView3, GuiSamplers.getDevice());
        renderPass.draw(0, 6);
      }
    }
  }

  public static void isFinite(float floatValue, float floatValue2, float floatValue3) {
    if (Float.isFinite(floatValue) && Float.isFinite(floatValue2) && Float.isFinite(floatValue3)) {
      intensity = max(floatValue, 0.0F, 1.0F);
      intensityAmount = max(floatValue2, 0.0F, 1.0F);
      primaryIntensity = max(floatValue3, 0.0F, 1.0F);
    }
  }

  private static GpuTextureView getRenderKawasePass(
      GpuTextureView gpuTextureView2,
      int intValue,
      int intValue2,
      int intValue3,
      float floatValue) {
    if (gpuTextureView2 == null) {
      return null;
    }
    GpuTextureView gpuTextureView3 = gpuTextureView2;
    int intValue4 = intValue;
    int intValue5 = intValue2;
    GpuSampler deviceForGpuSampler = GuiSamplers.getDeviceForGpuSampler();
    for (int index = 0; index < intValue3; index++) {
      SimpleFramebuffer simpleFramebuffer = SIMPLE_FRAMEBUFFER_ARRAY[index];
      RenderPipeline renderPipeline = kawaseParamsRenderPipeline;
      renderKawasePass(
          renderPipeline,
          gpuTextureView3,
          intValue4,
          intValue5,
          simpleFramebuffer,
          floatValue,
          deviceForGpuSampler);
      gpuTextureView3 = simpleFramebuffer.getColorAttachmentView();
      intValue4 = simpleFramebuffer.textureWidth;
      intValue5 = simpleFramebuffer.textureHeight;
    }
    for (int index2 = intValue3 - 2; index2 >= 0; index2--) {
      SimpleFramebuffer simpleFramebuffer2 = SIMPLE_FRAMEBUFFER_ARRAYSimpleFramebufferArray[index2];
      RenderPipeline renderPipeline2 = primaryKawaseParamsRenderPipeline;
      renderKawasePass(
          renderPipeline2,
          gpuTextureView3,
          intValue4,
          intValue5,
          simpleFramebuffer2,
          floatValue,
          deviceForGpuSampler);
      gpuTextureView3 = simpleFramebuffer2.getColorAttachmentView();
      intValue4 = simpleFramebuffer2.textureWidth;
      intValue5 = simpleFramebuffer2.textureHeight;
    }
    return gpuTextureView3;
  }

  private static SimpleFramebuffer computeSimpleFramebuffer(
      SimpleFramebuffer simpleFramebuffer, String name, int width2, int height2) {
    if (simpleFramebuffer == null) {
      return new SimpleFramebuffer(name, width2, height2, false);
    }
    if (simpleFramebuffer.textureWidth != width2 || simpleFramebuffer.textureHeight != height2) {
      simpleFramebuffer.resize(width2, height2);
    }
    return simpleFramebuffer;
  }

  private static void renderKawasePass(
      RenderPipeline pipeline,
      GpuTextureView gpuTextureView2,
      int intValue,
      int intValue2,
      SimpleFramebuffer simpleFramebuffer,
      float floatValue,
      GpuSampler sampler) {
    if (gpuTextureView2 != null
        && simpleFramebuffer != null
        && simpleFramebuffer.getColorAttachmentView() != null) {
      CommandEncoder commandEncoder = RenderSystem.getDevice().createCommandEncoder();
      try (MemoryStack memoryStack = MemoryStack.stackPush()) {
        ByteBuffer source = memoryStack.calloc(48);
        source.putFloat(0, 0.0F);
        source.putFloat(4, 0.0F);
        source.putFloat(8, 1.0F);
        source.putFloat(12, 1.0F);
        source.putFloat(16, floatValue / Math.max(intValue, 1));
        source.putFloat(20, floatValue / Math.max(intValue2, 1));
        source.putFloat(32, intensity);
        source.putFloat(36, intensityAmount);
        source.putFloat(40, primaryIntensity);
        source.putFloat(44, 1.0F);
        source.position(0);
        commandEncoder.writeToBuffer(bufferGpuBuffer.slice(0L, 48L), source);
        try (RenderPass renderPass =
            commandEncoder.createRenderPass(
                () -> "waterclient:fog_blur_kawase",
                simpleFramebuffer.getColorAttachmentView(),
                OptionalInt.of(0))) {
          renderPass.setPipeline(pipeline);
          renderPass.bindTexture("Sampler0", gpuTextureView2, sampler);
          renderPass.setUniform("KawaseParams", bufferGpuBuffer);
          renderPass.draw(0, 6);
        }
      }
    }
  }

  public static void isFinite(
      float floatValue, float floatValue2, float floatValue3, float floatValue4) {
    if (Float.isFinite(floatValue)
        && Float.isFinite(floatValue2)
        && Float.isFinite(floatValue3)
        && Float.isFinite(floatValue4)) {
      secondaryIntensity = max(floatValue, 0.0F, 1.0F);
      tertiaryIntensity = max(floatValue2, 0.0F, 1.0F);
      quaternaryIntensity = max(floatValue3, 0.0F, 1.0F);
      quinaryIntensity = max(floatValue4, 0.0F, 1.0F);
    } else {
      quinaryIntensity = 0.0F;
      quaternaryIntensity = 0.0F;
      tertiaryIntensity = 0.0F;
      secondaryIntensity = 0.0F;
    }
  }

  public static boolean isEnabled() {
    return enabled;
  }

  private static void resetSecondaryGpuTextureView() {
    if (gpuTextureView != null) {
      gpuTextureView.close();
      Object value = null;
      gpuTextureView = (GpuTextureView) value;
    }
    if (gpuTexture != null) {
      gpuTexture.close();
      Object value2 = null;
      gpuTexture = (GpuTexture) value2;
    }
    if (primaryGpuTextureView != null) {
      primaryGpuTextureView.close();
      Object value3 = null;
      primaryGpuTextureView = (GpuTextureView) value3;
    }
    if (primaryGpuTexture != null) {
      primaryGpuTexture.close();
      Object value4 = null;
      primaryGpuTexture = (GpuTexture) value4;
    }
    for (int index = 0; index < 4; index++) {
      if (SIMPLE_FRAMEBUFFER_ARRAY[index] != null) {
        SIMPLE_FRAMEBUFFER_ARRAY[index].delete();
        SIMPLE_FRAMEBUFFER_ARRAY[index] = null;
      }
      if (SIMPLE_FRAMEBUFFER_ARRAYSimpleFramebufferArray[index] != null) {
        SIMPLE_FRAMEBUFFER_ARRAYSimpleFramebufferArray[index].delete();
        SIMPLE_FRAMEBUFFER_ARRAYSimpleFramebufferArray[index] = null;
      }
    }
    resetSecondaryGpuTextureViewForSecondaryGpuTextureView();
    width = -1;
    height = -1;
    count = -1;
    primaryCount = -1;
    secondaryCount = 0;
  }

  private static boolean ensureTargets(int width2, int height2, int secondaryCount2) {
    GpuDevice gpuDevice = RenderSystem.tryGetDevice();
    if (gpuDevice == null) {
      return false;
    }
    int count2 = Math.max(1, Math.round(width2 * max(0.52F, 0.25F, 0.75F)));
    int primaryCount2 = Math.max(1, Math.round(height2 * max(0.52F, 0.25F, 0.75F)));
    if (gpuTexture != null
        && primaryGpuTexture != null
        && width == width2
        && height == height2
        && count == count2
        && primaryCount == primaryCount2
        && secondaryCount >= secondaryCount2) {
      return true;
    }
    resetSecondaryGpuTextureView();
    gpuTexture =
        gpuDevice.createTexture(
            () -> "waterclient:fog_blur_scene_copy", 5, TextureFormat.RGBA8, width2, height2, 1, 1);
    gpuTextureView = gpuDevice.createTextureView(gpuTexture);
    primaryGpuTexture =
        gpuDevice.createTexture(
            () -> "waterclient:fog_blur_depth_copy",
            5,
            TextureFormat.DEPTH32,
            width2,
            height2,
            1,
            1);
    primaryGpuTextureView = gpuDevice.createTextureView(primaryGpuTexture);
    int intValue = count2;
    int intValue2 = primaryCount2;
    for (int index = 0; index < secondaryCount2; index++) {
      SimpleFramebuffer simpleFramebuffer = SIMPLE_FRAMEBUFFER_ARRAY[index];
      String text = "waterclient_fog_blur_down_" + index;
      SIMPLE_FRAMEBUFFER_ARRAY[index] =
          computeSimpleFramebuffer(simpleFramebuffer, text, intValue, intValue2);
      if (index < secondaryCount2 - 1) {
        simpleFramebuffer = SIMPLE_FRAMEBUFFER_ARRAYSimpleFramebufferArray[index];
        text = "waterclient_fog_blur_up_" + index;
        SIMPLE_FRAMEBUFFER_ARRAYSimpleFramebufferArray[index] =
            computeSimpleFramebuffer(simpleFramebuffer, text, intValue, intValue2);
      }
      intValue = Math.max(intValue / 2, 1);
      intValue2 = Math.max(intValue2 / 2, 1);
    }
    width = width2;
    height = height2;
    count = count2;
    primaryCount = primaryCount2;
    secondaryCount = secondaryCount2;
    return true;
  }

  private static void writeToBuffer(
      CommandEncoder commandEncoder,
      float intensity2,
      float intensity3,
      float intensity4,
      float intensity5) {
    try (MemoryStack memoryStack = MemoryStack.stackPush()) {
      ByteBuffer source = memoryStack.calloc(48);
      source.putFloat(0, 0.0F);
      source.putFloat(4, 0.0F);
      source.putFloat(8, 0.0F);
      source.putFloat(12, intensity2);
      source.putFloat(16, 0.05F);
      source.putFloat(20, intensity3);
      source.putFloat(24, intensity4);
      source.putFloat(28, intensity5);
      source.putFloat(32, secondaryIntensity);
      source.putFloat(36, tertiaryIntensity);
      source.putFloat(40, quaternaryIntensity);
      source.putFloat(44, quinaryIntensity);
      source.position(0);
      commandEncoder.writeToBuffer(buffer.slice(0L, 48L), source);
    }
  }

  private static void resetSecondaryGpuTextureViewForSecondaryGpuTextureView() {
    if (secondaryGpuTextureView != null) {
      secondaryGpuTextureView.close();
      Object value = null;
      secondaryGpuTextureView = (GpuTextureView) value;
    }
    if (secondaryGpuTexture != null) {
      secondaryGpuTexture.close();
      Object value2 = null;
      secondaryGpuTexture = (GpuTexture) value2;
    }
    tertiaryCount = -1;
    quaternaryCount = -1;
    primaryEnabled = false;
  }

  private static float getViewDistance() {
    MinecraftClient instance = MinecraftClient.getInstance();
    return instance != null && instance.options != null
        ? Math.max(96.0F, (instance.options.getViewDistance().getValue() + 1) * 16.0F)
        : 192.0F;
  }

  private static int clamp(float floatValue) {
    return Math.clamp(
        (floatValue >= 14.0F ? 4 : (floatValue >= 8.0F ? 3 : (floatValue >= 3.0F ? 2 : 1))),
        1,
        Math.max(1, 2));
  }

  public static GpuTextureView computeGpuTextureView(int intValue, int intValue2) {
    if (enabled || gpuTextureView == null) {
      return null;
    } else {
      return width == intValue && height == intValue2 ? gpuTextureView : null;
    }
  }

  public static void captureOpaqueDepth(Framebuffer framebuffer) {
    if (!enabled
        && framebuffer != null
        && framebuffer.getDepthAttachment() != null
        && framebuffer.textureWidth > 0
        && framebuffer.textureHeight > 0) {
      try {
        GpuTexture depthAttachment = framebuffer.getDepthAttachment();
        GpuDevice gpuDevice = RenderSystem.tryGetDevice();
        if (gpuDevice == null) {
          return;
        }
        if (secondaryGpuTexture == null
            || tertiaryCount != framebuffer.textureWidth
            || quaternaryCount != framebuffer.textureHeight) {
          resetSecondaryGpuTextureViewForSecondaryGpuTextureView();
          secondaryGpuTexture =
              gpuDevice.createTexture(
                  () -> "waterclient:fog_blur_opaque_depth",
                  5,
                  depthAttachment.getFormat(),
                  framebuffer.textureWidth,
                  framebuffer.textureHeight,
                  1,
                  1);
          secondaryGpuTextureView = gpuDevice.createTextureView(secondaryGpuTexture);
          tertiaryCount = framebuffer.textureWidth;
          quaternaryCount = framebuffer.textureHeight;
        }
        RenderSystem.getDevice()
            .createCommandEncoder()
            .copyTextureToTexture(
                depthAttachment,
                secondaryGpuTexture,
                0,
                0,
                0,
                0,
                0,
                framebuffer.textureWidth,
                framebuffer.textureHeight);
        primaryEnabled = true;
      } catch (Throwable failure) {
        primaryEnabled = false;
      }
    }
  }

  private static boolean canCamera() {
    MinecraftClient instance = MinecraftClient.getInstance();
    return instance != null
            && instance.gameRenderer != null
            && instance.gameRenderer.getCamera() != null
        ? instance.gameRenderer.getCamera().getSubmersionType() == CameraSubmersionType.WATER
        : false;
  }

  private static void resetBuffer() {
    if (buffer != null) {
      buffer.close();
      Object value = null;
      buffer = (GpuBuffer) value;
    }
  }

  private static void resetBufferGpuBuffer() {
    if (bufferGpuBuffer != null) {
      bufferGpuBuffer.close();
      Object value = null;
      bufferGpuBuffer = (GpuBuffer) value;
    }
  }

  static {
    pipelinePostFogblurKawaseDownIdentifier = of("pipeline/post/fogblur/kawase_down");
    pipelinePostFogblurKawaseUpIdentifier = of("pipeline/post/fogblur/kawase_up");
    pipelinePostFogblurCompositeIdentifier = of("pipeline/post/fogblur/composite");
    postFogblurKawaseIdentifier = of("post/fogblur/kawase");
    uiKawaseDownIdentifier = of("ui/kawase/down");
    uiKawaseUpIdentifier = of("ui/kawase/up");
    postFogblurCompositeIdentifier = of("post/fogblur/composite");
  }
}
