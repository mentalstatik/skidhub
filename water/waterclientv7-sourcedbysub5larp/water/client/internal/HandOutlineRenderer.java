package water.client.internal;

import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.platform.DepthTestFunction;
import com.mojang.blaze3d.systems.CommandEncoder;
import com.mojang.blaze3d.systems.GpuDevice;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.GpuTextureView;
import com.mojang.blaze3d.vertex.VertexFormat.DrawMode;
import java.nio.ByteBuffer;
import java.util.OptionalInt;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gl.Framebuffer;
import net.minecraft.client.gl.GpuSampler;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.gl.SimpleFramebuffer;
import net.minecraft.client.gl.UniformType;
import net.minecraft.client.render.OutlineVertexConsumerProvider;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.util.Hand;
import net.minecraft.util.Identifier;
import org.lwjgl.system.MemoryStack;
import water.client.legacy.module.ViewModelModule;

public final class HandOutlineRenderer {
  private static final float[] AMOUNT_ARRAY;
  private static final Identifier postItemoutlineItemoutlineIdentifier;
  private static final Identifier postItemoutlineDtHIdentifier;
  private static final Identifier postItemoutlineDtVIdentifier;
  private static final Identifier postItemoutlineIsolineIdentifier;
  private static final Identifier pipelinePostItemoutlineDtHIdentifier;
  private static final Identifier pipelinePostItemoutlineDtVIdentifier;
  private static final Identifier pipelinePostItemoutlineIsolineIdentifier;
  private static RenderPipeline dtConfigRenderPipeline;
  private static RenderPipeline primaryDtConfigRenderPipeline;
  private static RenderPipeline isoConfigRenderPipeline;
  private static GpuBuffer vmOutlineDtConfigGpuBuffer;
  private static GpuBuffer vmOutlineIsoConfigGpuBuffer;
  private static SimpleFramebuffer simpleFramebuffer;
  private static SimpleFramebuffer primarySimpleFramebuffer;
  private static int width = -1;
  private static int height = -1;
  private static boolean enabled;

  private HandOutlineRenderer() {}

  public static void getColorAttachmentView() {
    if (!enabled) {
      MinecraftClient instance = MinecraftClient.getInstance();
      if (instance != null) {
        OutlineVertexConsumerProvider outlineVertexConsumerProvider =
            instance.getBufferBuilders() != null
                ? instance.getBufferBuilders().getOutlineVertexConsumers()
                : null;
        Framebuffer framebuffer = instance.getFramebuffer();
        if (outlineVertexConsumerProvider != null
            && framebuffer != null
            && framebuffer.getColorAttachmentView() != null) {
          float intensity =
              Math.max(
                  ViewModelModule.getINSTANCE(Hand.MAIN_HAND),
                  ViewModelModule.getINSTANCE(Hand.OFF_HAND));
          if (!(intensity <= 0.001F)) {
            builder();
            if (dtConfigRenderPipeline != null
                && primaryDtConfigRenderPipeline != null
                && isoConfigRenderPipeline != null) {
              int textureHeight = framebuffer.textureHeight;
              int textureWidth = framebuffer.textureWidth;
              if (canResetSimpleFramebuffer(textureWidth, textureHeight)) {
                try {
                  drainSilhouette(outlineVertexConsumerProvider);
                  GpuSampler deviceForGpuSampler = GuiSamplers.getDeviceForGpuSampler();
                  GpuTextureView colorAttachmentView = simpleFramebuffer.getColorAttachmentView();
                  SimpleFramebuffer simpleFramebuffer2 = primarySimpleFramebuffer;
                  SimpleFramebuffer simpleFramebuffer3 = simpleFramebuffer2;
                  distanceTransformH(colorAttachmentView, simpleFramebuffer2, deviceForGpuSampler);
                  colorAttachmentView = primarySimpleFramebuffer.getColorAttachmentView();
                  SimpleFramebuffer simpleFramebuffer5 = simpleFramebuffer;
                  simpleFramebuffer3 = simpleFramebuffer5;
                  distanceTransformV(colorAttachmentView, simpleFramebuffer5, deviceForGpuSampler);
                  colorAttachmentView = framebuffer.getColorAttachmentView();
                  GpuTextureView colorAttachmentView2 = simpleFramebuffer.getColorAttachmentView();
                  isolines(
                      colorAttachmentView, colorAttachmentView2, intensity, deviceForGpuSampler);
                } catch (Throwable failure) {
                  enabled = true;
                  resetSimpleFramebufferForSimpleFramebuffer();
                  computeGpuBuffer();
                }
              }
            }
          }
        }
      }
    }
  }

