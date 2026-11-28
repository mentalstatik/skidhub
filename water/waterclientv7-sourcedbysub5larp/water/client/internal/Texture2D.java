package water.client.internal;

import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.platform.DepthTestFunction;
import com.mojang.blaze3d.systems.CommandEncoder;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.textures.GpuTextureView;
import com.mojang.blaze3d.vertex.VertexFormat;
import com.mojang.blaze3d.vertex.VertexFormat.DrawMode;
import java.nio.ByteBuffer;
import java.util.OptionalDouble;
import java.util.OptionalInt;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gl.Framebuffer;
import net.minecraft.client.gl.GpuSampler;
import net.minecraft.client.gl.UniformType;
import net.minecraft.util.Identifier;
import org.joml.Matrix4f;
import org.lwjgl.system.MemoryUtil;

public class Texture2D {
  private static RenderPipeline textureRenderPipeline;
  private static GpuBuffer buffer;
  private static final long h = 128L;

  public static void init() {
    if (textureRenderPipeline == null) {
      try {
        textureRenderPipeline =
            RenderPipeline.builder()
                .withLocation(Identifier.of("water", "texture"))
                .withVertexShader(Identifier.of("waterclient", "texture_vertex"))
                .withFragmentShader(Identifier.of("waterclient", "texture_fragment"))
                .withVertexFormat(VertexFormat.builder().build(), DrawMode.TRIANGLES)
                .withUniform("Uniforms", UniformType.UNIFORM_BUFFER)
                .withSampler("Sampler0")
                .withBlend(BlendFunction.TRANSLUCENT)
                .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
                .withCull(false)
                .build();
        buffer = RenderSystem.getDevice().createBuffer(() -> "Texture2D Uniforms", 136, h);
      } catch (Exception failure) {
        System.err.println("[Texture2D] Failed to init: " + failure.getMessage());
        failure.printStackTrace();
      }
    }
  }

  public static void draw(
      Matrix4f matrix4f,
      float floatValue,
      float floatValue2,
      float floatValue3,
      GpuTextureView gpuTextureView,
      int intValue,
      float floatValue4) {
    if (textureRenderPipeline == null) {
      init();
    }
    if (textureRenderPipeline != null && buffer != null && gpuTextureView != null) {
      float floatValue5 = (intValue >> 16 & 0xFF) / 255.0F;
      float floatValue6 = (intValue >> 8 & 0xFF) / 255.0F;
      float floatValue7 = (intValue & 0xFF) / 255.0F;
      float floatValue8 = (intValue >> 24 & 0xFF) / 255.0F;
      ByteBuffer source = MemoryUtil.memAlloc(128);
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
      source.position(64);
      source.putFloat(floatValue).putFloat(floatValue2).putFloat(floatValue3).putFloat(floatValue3);
      source
          .putFloat(floatValue5)
          .putFloat(floatValue6)
          .putFloat(floatValue7)
          .putFloat(floatValue8);
      source.putFloat(floatValue4).putFloat(0.0F).putFloat(0.0F).putFloat(0.0F);
      source.putFloat(0.0F).putFloat(0.0F).putFloat(0.0F).putFloat(0.0F);
      source.flip();
      CommandEncoder commandEncoder = RenderSystem.getDevice().createCommandEncoder();
      commandEncoder.writeToBuffer(buffer.slice(), source);
      MemoryUtil.memFree(source);
      GpuSampler sampler = RenderSystem.getSamplerCache().get(FilterMode.LINEAR);
      Framebuffer framebuffer = MinecraftClient.getInstance().getFramebuffer();
      try (RenderPass renderPass =
          commandEncoder.createRenderPass(
              () -> "Texture2D",
              framebuffer.getColorAttachmentView(),
              OptionalInt.empty(),
              framebuffer.getDepthAttachmentView(),
              OptionalDouble.of(1.0))) {
        Immediate2D.enableScissor(renderPass);
        renderPass.setPipeline(textureRenderPipeline);
        renderPass.setUniform("Uniforms", buffer);
        renderPass.bindTexture("Sampler0", gpuTextureView, sampler);
        renderPass.draw(0, 6);
      }
    }
  }

  public static void drawWH(
      Matrix4f matrix4f,
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      GpuTextureView gpuTextureView,
      int intValue) {
    if (textureRenderPipeline == null) {
      init();
    }
    if (textureRenderPipeline != null && buffer != null && gpuTextureView != null) {
      float floatValue5 = (intValue >> 16 & 0xFF) / 255.0F;
      float floatValue6 = (intValue >> 8 & 0xFF) / 255.0F;
      float floatValue7 = (intValue & 0xFF) / 255.0F;
      float floatValue8 = (intValue >> 24 & 0xFF) / 255.0F;
      ByteBuffer source = MemoryUtil.memAlloc(128);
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
      source.position(64);
      source.putFloat(floatValue).putFloat(floatValue2).putFloat(floatValue3).putFloat(floatValue4);
      source
          .putFloat(floatValue5)
          .putFloat(floatValue6)
          .putFloat(floatValue7)
          .putFloat(floatValue8);
      source.putFloat(0.0F).putFloat(0.0F).putFloat(0.0F).putFloat(0.0F);
      source.putFloat(0.0F).putFloat(0.0F).putFloat(0.0F).putFloat(0.0F);
      source.flip();
      CommandEncoder commandEncoder = RenderSystem.getDevice().createCommandEncoder();
      commandEncoder.writeToBuffer(buffer.slice(), source);
      MemoryUtil.memFree(source);
      GpuSampler sampler = RenderSystem.getSamplerCache().get(FilterMode.LINEAR);
      Framebuffer framebuffer = MinecraftClient.getInstance().getFramebuffer();
      try (RenderPass renderPass =
          commandEncoder.createRenderPass(
              () -> "AwtFont",
              framebuffer.getColorAttachmentView(),
              OptionalInt.empty(),
              framebuffer.getDepthAttachmentView(),
              OptionalDouble.of(1.0))) {
        Immediate2D.enableScissor(renderPass);
        renderPass.setPipeline(textureRenderPipeline);
        renderPass.setUniform("Uniforms", buffer);
        renderPass.bindTexture("Sampler0", gpuTextureView, sampler);
        renderPass.draw(0, 6);
      }
    }
  }

  public static void resetBuffer() {
    if (buffer != null) {
      buffer.close();
      buffer = null;
    }
    textureRenderPipeline = null;
  }
}
