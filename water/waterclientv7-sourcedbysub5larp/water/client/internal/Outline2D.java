package water.client.internal;

import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.platform.DepthTestFunction;
import com.mojang.blaze3d.systems.CommandEncoder;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.VertexFormat;
import com.mojang.blaze3d.vertex.VertexFormat.DrawMode;
import java.nio.ByteBuffer;
import java.util.OptionalDouble;
import java.util.OptionalInt;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gl.Framebuffer;
import net.minecraft.client.gl.UniformType;
import net.minecraft.util.Identifier;
import org.joml.Matrix4f;
import org.lwjgl.system.MemoryUtil;

public class Outline2D {
  private static RenderPipeline outlineRenderPipeline;
  private static GpuBuffer buffer;
  private static final long h = 256L;

  public static void init() {
    if (outlineRenderPipeline == null) {
      try {
        outlineRenderPipeline =
            RenderPipeline.builder()
                .withLocation(Identifier.of("water", "outline"))
                .withVertexShader(Identifier.of("waterclient", "outline_vertex"))
                .withFragmentShader(Identifier.of("waterclient", "outline_fragment"))
                .withVertexFormat(VertexFormat.builder().build(), DrawMode.TRIANGLES)
                .withUniform("Uniforms", UniformType.UNIFORM_BUFFER)
                .withBlend(BlendFunction.TRANSLUCENT)
                .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
                .withCull(false)
                .build();
        buffer = RenderSystem.getDevice().createBuffer(() -> "Outline2D Uniforms", 136, h);
      } catch (Exception failure) {
        System.err.println("[Outline2D] Failed to init: " + failure.getMessage());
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
      float floatValue5,
      float floatValue6,
      float floatValue7,
      float floatValue8,
      float floatValue9,
      int... intValues) {
    if (outlineRenderPipeline == null) {
      init();
    }
    if (outlineRenderPipeline != null && buffer != null) {
      int[] intValues2 = computeCountArray(intValues);
      ByteBuffer source = MemoryUtil.memAlloc(256);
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
          .putFloat(floatValue6)
          .putFloat(floatValue7)
          .putFloat(floatValue5)
          .putFloat(floatValue8);
      source.position(96);
      source.putFloat(floatValue9).putFloat(0.0F).putFloat(0.0F).putFloat(0.0F);
      source.position(112);
      for (int index = 0; index < 9; index++) {
        int intValue = intValues2[index];
        source.putFloat((intValue >> 16 & 0xFF) / 255.0F);
        source.putFloat((intValue >> 8 & 0xFF) / 255.0F);
        source.putFloat((intValue & 0xFF) / 255.0F);
        source.putFloat((intValue >> 24 & 0xFF) / 255.0F);
      }
      source.flip();
      CommandEncoder commandEncoder = RenderSystem.getDevice().createCommandEncoder();
      commandEncoder.writeToBuffer(buffer.slice(), source);
      MemoryUtil.memFree(source);
      Framebuffer framebuffer = MinecraftClient.getInstance().getFramebuffer();
      try (RenderPass renderPass =
          commandEncoder.createRenderPass(
              () -> "Outline2D",
              framebuffer.getColorAttachmentView(),
              OptionalInt.empty(),
              framebuffer.getDepthAttachmentView(),
              OptionalDouble.of(1.0))) {
        Immediate2D.enableScissor(renderPass);
        renderPass.setPipeline(outlineRenderPipeline);
        renderPass.setUniform("Uniforms", buffer);
        renderPass.draw(0, 6);
      }
    }
  }

  private static int[] computeCountArray(int[] intValues) {
    if (intValues.length == 1) {
      int intValue = intValues[0];
      return new int[] {
        intValue, intValue, intValue, intValue, intValue, intValue, intValue, intValue, intValue
      };
    }
    if (intValues.length >= 9) {
      return intValues;
    }
    int[] intValues2 = new int[9];
    for (int index = 0; index < 9; index++) {
      intValues2[index] =
          index < intValues.length ? intValues[index] : intValues[intValues.length - 1];
    }
    return intValues2;
  }

  public static void resetBuffer() {
    if (buffer != null) {
      buffer.close();
      buffer = null;
    }
    outlineRenderPipeline = null;
  }
}