  public static void resetSimpleFramebuffer() {
    resetSimpleFramebufferForSimpleFramebuffer();
    computeGpuBuffer();
  }

  private static Identifier of(String path) {
    return Identifier.of("waterclient", path);
  }

  private static void builder() {
    if (!enabled) {
      try {
        if (dtConfigRenderPipeline == null) {
          RenderPipeline pipeline =
              RenderPipeline.builder()
                  .withLocation(pipelinePostItemoutlineDtHIdentifier)
                  .withVertexShader(postItemoutlineItemoutlineIdentifier)
                  .withFragmentShader(postItemoutlineDtHIdentifier)
                  .withVertexFormat(VertexFormats.EMPTY, DrawMode.TRIANGLES)
                  .withUniform("DtConfig", UniformType.UNIFORM_BUFFER)
                  .withSampler("MaskTex")
                  .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
                  .withDepthWrite(false)
                  .withCull(false)
                  .build();
          dtConfigRenderPipeline = RenderPipelines.register(pipeline);
        }
        if (primaryDtConfigRenderPipeline == null) {
          RenderPipeline pipeline2 =
              RenderPipeline.builder()
                  .withLocation(pipelinePostItemoutlineDtVIdentifier)
                  .withVertexShader(postItemoutlineItemoutlineIdentifier)
                  .withFragmentShader(postItemoutlineDtVIdentifier)
                  .withVertexFormat(VertexFormats.EMPTY, DrawMode.TRIANGLES)
                  .withUniform("DtConfig", UniformType.UNIFORM_BUFFER)
                  .withSampler("DistH")
                  .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
                  .withDepthWrite(false)
                  .withCull(false)
                  .build();
          primaryDtConfigRenderPipeline = RenderPipelines.register(pipeline2);
        }
        if (isoConfigRenderPipeline == null) {
          RenderPipeline pipeline3 =
              RenderPipeline.builder()
                  .withLocation(pipelinePostItemoutlineIsolineIdentifier)
                  .withVertexShader(postItemoutlineItemoutlineIdentifier)
                  .withFragmentShader(postItemoutlineIsolineIdentifier)
                  .withVertexFormat(VertexFormats.EMPTY, DrawMode.TRIANGLES)
                  .withUniform("IsoConfig", UniformType.UNIFORM_BUFFER)
                  .withSampler("DistTex")
                  .withBlend(BlendFunction.TRANSLUCENT)
                  .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
                  .withDepthWrite(false)
                  .withCull(false)
                  .build();
          isoConfigRenderPipeline = RenderPipelines.register(pipeline3);
        }
        GpuBuffer gpuBuffer = vmOutlineDtConfigGpuBuffer;
        GpuBuffer gpuBuffer2 = gpuBuffer;
        vmOutlineDtConfigGpuBuffer =
            ensureBuffer(gpuBuffer, 16, "waterclient:vm_outline_dt_config");
        gpuBuffer2 = vmOutlineIsoConfigGpuBuffer;
        vmOutlineIsoConfigGpuBuffer =
            ensureBuffer(gpuBuffer2, 32, "waterclient:vm_outline_iso_config");
      } catch (Throwable failure) {
        enabled = true;
        Object value = null;
        isoConfigRenderPipeline = (RenderPipeline) value;
        Object value2 = null;
        primaryDtConfigRenderPipeline = (RenderPipeline) value2;
        Object value3 = null;
        dtConfigRenderPipeline = (RenderPipeline) value3;
        computeGpuBuffer();
      }
    }
  }

  private static GpuBuffer computeGpuBuffer(GpuBuffer gpuBuffer) {
    if (gpuBuffer != null) {
      gpuBuffer.close();
    }
    return null;
  }

