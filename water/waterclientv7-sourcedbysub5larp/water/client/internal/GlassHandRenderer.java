package water.client.internal;

import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.buffers.GpuBuffer.MappedView;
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
import com.mojang.blaze3d.vertex.VertexFormat.DrawMode;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.OptionalDouble;
import java.util.OptionalInt;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gl.Framebuffer;
import net.minecraft.client.gl.GpuSampler;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.gl.SimpleFramebuffer;
import net.minecraft.client.gl.UniformType;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.util.Identifier;
import org.lwjgl.system.MemoryStack;

public final class GlassHandRenderer {
  private static final Identifier postShaderhandsShaderhandsIdentifier;
  private static final Identifier postShaderhandsLightKawaseDownIdentifier;
  private static final Identifier postShaderhandsLightKawaseUpIdentifier;
  private static final Identifier postShaderhandsGlassIdentifier;
  private static final Identifier postShaderhandsGlowDilateIdentifier;
  private static final Identifier postShaderhandsGlowGaussIdentifier;
  private static final Identifier postShaderhandsOutlineIdentifier;
  private static final Identifier postShaderhandsBoundsInitIdentifier;
  private static final Identifier postShaderhandsBoundsReduceIdentifier;
  private static final Identifier postShaderhandsBoundsWriteIdentifier;
  private static final Identifier postShaderhandsPassthroughIdentifier;
  private static final Identifier postShaderhandsHandmaskIdentifier;
  private static final Identifier pipelinePostShaderhandsKawaseDownIdentifier;
  private static final Identifier pipelinePostShaderhandsKawaseUpIdentifier;
  private static final Identifier pipelinePostShaderhandsGlassIdentifier;
  private static final Identifier pipelinePostShaderhandsGlowDilateIdentifier;
  private static final Identifier pipelinePostShaderhandsGlowGaussIdentifier;
  private static final Identifier pipelinePostShaderhandsOutlineIdentifier;
  private static final Identifier pipelinePostShaderhandsOutlineAddIdentifier;
  private static final Identifier pipelinePostShaderhandsBoundsInitIdentifier;
  private static final Identifier pipelinePostShaderhandsBoundsReduceIdentifier;
  private static final Identifier pipelinePostShaderhandsBoundsWriteIdentifier;
  private static final Identifier pipelinePostShaderhandsPassthroughIdentifier;
  private static final Identifier pipelinePostShaderhandsHandmaskIdentifier;
  private static RenderPipeline pipeline;
  private static RenderPipeline pipelineRenderPipeline;
  private static RenderPipeline glassConfigRenderPipeline;
  private static RenderPipeline glowConfigRenderPipeline;
  private static RenderPipeline gaussConfigRenderPipeline;
  private static RenderPipeline outlineConfigRenderPipeline;
  private static RenderPipeline primaryOutlineConfigRenderPipeline;
  private static RenderPipeline initConfigRenderPipeline;
  private static RenderPipeline reduceConfigRenderPipeline;
  private static RenderPipeline boundsWriteRenderPipeline;
  private static RenderPipeline handTexRenderPipeline;
  private static RenderPipeline primaryHandTexRenderPipeline;
  private static GpuBuffer shaderHandsKawaseGpuBuffer;
  private static GpuBuffer shaderHandsGlassGpuBuffer;
  private static GpuBuffer shaderHandsGlowGpuBuffer;
  private static GpuBuffer shaderHandsGaussGpuBuffer;
  private static GpuBuffer shaderHandsOutlineGpuBuffer;
  private static GpuBuffer shaderHandsReduceGpuBuffer;
  private static GpuBuffer shaderHandsBoundsInitcfgGpuBuffer;
  private static GpuBuffer shaderHandsBoundsWriteGpuBuffer;
  private static final float[] AMOUNT_ARRAY = new float[] {1.0F, 1.0F, 0.0F, 0.0F};
  private static final float[] AMOUNT_ARRAYAmountArray = new float[] {1.0F, 1.0F, 0.0F, 0.0F};
  private static SimpleFramebuffer simpleFramebuffer;
  private static GpuBuffer gpuBuffer;
  private static volatile int[] countArray;
  private static volatile boolean enabled;
  private static final List<SimpleFramebuffer> SIMPLE_FRAMEBUFFERS = new ArrayList<>();
  private static SimpleFramebuffer primarySimpleFramebuffer;
  private static SimpleFramebuffer secondarySimpleFramebuffer;
  private static SimpleFramebuffer tertiarySimpleFramebuffer;
  private static GpuTexture gpuTexture;
  private static GpuTextureView gpuTextureView;
  private static SimpleFramebuffer quaternarySimpleFramebuffer;
  private static SimpleFramebuffer quinarySimpleFramebuffer;
  private static SimpleFramebuffer senarySimpleFramebuffer;
  private static SimpleFramebuffer septenarySimpleFramebuffer;
  private static SimpleFramebuffer octonarySimpleFramebuffer;
  private static int width = -1;
  private static int height = -1;
  private static GpuTextureView primaryGpuTextureView;
  private static GpuTextureView secondaryGpuTextureView;
  private static boolean primaryEnabled;
  private static boolean secondaryEnabled;
  private static boolean tertiaryEnabled;
  private static boolean quaternaryEnabled;
  private static int[] primaryCountArray;
  private static int[] secondaryCountArray;
  private static int count;
  private static float[] amountArray;
  private static float[] primaryAmountArray;
  private static final float[] primaryAMOUNT_ARRAY = new float[8];
  private static boolean quinaryEnabled;

  private GlassHandRenderer() {}

  private static void resetSecondaryEnabledForGlassHandRenderer() {
    secondaryEnabled = false;
    tertiaryEnabled = false;
  }

  public static void resetSecondaryEnabled() {
    computeSimpleFramebuffer();
    computeGpuBuffer();
    resetSecondaryEnabledForGlassHandRenderer();
  }

  private static float max(float floatValue) {
    return Math.max(1.0F, Math.min(31.0F, floatValue));
  }

  private static Identifier of(String path) {
    return Identifier.of("waterclient", path);
  }

