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
import java.util.Random;
import net.minecraft.client.gl.Framebuffer;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.gl.UniformType;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.client.texture.NativeImage;
import net.minecraft.util.Identifier;
import org.joml.Matrix4f;
import org.lwjgl.system.MemoryStack;

public final class CustomSkyRenderer {
  private static final Identifier postCustomskyCustomskyIdentifier;
  private static final Identifier postCustomskyCompositeIdentifier;
  private static final Identifier pipelinePostCustomskyCompositeIdentifier;
  private static final Identifier postCustomskyBloomDownIdentifier;
  private static final Identifier pipelinePostCustomskyBloomDownIdentifier;
  private static final Identifier[] IDENTIFIER_ARRAY;
  private static final Identifier[] IDENTIFIER_ARRAYIdentifierArray;
  private static final String[] STRING_ARRAY =
      new String[] {
        "waterclient:customsky_march_aurora",
        "waterclient:customsky_march_blackhole",
        "waterclient:customsky_march_starfall"
      };
  private static final Matrix4f MATRIX4_F = new Matrix4f();
  private static final Matrix4f MATRIX4_FMatrix4F = new Matrix4f();
  private static final RenderPipeline[] RENDER_PIPELINE_ARRAY = new RenderPipeline[3];
  private static RenderPipeline skyParamsRenderPipeline;
  private static RenderPipeline bloomParamsRenderPipeline;
  private static GpuBuffer buffer;
  private static GpuBuffer bufferGpuBuffer;
  private static final GpuTexture[] GPU_TEXTURE_ARRAY = new GpuTexture[2];
  private static final GpuTextureView[] GPU_TEXTURE_VIEW_ARRAY = new GpuTextureView[2];
  private static GpuTexture gpuTexture;
  private static GpuTextureView gpuTextureView;
  private static GpuTexture primaryGpuTexture;
  private static GpuTextureView primaryGpuTextureView;
  private static final GpuTexture[] GPU_TEXTURE_ARRAYGpuTextureArray = new GpuTexture[6];
  private static final GpuTextureView[] GPU_TEXTURE_VIEW_ARRAYGpuTextureViewArray =
      new GpuTextureView[6];
  private static final int[] COUNT_ARRAY = new int[6];
  private static final int[] COUNT_ARRAYCountArray = new int[6];
  private static int width = -1;
  private static int height = -1;
  private static int count = -1;
  private static int primaryCount = -1;
  private static int secondaryCount = -1;
  private static int tertiaryCount;
  private static float intensity;
  private static int quaternaryCount = -1;
  private static boolean enabled;
  private static boolean primaryEnabled;

  private CustomSkyRenderer() {}

  public static void resetGpuTextureView() {
    resetGpuTextureViewForGpuTextureView();
  }

  public static void initialize() {}