  private static void computeGpuBuffer() {
    GpuBuffer gpuBuffer = vmOutlineDtConfigGpuBuffer;
    vmOutlineDtConfigGpuBuffer = computeGpuBuffer(gpuBuffer);
    GpuBuffer gpuBuffer2 = vmOutlineIsoConfigGpuBuffer;
    vmOutlineIsoConfigGpuBuffer = computeGpuBuffer(gpuBuffer2);
  }

  private static GpuBuffer ensureBuffer(GpuBuffer gpuBuffer, int size, String text) {
    if (gpuBuffer != null && !gpuBuffer.isClosed() && gpuBuffer.size() >= size) {
      return gpuBuffer;
    }
    if (gpuBuffer != null) {
      gpuBuffer.close();
    }
    return RenderSystem.getDevice().createBuffer(() -> text, 136, size);
  }

  private static void resetSimpleFramebufferForSimpleFramebuffer() {
    if (simpleFramebuffer != null) {
      simpleFramebuffer.delete();
      Object value = null;
      simpleFramebuffer = (SimpleFramebuffer) value;
    }
    if (primarySimpleFramebuffer != null) {
      primarySimpleFramebuffer.delete();
      Object value2 = null;
      primarySimpleFramebuffer = (SimpleFramebuffer) value2;
    }
    width = -1;
    height = -1;
  }

  private static boolean canResetSimpleFramebuffer(int width2, int height2) {
    GpuDevice gpuDevice = RenderSystem.tryGetDevice();
    if (gpuDevice == null || width2 <= 0 || height2 <= 0) {
      return false;
    }
    if (simpleFramebuffer != null
        && primarySimpleFramebuffer != null
        && width == width2
        && height == height2) {
      return true;
    }
    resetSimpleFramebufferForSimpleFramebuffer();
    simpleFramebuffer =
        new SimpleFramebuffer("waterclient_vm_outline_silhouette", width2, height2, true);
    primarySimpleFramebuffer =
        new SimpleFramebuffer("waterclient_vm_outline_swap", width2, height2, false);
    width = width2;
    height = height2;
    return true;
  }

  private static void isolines(
      GpuTextureView colorAttachment,
      GpuTextureView gpuTextureView,
      float intensity,
      GpuSampler sampler) {
    CommandEncoder commandEncoder = RenderSystem.getDevice().createCommandEncoder();
    try (MemoryStack memoryStack = MemoryStack.stackPush()) {
      float floatValue = (float) (System.currentTimeMillis() % 1000L) / 1000.0F;
      ByteBuffer source = memoryStack.calloc(32);
      source.putFloat(0, 20.0F);
      source.putFloat(4, 2.0F);
      source.putFloat(8, intensity);
      source.putFloat(12, floatValue);
      source.putFloat(16, AMOUNT_ARRAY[0]);
      source.putFloat(20, AMOUNT_ARRAY[1]);
      source.putFloat(24, AMOUNT_ARRAY[2]);
      source.putFloat(28, 0.0F);
      source.position(0);
      commandEncoder.writeToBuffer(vmOutlineIsoConfigGpuBuffer.slice(0L, 32L), source);
    }
    try (RenderPass renderPass =
        commandEncoder.createRenderPass(
            () -> "waterclient:vm_outline_iso", colorAttachment, OptionalInt.empty())) {
      renderPass.setPipeline(isoConfigRenderPipeline);
      renderPass.bindTexture("DistTex", gpuTextureView, sampler);
      renderPass.setUniform("IsoConfig", vmOutlineIsoConfigGpuBuffer);
      renderPass.draw(0, 6);
    }
  }