  private static void builder() {
    if (!quaternaryEnabled) {
      try {
        if (pipeline == null) {
          Identifier identifier = postShaderhandsLightKawaseDownIdentifier;
          Identifier identifier2 = pipelinePostShaderhandsKawaseDownIdentifier;
          pipeline = register(identifier2, identifier);
        }
        if (pipelineRenderPipeline == null) {
          Identifier identifier3 = postShaderhandsLightKawaseUpIdentifier;
          Identifier identifier4 = pipelinePostShaderhandsKawaseUpIdentifier;
          pipelineRenderPipeline = register(identifier4, identifier3);
        }
        if (glassConfigRenderPipeline == null) {
          RenderPipeline pipeline3 =
              RenderPipeline.builder()
                  .withLocation(pipelinePostShaderhandsGlassIdentifier)
                  .withVertexShader(postShaderhandsShaderhandsIdentifier)
                  .withFragmentShader(postShaderhandsGlassIdentifier)
                  .withVertexFormat(VertexFormats.EMPTY, DrawMode.TRIANGLES)
                  .withUniform("GlassConfig", UniformType.UNIFORM_BUFFER)
                  .withUniform("PaletteParams", UniformType.UNIFORM_BUFFER)
                  .withSampler("SceneTex")
                  .withSampler("HandTex")
                  .withSampler("BoundsTexL")
                  .withSampler("BoundsTexR")
                  .withBlend(BlendFunction.TRANSLUCENT)
                  .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
                  .withDepthWrite(false)
                  .withCull(false)
                  .build();
          glassConfigRenderPipeline = RenderPipelines.register(pipeline3);
        }
        if (glowConfigRenderPipeline == null) {
          RenderPipeline pipeline4 =
              RenderPipeline.builder()
                  .withLocation(pipelinePostShaderhandsGlowDilateIdentifier)
                  .withVertexShader(postShaderhandsShaderhandsIdentifier)
                  .withFragmentShader(postShaderhandsGlowDilateIdentifier)
                  .withVertexFormat(VertexFormats.EMPTY, DrawMode.TRIANGLES)
                  .withUniform("GlowConfig", UniformType.UNIFORM_BUFFER)
                  .withSampler("MaskTex")
                  .withSampler("BoundsTexL")
                  .withSampler("BoundsTexR")
                  .withBlend(BlendFunction.TRANSLUCENT)
                  .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
                  .withDepthWrite(false)
                  .withCull(false)
                  .build();
          glowConfigRenderPipeline = RenderPipelines.register(pipeline4);
        }
        if (gaussConfigRenderPipeline == null) {
          RenderPipeline pipeline5 =
              RenderPipeline.builder()
                  .withLocation(pipelinePostShaderhandsGlowGaussIdentifier)
                  .withVertexShader(postShaderhandsShaderhandsIdentifier)
                  .withFragmentShader(postShaderhandsGlowGaussIdentifier)
                  .withVertexFormat(VertexFormats.EMPTY, DrawMode.TRIANGLES)
                  .withUniform("GaussConfig", UniformType.UNIFORM_BUFFER)
                  .withSampler("TextureIn")
                  .withSampler("BoundsTexL")
                  .withSampler("BoundsTexR")
                  .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
                  .withDepthWrite(false)
                  .withCull(false)
                  .build();
          gaussConfigRenderPipeline = RenderPipelines.register(pipeline5);
        }
        if (outlineConfigRenderPipeline == null) {
          RenderPipeline pipeline6 =
              RenderPipeline.builder()
                  .withLocation(pipelinePostShaderhandsOutlineIdentifier)
                  .withVertexShader(postShaderhandsShaderhandsIdentifier)
                  .withFragmentShader(postShaderhandsOutlineIdentifier)
                  .withVertexFormat(VertexFormats.EMPTY, DrawMode.TRIANGLES)
                  .withUniform("OutlineConfig", UniformType.UNIFORM_BUFFER)
                  .withSampler("BaseMaskTex")
                  .withSampler("OutlineMaskTex")
                  .withSampler("GlowTex")
                  .withSampler("BoundsTexL")
                  .withSampler("BoundsTexR")
                  .withBlend(BlendFunction.TRANSLUCENT)
                  .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
                  .withDepthWrite(false)
                  .withCull(false)
                  .build();
          outlineConfigRenderPipeline = RenderPipelines.register(pipeline6);
        }
        if (primaryOutlineConfigRenderPipeline == null) {
          RenderPipeline pipeline7 =
              RenderPipeline.builder()
                  .withLocation(pipelinePostShaderhandsOutlineAddIdentifier)
                  .withVertexShader(postShaderhandsShaderhandsIdentifier)
                  .withFragmentShader(postShaderhandsOutlineIdentifier)
                  .withVertexFormat(VertexFormats.EMPTY, DrawMode.TRIANGLES)
                  .withUniform("OutlineConfig", UniformType.UNIFORM_BUFFER)
                  .withSampler("BaseMaskTex")
                  .withSampler("OutlineMaskTex")
                  .withSampler("GlowTex")
                  .withSampler("BoundsTexL")
                  .withSampler("BoundsTexR")
                  .withBlend(BlendFunction.LIGHTNING)
                  .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
                  .withDepthWrite(false)
                  .withCull(false)
                  .build();
          primaryOutlineConfigRenderPipeline = RenderPipelines.register(pipeline7);
        }
        if (initConfigRenderPipeline == null) {
          RenderPipeline pipeline8 =
              RenderPipeline.builder()
                  .withLocation(pipelinePostShaderhandsBoundsInitIdentifier)
                  .withVertexShader(postShaderhandsShaderhandsIdentifier)
                  .withFragmentShader(postShaderhandsBoundsInitIdentifier)
                  .withVertexFormat(VertexFormats.EMPTY, DrawMode.TRIANGLES)
                  .withUniform("InitConfig", UniformType.UNIFORM_BUFFER)
                  .withSampler("MaskTex")
                  .withSampler("SplitTex")
                  .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
                  .withDepthWrite(false)
                  .withCull(false)
                  .build();
          initConfigRenderPipeline = RenderPipelines.register(pipeline8);
        }
        if (reduceConfigRenderPipeline == null) {
          RenderPipeline pipeline9 =
              RenderPipeline.builder()
                  .withLocation(pipelinePostShaderhandsBoundsReduceIdentifier)
                  .withVertexShader(postShaderhandsShaderhandsIdentifier)
                  .withFragmentShader(postShaderhandsBoundsReduceIdentifier)
                  .withVertexFormat(VertexFormats.EMPTY, DrawMode.TRIANGLES)
                  .withUniform("ReduceConfig", UniformType.UNIFORM_BUFFER)
                  .withSampler("BoundsTex")
                  .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
                  .withDepthWrite(false)
                  .withCull(false)
                  .build();
          reduceConfigRenderPipeline = RenderPipelines.register(pipeline9);
        }
        if (boundsWriteRenderPipeline == null) {
          RenderPipeline pipeline10 =
              RenderPipeline.builder()
                  .withLocation(pipelinePostShaderhandsBoundsWriteIdentifier)
                  .withVertexShader(postShaderhandsShaderhandsIdentifier)
                  .withFragmentShader(postShaderhandsBoundsWriteIdentifier)
                  .withVertexFormat(VertexFormats.EMPTY, DrawMode.TRIANGLES)
                  .withUniform("BoundsWrite", UniformType.UNIFORM_BUFFER)
                  .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
                  .withDepthWrite(false)
                  .withCull(false)
                  .build();
          boundsWriteRenderPipeline = RenderPipelines.register(pipeline10);
        }
        if (handTexRenderPipeline == null) {
          RenderPipeline pipeline11 =
              RenderPipeline.builder()
                  .withLocation(pipelinePostShaderhandsPassthroughIdentifier)
                  .withVertexShader(postShaderhandsShaderhandsIdentifier)
                  .withFragmentShader(postShaderhandsPassthroughIdentifier)
                  .withVertexFormat(VertexFormats.EMPTY, DrawMode.TRIANGLES)
                  .withSampler("HandTex")
                  .withBlend(new BlendFunction(SourceFactor.ONE, DestFactor.ONE_MINUS_SRC_ALPHA))
                  .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
                  .withDepthWrite(false)
                  .withCull(false)
                  .build();
          handTexRenderPipeline = RenderPipelines.register(pipeline11);
        }
        if (primaryHandTexRenderPipeline == null) {
          RenderPipeline pipeline12 =
              RenderPipeline.builder()
                  .withLocation(pipelinePostShaderhandsHandmaskIdentifier)
                  .withVertexShader(postShaderhandsShaderhandsIdentifier)
                  .withFragmentShader(postShaderhandsHandmaskIdentifier)
                  .withVertexFormat(VertexFormats.EMPTY, DrawMode.TRIANGLES)
                  .withSampler("HandTex")
                  .withSampler("HandDepth")
                  .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
                  .withDepthWrite(false)
                  .withCull(false)
                  .build();
          primaryHandTexRenderPipeline = RenderPipelines.register(pipeline12);
        }
        GpuBuffer gpuBuffer2 = shaderHandsKawaseGpuBuffer;
        GpuBuffer gpuBuffer3 = gpuBuffer2;
        shaderHandsKawaseGpuBuffer =
            ensureBuffer(gpuBuffer2, 16, "waterclient:shader_hands_kawase");
        gpuBuffer3 = shaderHandsGlassGpuBuffer;
        shaderHandsGlassGpuBuffer = ensureBuffer(gpuBuffer3, 48, "waterclient:shader_hands_glass");
        gpuBuffer3 = shaderHandsGlowGpuBuffer;
        shaderHandsGlowGpuBuffer = ensureBuffer(gpuBuffer3, 96, "waterclient:shader_hands_glow");
        gpuBuffer3 = shaderHandsGaussGpuBuffer;
        shaderHandsGaussGpuBuffer = ensureBuffer(gpuBuffer3, 224, "waterclient:shader_hands_gauss");
        gpuBuffer3 = shaderHandsOutlineGpuBuffer;
        shaderHandsOutlineGpuBuffer =
            ensureBuffer(gpuBuffer3, 96, "waterclient:shader_hands_outline");
        gpuBuffer3 = shaderHandsReduceGpuBuffer;
        shaderHandsReduceGpuBuffer =
            ensureBuffer(gpuBuffer3, 16, "waterclient:shader_hands_reduce");
        gpuBuffer3 = shaderHandsBoundsInitcfgGpuBuffer;
        shaderHandsBoundsInitcfgGpuBuffer =
            ensureBuffer(gpuBuffer3, 16, "waterclient:shader_hands_bounds_initcfg");
        gpuBuffer3 = shaderHandsBoundsWriteGpuBuffer;
        shaderHandsBoundsWriteGpuBuffer =
            ensureBuffer(gpuBuffer3, 16, "waterclient:shader_hands_bounds_write");
      } catch (Throwable failure) {
        resetSecondaryEnabledAndComputeSimpleFramebuffer();
      }
    }
  }

  private static SimpleFramebuffer computeSimpleFramebuffer(SimpleFramebuffer simpleFramebuffer2) {
    if (simpleFramebuffer2 != null) {
      simpleFramebuffer2.delete();
    }
    return null;
  }

  private static void resetSecondaryEnabledAndComputeSimpleFramebuffer() {
    quaternaryEnabled = true;
    if (primaryEnabled) {
      RenderSystem.outputColorTextureOverride = primaryGpuTextureView;
      RenderSystem.outputDepthTextureOverride = secondaryGpuTextureView;
      primaryEnabled = false;
    }
    computeSimpleFramebuffer();
    computeGpuBuffer();
    resetSecondaryEnabledForGlassHandRenderer();
  }

  private static void applyGlassHandRenderer(ByteBuffer byteBuffer, int intValue, int intValue2) {
    byteBuffer.putFloat(intValue, (intValue2 >> 16 & 0xFF) / 255.0F);
    byteBuffer.putFloat(intValue + 4, (intValue2 >> 8 & 0xFF) / 255.0F);
    byteBuffer.putFloat(intValue + 8, (intValue2 & 0xFF) / 255.0F);
    byteBuffer.putFloat(intValue + 12, (intValue2 >>> 24 & 0xFF) / 255.0F);
  }

  private static GpuBuffer computeGpuBuffer(GpuBuffer gpuBuffer2) {
    if (gpuBuffer2 != null) {
      gpuBuffer2.close();
    }
    return null;
  }

  private static void acceptAmountArray(float[] floatValues) {
    floatValues[0] = 1.0F;
    floatValues[1] = 1.0F;
    floatValues[2] = 0.0F;
    floatValues[3] = 0.0F;
  }

  private static float computeAmount(float floatValue, float floatValue2) {
    return (143.0F - floatValue + 0.5F) * floatValue2;
  }

