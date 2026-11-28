package water.client.internal;

import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.platform.DepthTestFunction;
import com.mojang.blaze3d.platform.DestFactor;
import com.mojang.blaze3d.platform.SourceFactor;
import com.mojang.blaze3d.systems.CommandEncoder;
import com.mojang.blaze3d.systems.GpuDevice;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.GpuTexture;
import com.mojang.blaze3d.textures.GpuTextureView;
import com.mojang.blaze3d.textures.TextureFormat;
import com.mojang.blaze3d.vertex.VertexFormat;
import com.mojang.blaze3d.vertex.VertexFormat.DrawMode;
import com.mojang.blaze3d.vertex.VertexFormatElement;
import java.nio.ByteBuffer;
import java.util.OptionalDouble;
import java.util.OptionalInt;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gl.Framebuffer;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.gl.SimpleFramebuffer;
import net.minecraft.client.gl.UniformType;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.util.Identifier;
import org.lwjgl.system.MemoryStack;
import water.client.module.FeatureModule;

public final class GuiMotionBlur {
  private static final VertexFormat vertexFormat =
      VertexFormat.builder()
          .add("Position", VertexFormatElement.POSITION)
          .add("UV0", VertexFormatElement.UV0)
          .add("UV1", VertexFormatElement.UV1)
          .add("Color", VertexFormatElement.COLOR)
          .build();
  private static final int vertexSize = vertexFormat.getVertexSize();
  private static final int COUNT = 1152 * vertexSize;
  private static final Identifier pipelinePostGuimotionblurGaussianIdentifier;
  private static final Identifier pipelinePostGuimotionblurMaskIdentifier;
  private static final Identifier pipelinePostGuimotionblurMaskReplaceIdentifier;
  private static final Identifier pipelinePostGuimotionblurCompositeIdentifier;
  private static final Identifier postGuimotionblurFullscreenIdentifier;
  private static final Identifier postGuimotionblurGaussianIdentifier;
  private static final Identifier postGuimotionblurMaskIdentifier;
  private static final Identifier postGuimotionblurCompositeIdentifier;
  private static final RenderPipeline motionInputRenderPipeline;
  private static final RenderPipeline pipeline;
  private static final RenderPipeline pipelineRenderPipeline;
  private static final RenderPipeline motionSceneRenderPipeline;
  private static GpuBuffer buffer;
  private static GpuBuffer bufferGpuBuffer;
  private static GpuBuffer gpuBuffer;
  private static GpuBuffer primaryGpuBuffer;
  private static GpuTexture gpuTexture;
  private static GpuTextureView gpuTextureView;
  private static GpuTexture primaryGpuTexture;
  private static GpuTextureView primaryGpuTextureView;
  private static GpuTexture secondaryGpuTexture;
  private static GpuTextureView secondaryGpuTextureView;
  private static SimpleFramebuffer simpleFramebuffer;
  private static SimpleFramebuffer primarySimpleFramebuffer;
  private static SimpleFramebuffer secondarySimpleFramebuffer;
  private static SimpleFramebuffer tertiarySimpleFramebuffer;
  private static SimpleFramebuffer quaternarySimpleFramebuffer;
  private static int width = -1;
  private static int height = -1;
  private static int widthCount = -1;
  private static int heightCount = -1;
  private static boolean enabled;
  private static Framebuffer framebuffer;
  private static boolean primaryEnabled;
  private static Framebuffer primaryFramebuffer;
  private static boolean secondaryEnabled;
  private static boolean tertiaryEnabled;

  private GuiMotionBlur() {}

  public static void applyGuiMotionBlur() {
    applyGuiMotionBlurAndResetGpuTextureView();
    secondaryEnabled = false;
  }

  private static float computeAmount(float floatValue, float rainGradient, float floatValue2) {
    return floatValue2 < rainGradient
        ? rainGradient
        : Math.max(rainGradient, Math.min(floatValue2, floatValue));
  }

  private static Identifier of(String path) {
    return Identifier.of("waterclient", path);
  }

  private static void applyGuiMotionBlur(GpuBuffer gpuBuffer2) {
    if (gpuBuffer2 != null) {
      gpuBuffer2.close();
    }
  }