  private static void drainSilhouette(OutlineVertexConsumerProvider outlineVertexConsumerProvider) {
    CommandEncoder commandEncoder = RenderSystem.getDevice().createCommandEncoder();
    RenderPass renderPass =
        commandEncoder.createRenderPass(
            () -> "waterclient:vm_outline_clear",
            simpleFramebuffer.getColorAttachmentView(),
            OptionalInt.of(0));
    if (renderPass != null) {
      renderPass.close();
    }
    GpuTextureView outputColorTextureOverride = RenderSystem.outputColorTextureOverride;
    GpuTextureView outputDepthTextureOverride = RenderSystem.outputDepthTextureOverride;
    RenderSystem.outputColorTextureOverride = simpleFramebuffer.getColorAttachmentView();
    RenderSystem.outputDepthTextureOverride = simpleFramebuffer.getDepthAttachmentView();
    try {
      outlineVertexConsumerProvider.draw();
    } finally {
      RenderSystem.outputColorTextureOverride = outputColorTextureOverride;
      RenderSystem.outputDepthTextureOverride = outputDepthTextureOverride;
    }
  }

  private static void distanceTransformH(
      GpuTextureView gpuTextureView, SimpleFramebuffer simpleFramebuffer2, GpuSampler sampler) {
    CommandEncoder commandEncoder = RenderSystem.getDevice().createCommandEncoder();
    writeToBuffer(commandEncoder, simpleFramebuffer2);
    try (RenderPass renderPass =
        commandEncoder.createRenderPass(
            () -> "waterclient:vm_outline_dt_h",
            simpleFramebuffer2.getColorAttachmentView(),
            OptionalInt.of(0))) {
      renderPass.setPipeline(dtConfigRenderPipeline);
      renderPass.bindTexture("MaskTex", gpuTextureView, sampler);
      renderPass.setUniform("DtConfig", vmOutlineDtConfigGpuBuffer);
      renderPass.draw(0, 6);
    }
  }

  private static void writeToBuffer(
      CommandEncoder commandEncoder, SimpleFramebuffer simpleFramebuffer2) {
    try (MemoryStack memoryStack = MemoryStack.stackPush()) {
      ByteBuffer source = memoryStack.calloc(16);
      source.putFloat(0, 1.0F / simpleFramebuffer2.textureWidth);
      source.putFloat(4, 1.0F / simpleFramebuffer2.textureHeight);
      source.putFloat(8, 20.0F);
      source.putFloat(12, 20.0F);
      source.position(0);
      commandEncoder.writeToBuffer(vmOutlineDtConfigGpuBuffer.slice(0L, 16L), source);
    }
  }

  private static void distanceTransformV(
      GpuTextureView gpuTextureView, SimpleFramebuffer simpleFramebuffer2, GpuSampler sampler) {
    CommandEncoder commandEncoder = RenderSystem.getDevice().createCommandEncoder();
    writeToBuffer(commandEncoder, simpleFramebuffer2);
    try (RenderPass renderPass =
        commandEncoder.createRenderPass(
            () -> "waterclient:vm_outline_dt_v",
            simpleFramebuffer2.getColorAttachmentView(),
            OptionalInt.of(0))) {
      renderPass.setPipeline(primaryDtConfigRenderPipeline);
      renderPass.bindTexture("DistH", gpuTextureView, sampler);
      renderPass.setUniform("DtConfig", vmOutlineDtConfigGpuBuffer);
      renderPass.draw(0, 6);
    }
  }

  static {
    float[] floatValues;
    float[] AMOUNT_ARRAY2 = floatValues = new float[3];
    floatValues[0] = 5.0F;
    AMOUNT_ARRAY2[1] = 10.0F;
    AMOUNT_ARRAY2[2] = 15.0F;
    AMOUNT_ARRAY = AMOUNT_ARRAY2;
    postItemoutlineItemoutlineIdentifier = of("post/itemoutline/itemoutline");
    postItemoutlineDtHIdentifier = of("post/itemoutline/dt_h");
    postItemoutlineDtVIdentifier = of("post/itemoutline/dt_v");
    postItemoutlineIsolineIdentifier = of("post/itemoutline/isoline");
    pipelinePostItemoutlineDtHIdentifier = of("pipeline/post/itemoutline/dt_h");
    pipelinePostItemoutlineDtVIdentifier = of("pipeline/post/itemoutline/dt_v");
    pipelinePostItemoutlineIsolineIdentifier = of("pipeline/post/itemoutline/isoline");
  }

  public static void ensureInitialized() {}
}