  private static void glowDilate(
      GpuTextureView gpuTextureView2,
      SimpleFramebuffer simpleFramebuffer2,
      int[] intValues,
      GpuTextureView gpuTextureView3,
      GpuTextureView gpuTextureView4,
      GpuSampler sampler) {
    CommandEncoder commandEncoder = RenderSystem.getDevice().createCommandEncoder();
    try (MemoryStack memoryStack = MemoryStack.stackPush()) {
      ByteBuffer source = memoryStack.calloc(96);
      source.putFloat(0, 0.0F);
      source.putFloat(4, 0.0F);
      source.putFloat(8, 1.0F / simpleFramebuffer2.textureWidth);
      source.putFloat(12, 1.0F / simpleFramebuffer2.textureHeight);
      source.putFloat(16, 1.0F);
      source.putFloat(20, 0.5F);
      source.putFloat(24, 0.5F);
      source.putFloat(28, 0.5F);
      applyGlassHandRenderer(source, 32, intValues);
      source.position(0);
      commandEncoder.writeToBuffer(shaderHandsGlowGpuBuffer.slice(0L, 96L), source);
    }
    try (RenderPass renderPass =
        commandEncoder.createRenderPass(
            () -> "waterclient:shader_hands_glow_dilate",
            simpleFramebuffer2.getColorAttachmentView(),
            OptionalInt.of(0))) {
      renderPass.setPipeline(glowConfigRenderPipeline);
      renderPass.bindTexture("MaskTex", gpuTextureView2, sampler);
      renderPass.bindTexture("BoundsTexL", gpuTextureView3, GuiSamplers.getDevice());
      renderPass.bindTexture("BoundsTexR", gpuTextureView4, GuiSamplers.getDevice());
      renderPass.setUniform("GlowConfig", shaderHandsGlowGpuBuffer);
      renderPass.draw(0, 6);
    }
  }

  private static void glowGauss(
      GpuTextureView gpuTextureView2,
      SimpleFramebuffer simpleFramebuffer2,
      float intensity,
      float intensity2,
      float floatValue,
      int[] intValues,
      GpuTextureView gpuTextureView3,
      GpuTextureView gpuTextureView4,
      GpuSampler sampler) {
    CommandEncoder commandEncoder = RenderSystem.getDevice().createCommandEncoder();
    try (MemoryStack memoryStack = MemoryStack.stackPush()) {
      ByteBuffer source = memoryStack.calloc(224);
      int intValue = Math.max(1, (int) Math.ceil(floatValue * 2.0F));
      float floatValue2 = Math.max(0.75F, floatValue * 0.5F);
      float floatValue3 = (float) Math.exp(-0.5F / (floatValue2 * floatValue2));
      float floatValue4 = 1.0F / (2.5066283F * floatValue2);
      source.putFloat(0, intensity);
      source.putFloat(4, intensity2);
      source.putFloat(8, 1.0F / simpleFramebuffer2.textureWidth);
      source.putFloat(12, 1.0F / simpleFramebuffer2.textureHeight);
      source.putFloat(16, floatValue4);
      source.putFloat(20, floatValue3);
      source.putFloat(24, floatValue3 * floatValue3);
      source.putFloat(28, intValue);
      source.putFloat(32, 0.5F);
      source.putFloat(36, 0.5F);
      source.putFloat(40, 0.5F);
      source.putFloat(44, 1.0F);
      applyGlassHandRenderer(source, 48, intValues);
      source.position(0);
      commandEncoder.writeToBuffer(shaderHandsGaussGpuBuffer.slice(0L, 224L), source);
    }
    try (RenderPass renderPass =
        commandEncoder.createRenderPass(
            () -> "waterclient:shader_hands_glow_gauss",
            simpleFramebuffer2.getColorAttachmentView(),
            OptionalInt.of(0))) {
      renderPass.setPipeline(gaussConfigRenderPipeline);
      renderPass.bindTexture("TextureIn", gpuTextureView2, sampler);
      renderPass.bindTexture("BoundsTexL", gpuTextureView3, GuiSamplers.getDevice());
      renderPass.bindTexture("BoundsTexR", gpuTextureView4, GuiSamplers.getDevice());
      renderPass.setUniform("GaussConfig", shaderHandsGaussGpuBuffer);
      renderPass.draw(0, 6);
    }
  }

  private static void getColorAttachmentView(int intValue, int intValue2, GpuSampler sampler) {
    float intensity = 1.0F / intValue;
    float intensity2 = 1.0F / intValue2;
    SimpleFramebuffer simpleFramebuffer2 = quaternarySimpleFramebuffer;
    GpuTextureView gpuTextureView2 = gpuTextureView;
    RenderPipeline renderPipeline = pipeline;
    RenderPipeline renderPipeline2 = renderPipeline;
    GpuTextureView gpuTextureView3 = gpuTextureView2;
    SimpleFramebuffer simpleFramebuffer3 = simpleFramebuffer2;
    kawasePass(renderPipeline, gpuTextureView2, simpleFramebuffer2, intensity, intensity2, sampler);
    renderPipeline2 = pipeline;
    gpuTextureView3 = quaternarySimpleFramebuffer.getColorAttachmentView();
    SimpleFramebuffer simpleFramebuffer5 = quinarySimpleFramebuffer;
    simpleFramebuffer3 = simpleFramebuffer5;
    kawasePass(
        renderPipeline2, gpuTextureView3, simpleFramebuffer5, intensity, intensity2, sampler);
    renderPipeline2 = pipeline;
    gpuTextureView3 = quinarySimpleFramebuffer.getColorAttachmentView();
    SimpleFramebuffer simpleFramebuffer7 = quaternarySimpleFramebuffer;
    simpleFramebuffer3 = simpleFramebuffer7;
    kawasePass(
        renderPipeline2, gpuTextureView3, simpleFramebuffer7, intensity, intensity2, sampler);
    renderPipeline2 = pipeline;
    gpuTextureView3 = quaternarySimpleFramebuffer.getColorAttachmentView();
    SimpleFramebuffer simpleFramebuffer9 = quinarySimpleFramebuffer;
    simpleFramebuffer3 = simpleFramebuffer9;
    kawasePass(
        renderPipeline2, gpuTextureView3, simpleFramebuffer9, intensity, intensity2, sampler);
    renderPipeline2 = pipelineRenderPipeline;
    gpuTextureView3 = quaternarySimpleFramebuffer.getColorAttachmentView();
    SimpleFramebuffer simpleFramebuffer11 = quinarySimpleFramebuffer;
    simpleFramebuffer3 = simpleFramebuffer11;
    kawasePass(
        renderPipeline2, gpuTextureView3, simpleFramebuffer11, intensity, intensity2, sampler);
    renderPipeline2 = pipelineRenderPipeline;
    gpuTextureView3 = quinarySimpleFramebuffer.getColorAttachmentView();
    SimpleFramebuffer simpleFramebuffer13 = quaternarySimpleFramebuffer;
    simpleFramebuffer3 = simpleFramebuffer13;
    kawasePass(
        renderPipeline2, gpuTextureView3, simpleFramebuffer13, intensity, intensity2, sampler);
    renderPipeline2 = pipelineRenderPipeline;
    gpuTextureView3 = quaternarySimpleFramebuffer.getColorAttachmentView();
    SimpleFramebuffer simpleFramebuffer15 = quinarySimpleFramebuffer;
    simpleFramebuffer3 = simpleFramebuffer15;
    kawasePass(
        renderPipeline2, gpuTextureView3, simpleFramebuffer15, intensity, intensity2, sampler);
    renderPipeline2 = pipelineRenderPipeline;
    gpuTextureView3 = quinarySimpleFramebuffer.getColorAttachmentView();
    SimpleFramebuffer simpleFramebuffer17 = quaternarySimpleFramebuffer;
    simpleFramebuffer3 = simpleFramebuffer17;
    kawasePass(
        renderPipeline2, gpuTextureView3, simpleFramebuffer17, intensity, intensity2, sampler);
  }

  private static void kawasePass(
      RenderPipeline pipeline2,
      GpuTextureView gpuTextureView2,
      SimpleFramebuffer simpleFramebuffer2,
      float intensity,
      float intensity2,
      GpuSampler sampler) {
    CommandEncoder commandEncoder = RenderSystem.getDevice().createCommandEncoder();
    try (MemoryStack memoryStack = MemoryStack.stackPush()) {
      ByteBuffer source = memoryStack.calloc(16);
      source.putFloat(0, intensity);
      source.putFloat(4, intensity2);
      source.putFloat(8, 2.6F);
      source.position(0);
      commandEncoder.writeToBuffer(shaderHandsKawaseGpuBuffer.slice(0L, 16L), source);
    }
    try (RenderPass renderPass =
        commandEncoder.createRenderPass(
            () -> "waterclient:shader_hands_kawase",
            simpleFramebuffer2.getColorAttachmentView(),
            OptionalInt.of(0))) {
      renderPass.setPipeline(pipeline2);
      renderPass.bindTexture("Image", gpuTextureView2, sampler);
      renderPass.setUniform("KawaseParams", shaderHandsKawaseGpuBuffer);
      renderPass.draw(0, 6);
    }
  }

  private static float computeAmountWithAmountAmount(float floatValue, float floatValue2) {
    return (floatValue + 0.5F) * floatValue2;
  }