  private static void composite(
      CommandEncoder commandEncoder,
      GpuTextureView colorAttachment,
      GpuTextureView gpuTextureView2,
      GpuTextureView gpuTextureView3,
      GpuTextureView gpuTextureView4,
      GpuTextureView gpuTextureView5,
      GpuTextureView gpuTextureView6,
      float intensity,
      float floatValue,
      int x,
      int intValue,
      int width2,
      int height2,
      int intValue2,
      int intValue3,
      float[] floatValues,
      int intValue4,
      int intValue5,
      int intValue6,
      int intValue7,
      float intensity2,
      float intensity3,
      float intensity4) {
    if (colorAttachment != null
        && gpuTextureView2 != null
        && gpuTextureView3 != null
        && gpuTextureView4 != null
        && gpuTextureView5 != null
        && gpuTextureView6 != null) {
      int y = Math.max(0, intValue3 - (intValue + height2));
      writeToBuffer(
          commandEncoder,
          intensity,
          floatValue,
          intValue2,
          intValue3,
          floatValues,
          intValue4,
          intValue5,
          intValue6,
          intValue7,
          intensity2,
          intensity3,
          intensity4);
      try (RenderPass renderPass =
          commandEncoder.createRenderPass(
              () -> "waterclient:gui_motion_blur_composite",
              colorAttachment,
              OptionalInt.empty(),
              null,
              OptionalDouble.empty())) {
        renderPass.setPipeline(motionSceneRenderPipeline);
        renderPass.setVertexBuffer(0, buffer);
        renderPass.enableScissor(x, y, width2, height2);
        renderPass.bindTexture(
            "MotionScene", gpuTextureView2, GuiSamplers.getDeviceForGpuSampler());
        renderPass.bindTexture(
            "MotionBackground", gpuTextureView4, GuiSamplers.getDeviceForGpuSampler());
        renderPass.bindTexture(
            "MotionBlurred", gpuTextureView3, GuiSamplers.getDeviceForGpuSampler());
        renderPass.bindTexture(
            "MotionBackgroundBlurred", gpuTextureView5, GuiSamplers.getDeviceForGpuSampler());
        renderPass.bindTexture("MotionMask", gpuTextureView6, GuiSamplers.getDeviceForGpuSampler());
        renderPass.setUniform("MotionCompositeParams", primaryGpuBuffer.slice());
        renderPass.draw(0, 6);
      }
    }
  }

  private static boolean ensureReady(int width2, int height2) {
    try {
      GpuDevice gpuDevice = RenderSystem.tryGetDevice();
      if (gpuDevice == null) {
        return false;
      }
      if (!tertiaryEnabled) {
        RenderPipeline pipeline2 = motionInputRenderPipeline;
        RenderPipelines.register(pipeline2);
        RenderPipeline pipeline3 = pipeline;
        RenderPipelines.register(pipeline3);
        RenderPipeline pipeline4 = pipelineRenderPipeline;
        RenderPipelines.register(pipeline4);
        RenderPipeline pipeline5 = motionSceneRenderPipeline;
        RenderPipelines.register(pipeline5);
        tertiaryEnabled = true;
      }
      if (buffer == null || buffer.isClosed()) {
        buffer = FullscreenQuad.getOrCreate();
      }
      if (bufferGpuBuffer == null || bufferGpuBuffer.isClosed() || bufferGpuBuffer.size() < COUNT) {
        GpuBuffer gpuBuffer2 = bufferGpuBuffer;
        applyGuiMotionBlur(gpuBuffer2);
        bufferGpuBuffer =
            gpuDevice.createBuffer(() -> "waterclient:gui_motion_blur_mask_vertices", 40, COUNT);
      }
      if (gpuBuffer == null || gpuBuffer.isClosed() || gpuBuffer.size() < 16L) {
        GpuBuffer gpuBuffer3 = gpuBuffer;
        applyGuiMotionBlur(gpuBuffer3);
        gpuBuffer = gpuDevice.createBuffer(() -> "waterclient:gui_motion_blur_uniform", 136, 16L);
      }
      if (primaryGpuBuffer == null
          || primaryGpuBuffer.isClosed()
          || primaryGpuBuffer.size() < 80L) {
        GpuBuffer gpuBuffer4 = primaryGpuBuffer;
        applyGuiMotionBlur(gpuBuffer4);
        primaryGpuBuffer =
            gpuDevice.createBuffer(() -> "waterclient:gui_motion_blur_composite_uniform", 136, 80L);
      }
      ensureTargets(gpuDevice, width2, height2);
      return buffer != null
          && bufferGpuBuffer != null
          && gpuBuffer != null
          && primaryGpuBuffer != null
          && gpuTextureView != null
          && primaryGpuTextureView != null
          && secondaryGpuTextureView != null
          && simpleFramebuffer != null
          && primarySimpleFramebuffer != null
          && secondarySimpleFramebuffer != null
          && tertiarySimpleFramebuffer != null
          && quaternarySimpleFramebuffer != null;
    } catch (Throwable failure) {
      applyGuiMotionBlur(failure);
      return false;
    }
  }

  public static void getColorAttachment(Framebuffer framebuffer2, float floatValue) {
    MinecraftClient instance = MinecraftClient.getInstance();
    boolean flag = instance != null && framebuffer2 == instance.getFramebuffer();
    if (secondaryEnabled || !Float.isFinite(floatValue)) {
      updateEnabled(flag);
    } else if (framebuffer2 != null
        && framebuffer2.textureWidth > 0
        && framebuffer2.textureHeight > 0
        && framebuffer2.getColorAttachment() != null) {
      int textureHeight = framebuffer2.textureHeight;
      int textureWidth = framebuffer2.textureWidth;
      if (!ensureReady(textureWidth, textureHeight)) {
        updateEnabled(flag);
      } else {
        try {
          RenderSystem.getDevice()
              .createCommandEncoder()
              .copyTextureToTexture(
                  framebuffer2.getColorAttachment(),
                  flag ? primaryGpuTexture : secondaryGpuTexture,
                  0,
                  0,
                  0,
                  0,
                  0,
                  framebuffer2.textureWidth,
                  framebuffer2.textureHeight);
          if (flag) {
            enabled = true;
            framebuffer = framebuffer2;
          } else {
            primaryEnabled = true;
            primaryFramebuffer = framebuffer2;
          }
        } catch (Throwable failure) {
          updateEnabled(flag);
          applyGuiMotionBlur(failure);
        }
      }
    } else {
      updateEnabled(flag);
    }
  }

