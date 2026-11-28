package water.client.internal;

import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.buffers.GpuBufferSlice;
import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderPipeline.Snippet;
import com.mojang.blaze3d.platform.DepthTestFunction;
import com.mojang.blaze3d.systems.CommandEncoder;
import com.mojang.blaze3d.systems.GpuDevice;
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
import net.minecraft.client.gl.GpuSampler;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.gl.UniformType;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.util.Identifier;
import org.joml.Matrix4f;
import org.joml.Vector3f;
import org.joml.Vector4f;
import org.lwjgl.system.MemoryUtil;
import water.client.module.FeatureModule;

public class KawaseBlur {
  private static final RenderPipeline pipelineBlurPassRenderPipeline;
  private static final RenderPipeline pipelineBlurFinalRenderPipeline =
      RenderPipelines.register(
          RenderPipeline.builder(RenderPipelines.TRANSFORMS_AND_PROJECTION_SNIPPET)
              .withLocation(Identifier.of("water", "pipeline/blur_final"))
              .withVertexShader(Identifier.of("waterclient", "blur_final_vertex"))
              .withFragmentShader(Identifier.of("waterclient", "blur_final_fragment"))
              .withVertexFormat(VertexFormats.EMPTY, DrawMode.TRIANGLES)
              .withUniform("BlurData", UniformType.UNIFORM_BUFFER)
              .withSampler("Sampler0")
              .withBlend(BlendFunction.TRANSLUCENT)
              .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
              .withDepthWrite(false)
              .withCull(false)
              .build());
  private static final Vector4f colorModulator = new Vector4f(1.0F, 1.0F, 1.0F, 1.0F);
  private static final Vector3f modelOffset = new Vector3f(0.0F, 0.0F, 0.0F);
  private static final Matrix4f textureMatrix = new Matrix4f();
  private static GpuBuffer buffer;
  private static GpuBuffer bufferGpuBuffer;
  private static ByteBuffer source;
  private static final GpuBuffer[] GPU_BUFFER_ARRAY = new GpuBuffer[24];
  private static final ByteBuffer[] BYTE_BUFFER_ARRAY = new ByteBuffer[24];
  private static int count = 0;
  private static GpuTexture target;
  private static GpuTextureView gpuTextureView;
  private static GpuTexture[] gpuTextureArray = new GpuTexture[2];
  private static GpuTextureView[] gpuTextureViewArray = new GpuTextureView[2];
  private static int width = 0;
  private static int height = 0;
  private static boolean enabled = false;
  private static long timestamp = -1L;
  private static int primaryCount = 0;
  private static float amount = 0.0F;
  private static boolean primaryEnabled = true;

  public static void resetPrimaryEnabled() {
    primaryEnabled = true;
  }

  public static void init() {
    if (!enabled) {
      ByteBuffer data = MemoryUtil.memAlloc(4);
      data.putInt(0);
      data.flip();
      bufferGpuBuffer =
          RenderSystem.getDevice().createBuffer(() -> "water:blur_dummy_vertex", 32, data);
      MemoryUtil.memFree(data);
      enabled = true;
    }
  }

  public static void getFramebuffer() {
    MinecraftClient instance = MinecraftClient.getInstance();
    int textureWidth = instance.getFramebuffer().textureWidth;
    int textureHeight = instance.getFramebuffer().textureHeight;
    ensureTextures(textureWidth, textureHeight);
    CommandEncoder commandEncoder = RenderSystem.getDevice().createCommandEncoder();
    commandEncoder.copyTextureToTexture(
        instance.getFramebuffer().getColorAttachment(),
        target,
        0,
        0,
        0,
        0,
        0,
        textureWidth,
        textureHeight);
    timestamp = -1L;
    FeatureModule.ensureInitialized();
  }