  private static void glass(
      GpuTextureView colorAttachment,
      GpuTextureView gpuTextureView2,
      GpuTextureView gpuTextureView3,
      GpuTextureView gpuTextureView4,
      GpuTextureView gpuTextureView5,
      int intValue,
      float intensity,
      float intensity2,
      float intensity3,
      float intensity4,
      boolean flag,
      float floatValue,
      GpuSampler sampler) {
    CommandEncoder commandEncoder = RenderSystem.getDevice().createCommandEncoder();
    try (MemoryStack memoryStack = MemoryStack.stackPush()) {
      ByteBuffer source = memoryStack.calloc(48);
      applyGlassHandRenderer(source, 0, intValue);
      source.putFloat(16, intensity);
      source.putFloat(20, intensity2);
      source.putFloat(24, intensity3);
      source.putFloat(28, intensity4);
      source.putFloat(32, flag ? 1.0F : 0.0F);
      source.putFloat(40, Math.clamp(floatValue, 0.0F, 1.0F));
      source.putFloat(36, (float) (System.nanoTime() % 3600000000000L) / 1.0E9F);
      source.position(0);
      commandEncoder.writeToBuffer(shaderHandsGlassGpuBuffer.slice(0L, 48L), source);
    }
    try (RenderPass renderPass =
        commandEncoder.createRenderPass(
            () -> "waterclient:shader_hands_glass", colorAttachment, OptionalInt.empty())) {
      renderPass.setPipeline(glassConfigRenderPipeline);
      renderPass.bindTexture("SceneTex", gpuTextureView2, sampler);
      renderPass.bindTexture("HandTex", gpuTextureView3, sampler);
      renderPass.bindTexture("BoundsTexL", gpuTextureView4, GuiSamplers.getDevice());
      renderPass.bindTexture("BoundsTexR", gpuTextureView5, GuiSamplers.getDevice());
      renderPass.setUniform("GlassConfig", shaderHandsGlassGpuBuffer);
      GpuBuffer buffer = ClientPaletteBuffer.ensureBufferForClientPaletteBuffer();
      if (buffer != null) {
        renderPass.setUniform("PaletteParams", buffer);
      }
      renderPass.draw(0, 6);
    }
  }

  public static void composite(
      int intValue,
      int[] intValues,
      boolean flag,
      boolean flag2,
      int intValue2,
      float floatValue,
      float intensity,
      float intensity2,
      boolean flag3,
      float intensity3,
      float intensity4,
      float intensity5,
      float intensity6,
      boolean flag4,
      float floatValue2) {
    if (!quaternaryEnabled && secondaryEnabled && tertiaryEnabled) {
      MinecraftClient instance = MinecraftClient.getInstance();
      Framebuffer framebuffer = instance != null ? instance.getFramebuffer() : null;
      if (framebuffer != null
          && framebuffer.getColorAttachmentView() != null
          && glassConfigRenderPipeline != null
          && boundsWriteRenderPipeline != null
          && secondarySimpleFramebuffer != null
          && tertiarySimpleFramebuffer != null) {
        try {
          GpuSampler deviceForGpuSampler = GuiSamplers.getDeviceForGpuSampler();
          GpuTextureView colorAttachmentView = senarySimpleFramebuffer.getColorAttachmentView();
          resetPrimaryCountArray();
          float[] floatValues = AMOUNT_ARRAY;
          SimpleFramebuffer simpleFramebuffer2 = secondarySimpleFramebuffer;
          SimpleFramebuffer simpleFramebuffer3 = simpleFramebuffer2;
          writeBounds(simpleFramebuffer2, floatValues);
          float[] floatValues2 = AMOUNT_ARRAYAmountArray;
          simpleFramebuffer3 = tertiarySimpleFramebuffer;
          writeBounds(simpleFramebuffer3, floatValues2);
          GpuTextureView colorAttachmentView2 = secondarySimpleFramebuffer.getColorAttachmentView();
          GpuTextureView colorAttachmentView3 = tertiarySimpleFramebuffer.getColorAttachmentView();
          if (flag) {
            GpuTextureView colorAttachmentView4 = framebuffer.getColorAttachmentView();
            GpuTextureView colorAttachmentView5 = quinarySimpleFramebuffer.getColorAttachmentView();
            glass(
                colorAttachmentView4,
                colorAttachmentView5,
                colorAttachmentView,
                colorAttachmentView2,
                colorAttachmentView3,
                intValue,
                intensity3,
                intensity4,
                intensity5,
                intensity6,
                flag4,
                floatValue2,
                deviceForGpuSampler);
          } else if (handTexRenderPipeline != null) {
            CommandEncoder commandEncoder = RenderSystem.getDevice().createCommandEncoder();
            try (RenderPass renderPass =
                commandEncoder.createRenderPass(
                    () -> "waterclient:shader_hands_plain",
                    framebuffer.getColorAttachmentView(),
                    OptionalInt.empty())) {
              renderPass.setPipeline(handTexRenderPipeline);
              renderPass.bindTexture(
                  "HandTex", colorAttachmentView, GuiSamplers.getDeviceForGpuSampler());
              renderPass.draw(0, 6);
            }
          }
          if (flag2
              && glowConfigRenderPipeline != null
              && gaussConfigRenderPipeline != null
              && outlineConfigRenderPipeline != null
              && primaryOutlineConfigRenderPipeline != null) {
            int[] intValues2;
            if (intValues.length >= 4) {
              intValues2 = intValues;
            } else {
              intValues2 = computeCount(intValue);
            }
            int[] intValues3 = intValues2;
            float intensity7 = max((floatValue + 3.0F));
            if ((intValue2 != 1)) {
              SimpleFramebuffer simpleFramebuffer7 = septenarySimpleFramebuffer;
              SimpleFramebuffer simpleFramebuffer8 = simpleFramebuffer7;
              GpuTextureView gpuTextureView4 = colorAttachmentView3;
              glowDilate(
                  colorAttachmentView,
                  simpleFramebuffer7,
                  intValues3,
                  colorAttachmentView2,
                  colorAttachmentView3,
                  deviceForGpuSampler);
              GpuTextureView colorAttachmentView6 =
                  septenarySimpleFramebuffer.getColorAttachmentView();
              simpleFramebuffer8 = octonarySimpleFramebuffer;
              gpuTextureView4 = colorAttachmentView2;
              GpuTextureView gpuTextureView6 = colorAttachmentView3;
              glowGauss(
                  colorAttachmentView6,
                  simpleFramebuffer8,
                  1.0F,
                  0.0F,
                  intensity7,
                  intValues3,
                  colorAttachmentView2,
                  colorAttachmentView3,
                  deviceForGpuSampler);
              GpuTextureView colorAttachmentView7 =
                  octonarySimpleFramebuffer.getColorAttachmentView();
              simpleFramebuffer8 = septenarySimpleFramebuffer;
              gpuTextureView4 = colorAttachmentView2;
              gpuTextureView6 = colorAttachmentView3;
              glowGauss(
                  colorAttachmentView7,
                  simpleFramebuffer8,
                  0.0F,
                  1.0F,
                  intensity7,
                  intValues3,
                  colorAttachmentView2,
                  colorAttachmentView3,
                  deviceForGpuSampler);
              GpuTextureView colorAttachmentView8 =
                  septenarySimpleFramebuffer.getColorAttachmentView();
              simpleFramebuffer8 = octonarySimpleFramebuffer;
              gpuTextureView4 = colorAttachmentView2;
              gpuTextureView6 = colorAttachmentView3;
              glowGauss(
                  colorAttachmentView8,
                  simpleFramebuffer8,
                  1.0F,
                  0.0F,
                  intensity7,
                  intValues3,
                  colorAttachmentView2,
                  colorAttachmentView3,
                  deviceForGpuSampler);
              GpuTextureView colorAttachmentView9 =
                  octonarySimpleFramebuffer.getColorAttachmentView();
              simpleFramebuffer8 = septenarySimpleFramebuffer;
              gpuTextureView4 = colorAttachmentView2;
              gpuTextureView6 = colorAttachmentView3;
              glowGauss(
                  colorAttachmentView9,
                  simpleFramebuffer8,
                  0.0F,
                  1.0F,
                  intensity7,
                  intValues3,
                  colorAttachmentView2,
                  colorAttachmentView3,
                  deviceForGpuSampler);
            }
            GpuTextureView colorAttachmentView10 = framebuffer.getColorAttachmentView();
            GpuTextureView colorAttachmentView11 =
                septenarySimpleFramebuffer.getColorAttachmentView();
            GpuTextureView colorAttachment = colorAttachmentView10;
            colorAttachmentView10 = colorAttachmentView;
            outline(
                colorAttachment,
                colorAttachmentView,
                colorAttachmentView11,
                intValues3,
                colorAttachmentView2,
                colorAttachmentView3,
                intensity7,
                ((intValue2 != 1) ? intensity2 : 0.0F),
                ((intValue2 != 0) ? intensity : 0.0F),
                flag3,
                deviceForGpuSampler);
          }
        } catch (Throwable failure) {
          resetSecondaryEnabledAndComputeSimpleFramebuffer();
        } finally {
          tertiaryEnabled = false;
        }
      } else {
        tertiaryEnabled = false;
      }
    } else {
      tertiaryEnabled = false;
    }
  }

  private static void outline(
      GpuTextureView colorAttachment,
      GpuTextureView gpuTextureView2,
      GpuTextureView gpuTextureView3,
      int[] intValues,
      GpuTextureView gpuTextureView4,
      GpuTextureView gpuTextureView5,
      float intensity,
      float intensity2,
      float intensity3,
      boolean flag,
      GpuSampler sampler) {
    CommandEncoder commandEncoder = RenderSystem.getDevice().createCommandEncoder();
    try (MemoryStack memoryStack = MemoryStack.stackPush()) {
      ByteBuffer source = memoryStack.calloc(96);
      source.putFloat(0, 1.0F / width);
      source.putFloat(4, 1.0F / height);
      source.putFloat(8, intensity3);
      source.putFloat(12, intensity2);
      source.putFloat(16, 0.5F);
      source.putFloat(20, 0.5F);
      source.putFloat(24, 0.5F);
      source.putFloat(28, intensity);
      applyGlassHandRenderer(source, 32, intValues);
      source.position(0);
      commandEncoder.writeToBuffer(shaderHandsOutlineGpuBuffer.slice(0L, 96L), source);
    }
    try (RenderPass renderPass =
        commandEncoder.createRenderPass(
            () -> "waterclient:shader_hands_outline", colorAttachment, OptionalInt.empty())) {
      renderPass.setPipeline(
          flag ? primaryOutlineConfigRenderPipeline : outlineConfigRenderPipeline);
      renderPass.bindTexture("BaseMaskTex", gpuTextureView2, sampler);
      renderPass.bindTexture("OutlineMaskTex", gpuTextureView2, sampler);
      renderPass.bindTexture("GlowTex", gpuTextureView3, sampler);
      renderPass.bindTexture("BoundsTexL", gpuTextureView4, GuiSamplers.getDevice());
      renderPass.bindTexture("BoundsTexR", gpuTextureView5, GuiSamplers.getDevice());
      renderPass.setUniform("OutlineConfig", shaderHandsOutlineGpuBuffer);
      renderPass.draw(0, 6);
    }
  }