  public static void getFramebuffer(float floatValue) {
    MinecraftClient instance = MinecraftClient.getInstance();
    if (instance != null && instance.gameRenderer != null && instance.getFramebuffer() != null) {
      getColorAttachment(instance.getFramebuffer(), floatValue);
    } else {
      enabled = false;
      Object value = null;
      framebuffer = (Framebuffer) value;
    }
  }

  public static void getColorAttachmentView(
      Framebuffer framebuffer2,
      float floatValue,
      float floatValue2,
      int intValue,
      int intValue2,
      int intValue3,
      int intValue4,
      float[] floatValues,
      int intValue5,
      int intValue6,
      int intValue7,
      int intValue8,
      int intValue9,
      float floatValue3,
      float intensity,
      float intensity2) {
    if (!secondaryEnabled) {
      float intensity3 = computeAmount(floatValue, 0.0F, 1.0F);
      float floatValue4;
      if (Float.isFinite(floatValue3)) {
        floatValue4 = computeAmount(floatValue3, 0.25F, 4.0F);
      } else {
        floatValue4 = 1.0F;
      }
      float intensity4 = floatValue4;
      boolean flag = Math.abs(floatValue4 - 1.0F) > 5.0E-4F;
      int intValue10 = computeCount(floatValues, intValue5);
      if ((flag || !(intensity3 <= 0.002F)) && Float.isFinite(floatValue2) && intValue10 > 0) {
        if (framebuffer2 != null
            && framebuffer2.textureWidth > 0
            && framebuffer2.textureHeight > 0
            && framebuffer2.getColorAttachment() != null
            && framebuffer2.getColorAttachmentView() != null) {
          int textureWidth = framebuffer2.textureWidth;
          int x = computeCount(intValue, 0, textureWidth);
          int textureHeight = framebuffer2.textureHeight;
          int intValue11 = computeCount(intValue2, 0, textureHeight);
          int intValue12 = intValue + intValue3;
          int textureWidth2 = framebuffer2.textureWidth;
          int intValue14 = computeCount(intValue12, x, textureWidth2);
          intValue12 = intValue2 + intValue4;
          int textureHeight2 = framebuffer2.textureHeight;
          int intValue16 = computeCount(intValue12, intValue11, textureHeight2);
          int width2 = intValue14 - x;
          int height2 = intValue16 - intValue11;
          if (width2 > 0 && height2 > 0) {
            int intValue17;
            if (flag) {
              int textureWidth3 = framebuffer2.textureWidth;
              intValue17 = computeCount(intValue6, 0, textureWidth3);
            } else {
              intValue17 = 0;
            }
            int intValue18 = intValue17;
            int intValue19;
            if (flag) {
              int textureHeight3 = framebuffer2.textureHeight;
              intValue19 = computeCount(intValue7, 0, textureHeight3);
            } else {
              intValue19 = 0;
            }
            int intValue20 = intValue19;
            int intValue21;
            if (flag) {
              intValue12 = intValue6 + intValue8;
              int textureWidth4 = framebuffer2.textureWidth;
              intValue21 = computeCount(intValue12, intValue18, textureWidth4);
            } else {
              intValue21 = 0;
            }
            int intValue23 = intValue21;
            int intValue24;
            if (flag) {
              intValue12 = intValue7 + intValue9;
              int textureHeight4 = framebuffer2.textureHeight;
              intValue24 = computeCount(intValue12, intValue20, textureHeight4);
            } else {
              intValue24 = 0;
            }
            int intValue26 = intValue24;
            if (!flag || (intValue23 - intValue18) > 0 && (intValue26 - intValue20) > 0) {
              float floatValue5 = computeAmount(floatValue2, 0.0F, 48.0F);
              int textureHeight5 = framebuffer2.textureHeight;
              int textureWidth5 = framebuffer2.textureWidth;
              if (ensureReady(textureWidth5, textureHeight5)) {
                boolean flag2 = enabled && framebuffer2 == framebuffer;
                boolean flag3 = primaryEnabled && framebuffer2 == primaryFramebuffer;
                if (flag2 || flag3) {
                  GpuTextureView gpuTextureView2 =
                      flag2 ? primaryGpuTextureView : secondaryGpuTextureView;
                  updateEnabled(flag2);
                  try {
                    CommandEncoder commandEncoder = RenderSystem.getDevice().createCommandEncoder();
                    commandEncoder.copyTextureToTexture(
                        framebuffer2.getColorAttachment(),
                        gpuTexture,
                        0,
                        0,
                        0,
                        0,
                        0,
                        framebuffer2.textureWidth,
                        framebuffer2.textureHeight);
                    SimpleFramebuffer simpleFramebuffer2 = secondarySimpleFramebuffer;
                    SimpleFramebuffer simpleFramebuffer3 = primarySimpleFramebuffer;
                    int textureHeight6 = framebuffer2.textureHeight;
                    int textureWidth6 = framebuffer2.textureWidth;
                    GpuTextureView gpuTextureView3 = gpuTextureView;
                    SimpleFramebuffer simpleFramebuffer4 = simpleFramebuffer3;
                    SimpleFramebuffer simpleFramebuffer5 = simpleFramebuffer2;
                    getColorAttachmentView(
                        commandEncoder,
                        gpuTextureView3,
                        textureWidth6,
                        textureHeight6,
                        simpleFramebuffer3,
                        simpleFramebuffer2,
                        floatValue5,
                        x,
                        intValue11,
                        width2,
                        height2);
                    SimpleFramebuffer simpleFramebuffer8 = quaternarySimpleFramebuffer;
                    SimpleFramebuffer simpleFramebuffer9 = tertiarySimpleFramebuffer;
                    int textureHeight7 = framebuffer2.textureHeight;
                    int textureWidth7 = framebuffer2.textureWidth;
                    simpleFramebuffer4 = simpleFramebuffer9;
                    simpleFramebuffer5 = simpleFramebuffer8;
                    getColorAttachmentView(
                        commandEncoder,
                        gpuTextureView2,
                        textureWidth7,
                        textureHeight7,
                        simpleFramebuffer9,
                        simpleFramebuffer8,
                        floatValue5,
                        x,
                        intValue11,
                        width2,
                        height2);
                    int textureHeight8 = framebuffer2.textureHeight;
                    int textureWidth8 = framebuffer2.textureWidth;
                    renderMask(
                        commandEncoder, floatValues, intValue10, textureWidth8, textureHeight8);
                    GpuTextureView colorAttachmentView = framebuffer2.getColorAttachmentView();
                    GpuTextureView gpuTextureView4 = gpuTextureView;
                    GpuTextureView colorAttachmentView2 =
                        secondarySimpleFramebuffer.getColorAttachmentView();
                    GpuTextureView colorAttachmentView3 =
                        quaternarySimpleFramebuffer.getColorAttachmentView();
                    GpuTextureView colorAttachmentView4 =
                        simpleFramebuffer.getColorAttachmentView();
                    int textureHeight9 = framebuffer2.textureHeight;
                    int textureWidth9 = framebuffer2.textureWidth;
                    GpuTextureView gpuTextureView5 = colorAttachmentView3;
                    colorAttachmentView3 = colorAttachmentView4;
                    composite(
                        commandEncoder,
                        colorAttachmentView,
                        gpuTextureView4,
                        colorAttachmentView2,
                        gpuTextureView2,
                        gpuTextureView5,
                        colorAttachmentView4,
                        intensity3,
                        floatValue5,
                        x,
                        intValue11,
                        width2,
                        height2,
                        textureWidth9,
                        textureHeight9,
                        floatValues,
                        intValue18,
                        intValue20,
                        (intValue23 - intValue18),
                        (intValue26 - intValue20),
                        intensity4,
                        intensity,
                        intensity2);
                  } catch (Throwable failure) {
                    applyGuiMotionBlur(failure);
                  }
                }
              }
            }
          }
        }
      }
    }
  }