  private static void ensureTextures(int width2, int height2) {
    int width3 = width2 / 2;
    int height3 = height2 / 2;
    if (target == null || width2 != width || height2 != height) {
      if (gpuTextureView != null) {
        gpuTextureView.close();
        gpuTextureView = null;
      }
      if (target != null) {
        target.close();
        target = null;
      }
      target =
          RenderSystem.getDevice()
              .createTexture(
                  () -> "water:blur_copy", 5, TextureFormat.RGBA8, width2, height2, 1, 1);
      gpuTextureView = RenderSystem.getDevice().createTextureView(target);
      for (int index = 0; index < 2; index++) {
        if (gpuTextureViewArray[index] != null) {
          gpuTextureViewArray[index].close();
          gpuTextureViewArray[index] = null;
        }
        if (gpuTextureArray[index] != null) {
          gpuTextureArray[index].close();
          gpuTextureArray[index] = null;
        }
        int intValue = index;
        GpuTexture[] gpuTextureArray2 = gpuTextureArray;
        GpuDevice device = RenderSystem.getDevice();
        gpuTextureArray2[index] =
            device.createTexture(
                () -> "water:blur_pp_" + intValue, 13, TextureFormat.RGBA8, width3, height3, 1, 1);
        gpuTextureViewArray[index] =
            RenderSystem.getDevice().createTextureView(gpuTextureArray[index]);
      }
      width = width2;
      height = height2;
      timestamp = -1L;
    }
  }

  public static void draw(
      Matrix4f matrix4f,
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      float floatValue5,
      float amount2) {
    MinecraftClient instance = MinecraftClient.getInstance();
    if (instance.getFramebuffer() != null) {
      if (instance.getFramebuffer().getColorAttachment() != null) {
        init();
        int textureWidth = instance.getFramebuffer().textureWidth;
        int textureHeight = instance.getFramebuffer().textureHeight;
        int intValue = textureWidth / 2;
        int intValue2 = textureHeight / 2;
        ensureTextures(textureWidth, textureHeight);
        long timestamp2 = System.nanoTime() / 16666666L;
        boolean flag = primaryEnabled || timestamp < 0L || Math.abs(amount2 - amount) > 0.01F;
        GpuSampler sampler = RenderSystem.getSamplerCache().get(FilterMode.LINEAR);
        GpuBufferSlice slice =
            RenderSystem.getDynamicUniforms()
                .write(
                    RenderSystem.getModelViewMatrix(), colorModulator, modelOffset, textureMatrix);
        CommandEncoder commandEncoder = RenderSystem.getDevice().createCommandEncoder();
        if (flag) {
          commandEncoder.copyTextureToTexture(
              instance.getFramebuffer().getColorAttachment(),
              target,
              0,
              0,
              0,
              0,
              0,
              textureWidth,
              textureHeight);
          resetCount(textureWidth, textureHeight, intValue, intValue2, 1.0F, amount2);
          commandEncoder.writeToBuffer(buffer.slice(), source);
          try (RenderPass renderPass =
              commandEncoder.createRenderPass(
                  () -> "water:blur_downsample",
                  gpuTextureViewArray[0],
                  OptionalInt.empty(),
                  null,
                  OptionalDouble.empty())) {
            renderPass.setPipeline(pipelineBlurPassRenderPipeline);
            renderPass.setVertexBuffer(0, bufferGpuBuffer);
            renderPass.bindTexture("Sampler0", gpuTextureView, sampler);
            RenderSystem.bindDefaultUniforms(renderPass);
            renderPass.setUniform("DynamicTransforms", slice);
            renderPass.setUniform("BlurData", buffer);
            renderPass.draw(0, 6);
          }
          int intValue3 = Math.min(10, Math.max(2, (int) (5.0F * amount2)));
          float[] floatValues = new float[] {1.0F, 2.0F, 2.0F, 3.0F};
          for (int index = 0; index < intValue3; index++) {
            int index2 = index % 2;
            int index3 = (index + 1) % 2;
            float floatValue6 = index < floatValues.length ? floatValues[index] : 3.0F;
            int intValue4 = index;
            resetCount(intValue, intValue2, intValue, intValue2, floatValue6, 1.0F);
            commandEncoder.writeToBuffer(buffer.slice(), source);
            try (RenderPass renderPass2 =
                commandEncoder.createRenderPass(
                    () -> "water:blur_" + intValue4,
                    gpuTextureViewArray[index3],
                    OptionalInt.empty(),
                    null,
                    OptionalDouble.empty())) {
              renderPass2.setPipeline(pipelineBlurPassRenderPipeline);
              renderPass2.setVertexBuffer(0, bufferGpuBuffer);
              renderPass2.bindTexture("Sampler0", gpuTextureViewArray[index2], sampler);
              RenderSystem.bindDefaultUniforms(renderPass2);
              renderPass2.setUniform("DynamicTransforms", slice);
              renderPass2.setUniform("BlurData", buffer);
              renderPass2.draw(0, 6);
            }
          }
          primaryCount = intValue3 % 2;
          timestamp = timestamp2;
          amount = amount2;
          primaryEnabled = false;
        }
        float[] floatValues2 = new float[] {floatValue5, floatValue5, floatValue5, floatValue5};
        int window = Immediate2D.getWindow();
        int windowAndHeight = Immediate2D.getWindowAndHeight();
        resetCount(
            matrix4f,
            floatValue,
            floatValue2,
            floatValue3,
            floatValue4,
            window,
            windowAndHeight,
            floatValues2);
        commandEncoder.writeToBuffer(buffer.slice(), source);
        try (RenderPass renderPass3 =
            commandEncoder.createRenderPass(
                () -> "water:blur_final",
                instance.getFramebuffer().getColorAttachmentView(),
                OptionalInt.empty(),
                instance.getFramebuffer().getDepthAttachmentView(),
                OptionalDouble.of(1.0))) {
          Immediate2D.enableScissor(renderPass3);
          renderPass3.setPipeline(pipelineBlurFinalRenderPipeline);
          renderPass3.setVertexBuffer(0, bufferGpuBuffer);
          renderPass3.bindTexture("Sampler0", gpuTextureViewArray[primaryCount], sampler);
          RenderSystem.bindDefaultUniforms(renderPass3);
          renderPass3.setUniform("DynamicTransforms", slice);
          renderPass3.setUniform("BlurData", buffer);
          renderPass3.draw(0, 6);
        }
      }
    }
  }