  public static void resetColorAttachmentView() {
    if (primaryEnabled) {
      RenderSystem.outputColorTextureOverride = primaryGpuTextureView;
      RenderSystem.outputDepthTextureOverride = secondaryGpuTextureView;
      Object value = null;
      primaryGpuTextureView = (GpuTextureView) value;
      Object value2 = null;
      secondaryGpuTextureView = (GpuTextureView) value2;
      primaryEnabled = false;
      tertiaryEnabled = true;
      quinaryEnabled = true;
    }
  }

  public static void captureScene() {
    quinaryEnabled = false;
    if (!quaternaryEnabled) {
      MinecraftClient instance = MinecraftClient.getInstance();
      Framebuffer framebuffer = instance != null ? instance.getFramebuffer() : null;
      if (framebuffer != null
          && framebuffer.getColorAttachment() != null
          && framebuffer.getColorAttachmentView() != null) {
        builder();
        if (pipeline != null && pipelineRenderPipeline != null) {
          int textureHeight = framebuffer.textureHeight;
          int textureWidth = framebuffer.textureWidth;
          if (ensureTargets(textureWidth, textureHeight)) {
            try {
              GpuSampler deviceForGpuSampler = GuiSamplers.getDeviceForGpuSampler();
              CommandEncoder commandEncoder = RenderSystem.getDevice().createCommandEncoder();
              RenderPass renderPass;
              if (senarySimpleFramebuffer != null
                  && (renderPass =
                          commandEncoder.createRenderPass(
                              () -> "waterclient:shader_hands_clear",
                              senarySimpleFramebuffer.getColorAttachmentView(),
                              OptionalInt.of(0),
                              senarySimpleFramebuffer.getDepthAttachmentView(),
                              OptionalDouble.of(1.0)))
                      != null) {
                renderPass.close();
              }
              tertiaryEnabled = false;
              secondaryEnabled = false;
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
              int textureHeight2 = framebuffer.textureHeight;
              int textureWidth2 = framebuffer.textureWidth;
              getColorAttachmentView(textureWidth2, textureHeight2, deviceForGpuSampler);
              secondaryEnabled = true;
            } catch (Throwable failure) {
              resetSecondaryEnabledAndComputeSimpleFramebuffer();
            }
            return;
          }
        }
      }
    }
  }

  public static void captureSceneForGlassHandRenderer() {
    captureScene();
  }

  public static void updateHandMask() {
    if (!quaternaryEnabled
        && senarySimpleFramebuffer != null
        && primaryHandTexRenderPipeline != null
        && senarySimpleFramebuffer.getDepthAttachmentView() != null) {
      try {
        if (simpleFramebuffer == null) {
          simpleFramebuffer = new SimpleFramebuffer("waterclient_hand_mask_grid", 256, 144, false);
        }
        CommandEncoder commandEncoder = RenderSystem.getDevice().createCommandEncoder();
        try (RenderPass renderPass =
            commandEncoder.createRenderPass(
                () -> "waterclient:hand_mask_grid",
                simpleFramebuffer.getColorAttachmentView(),
                OptionalInt.of(0))) {
          renderPass.setPipeline(primaryHandTexRenderPipeline);
          renderPass.bindTexture(
              "HandTex",
              senarySimpleFramebuffer.getColorAttachmentView(),
              GuiSamplers.getDeviceForGpuSampler());
          renderPass.bindTexture(
              "HandDepth",
              senarySimpleFramebuffer.getDepthAttachmentView(),
              GuiSamplers.getDeviceForGpuSampler());
          renderPass.draw(0, 6);
        }
        GpuTexture colorAttachment = simpleFramebuffer.getColorAttachment();
        if (colorAttachment == null) {
          return;
        }
        int intValue = colorAttachment.getFormat().pixelSize();
        if (gpuBuffer == null || gpuBuffer.isClosed()) {
          gpuBuffer =
              RenderSystem.getDevice()
                  .createBuffer(() -> "waterclient:hand_mask_read", 9, (36864 * intValue));
        }
        CommandEncoder commandEncoder2 = RenderSystem.getDevice().createCommandEncoder();
        commandEncoder2.copyTextureToBuffer(
            colorAttachment,
            gpuBuffer,
            0L,
            () -> {
              try {
                CommandEncoder commandEncoder3 = RenderSystem.getDevice().createCommandEncoder();
                try (MappedView mappedView = commandEncoder3.mapBuffer(gpuBuffer, true, false)) {
                  ByteBuffer byteBuffer = mappedView.data();
                  int[] countArray2 = new int[36864];
                  for (int index = 0; index < 144; index++) {
                    for (int index2 = 0; index2 < 256; index2++) {
                      countArray2[index * 256 + index2] =
                          byteBuffer.getInt((index2 + index * 256) * intValue);
                    }
                  }
                  countArray = countArray2;
                  enabled = true;
                }
              } catch (Throwable failure) {
              }
            },
            0);
      } catch (Throwable failure2) {
      }
    }
  }

  public static boolean canFramebuffer() {
    if (!quaternaryEnabled && secondaryEnabled) {
      MinecraftClient instance = MinecraftClient.getInstance();
      Framebuffer framebuffer = instance != null ? instance.getFramebuffer() : null;
      if (framebuffer == null) {
        return false;
      }
      builder();
      int textureHeight = framebuffer.textureHeight;
      int textureWidth = framebuffer.textureWidth;
      if (ensureTargets(textureWidth, textureHeight) && senarySimpleFramebuffer != null) {
        try {
          primaryGpuTextureView = RenderSystem.outputColorTextureOverride;
          secondaryGpuTextureView = RenderSystem.outputDepthTextureOverride;
          RenderSystem.outputColorTextureOverride =
              senarySimpleFramebuffer.getColorAttachmentView();
          RenderSystem.outputDepthTextureOverride =
              senarySimpleFramebuffer.getDepthAttachmentView();
          primaryEnabled = true;
          return true;
        } catch (Throwable failure) {
          resetSecondaryEnabledAndComputeSimpleFramebuffer();
          return false;
        }
      } else {
        return false;
      }
    } else {
      return false;
    }
  }

  public static boolean isPrimaryEnabled() {
    return primaryEnabled;
  }

  public static void compositePlain() {
    if (!quaternaryEnabled && tertiaryEnabled) {
      MinecraftClient instance = MinecraftClient.getInstance();
      Framebuffer framebuffer = instance != null ? instance.getFramebuffer() : null;
      if (framebuffer != null
          && framebuffer.getColorAttachmentView() != null
          && handTexRenderPipeline != null
          && senarySimpleFramebuffer != null) {
        try {
          CommandEncoder commandEncoder = RenderSystem.getDevice().createCommandEncoder();
          try (RenderPass renderPass =
              commandEncoder.createRenderPass(
                  () -> "waterclient:shader_hands_plain",
                  framebuffer.getColorAttachmentView(),
                  OptionalInt.empty())) {
            renderPass.setPipeline(handTexRenderPipeline);
            renderPass.bindTexture(
                "HandTex",
                senarySimpleFramebuffer.getColorAttachmentView(),
                GuiSamplers.getDeviceForGpuSampler());
            renderPass.draw(0, 6);
          }
        } catch (Throwable failure) {
          resetSecondaryEnabledAndComputeSimpleFramebuffer();
        } finally {
          tertiaryEnabled = false;
        }
      } else {
        tertiaryEnabled = false;
      }
    } else {
      tertiaryEnabled = false;
    }
  }

  private static void computeGpuBuffer() {
    GpuBuffer gpuBuffer2 = shaderHandsKawaseGpuBuffer;
    shaderHandsKawaseGpuBuffer = computeGpuBuffer(gpuBuffer2);
    GpuBuffer gpuBuffer3 = shaderHandsGlassGpuBuffer;
    shaderHandsGlassGpuBuffer = computeGpuBuffer(gpuBuffer3);
    GpuBuffer gpuBuffer4 = shaderHandsGlowGpuBuffer;
    shaderHandsGlowGpuBuffer = computeGpuBuffer(gpuBuffer4);
    GpuBuffer gpuBuffer5 = shaderHandsGaussGpuBuffer;
    shaderHandsGaussGpuBuffer = computeGpuBuffer(gpuBuffer5);
    GpuBuffer gpuBuffer6 = shaderHandsOutlineGpuBuffer;
    shaderHandsOutlineGpuBuffer = computeGpuBuffer(gpuBuffer6);
    GpuBuffer gpuBuffer7 = shaderHandsReduceGpuBuffer;
    shaderHandsReduceGpuBuffer = computeGpuBuffer(gpuBuffer7);
    GpuBuffer gpuBuffer8 = shaderHandsBoundsInitcfgGpuBuffer;
    shaderHandsBoundsInitcfgGpuBuffer = computeGpuBuffer(gpuBuffer8);
    GpuBuffer gpuBuffer9 = gpuBuffer;
    gpuBuffer = computeGpuBuffer(gpuBuffer9);
  }