  public static void getFramebuffer(
      float floatValue,
      float floatValue2,
      int intValue,
      int intValue2,
      int intValue3,
      int intValue4,
      float[] floatValues,
      int intValue5,
      int intValue6,
      int intValue7,
      int intValue8,
      int intValue9,
      float floatValue3,
      float intensity,
      float intensity2) {
    MinecraftClient instance = MinecraftClient.getInstance();
    if (instance != null && instance.gameRenderer != null && instance.getFramebuffer() != null) {
      Framebuffer framebuffer2 = instance.getFramebuffer();
      getColorAttachmentView(
          framebuffer2,
          floatValue,
          floatValue2,
          intValue,
          intValue2,
          intValue3,
          intValue4,
          floatValues,
          intValue5,
          intValue6,
          intValue7,
          intValue8,
          intValue9,
          floatValue3,
          intensity,
          intensity2);
    }
  }

  public static void getFramebufferWithAmountAmountCount(
      float floatValue,
      float floatValue2,
      int intValue,
      int intValue2,
      int intValue3,
      int intValue4,
      float[] floatValues,
      int intValue5,
      int intValue6,
      int intValue7,
      int intValue8,
      int intValue9,
      float floatValue3,
      float intensity,
      float intensity2) {
    getFramebuffer(
        floatValue,
        floatValue2,
        intValue,
        intValue2,
        intValue3,
        intValue4,
        floatValues,
        intValue5,
        intValue6,
        intValue7,
        intValue8,
        intValue9,
        floatValue3,
        intensity,
        intensity2);
  }

  public static void getColorAttachmentViewWithFramebufferAmountAmount(
      Framebuffer framebuffer2,
      float floatValue,
      float floatValue2,
      int intValue,
      int intValue2,
      int intValue3,
      int intValue4,
      float[] floatValues,
      int intValue5,
      int intValue6,
      int intValue7,
      int intValue8,
      int intValue9,
      float floatValue3,
      float intensity,
      float intensity2) {
    getColorAttachmentView(
        framebuffer2,
        floatValue,
        floatValue2,
        intValue,
        intValue2,
        intValue3,
        intValue4,
        floatValues,
        intValue5,
        intValue6,
        intValue7,
        intValue8,
        intValue9,
        floatValue3,
        intensity,
        intensity2);
    FeatureModule.ensureInitialized();
  }