  private static void resetCount() {
    count = (count + 1) % 24;
    if (BYTE_BUFFER_ARRAY[count] == null) {
      BYTE_BUFFER_ARRAY[count] = MemoryUtil.memAlloc(256);
    }
    source = BYTE_BUFFER_ARRAY[count];
  }

  private static void resetCount(
      int intValue,
      int intValue2,
      int intValue3,
      int intValue4,
      float floatValue,
      float floatValue2) {
    resetCount();
    source.clear();
    for (int index = 0; index < 16; index++) {
      source.putFloat(0.0F);
    }
    source.putFloat(0.0F).putFloat(0.0F).putFloat(intValue).putFloat(intValue2);
    source.putFloat(intValue).putFloat(intValue2).putFloat(1.0F).putFloat(floatValue);
    source.putFloat(intValue3).putFloat(intValue4).putFloat(1.0F).putFloat(floatValue2);
    source.putFloat(0.0F).putFloat(0.0F).putFloat(0.0F).putFloat(0.0F);
    source.putFloat(0.0F).putFloat(0.0F).putFloat(0.0F).putFloat(0.0F);
    source.flip();
    ensureBuffer();
  }

  private static void resetCount(
      Matrix4f matrix4f,
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      int intValue,
      int intValue2,
      float[] floatValues) {
    resetCount();
    source.clear();
    source
        .putFloat(matrix4f.m00())
        .putFloat(matrix4f.m01())
        .putFloat(matrix4f.m02())
        .putFloat(matrix4f.m03());
    source
        .putFloat(matrix4f.m10())
        .putFloat(matrix4f.m11())
        .putFloat(matrix4f.m12())
        .putFloat(matrix4f.m13());
    source
        .putFloat(matrix4f.m20())
        .putFloat(matrix4f.m21())
        .putFloat(matrix4f.m22())
        .putFloat(matrix4f.m23());
    source
        .putFloat(matrix4f.m30())
        .putFloat(matrix4f.m31())
        .putFloat(matrix4f.m32())
        .putFloat(matrix4f.m33());
    source.putFloat(floatValue).putFloat(floatValue2).putFloat(floatValue3).putFloat(floatValue4);
    source.putFloat(intValue).putFloat(intValue2).putFloat(0.0F).putFloat(0.0F);
    source.putFloat(intValue).putFloat(intValue2).putFloat(1.0F).putFloat(0.0F);
    source
        .putFloat(floatValues[0])
        .putFloat(floatValues[1])
        .putFloat(floatValues[2])
        .putFloat(floatValues[3]);
    source.putFloat(0.0F).putFloat(0.0F).putFloat(0.0F).putFloat(0.0F);
    source.flip();
    ensureBuffer();
  }