  public static void apply(
      Framebuffer framebuffer,
      Matrix4f waterclient_skyViewProj,
      float intensity2,
      int intValue,
      float intensity3,
      float intensity4,
      float intensity5,
      float intensity6,
      float intensity7,
      float intensity8,
      float intensity9,
      float intensity10) {
    if (!primaryEnabled
        && framebuffer != null
        && waterclient_skyViewProj != null
        && framebuffer.getColorAttachment() != null
        && framebuffer.getColorAttachmentView() != null
        && framebuffer.getDepthAttachmentView() != null
        && framebuffer.textureWidth > 0
        && framebuffer.textureHeight > 0) {
      int index = Math.clamp(intValue, 0, 2);
      boolean flag = index == 1;
      init(index);
      RenderPipeline pipeline = RENDER_PIPELINE_ARRAY[index];
      if (pipeline != null
          && skyParamsRenderPipeline != null
          && bloomParamsRenderPipeline != null
          && buffer != null
          && bufferGpuBuffer != null
          && (!flag || primaryGpuTextureView != null)) {
        int textureWidth = framebuffer.textureWidth;
        int textureHeight = framebuffer.textureHeight;
        int intValue2 = computeCount(index);
        if (ensureTargets(textureWidth, textureHeight, intValue2)) {
          if (quaternaryCount != index) {
            enabled = false;
            quaternaryCount = index;
          }
          int index2 = tertiaryCount & 1;
          boolean flag2 = flag && enabled;
          try {
            CommandEncoder commandEncoder = RenderSystem.getDevice().createCommandEncoder();
            MATRIX4_F.set(waterclient_skyViewProj).invert();
            int intValue3 = tertiaryCount % 8 + 1;
            float floatValue = computeAmount(intValue3, 2) - 0.5F;
            int intValue4 = tertiaryCount % 8 + 1;
            float floatValue2 = computeAmount(intValue4, 3) - 0.5F;
            try (MemoryStack memoryStack = MemoryStack.stackPush()) {
              ByteBuffer buffer2 = memoryStack.calloc(192);
              MATRIX4_F.get(0, buffer2);
              buffer2.putFloat(64, intensity2);
              buffer2.putFloat(68, framebuffer.textureWidth);
              buffer2.putFloat(72, framebuffer.textureHeight);
              buffer2.putFloat(76, intensity10);
              buffer2.putFloat(80, intensity3);
              buffer2.putFloat(84, intensity4);
              buffer2.putFloat(88, intensity5);
              buffer2.putFloat(92, intensity9);
              buffer2.putFloat(96, intensity6);
              buffer2.putFloat(100, intensity7);
              buffer2.putFloat(104, intensity8);
              buffer2.putFloat(108, index);
              buffer2.putFloat(112, flag ? floatValue : 0.0F);
              buffer2.putFloat(116, flag ? floatValue2 : 0.0F);
              buffer2.putFloat(120, flag2 ? 1.0F : 0.0F);
              buffer2.putFloat(124, intensity);
              MATRIX4_FMatrix4F.get(128, buffer2);
              buffer2.position(0);
              commandEncoder.writeToBuffer(buffer.slice(0L, 192L), buffer2);
            }
            String text = STRING_ARRAY[index];
            try (RenderPass renderPass =
                commandEncoder.createRenderPass(
                    () -> {
                      return text;
                    },
                    GPU_TEXTURE_VIEW_ARRAY[index2],
                    OptionalInt.empty())) {
              renderPass.setPipeline(pipeline);
              renderPass.setUniform("SkyParams", buffer);
              if (flag) {
                renderPass.bindTexture(
                    "NoiseTex",
                    primaryGpuTextureView,
                    GuiSamplers.getDeviceForSecondaryGpuSampler());
                renderPass.bindTexture(
                    "History",
                    GPU_TEXTURE_VIEW_ARRAY[(1 - index2)],
                    GuiSamplers.getDeviceForGpuSampler());
              }
              renderPass.draw(0, 6);
            }
            GpuTextureView gpuTextureView2 = GPU_TEXTURE_VIEW_ARRAY[index2];
            buildBloom(commandEncoder, gpuTextureView2, flag);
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
            try (RenderPass renderPass2 =
                commandEncoder.createRenderPass(
                    () -> "waterclient:customsky_composite",
                    framebuffer.getColorAttachmentView(),
                    OptionalInt.empty())) {
              renderPass2.setPipeline(skyParamsRenderPipeline);
              renderPass2.setUniform("SkyParams", buffer);
              renderPass2.bindTexture(
                  "Scene", gpuTextureView, GuiSamplers.getDeviceForGpuSampler());
              renderPass2.bindTexture(
                  "DepthTex", framebuffer.getDepthAttachmentView(), GuiSamplers.getDevice());
              renderPass2.bindTexture(
                  "Sky", GPU_TEXTURE_VIEW_ARRAY[index2], GuiSamplers.getDeviceForGpuSampler());
              for (int index3 = 0; index3 < 6; index3++) {
                renderPass2.bindTexture(
                    "Bloom" + index3,
                    GPU_TEXTURE_VIEW_ARRAYGpuTextureViewArray[index3],
                    GuiSamplers.getDeviceForGpuSampler());
              }
              renderPass2.draw(0, 6);
            }
            MATRIX4_FMatrix4F.set(waterclient_skyViewProj);
            enabled = true;
            tertiaryCount = (tertiaryCount + 1 & 1073741823);
            intensity = ((intensity + 0.618034F) % 1.0F);
          } catch (Throwable failure) {
            primaryEnabled = true;
            resetGpuTextureViewForGpuTextureView();
            resetBuffer();
            resetBufferGpuBuffer();
          }
          return;
        }
      }
    }
  }

  private static Identifier of(String path) {
    return Identifier.of("waterclient", path);
  }