  private static void getColorAttachmentView(
      CommandEncoder commandEncoder,
      GpuTextureView gpuTextureView2,
      int intValue,
      int intValue2,
      SimpleFramebuffer simpleFramebuffer2,
      SimpleFramebuffer simpleFramebuffer3,
      float floatValue,
      int intValue3,
      int intValue4,
      int intValue5,
      int intValue6) {
    float floatValue2 = floatValue / 16.0F;
    int intValue7 = (int) Math.ceil(floatValue) + 8;
    int intValue8 = intValue3 - intValue7;
    int x = computeCount(intValue8, 0, intValue);
    intValue8 = intValue4 - intValue7;
    int intValue11 = computeCount(intValue8, 0, intValue2);
    intValue8 = intValue3 + intValue5 + intValue7;
    int intValue13 = computeCount(intValue8, x, intValue);
    intValue8 = intValue4 + intValue6 + intValue7;
    int intValue15 = computeCount(intValue8, intValue11, intValue2);
    if (intValue13 - x > 0 && intValue15 - intValue11 > 0) {
      float intensity = floatValue2 / Math.max(1, intValue);
      SimpleFramebuffer simpleFramebuffer4 = simpleFramebuffer2;
      gaussianPass(
          commandEncoder,
          gpuTextureView2,
          simpleFramebuffer2,
          intensity,
          0.0F,
          x,
          intValue11,
          (intValue13 - x),
          (intValue15 - intValue11));
      GpuTextureView colorAttachmentView = simpleFramebuffer2.getColorAttachmentView();
      float intensity2 = floatValue2 / Math.max(1, intValue2);
      simpleFramebuffer4 = simpleFramebuffer3;
      gaussianPass(
          commandEncoder,
          colorAttachmentView,
          simpleFramebuffer3,
          0.0F,
          intensity2,
          x,
          intValue11,
          (intValue13 - x),
          (intValue15 - intValue11));
    }
  }

  private static void updateEnabled(boolean flag) {
    if (flag) {
      enabled = false;
      Object value = null;
      framebuffer = (Framebuffer) value;
    } else {
      primaryEnabled = false;
      Object value2 = null;
      primaryFramebuffer = (Framebuffer) value2;
    }
  }

  private static void applyGuiMotionBlurAndResetGpuTextureView() {
    resetGpuTextureView();
    GpuBuffer gpuBuffer2 = bufferGpuBuffer;
    applyGuiMotionBlur(gpuBuffer2);
    GpuBuffer gpuBuffer3 = gpuBuffer;
    applyGuiMotionBlur(gpuBuffer3);
    GpuBuffer gpuBuffer4 = primaryGpuBuffer;
    applyGuiMotionBlur(gpuBuffer4);
    Object value = null;
    bufferGpuBuffer = (GpuBuffer) value;
    Object value2 = null;
    gpuBuffer = (GpuBuffer) value2;
    Object value3 = null;
    primaryGpuBuffer = (GpuBuffer) value3;
    Object value4 = null;
    buffer = (GpuBuffer) value4;
  }

  private static int computeCount(float[] floatValues, int intValue) {
    return floatValues != null && intValue > 0
        ? Math.min(Math.min(intValue, 192), floatValues.length / 6)
        : 0;
  }

  private static int computeAmount(
      ByteBuffer byteBuffer, float[] floatValues, int intValue, int intValue2, int intValue3) {
    byte byteValue = 0;
    int intValue4 = computeCount(floatValues, intValue);
    float floatValue = Math.max(1.0F, intValue2);
    float floatValue2 = Math.max(1.0F, intValue3);
    for (int index = 0; index < intValue4; index++) {
      int index2 = index * 6;
      if (!(floatValues[index2 + 4] < 0.0F)) {
        float floatValue3 = floatValues[index2 + 2];
        float floatValue4 = floatValues[index2 + 3];
        float floatValue5 = floatValues[index2 + 4];
        float floatValue7 = computeAmount(floatValue5, 0.0F, 1.0F);
        floatValue5 = floatValues[index2 + 5];
        float floatValue9 = computeAmount(floatValue5, 0.0F, 1.0F);
        if (!(floatValue3 <= 0.5F) && !(floatValue4 <= 0.5F)) {
          float floatValue10 = floatValues[index2] - 8.0F;
          float floatValue11 = floatValues[index2 + 1] - 8.0F;
          float floatValue12 = floatValues[index2] + floatValue3 + 8.0F;
          float floatValue13 = floatValues[index2 + 1] + floatValue4 + 8.0F;
          float floatValue14 = floatValue10 / floatValue * 2.0F - 1.0F;
          float floatValue15 = floatValue12 / floatValue * 2.0F - 1.0F;
          float floatValue16 = 1.0F - floatValue11 / floatValue2 * 2.0F;
          float floatValue17 = 1.0F - floatValue13 / floatValue2 * 2.0F;
          float floatValue18 = Math.min(8.0F, Math.min(floatValue3, floatValue4) * 0.5F);
          float floatValue19 = floatValue3 + 8.0F;
          float floatValue20 = floatValue4 + 8.0F;
          int intValue5 = Math.min(32767, Math.round(floatValue3 * 8.0F));
          int intValue6 = Math.min(32767, Math.round(floatValue4 * 8.0F));
          int intValue7 = Math.round(floatValue7 * 255.0F);
          int intValue8 = Math.round(floatValue9 * 255.0F);
          applyGuiMotionBlur(
              byteBuffer,
              floatValue14,
              floatValue17,
              floatValue18,
              -8.0F,
              floatValue20,
              intValue5,
              intValue6,
              intValue7,
              intValue8);
          applyGuiMotionBlur(
              byteBuffer,
              floatValue15,
              floatValue17,
              floatValue18,
              floatValue19,
              floatValue20,
              intValue5,
              intValue6,
              intValue7,
              intValue8);
          applyGuiMotionBlur(
              byteBuffer,
              floatValue15,
              floatValue16,
              floatValue18,
              floatValue19,
              -8.0F,
              intValue5,
              intValue6,
              intValue7,
              intValue8);
          applyGuiMotionBlur(
              byteBuffer,
              floatValue14,
              floatValue17,
              floatValue18,
              -8.0F,
              floatValue20,
              intValue5,
              intValue6,
              intValue7,
              intValue8);
          applyGuiMotionBlur(
              byteBuffer,
              floatValue15,
              floatValue16,
              floatValue18,
              floatValue19,
              -8.0F,
              intValue5,
              intValue6,
              intValue7,
              intValue8);
          applyGuiMotionBlur(
              byteBuffer,
              floatValue14,
              floatValue16,
              floatValue18,
              -8.0F,
              -8.0F,
              intValue5,
              intValue6,
              intValue7,
              intValue8);
          byteValue += 6;
        }
      }
    }
    return byteValue;
  }