  public static void resetQuinaryEnabled() {
    quinaryEnabled = false;
  }

  public static float computeAmount(
      float floatValue, float floatValue2, float floatValue3, float floatValue4) {
    int[] intValues = countArray;
    if (enabled && intValues != null && !(floatValue3 < 0.5F) && !(floatValue4 < 0.5F)) {
      int intValue = Math.max(0, Math.min(255, (int) (floatValue / floatValue3 * 256.0F)));
      int intValue2 = Math.max(0, Math.min(143, (int) (floatValue2 / floatValue4 * 144.0F)));
      int intValue3 = intValues[(143 - intValue2) * 256 + intValue];
      if ((intValue3 >>> 24 & 0xFF) < 110) {
        return -1.0F;
      }
      int intValue4 = intValue3 & 0xFF;
      return intValue4 > 0 && intValue4 < 255 ? 0.2F + intValue4 / 255.0F * 1.8F : -1.0F;
    } else {
      return -1.0F;
    }
  }

  public static boolean matchesAmount(
      float floatValue, float floatValue2, float floatValue3, float floatValue4) {
    int[] intValues = countArray;
    if (enabled && intValues != null && !(floatValue3 < 0.5F) && !(floatValue4 < 0.5F)) {
      int intValue = Math.max(0, Math.min(255, (int) (floatValue / floatValue3 * 256.0F)));
      int intValue2 = Math.max(0, Math.min(143, (int) (floatValue2 / floatValue4 * 144.0F)));
      int intValue3 = intValues[(143 - intValue2) * 256 + intValue];
      return (intValue3 >>> 24 & 0xFF) >= 110;
    } else {
      return false;
    }
  }

  private static GpuBuffer ensureBuffer(GpuBuffer gpuBuffer2, int size, String text) {
    if (gpuBuffer2 != null && !gpuBuffer2.isClosed() && gpuBuffer2.size() >= size) {
      return gpuBuffer2;
    }
    if (gpuBuffer2 != null) {
      gpuBuffer2.close();
    }
    return RenderSystem.getDevice().createBuffer(() -> text, 136, size);
  }

  private static void computeSimpleFramebuffer() {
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
    SimpleFramebuffer simpleFramebuffer2 = quaternarySimpleFramebuffer;
    quaternarySimpleFramebuffer = computeSimpleFramebuffer(simpleFramebuffer2);
    SimpleFramebuffer simpleFramebuffer3 = quinarySimpleFramebuffer;
    quinarySimpleFramebuffer = computeSimpleFramebuffer(simpleFramebuffer3);
    SimpleFramebuffer simpleFramebuffer4 = senarySimpleFramebuffer;
    senarySimpleFramebuffer = computeSimpleFramebuffer(simpleFramebuffer4);
    SimpleFramebuffer simpleFramebuffer5 = septenarySimpleFramebuffer;
    septenarySimpleFramebuffer = computeSimpleFramebuffer(simpleFramebuffer5);
    SimpleFramebuffer simpleFramebuffer6 = octonarySimpleFramebuffer;
    octonarySimpleFramebuffer = computeSimpleFramebuffer(simpleFramebuffer6);
    for (SimpleFramebuffer simpleFramebuffer7 : SIMPLE_FRAMEBUFFERS) {
      if (simpleFramebuffer7 != null) {
        simpleFramebuffer7.delete();
      }
    }
    SIMPLE_FRAMEBUFFERS.clear();
    SimpleFramebuffer simpleFramebuffer8 = primarySimpleFramebuffer;
    primarySimpleFramebuffer = computeSimpleFramebuffer(simpleFramebuffer8);
    SimpleFramebuffer simpleFramebuffer9 = secondarySimpleFramebuffer;
    secondarySimpleFramebuffer = computeSimpleFramebuffer(simpleFramebuffer9);
    SimpleFramebuffer simpleFramebuffer10 = tertiarySimpleFramebuffer;
    tertiarySimpleFramebuffer = computeSimpleFramebuffer(simpleFramebuffer10);
    SimpleFramebuffer simpleFramebuffer11 = simpleFramebuffer;
    simpleFramebuffer = computeSimpleFramebuffer(simpleFramebuffer11);
    enabled = false;
    width = -1;
    height = -1;
  }

  private static boolean ensureTargets(int width2, int height2) {
    GpuDevice gpuDevice = RenderSystem.tryGetDevice();
    if (gpuDevice != null && width2 > 0 && height2 > 0) {
      if (gpuTexture != null && width == width2 && height == height2) {
        return true;
      }
      computeSimpleFramebuffer();
      gpuTexture =
          gpuDevice.createTexture(
              () -> "waterclient:shader_hands_scene_copy",
              5,
              TextureFormat.RGBA8,
              width2,
              height2,
              1,
              1);
      gpuTextureView = gpuDevice.createTextureView(gpuTexture);
      quaternarySimpleFramebuffer =
          new SimpleFramebuffer("waterclient_shader_hands_scene_a", width2, height2, false);
      quinarySimpleFramebuffer =
          new SimpleFramebuffer("waterclient_shader_hands_scene_b", width2, height2, false);
      senarySimpleFramebuffer =
          new SimpleFramebuffer("waterclient_shader_hands_hand", width2, height2, true);
      septenarySimpleFramebuffer =
          new SimpleFramebuffer("waterclient_shader_hands_glow", width2, height2, false);
      octonarySimpleFramebuffer =
          new SimpleFramebuffer("waterclient_shader_hands_glow_swap", width2, height2, false);
      SIMPLE_FRAMEBUFFERS.clear();
      int width3 = width2;
      int height3 = height2;
      int index = 0;
      SIMPLE_FRAMEBUFFERS.add(
          new SimpleFramebuffer("waterclient_shader_hands_bounds_0", width2, height2, false));
      while (width3 > 1 || height3 > 1) {
        width3 = Math.max(1, width3 / 2);
        height3 = Math.max(1, height3 / 2);
        SIMPLE_FRAMEBUFFERS.add(
            new SimpleFramebuffer(
                "waterclient_shader_hands_bounds_" + ++index, width3, height3, false));
      }
      primarySimpleFramebuffer =
          new SimpleFramebuffer("waterclient_shader_hands_bounds_union", 1, 1, false);
      secondarySimpleFramebuffer =
          new SimpleFramebuffer("waterclient_shader_hands_bounds_left", 1, 1, false);
      tertiarySimpleFramebuffer =
          new SimpleFramebuffer("waterclient_shader_hands_bounds_right", 1, 1, false);
      width = width2;
      height = height2;
      return true;
    } else {
      return false;
    }
  }

  public static GpuTextureView getDepthAttachmentView() {
    return canColorAttachmentView() ? senarySimpleFramebuffer.getDepthAttachmentView() : null;
  }

  private static int[] computeCount(int intValue) {
    if (ClientPaletteBuffer.getCount() >= 2) {
      float floatValue = ClientPaletteBuffer.getIntensity() * 20.0F;
      return new int[] {
        0xFF000000 | ClientPaletteBuffer.computeAmount(floatValue + 0.75F) & 16777215,
        0xFF000000 | ClientPaletteBuffer.computeAmount(floatValue + 0.5F) & 16777215,
        0xFF000000 | ClientPaletteBuffer.computeAmount(floatValue + 0.25F) & 16777215,
        0xFF000000 | ClientPaletteBuffer.computeAmount(floatValue) & 16777215
      };
    } else {
      return new int[] {
        intValue,
        GlStateSnapshot.computeCount(intValue, -1, 0.1F),
        intValue,
        GlStateSnapshot.computeCount(intValue, -16777216, 0.1F)
      };
    }
  }

  private static int computeCount(int[] intValues, int intValue, int intValue2) {
    for (int index = 0; index <= 4; index++) {
      for (int index2 = -index; index2 <= index; index2++) {
        for (int index3 = -index; index3 <= index; index3++) {
          if (Math.max(Math.abs(index3), Math.abs(index2)) == index) {
            int intValue3 = intValue + index3;
            int intValue4 = intValue2 + index2;
            int intValue5;
            if (intValue3 >= 0
                && intValue3 < 256
                && intValue4 >= 0
                && intValue4 < 144
                && (intValues[intValue5 = intValue4 * 256 + intValue3] >>> 24 & 0xFF) >= 110) {
              return intValue5;
            }
          }
        }
      }
    }
    return -1;
  }

