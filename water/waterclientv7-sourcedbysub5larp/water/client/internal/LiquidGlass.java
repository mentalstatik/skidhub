package water.client.internal;

import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.platform.DepthTestFunction;
import com.mojang.blaze3d.systems.CommandEncoder;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.FilterMode;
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

public class LiquidGlass {
  private static RenderPipeline liquidglassRenderPipeline;
  private static GpuBuffer buffer;
  private static final long h = 176L;

  public static void init() {
    if (liquidglassRenderPipeline == null) {
      try {
        liquidglassRenderPipeline =
            RenderPipeline.builder()
                .withLocation(Identifier.of("water", "liquidglass"))
                .withVertexShader(Identifier.of("waterclient", "liquidglass_vertex"))
                .withFragmentShader(Identifier.of("waterclient", "liquidglass_fragment"))
                .withVertexFormat(VertexFormat.builder().build(), DrawMode.TRIANGLES)
                .withUniform("Uniforms", UniformType.UNIFORM_BUFFER)
                .withSampler("Sampler0")
                .withBlend(BlendFunction.TRANSLUCENT)
                .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
                .withCull(false)
                .build();
        buffer = RenderSystem.getDevice().createBuffer(() -> "LiquidGlass Uniforms", 136, h);
      } catch (Exception failure) {
        System.err.println("[LiquidGlass] Failed to init: " + failure.getMessage());
        failure.printStackTrace();
      }
    }
  }

  public static void draw(
      Matrix4f matrix4f,
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      float[] floatValues,
      float floatValue5,
      float floatValue6,
      int intValue,
      float floatValue7,
      float floatValue8) {
    if (liquidglassRenderPipeline == null) {
      init();
    }
    if (liquidglassRenderPipeline != null && buffer != null) {
      MinecraftClient instance = MinecraftClient.getInstance();
      Framebuffer framebuffer = instance.getFramebuffer();
      if (framebuffer != null && framebuffer.getColorAttachmentView() != null) {
        float floatValue9 = (intValue >> 16 & 0xFF) / 255.0F;
        float floatValue10 = (intValue >> 8 & 0xFF) / 255.0F;
        float floatValue11 = (intValue & 0xFF) / 255.0F;
        float floatValue12 = (intValue >> 24 & 0xFF) / 255.0F;
        float floatValue13 = floatValues.length > 0 ? floatValues[0] : 0.0F;
        float floatValue14 = floatValues.length > 1 ? floatValues[1] : floatValue13;
        float floatValue15 = floatValues.length > 2 ? floatValues[2] : floatValue13;
        float floatValue16 = floatValues.length > 3 ? floatValues[3] : floatValue13;
        int textureWidth = framebuffer.textureWidth;
        int textureHeight = framebuffer.textureHeight;
        ByteBuffer source = MemoryUtil.memAlloc(176);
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
        source
            .putFloat(floatValue)
            .putFloat(floatValue2)
            .putFloat(floatValue3)
            .putFloat(floatValue4);
        source.putFloat(textureWidth).putFloat(textureHeight);
        source.position(96);
        source
            .putFloat(floatValue13)
            .putFloat(floatValue14)
            .putFloat(floatValue15)
            .putFloat(floatValue16);
        source.position(112);
        source.putFloat(floatValue8);
        source.putFloat(2.0F);
        source.putFloat(floatValue5);
        source.putFloat(floatValue6);
        source.position(128);
        source
            .putFloat(floatValue9)
            .putFloat(floatValue10)
            .putFloat(floatValue11)
            .putFloat(floatValue12);
        source.position(144);
        source.putFloat(1.0F);
        source.putInt(1);
        source.putFloat(0.0F);
        source.putFloat(floatValue7);
        source.putFloat(0.0F);
        source.putFloat(0.0F);
        source.flip();
        CommandEncoder commandEncoder = RenderSystem.getDevice().createCommandEncoder();
        commandEncoder.writeToBuffer(buffer.slice(), source);
        MemoryUtil.memFree(source);
        GpuSampler sampler = RenderSystem.getSamplerCache().get(FilterMode.LINEAR);
        try (RenderPass renderPass =
            commandEncoder.createRenderPass(
                () -> "LiquidGlass",
                framebuffer.getColorAttachmentView(),
                OptionalInt.empty(),
                framebuffer.getDepthAttachmentView(),
                OptionalDouble.of(1.0))) {
          Immediate2D.enableScissor(renderPass);
          renderPass.setPipeline(liquidglassRenderPipeline);
          renderPass.setUniform("Uniforms", buffer);
          renderPass.bindTexture("Sampler0", framebuffer.getColorAttachmentView(), sampler);
          renderPass.draw(0, 6);
        }
      }
    }
  }

  public static void resetBuffer() {
    if (buffer != null) {
      buffer.close();
      buffer = null;
    }
    liquidglassRenderPipeline = null;
  }
}