  private static void resetGpuTextureView() {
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
    if (secondaryGpuTextureView != null) {
      secondaryGpuTextureView.close();
      Object value5 = null;
      secondaryGpuTextureView = (GpuTextureView) value5;
    }
    if (secondaryGpuTexture != null) {
      secondaryGpuTexture.close();
      Object value6 = null;
      secondaryGpuTexture = (GpuTexture) value6;
    }
    if (simpleFramebuffer != null) {
      simpleFramebuffer.delete();
      Object value7 = null;
      simpleFramebuffer = (SimpleFramebuffer) value7;
    }
    if (primarySimpleFramebuffer != null) {
      primarySimpleFramebuffer.delete();
      Object value8 = null;
      primarySimpleFramebuffer = (SimpleFramebuffer) value8;
    }
    if (tertiarySimpleFramebuffer != null) {
      tertiarySimpleFramebuffer.delete();
      Object value9 = null;
      tertiarySimpleFramebuffer = (SimpleFramebuffer) value9;
    }
    if (secondarySimpleFramebuffer != null) {
      secondarySimpleFramebuffer.delete();
      Object value10 = null;
      secondarySimpleFramebuffer = (SimpleFramebuffer) value10;
    }
    if (quaternarySimpleFramebuffer != null) {
      quaternarySimpleFramebuffer.delete();
      Object value11 = null;
      quaternarySimpleFramebuffer = (SimpleFramebuffer) value11;
    }
    width = -1;
    height = -1;
    widthCount = -1;
    heightCount = -1;
    enabled = false;
    Object value12 = null;
    framebuffer = (Framebuffer) value12;
    primaryEnabled = false;
    Object value13 = null;
    primaryFramebuffer = (Framebuffer) value13;
  }

  private static void gaussianPass(
      CommandEncoder commandEncoder,
      GpuTextureView gpuTextureView2,
      SimpleFramebuffer simpleFramebuffer2,
      float intensity,
      float intensity2,
      int x,
      int intValue,
      int width2,
      int height2) {
    if (gpuTextureView2 != null
        && simpleFramebuffer2 != null
        && simpleFramebuffer2.getColorAttachmentView() != null) {
      try (MemoryStack memoryStack = MemoryStack.stackPush()) {
        ByteBuffer source = memoryStack.calloc(16);
        source.putFloat(0, intensity);
        source.putFloat(4, intensity2);
        source.position(0);
        commandEncoder.writeToBuffer(gpuBuffer.slice(0L, 16L), source);
      }
      try (RenderPass renderPass =
          commandEncoder.createRenderPass(
              () -> "waterclient:gui_motion_blur_gaussian",
              simpleFramebuffer2.getColorAttachmentView(),
              OptionalInt.empty(),
              null,
              OptionalDouble.empty())) {
        renderPass.setPipeline(motionInputRenderPipeline);
        renderPass.setVertexBuffer(0, buffer);
        int y = Math.max(0, simpleFramebuffer2.textureHeight - (intValue + height2));
        renderPass.enableScissor(x, y, width2, height2);
        renderPass.bindTexture(
            "MotionInput", gpuTextureView2, GuiSamplers.getDeviceForGpuSampler());
        renderPass.setUniform("MotionBlurParams", gpuBuffer.slice(0L, 16L));
        renderPass.draw(0, 6);
      }
    }
  }