  private static void init(int index) {
    if (!primaryEnabled) {
      try {
        if (RENDER_PIPELINE_ARRAY[index] == null) {
          Builder builder =
              RenderPipeline.builder()
                  .withLocation(IDENTIFIER_ARRAYIdentifierArray[index])
                  .withVertexShader(postCustomskyCustomskyIdentifier)
                  .withFragmentShader(IDENTIFIER_ARRAY[index])
                  .withVertexFormat(VertexFormats.EMPTY, DrawMode.TRIANGLES)
                  .withUniform("SkyParams", UniformType.UNIFORM_BUFFER)
                  .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
                  .withDepthWrite(false)
                  .withCull(false);
          if (index == 1) {
            builder.withSampler("NoiseTex").withSampler("History");
          }
          RenderPipeline[] renderPipelineArray = RENDER_PIPELINE_ARRAY;
          RenderPipeline pipeline = builder.build();
          renderPipelineArray[index] = RenderPipelines.register(pipeline);
        }
        if (skyParamsRenderPipeline == null) {
          Builder builder2 =
              RenderPipeline.builder()
                  .withLocation(pipelinePostCustomskyCompositeIdentifier)
                  .withVertexShader(postCustomskyCustomskyIdentifier)
                  .withFragmentShader(postCustomskyCompositeIdentifier)
                  .withVertexFormat(VertexFormats.EMPTY, DrawMode.TRIANGLES)
                  .withUniform("SkyParams", UniformType.UNIFORM_BUFFER)
                  .withSampler("Scene")
                  .withSampler("DepthTex")
                  .withSampler("Sky");
          for (int index2 = 0; index2 < 6; index2++) {
            builder2.withSampler("Bloom" + index2);
          }
          RenderPipeline pipeline2 =
              builder2
                  .withBlend(BlendFunction.TRANSLUCENT)
                  .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
                  .withDepthWrite(false)
                  .withCull(false)
                  .build();
          skyParamsRenderPipeline = RenderPipelines.register(pipeline2);
        }
        if (bloomParamsRenderPipeline == null) {
          RenderPipeline pipeline3 =
              RenderPipeline.builder()
                  .withLocation(pipelinePostCustomskyBloomDownIdentifier)
                  .withVertexShader(postCustomskyCustomskyIdentifier)
                  .withFragmentShader(postCustomskyBloomDownIdentifier)
                  .withVertexFormat(VertexFormats.EMPTY, DrawMode.TRIANGLES)
                  .withUniform("BloomParams", UniformType.UNIFORM_BUFFER)
                  .withSampler("Source")
                  .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
                  .withDepthWrite(false)
                  .withCull(false)
                  .build();
          bloomParamsRenderPipeline = RenderPipelines.register(pipeline3);
        }
        if (bufferGpuBuffer == null || bufferGpuBuffer.isClosed() || bufferGpuBuffer.size() < 16L) {
          resetBufferGpuBuffer();
          bufferGpuBuffer =
              RenderSystem.getDevice()
                  .createBuffer(() -> "waterclient:customsky_bloom_uniforms", 136, 16L);
        }
        if (buffer == null || buffer.isClosed() || buffer.size() < 192L) {
          resetBuffer();
          buffer =
              RenderSystem.getDevice()
                  .createBuffer(() -> "waterclient:customsky_uniforms", 136, 192L);
        }
        if (index == 1) {
          ensureNoiseTexture();
        }
      } catch (Throwable failure) {
        primaryEnabled = true;
        for (int index3 = 0; index3 < 3; index3++) {
          RENDER_PIPELINE_ARRAY[index3] = null;
        }
        Object value = null;
        skyParamsRenderPipeline = (RenderPipeline) value;
        Object value2 = null;
        bloomParamsRenderPipeline = (RenderPipeline) value2;
        resetBuffer();
        resetBufferGpuBuffer();
        resetPrimaryGpuTextureView();
      }
    }
  }

  public static void initializeForCustomSkyRenderer() {}

  public static boolean matchesState() {
    return GPU_TEXTURE_ARRAY[0] != null || gpuTexture != null;
  }

  public static boolean isPrimaryEnabled() {
    return primaryEnabled;
  }