  private static void ensureBuffer() {
    int size = source.remaining();
    if (GPU_BUFFER_ARRAY[count] == null || GPU_BUFFER_ARRAY[count].size() < size) {
      if (GPU_BUFFER_ARRAY[count] != null) {
        GPU_BUFFER_ARRAY[count].close();
      }
      int intValue = count;
      GpuBuffer[] gpuBufferArray = GPU_BUFFER_ARRAY;
      int index = count;
      GpuDevice device = RenderSystem.getDevice();
      gpuBufferArray[index] =
          device.createBuffer(() -> "water:blur_uniform_" + intValue, 136, size);
    }
    buffer = GPU_BUFFER_ARRAY[count];
  }

  public static GpuTextureView getGpuTextureView() {
    return enabled && gpuTextureViewArray[primaryCount] != null
        ? gpuTextureViewArray[primaryCount]
        : null;
  }

  public static void resetBuffer() {
    buffer = null;
    source = null;
    for (int index = 0; index < 24; index++) {
      if (GPU_BUFFER_ARRAY[index] != null) {
        GPU_BUFFER_ARRAY[index].close();
        GPU_BUFFER_ARRAY[index] = null;
      }
      if (BYTE_BUFFER_ARRAY[index] != null) {
        MemoryUtil.memFree(BYTE_BUFFER_ARRAY[index]);
        BYTE_BUFFER_ARRAY[index] = null;
      }
    }
    count = 0;
    if (bufferGpuBuffer != null) {
      bufferGpuBuffer.close();
      bufferGpuBuffer = null;
    }
    if (gpuTextureView != null) {
      gpuTextureView.close();
      gpuTextureView = null;
    }
    if (target != null) {
      target.close();
      target = null;
    }
    for (int index2 = 0; index2 < 2; index2++) {
      if (gpuTextureViewArray[index2] != null) {
        gpuTextureViewArray[index2].close();
        gpuTextureViewArray[index2] = null;
      }
      if (gpuTextureArray[index2] != null) {
        gpuTextureArray[index2].close();
        gpuTextureArray[index2] = null;
      }
    }
    width = 0;
    height = 0;
    enabled = false;
    timestamp = -1L;
  }

  static {
    Snippet[] snippetArray;
    Snippet[] snippets = snippetArray = new Snippet[1];
    snippetArray[0] = RenderPipelines.TRANSFORMS_AND_PROJECTION_SNIPPET;
    pipelineBlurPassRenderPipeline =
        RenderPipelines.register(
            RenderPipeline.builder(snippets)
                .withLocation(Identifier.of("water", "pipeline/blur_pass"))
                .withVertexShader(Identifier.of("waterclient", "blur_pass_vertex"))
                .withFragmentShader(Identifier.of("waterclient", "blur_pass_fragment"))
                .withVertexFormat(VertexFormats.EMPTY, DrawMode.TRIANGLES)
                .withUniform("BlurData", UniformType.UNIFORM_BUFFER)
                .withSampler("Sampler0")
                .withBlend(BlendFunction.TRANSLUCENT)
                .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
                .withDepthWrite(false)
                .withCull(false)
                .build());
  }
}