  private static void ensureTargets(GpuDevice gpuDevice, int width2, int height2) {
    if (gpuTextureView == null
        || primaryGpuTextureView == null
        || secondaryGpuTextureView == null
        || width != width2
        || height != height2
        || widthCount != width2
        || heightCount != height2
        || simpleFramebuffer == null
        || simpleFramebuffer.textureWidth != width2
        || simpleFramebuffer.textureHeight != height2) {
      resetGpuTextureView();
      gpuTexture =
          gpuDevice.createTexture(
              () -> "waterclient:gui_motion_blur_scene_copy",
              5,
              TextureFormat.RGBA8,
              width2,
              height2,
              1,
              1);
      gpuTextureView = gpuDevice.createTextureView(gpuTexture);
      primaryGpuTexture =
          gpuDevice.createTexture(
              () -> "waterclient:gui_motion_blur_background_copy",
              5,
              TextureFormat.RGBA8,
              width2,
              height2,
              1,
              1);
      primaryGpuTextureView = gpuDevice.createTextureView(primaryGpuTexture);
      secondaryGpuTexture =
          gpuDevice.createTexture(
              () -> "waterclient:gui_motion_blur_remote_background_copy",
              5,
              TextureFormat.RGBA8,
              width2,
              height2,
              1,
              1);
      secondaryGpuTextureView = gpuDevice.createTextureView(secondaryGpuTexture);
      simpleFramebuffer =
          new SimpleFramebuffer("waterclient_gui_motion_blur_mask", width2, height2, false);
      primarySimpleFramebuffer =
          new SimpleFramebuffer("waterclient_gui_motion_blur_scene_h", width2, height2, false);
      secondarySimpleFramebuffer =
          new SimpleFramebuffer("waterclient_gui_motion_blur_scene_result", width2, height2, false);
      tertiarySimpleFramebuffer =
          new SimpleFramebuffer("waterclient_gui_motion_blur_bg_h", width2, height2, false);
      quaternarySimpleFramebuffer =
          new SimpleFramebuffer("waterclient_gui_motion_blur_bg_result", width2, height2, false);
      width = width2;
      height = height2;
      widthCount = width2;
      heightCount = height2;
    }
  }

  private static void writeToBuffer(
      CommandEncoder commandEncoder,
      float intensity,
      float floatValue,
      int intValue,
      int intValue2,
      float[] floatValues,
      int intValue3,
      int intValue4,
      int intValue5,
      int intValue6,
      float intensity2,
      float intensity3,
      float intensity4) {
    try (MemoryStack memoryStack = MemoryStack.stackPush()) {
      ByteBuffer source = memoryStack.calloc(80);
      float floatValue2 = 0.0F;
      float floatValue3 = 0.0F;
      float floatValue4 = intValue;
      float floatValue5 = intValue2;
      if (floatValues != null && floatValues.length >= 4) {
        floatValue2 = floatValues[0];
        floatValue3 = floatValues[1];
        floatValue4 = Math.max(0.0F, floatValues[2]);
        floatValue5 = Math.max(0.0F, floatValues[3]);
      }
      source.putFloat(0, intensity);
      source.putFloat(4, 0.035F);
      source.putFloat(8, 1.0F);
      source.putFloat(12, 10.0F);
      source.putFloat(16, floatValue2);
      source.putFloat(20, floatValue3);
      source.putFloat(24, floatValue4);
      source.putFloat(28, floatValue5);
      source.putFloat(32, intValue);
      source.putFloat(36, intValue2);
      source.putFloat(40, 18.0F);
      source.putFloat(44, intensity2);
      source.putFloat(48, intValue3);
      source.putFloat(52, intValue4);
      source.putFloat(56, Math.max(0, intValue5));
      source.putFloat(60, Math.max(0, intValue6));
      source.putFloat(64, intensity3);
      source.putFloat(68, intensity4);
      source.putFloat(72, Math.max(0.0F, floatValue));
      source.putFloat(76, 0.0F);
      source.position(0);
      commandEncoder.writeToBuffer(primaryGpuBuffer.slice(0L, 80L), source);
    }
  }

  private static void applyGuiMotionBlur(Throwable throwable) {
    ClientLog.logger.error("[GuiMotionBlur] disabled after render error", throwable);
    enabled = false;
    applyGuiMotionBlurAndResetGpuTextureView();
    secondaryEnabled = true;
  }

  private static int computeCount(int intValue, int intValue2, int intValue3) {
    return intValue3 < intValue2 ? intValue2 : Math.max(intValue2, Math.min(intValue3, intValue));
  }

  private static void renderMask(
      CommandEncoder commandEncoder,
      float[] floatValues,
      int intValue,
      int intValue2,
      int intValue3) {
    if (floatValues != null
        && simpleFramebuffer != null
        && simpleFramebuffer.getColorAttachmentView() != null
        && bufferGpuBuffer != null) {
      int count;
      try (MemoryStack memoryStack = MemoryStack.stackPush()) {
        ByteBuffer source = memoryStack.malloc(intValue * 6 * vertexSize);
        count = computeAmount(source, floatValues, intValue, intValue2, intValue3);
        if (count > 0) {
          source.flip();
          commandEncoder.writeToBuffer(bufferGpuBuffer.slice(0L, source.remaining()), source);
        }
      }
      try (RenderPass renderPass =
          commandEncoder.createRenderPass(
              () -> "waterclient:gui_motion_blur_mask",
              simpleFramebuffer.getColorAttachmentView(),
              OptionalInt.of(0),
              null,
              OptionalDouble.empty())) {
        if (count > 0) {
          renderPass.setPipeline(pipeline);
          renderPass.setVertexBuffer(0, bufferGpuBuffer);
          renderPass.draw(0, count);
        }
      }
    }
  }