  private static float[] copyOf(
      float[] floatValues, float floatValue, float floatValue2, float floatValue3) {
    if (primaryAmountArray == null) {
      primaryAmountArray = (new float[65536]);
    }
    float[] floatValues2 = primaryAmountArray;
    int index = 0;
    float[] floatValues3 = primaryAMOUNT_ARRAY;
    for (int index2 = 0; index2 < 143; index2++) {
      for (int index3 = 0; index3 < 255; index3++) {
        float floatValue4 = floatValues[index2 * 256 + index3];
        float floatValue5 = floatValues[index2 * 256 + index3 + 1];
        float floatValue6 = floatValues[(index2 + 1) * 256 + index3];
        float floatValue7 = floatValues[(index2 + 1) * 256 + index3 + 1];
        int index4 = 0;
        if (floatValue4 < floatValue != floatValue5 < floatValue) {
          float floatValue8 = (floatValue - floatValue4) / (floatValue5 - floatValue4);
          float floatValue9 = index3 + floatValue8;
          floatValues3[0] = computeAmountWithAmountAmount(floatValue9, floatValue2);
          floatValue9 = index2;
          floatValues3[1] = computeAmount(floatValue9, floatValue3);
          index4++;
        }
        if (floatValue5 < floatValue != floatValue7 < floatValue) {
          float floatValue12 = (floatValue - floatValue5) / (floatValue7 - floatValue5);
          int index5 = index4 * 2;
          float floatValue13 = index3 + 1;
          floatValues3[index5] = computeAmountWithAmountAmount(floatValue13, floatValue2);
          index5 = index4 * 2 + 1;
          floatValue13 = index2 + floatValue12;
          floatValues3[index5] = computeAmount(floatValue13, floatValue3);
          index4++;
        }
        if (floatValue6 < floatValue != floatValue7 < floatValue) {
          float floatValue16 = (floatValue - floatValue6) / (floatValue7 - floatValue6);
          int index6 = index4 * 2;
          float floatValue17 = index3 + floatValue16;
          floatValues3[index6] = computeAmountWithAmountAmount(floatValue17, floatValue2);
          index6 = index4 * 2 + 1;
          floatValue17 = index2 + 1;
          floatValues3[index6] = computeAmount(floatValue17, floatValue3);
          index4++;
        }
        if (floatValue4 < floatValue != floatValue6 < floatValue) {
          float floatValue20 = (floatValue - floatValue4) / (floatValue6 - floatValue4);
          int index7 = index4 * 2;
          float floatValue21 = index3;
          floatValues3[index7] = computeAmountWithAmountAmount(floatValue21, floatValue2);
          index7 = index4 * 2 + 1;
          floatValue21 = index2 + floatValue20;
          floatValues3[index7] = computeAmount(floatValue21, floatValue3);
          index4++;
        }
        if (index4 >= 2 && index + 4 <= floatValues2.length) {
          floatValues2[index++] = floatValues3[0];
          floatValues2[index++] = floatValues3[1];
          floatValues2[index++] = floatValues3[2];
          floatValues2[index++] = floatValues3[3];
        }
        if (index4 == 4 && index + 4 <= floatValues2.length) {
          floatValues2[index++] = floatValues3[4];
          floatValues2[index++] = floatValues3[5];
          floatValues2[index++] = floatValues3[6];
          floatValues2[index++] = floatValues3[7];
        }
      }
    }
    return Arrays.copyOf(floatValues2, index);
  }

  private static void acceptCountArray(int[] intValues, float[] floatValues) {
    floatValues[0] = intValues[0] / 256.0F;
    floatValues[1] = intValues[1] / 144.0F;
    floatValues[2] = (intValues[2] + 1) / 256.0F;
    floatValues[3] = (intValues[3] + 1) / 144.0F;
  }

  public static boolean matchesState() {
    return !quaternaryEnabled && senarySimpleFramebuffer != null && width > 0 && height > 0;
  }

  public static List<float[]> computeCount(
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      float[] floatValues) {
    int[] intValues = countArray;
    if (enabled
        && intValues != null
        && !(floatValue3 < 0.5F)
        && !(floatValue4 < 0.5F)
        && floatValues != null) {
      int intValue = Math.max(0, Math.min(255, (int) (floatValue / floatValue3 * 256.0F)));
      int intValue2 = 143 - Math.max(0, Math.min(143, (int) (floatValue2 / floatValue4 * 144.0F)));
      int index = computeCount(intValues, intValue, intValue2);
      if (index < 0) {
        return null;
      }
      if (primaryCountArray == null || primaryCountArray.length != 36864) {
        primaryCountArray = (new int[36864]);
        secondaryCountArray = (new int[36864]);
        amountArray = (new float[36864]);
      }
      Arrays.fill(amountArray, 1.0E9F);
      int count2;
      int intValue3 = count2 = count + 1;
      count = count2;
      int index2 = 0;
      int index3 = 0;
      index3++;
      secondaryCountArray[0] = index;
      primaryCountArray[index] = intValue3;
      amountArray[index] = 0.0F;
      while (index2 < index3) {
        int intValue4 = secondaryCountArray[index2++];
        int intValue5 = intValue4 % 256;
        int intValue6 = intValue4 / 256;
        for (int index4 = 0; index4 < 4; index4++) {
          int intValue7 = intValue5 + (index4 == 0 ? -1 : (index4 == 1 ? 1 : 0));
          int intValue8 = intValue6 + (index4 == 2 ? -1 : (index4 == 3 ? 1 : 0));
          int index5;
          if (intValue7 >= 0
              && intValue7 < 256
              && intValue8 >= 0
              && intValue8 < 144
              && primaryCountArray[index5 = intValue8 * 256 + intValue7] != intValue3
              && (intValues[index5] >>> 24 & 0xFF) >= 110) {
            primaryCountArray[index5] = intValue3;
            amountArray[index5] = 0.0F;
            secondaryCountArray[index3++] = index5;
          }
        }
      }
      float floatValue5 = floatValue3 / 256.0F;
      float floatValue6 = floatValue4 / 144.0F;
      float floatValue7 = (float) Math.sqrt(floatValue5 * floatValue5 + floatValue6 * floatValue6);
      for (int index6 = 0; index6 < 144; index6++) {
        for (int index7 = 0; index7 < 256; index7++) {
          int index8 = index6 * 256 + index7;
          float floatValue8 = amountArray[index8];
          if (index7 > 0) {
            floatValue8 = Math.min(floatValue8, amountArray[index8 - 1] + floatValue5);
          }
          if (index6 > 0) {
            floatValue8 = Math.min(floatValue8, amountArray[index8 - 256] + floatValue6);
          }
          if (index7 > 0 && index6 > 0) {
            floatValue8 = Math.min(floatValue8, amountArray[index8 - 256 - 1] + floatValue7);
          }
          if (index7 < 255 && index6 > 0) {
            floatValue8 = Math.min(floatValue8, amountArray[index8 - 256 + 1] + floatValue7);
          }
          amountArray[index8] = floatValue8;
        }
      }
      for (int index9 = 143; index9 >= 0; index9--) {
        for (int index10 = 255; index10 >= 0; index10--) {
          int index11 = index9 * 256 + index10;
          float floatValue9 = amountArray[index11];
          if (index10 < 255) {
            floatValue9 = Math.min(floatValue9, amountArray[index11 + 1] + floatValue5);
          }
          if (index9 < 143) {
            floatValue9 = Math.min(floatValue9, amountArray[index11 + 256] + floatValue6);
          }
          if (index10 < 255 && index9 < 143) {
            floatValue9 = Math.min(floatValue9, amountArray[index11 + 256 + 1] + floatValue7);
          }
          if (index10 > 0 && index9 < 143) {
            floatValue9 = Math.min(floatValue9, amountArray[index11 + 256 - 1] + floatValue7);
          }
          amountArray[index11] = floatValue9;
        }
      }
      ArrayList arrayList = new ArrayList(floatValues.length);
      for (float floatValue10 : floatValues) {
        float[] floatValues2 = amountArray;
        arrayList.add(copyOf(floatValues2, floatValue10, floatValue5, floatValue6));
      }
      return arrayList;
    } else {
      return null;
    }
  }

  public static boolean canColorAttachmentView() {
    return !quaternaryEnabled
        && quinaryEnabled
        && senarySimpleFramebuffer != null
        && senarySimpleFramebuffer.getColorAttachmentView() != null;
  }

  public static GpuTextureView canColorAttachmentViewForSenarySimpleFramebuffer() {
    return canColorAttachmentView() ? senarySimpleFramebuffer.getColorAttachmentView() : null;
  }

  public static GpuTextureView canColorAttachmentViewForSecondarySimpleFramebuffer() {
    return canColorAttachmentView() && secondarySimpleFramebuffer != null
        ? secondarySimpleFramebuffer.getColorAttachmentView()
        : null;
  }