  private static void resetGpuTextureViewForGpuTextureView() {
    for (int index = 0; index < 2; index++) {
      if (GPU_TEXTURE_VIEW_ARRAY[index] != null) {
        GPU_TEXTURE_VIEW_ARRAY[index].close();
        GPU_TEXTURE_VIEW_ARRAY[index] = null;
      }
      if (GPU_TEXTURE_ARRAY[index] != null) {
        GPU_TEXTURE_ARRAY[index].close();
        GPU_TEXTURE_ARRAY[index] = null;
      }
    }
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
    for (int index2 = 0; index2 < 6; index2++) {
      if (GPU_TEXTURE_VIEW_ARRAYGpuTextureViewArray[index2] != null) {
        GPU_TEXTURE_VIEW_ARRAYGpuTextureViewArray[index2].close();
        GPU_TEXTURE_VIEW_ARRAYGpuTextureViewArray[index2] = null;
      }
      if (GPU_TEXTURE_ARRAYGpuTextureArray[index2] != null) {
        GPU_TEXTURE_ARRAYGpuTextureArray[index2].close();
        GPU_TEXTURE_ARRAYGpuTextureArray[index2] = null;
      }
      COUNT_ARRAY[index2] = 0;
      COUNT_ARRAYCountArray[index2] = 0;
    }
    width = -1;
    height = -1;
    enabled = false;
  }

  private static boolean ensureTargets(int width2, int height2, int secondaryCount2) {
    GpuDevice gpuDevice = RenderSystem.tryGetDevice();
    if (gpuDevice == null) {
      return false;
    }
    if (GPU_TEXTURE_ARRAY[0] != null
        && GPU_TEXTURE_ARRAY[1] != null
        && gpuTexture != null
        && width == width2
        && height == height2
        && secondaryCount == secondaryCount2) {
      return true;
    }
    resetGpuTextureViewForGpuTextureView();
    int width3 = Math.max(1, width2 / secondaryCount2);
    int height3 = Math.max(1, height2 / secondaryCount2);
    for (int index = 0; index < 2; index++) {
      int intValue = index;
      GPU_TEXTURE_ARRAY[index] =
          gpuDevice.createTexture(
              () -> "waterclient:customsky_march" + intValue,
              12,
              TextureFormat.RGBA8,
              width3,
              height3,
              1,
              1);
      GPU_TEXTURE_VIEW_ARRAY[index] = gpuDevice.createTextureView(GPU_TEXTURE_ARRAY[index]);
    }
    gpuTexture =
        gpuDevice.createTexture(
            () -> "waterclient:customsky_scene_copy",
            5,
            TextureFormat.RGBA8,
            width2,
            height2,
            1,
            1);
    gpuTextureView = gpuDevice.createTextureView(gpuTexture);
    int width4 = width3;
    int height4 = height3;
    for (int index2 = 0; index2 < 6; index2++) {
      width4 = Math.max(1, width4 / 2);
      height4 = Math.max(1, height4 / 2);
      int intValue2 = index2;
      GPU_TEXTURE_ARRAYGpuTextureArray[index2] =
          gpuDevice.createTexture(
              () -> "waterclient:customsky_bloom" + intValue2,
              12,
              TextureFormat.RGBA8,
              width4,
              height4,
              1,
              1);
      GPU_TEXTURE_VIEW_ARRAYGpuTextureViewArray[index2] =
          gpuDevice.createTextureView(GPU_TEXTURE_ARRAYGpuTextureArray[index2]);
      COUNT_ARRAY[index2] = width4;
      COUNT_ARRAYCountArray[index2] = height4;
    }
    width = width2;
    height = height2;
    count = width3;
    primaryCount = height3;
    secondaryCount = secondaryCount2;
    enabled = false;
    return true;
  }

  private static void ensureNoiseTexture() {
    if (primaryGpuTexture == null || primaryGpuTexture.isClosed()) {
      resetPrimaryGpuTextureView();
      GpuDevice device = RenderSystem.getDevice();
      int[] intValues = new int[65536];
      int[] intValues2 = new int[65536];
      Random random = new Random(1592639215L);
      for (int index = 0; index < intValues.length; index++) {
        intValues[index] = random.nextInt(256);
        intValues2[index] = random.nextInt(256);
      }
      NativeImage source = new NativeImage(256, 256, false);
      for (int index2 = 0; index2 < 256; index2++) {
        for (int index3 = 0; index3 < 256; index3++) {
          int intValue = Math.floorMod(index3 - 37, 256);
          int intValue2 = Math.floorMod(index2 - 17, 256);
          int intValue3 = intValues[index2 * 256 + index3];
          int intValue4 = intValues[intValue2 * 256 + intValue];
          int intValue5 = intValues2[index2 * 256 + index3];
          source.setColor(
              index3, index2, 0xFF000000 | intValue5 << 16 | intValue4 << 8 | intValue3);
        }
      }
      primaryGpuTexture =
          device.createTexture(
              () -> "waterclient:customsky_noise", 5, TextureFormat.RGBA8, 256, 256, 1, 1);
      device.createCommandEncoder().writeToTexture(primaryGpuTexture, source);
      primaryGpuTextureView = device.createTextureView(primaryGpuTexture);
      source.close();
    }
  }