  private static void applyGuiMotionBlur(
      ByteBuffer byteBuffer,
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      float floatValue5,
      int intValue,
      int intValue2,
      int intValue3,
      int intValue4) {
    byteBuffer.putFloat(floatValue);
    byteBuffer.putFloat(floatValue2);
    byteBuffer.putFloat(floatValue3);
    byteBuffer.putFloat(floatValue4);
    byteBuffer.putFloat(floatValue5);
    byteBuffer.putShort((short) intValue);
    byteBuffer.putShort((short) intValue2);
    byteBuffer.put((byte) intValue3);
    byteBuffer.put((byte) intValue4);
    byteBuffer.put((byte) 0);
    byteBuffer.put((byte) -1);
  }

  public static void getColorAttachmentView(
      Framebuffer framebuffer2,
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      float floatValue5,
      int intValue,
      float floatValue6,
      float floatValue7,
      float floatValue8,
      float floatValue9,
      float intensity,
      float intensity2) {
    int intValue2 = (int) floatValue2;
    int intValue3 = (int) floatValue3;
    int intValue4 = (int) floatValue4;
    int intValue5 = (int) floatValue5;
    int intValue6 = (int) floatValue6;
    int intValue7 = (int) floatValue7;
    int intValue8 = (int) floatValue8;
    int intValue9 = (int) floatValue9;
    Object value = null;
    getColorAttachmentView(
        framebuffer2,
        1.0F,
        floatValue,
        intValue2,
        intValue3,
        intValue4,
        intValue5,
        (float[]) value,
        intValue,
        intValue6,
        intValue7,
        intValue8,
        intValue9,
        1.0F,
        intensity,
        intensity2);
  }

  static {
    pipelinePostGuimotionblurGaussianIdentifier = of("pipeline/post/guimotionblur/gaussian");
    pipelinePostGuimotionblurMaskIdentifier = of("pipeline/post/guimotionblur/mask");
    pipelinePostGuimotionblurMaskReplaceIdentifier = of("pipeline/post/guimotionblur/mask_replace");
    pipelinePostGuimotionblurCompositeIdentifier = of("pipeline/post/guimotionblur/composite");
    postGuimotionblurFullscreenIdentifier = of("post/guimotionblur/fullscreen");
    postGuimotionblurGaussianIdentifier = of("post/guimotionblur/gaussian");
    postGuimotionblurMaskIdentifier = of("post/guimotionblur/mask");
    postGuimotionblurCompositeIdentifier = of("post/guimotionblur/composite");
    motionInputRenderPipeline =
        RenderPipeline.builder()
            .withLocation(pipelinePostGuimotionblurGaussianIdentifier)
            .withVertexShader(postGuimotionblurFullscreenIdentifier)
            .withFragmentShader(postGuimotionblurGaussianIdentifier)
            .withVertexFormat(VertexFormats.POSITION, DrawMode.TRIANGLES)
            .withSampler("MotionInput")
            .withUniform("MotionBlurParams", UniformType.UNIFORM_BUFFER)
            .withoutBlend()
            .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
            .withCull(false)
            .build();
    pipeline =
        RenderPipeline.builder()
            .withLocation(pipelinePostGuimotionblurMaskIdentifier)
            .withVertexShader(postGuimotionblurMaskIdentifier)
            .withFragmentShader(postGuimotionblurMaskIdentifier)
            .withVertexFormat(vertexFormat, DrawMode.TRIANGLES)
            .withBlend(new BlendFunction(SourceFactor.ONE, DestFactor.ONE))
            .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
            .withCull(false)
            .build();
    pipelineRenderPipeline =
        RenderPipeline.builder()
            .withLocation(pipelinePostGuimotionblurMaskReplaceIdentifier)
            .withVertexShader(postGuimotionblurMaskIdentifier)
            .withFragmentShader(postGuimotionblurMaskIdentifier)
            .withVertexFormat(vertexFormat, DrawMode.TRIANGLES)
            .withoutBlend()
            .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
            .withCull(false)
            .build();
    motionSceneRenderPipeline =
        RenderPipeline.builder()
            .withLocation(pipelinePostGuimotionblurCompositeIdentifier)
            .withVertexShader(postGuimotionblurFullscreenIdentifier)
            .withFragmentShader(postGuimotionblurCompositeIdentifier)
            .withVertexFormat(VertexFormats.POSITION, DrawMode.TRIANGLES)
            .withSampler("MotionScene")
            .withSampler("MotionBackground")
            .withSampler("MotionBlurred")
            .withSampler("MotionBackgroundBlurred")
            .withSampler("MotionMask")
            .withUniform("MotionCompositeParams", UniformType.UNIFORM_BUFFER)
            .withoutBlend()
            .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
            .withCull(false)
            .build();
  }
}