  private static void resetPrimaryCountArray() {
    float[] floatValues = AMOUNT_ARRAY;
    acceptAmountArray(floatValues);
    float[] floatValues2 = AMOUNT_ARRAYAmountArray;
    acceptAmountArray(floatValues2);
    int[] intValues = countArray;
    if (enabled && intValues != null) {
      if (primaryCountArray == null || primaryCountArray.length != 36864) {
        primaryCountArray = (new int[36864]);
        secondaryCountArray = (new int[36864]);
      }
      int count2;
      int intValue = count2 = count + 1;
      count = count2;
      int intValue2 = -1;
      int intValue3 = -1;
      int[] intValues2 = null;
      int[] intValues3 = null;
      for (int index = 0; index < 36864; index++) {
        if ((intValues[index] >>> 24 & 0xFF) >= 110 && primaryCountArray[index] != intValue) {
          int index2 = 0;
          int index3 = 0;
          index3++;
          secondaryCountArray[0] = index;
          primaryCountArray[index] = intValue;
          int intValue4 = 256;
          int intValue5 = -1;
          int intValue6 = 144;
          int intValue7 = -1;
          int index4 = 0;
          while (index2 < index3) {
            int intValue8 = secondaryCountArray[index2++];
            int intValue9 = intValue8 % 256;
            int intValue10 = intValue8 / 256;
            index4++;
            if (intValue9 < intValue4) {
              intValue4 = intValue9;
            }
            if (intValue9 > intValue5) {
              intValue5 = intValue9;
            }
            if (intValue10 < intValue6) {
              intValue6 = intValue10;
            }
            if (intValue10 > intValue7) {
              intValue7 = intValue10;
            }
            for (int index5 = 0; index5 < 4; index5++) {
              int intValue11 = intValue9 + (index5 == 0 ? -1 : (index5 == 1 ? 1 : 0));
              int intValue12 = intValue10 + (index5 == 2 ? -1 : (index5 == 3 ? 1 : 0));
              int index6;
              if (intValue11 >= 0
                  && intValue11 < 256
                  && intValue12 >= 0
                  && intValue12 < 144
                  && primaryCountArray[index6 = intValue12 * 256 + intValue11] != intValue
                  && (intValues[index6] >>> 24 & 0xFF) >= 110) {
                primaryCountArray[index6] = intValue;
                secondaryCountArray[index3++] = index6;
              }
            }
          }
          if (index4 >= 12) {
            int[] intValues4 = new int[] {intValue4, intValue6, intValue5, intValue7};
            if (index4 > intValue2) {
              intValue3 = intValue2;
              intValues3 = intValues2;
              intValue2 = index4;
              intValues2 = intValues4;
            } else if (index4 > intValue3) {
              intValue3 = index4;
              intValues3 = intValues4;
            }
          }
        }
      }
      if (intValues2 != null) {
        if (intValues3 == null) {
          float[] floatValues3 = AMOUNT_ARRAY;
          acceptCountArray(intValues2, floatValues3);
          float[] floatValues4 = AMOUNT_ARRAYAmountArray;
          acceptCountArray(intValues2, floatValues4);
        } else {
          float floatValue = (intValues2[0] + intValues2[2]) * 0.5F;
          float floatValue2 = (intValues3[0] + intValues3[2]) * 0.5F;
          if (floatValue <= floatValue2) {
            float[] floatValues5 = AMOUNT_ARRAY;
            acceptCountArray(intValues2, floatValues5);
            float[] floatValues6 = AMOUNT_ARRAYAmountArray;
            acceptCountArray(intValues3, floatValues6);
          } else {
            float[] floatValues7 = AMOUNT_ARRAY;
            acceptCountArray(intValues3, floatValues7);
            float[] floatValues8 = AMOUNT_ARRAYAmountArray;
            acceptCountArray(intValues2, floatValues8);
          }
        }
      }
    }
  }

  private static void writeBounds(SimpleFramebuffer simpleFramebuffer2, float[] floatValues) {
    if (simpleFramebuffer2 != null && boundsWriteRenderPipeline != null) {
      CommandEncoder commandEncoder = RenderSystem.getDevice().createCommandEncoder();
      try (MemoryStack memoryStack = MemoryStack.stackPush()) {
        ByteBuffer source = memoryStack.calloc(16);
        source.putFloat(0, floatValues[0]);
        source.putFloat(4, floatValues[1]);
        source.putFloat(8, floatValues[2]);
        source.putFloat(12, floatValues[3]);
        source.position(0);
        commandEncoder.writeToBuffer(shaderHandsBoundsWriteGpuBuffer.slice(0L, 16L), source);
      }
      try (RenderPass renderPass =
          commandEncoder.createRenderPass(
              () -> "waterclient:shader_hands_bounds_write",
              simpleFramebuffer2.getColorAttachmentView(),
              OptionalInt.of(0))) {
        renderPass.setPipeline(boundsWriteRenderPipeline);
        renderPass.setUniform("BoundsWrite", shaderHandsBoundsWriteGpuBuffer);
        renderPass.draw(0, 6);
      }
    }
  }

  public static float[] computeCount(
      float floatValue, float floatValue2, float floatValue3, float floatValue4) {
    int[] intValues = countArray;
    if (enabled && intValues != null && !(floatValue3 < 0.5F) && !(floatValue4 < 0.5F)) {
      int intValue = Math.max(0, Math.min(255, (int) (floatValue / floatValue3 * 256.0F)));
      int intValue2 = 143 - Math.max(0, Math.min(143, (int) (floatValue2 / floatValue4 * 144.0F)));
      int index = computeCount(intValues, intValue, intValue2);
      if (index < 0) {
        return null;
      }
      if (primaryCountArray == null || primaryCountArray.length != 36864) {
        primaryCountArray = (new int[36864]);
        secondaryCountArray = (new int[36864]);
      }
      int count2;
      int intValue3 = count2 = count + 1;
      count = count2;
      int index2 = 0;
      int index3 = 0;
      index3++;
      secondaryCountArray[0] = index;
      primaryCountArray[index] = intValue3;
      int intValue4 = 256;
      int intValue5 = -1;
      int intValue6 = 144;
      int intValue7 = -1;
      while (index2 < index3) {
        int intValue8 = secondaryCountArray[index2++];
        int intValue9 = intValue8 % 256;
        int intValue10 = intValue8 / 256;
        if (intValue9 < intValue4) {
          intValue4 = intValue9;
        }
        if (intValue9 > intValue5) {
          intValue5 = intValue9;
        }
        if (intValue10 < intValue6) {
          intValue6 = intValue10;
        }
        if (intValue10 > intValue7) {
          intValue7 = intValue10;
        }
        for (int index4 = 0; index4 < 4; index4++) {
          int intValue11 = intValue9 + (index4 == 0 ? -1 : (index4 == 1 ? 1 : 0));
          int intValue12 = intValue10 + (index4 == 2 ? -1 : (index4 == 3 ? 1 : 0));
          int index5;
          if (intValue11 >= 0
              && intValue11 < 256
              && intValue12 >= 0
              && intValue12 < 144
              && primaryCountArray[index5 = intValue12 * 256 + intValue11] != intValue3
              && (intValues[index5] >>> 24 & 0xFF) >= 110) {
            primaryCountArray[index5] = intValue3;
            secondaryCountArray[index3++] = index5;
          }
        }
      }
      float floatValue5 = intValue4 / 256.0F * floatValue3;
      float floatValue6 = (intValue5 + 1) / 256.0F * floatValue3;
      float floatValue7 = (143 - intValue7) / 144.0F * floatValue4;
      float floatValue8 = (144 - intValue6) / 144.0F * floatValue4;
      return new float[] {
        floatValue5, floatValue7, floatValue6 - floatValue5, floatValue8 - floatValue7
      };
    } else {
      return null;
    }
  }

  public static GpuTextureView canColorAttachmentViewForTertiarySimpleFramebuffer() {
    return canColorAttachmentView() && tertiarySimpleFramebuffer != null
        ? tertiarySimpleFramebuffer.getColorAttachmentView()
        : null;
  }

  private static void applyGlassHandRenderer(ByteBuffer byteBuffer, int intValue, int[] intValues) {
    for (int index = 0; index < 4; index++) {
      int intValue2 = intValue + index * 16;
      int intValue3 = intValues[index];
      applyGlassHandRenderer(byteBuffer, intValue2, intValue3);
    }
  }

  private static RenderPipeline register(Identifier location, Identifier fragmentShader) {
    RenderPipeline pipeline2 =
        RenderPipeline.builder()
            .withLocation(location)
            .withVertexShader(postShaderhandsShaderhandsIdentifier)
            .withFragmentShader(fragmentShader)
            .withVertexFormat(VertexFormats.EMPTY, DrawMode.TRIANGLES)
            .withUniform("KawaseParams", UniformType.UNIFORM_BUFFER)
            .withSampler("Image")
            .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
            .withDepthWrite(false)
            .withCull(false)
            .build();
    return RenderPipelines.register(pipeline2);
  }

  static {
    postShaderhandsShaderhandsIdentifier = of("post/shaderhands/shaderhands");
    postShaderhandsLightKawaseDownIdentifier = of("post/shaderhands/light_kawase_down");
    postShaderhandsLightKawaseUpIdentifier = of("post/shaderhands/light_kawase_up");
    postShaderhandsGlassIdentifier = of("post/shaderhands/glass");
    postShaderhandsGlowDilateIdentifier = of("post/shaderhands/glow_dilate");
    postShaderhandsGlowGaussIdentifier = of("post/shaderhands/glow_gauss");
    postShaderhandsOutlineIdentifier = of("post/shaderhands/outline");
    postShaderhandsBoundsInitIdentifier = of("post/shaderhands/bounds_init");
    postShaderhandsBoundsReduceIdentifier = of("post/shaderhands/bounds_reduce");
    postShaderhandsBoundsWriteIdentifier = of("post/shaderhands/bounds_write");
    postShaderhandsPassthroughIdentifier = of("post/shaderhands/passthrough");
    postShaderhandsHandmaskIdentifier = of("post/shaderhands/handmask");
    pipelinePostShaderhandsKawaseDownIdentifier = of("pipeline/post/shaderhands/kawase_down");
    pipelinePostShaderhandsKawaseUpIdentifier = of("pipeline/post/shaderhands/kawase_up");
    pipelinePostShaderhandsGlassIdentifier = of("pipeline/post/shaderhands/glass");
    pipelinePostShaderhandsGlowDilateIdentifier = of("pipeline/post/shaderhands/glow_dilate");
    pipelinePostShaderhandsGlowGaussIdentifier = of("pipeline/post/shaderhands/glow_gauss");
    pipelinePostShaderhandsOutlineIdentifier = of("pipeline/post/shaderhands/outline");
    pipelinePostShaderhandsOutlineAddIdentifier = of("pipeline/post/shaderhands/outline_add");
    pipelinePostShaderhandsBoundsInitIdentifier = of("pipeline/post/shaderhands/bounds_init");
    pipelinePostShaderhandsBoundsReduceIdentifier = of("pipeline/post/shaderhands/bounds_reduce");
    pipelinePostShaderhandsBoundsWriteIdentifier = of("pipeline/post/shaderhands/bounds_write");
    pipelinePostShaderhandsPassthroughIdentifier = of("pipeline/post/shaderhands/passthrough");
    pipelinePostShaderhandsHandmaskIdentifier = of("pipeline/post/shaderhands/handmask");
  }
}