  private static void resetBufferGpuBuffer() {
    if (bufferGpuBuffer != null) {
      bufferGpuBuffer.close();
      Object value = null;
      bufferGpuBuffer = (GpuBuffer) value;
    }
  }

  private static void resetPrimaryGpuTextureView() {
    if (primaryGpuTextureView != null) {
      primaryGpuTextureView.close();
      Object value = null;
      primaryGpuTextureView = (GpuTextureView) value;
    }
    if (primaryGpuTexture != null) {
      primaryGpuTexture.close();
      Object value2 = null;
      primaryGpuTexture = (GpuTexture) value2;
    }
  }

  private static float computeAmount(int intValue, int intValue2) {
    float floatValue = 0.0F;
    float floatValue2 = 1.0F;
    int intValue3 = intValue;
    while (intValue3 > 0) {
      floatValue += (floatValue2 /= intValue2) * (intValue3 % intValue2);
      intValue3 /= intValue2;
    }
    return floatValue;
  }

  private static int computeCount(int intValue) {
    return intValue == 2 ? 1 : 2;
  }

  private static void buildBloom(
      CommandEncoder commandEncoder, GpuTextureView gpuTextureView2, boolean flag) {
    GpuTextureView gpuTextureView3 = gpuTextureView2;
    int intValue = count;
    int intValue2 = primaryCount;
    for (int index = 0; index < 6; index++) {
      int intValue3 = index;
      try (MemoryStack memoryStack = MemoryStack.stackPush()) {
        ByteBuffer source = memoryStack.calloc(16);
        source.putFloat(0, 1.0F / intValue);
        source.putFloat(4, 1.0F / intValue2);
        source.putFloat(8, !flag && index == 0 ? 0.28F : 0.0F);
        source.putFloat(12, flag ? 1.0F : 0.0F);
        source.position(0);
        commandEncoder.writeToBuffer(bufferGpuBuffer.slice(0L, 16L), source);
      }
      GpuTextureView colorAttachment = GPU_TEXTURE_VIEW_ARRAYGpuTextureViewArray[index];
      GpuTextureView gpuTextureView4 = gpuTextureView3;
      try (RenderPass renderPass =
          commandEncoder.createRenderPass(
              () -> "waterclient:customsky_bloom" + intValue3,
              colorAttachment,
              OptionalInt.empty())) {
        renderPass.setPipeline(bloomParamsRenderPipeline);
        renderPass.setUniform("BloomParams", bufferGpuBuffer);
        renderPass.bindTexture("Source", gpuTextureView4, GuiSamplers.getDeviceForGpuSampler());
        renderPass.draw(0, 6);
      }
      gpuTextureView3 = colorAttachment;
      intValue = COUNT_ARRAY[index];
      intValue2 = COUNT_ARRAYCountArray[index];
    }
  }

  private static void resetBuffer() {
    if (buffer != null) {
      buffer.close();
      Object value = null;
      buffer = (GpuBuffer) value;
    }
  }

  static {
    postCustomskyCustomskyIdentifier = of("post/customsky/customsky");
    postCustomskyCompositeIdentifier = of("post/customsky/composite");
    pipelinePostCustomskyCompositeIdentifier = of("pipeline/post/customsky/composite");
    postCustomskyBloomDownIdentifier = of("post/customsky/bloom_down");
    pipelinePostCustomskyBloomDownIdentifier = of("pipeline/post/customsky/bloom_down");
    Identifier[] IDENTIFIER_ARRAY2 = new Identifier[3];
    IDENTIFIER_ARRAY2[0] = of("post/customsky/aurora");
    IDENTIFIER_ARRAY2[1] = of("post/customsky/blackhole");
    IDENTIFIER_ARRAY2[2] = of("post/customsky/starfall");
    IDENTIFIER_ARRAY = IDENTIFIER_ARRAY2;
    IDENTIFIER_ARRAY2 = new Identifier[3];
    IDENTIFIER_ARRAY2[0] = of("pipeline/post/customsky/aurora");
    IDENTIFIER_ARRAY2[1] = of("pipeline/post/customsky/blackhole");
    IDENTIFIER_ARRAY2[2] = of("pipeline/post/customsky/starfall");
    IDENTIFIER_ARRAYIdentifierArray = IDENTIFIER_ARRAY2;
  }
}
