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

public class ArcOutline2D {
  private static RenderPipeline arcOutlineRenderPipeline;
  private static GpuBuffer buffer;
  private static final long h = 160L;

  public static void init() {
    Arc2D.ensureInitialized();
    if (arcOutlineRenderPipeline == null) {
      try {
        arcOutlineRenderPipeline =
            RenderPipeline.builder()
                .withLocation(Identifier.of("water", "arc_outline"))
                .withVertexShader(Identifier.of("waterclient", "arc_outline_vertex"))
                .withFragmentShader(Identifier.of("waterclient", "arc_outline_fragment"))
                .withVertexFormat(VertexFormat.builder().build(), DrawMode.TRIANGLES)
                .withUniform("Uniforms", UniformType.UNIFORM_BUFFER)
                .withBlend(BlendFunction.TRANSLUCENT)
                .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
                .withCull(false)
                .build();
        buffer = RenderSystem.getDevice().createBuffer(() -> "ArcOutline2D Uniforms", 136, h);
      } catch (Exception failure) {
        System.err.println("[ArcOutline2D] Failed to init: " + failure.getMessage());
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
      int intValue,
      int intValue2) {
    Arc2D.ensureInitialized();
    if (arcOutlineRenderPipeline == null) {
      init();
    }
    if (arcOutlineRenderPipeline != null && buffer != null) {
      float floatValue8 = (intValue >> 16 & 0xFF) / 255.0F;
      float floatValue9 = (intValue >> 8 & 0xFF) / 255.0F;
      float floatValue10 = (intValue & 0xFF) / 255.0F;
      float floatValue11 = (intValue >> 24 & 0xFF) / 255.0F;
      float floatValue12 = (intValue2 >> 16 & 0xFF) / 255.0F;
      float floatValue13 = (intValue2 >> 8 & 0xFF) / 255.0F;
      float floatValue14 = (intValue2 & 0xFF) / 255.0F;
      float floatValue15 = (intValue2 >> 24 & 0xFF) / 255.0F;
      ByteBuffer source = MemoryUtil.memAlloc(160);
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
          .putFloat(floatValue3)
          .putFloat(floatValue4)
          .putFloat(floatValue5)
          .putFloat(floatValue6);
      source.putFloat(0.0F).putFloat(floatValue7).putFloat(0.0F).putFloat(0.0F);
      source
          .putFloat(floatValue8)
          .putFloat(floatValue9)
          .putFloat(floatValue10)
          .putFloat(floatValue11);
      source
          .putFloat(floatValue12)
          .putFloat(floatValue13)
          .putFloat(floatValue14)
          .putFloat(floatValue15);
      source.flip();
      CommandEncoder commandEncoder = RenderSystem.getDevice().createCommandEncoder();
      commandEncoder.writeToBuffer(buffer.slice(), source);
      MemoryUtil.memFree(source);
      Framebuffer framebuffer = MinecraftClient.getInstance().getFramebuffer();
      try (RenderPass renderPass =
          commandEncoder.createRenderPass(
              () -> "ArcOutline2D",
              framebuffer.getColorAttachmentView(),
              OptionalInt.empty(),
              framebuffer.getDepthAttachmentView(),
              OptionalDouble.of(1.0))) {
        Immediate2D.enableScissor(renderPass);
        renderPass.setPipeline(arcOutlineRenderPipeline);
        renderPass.setUniform("Uniforms", buffer);
        renderPass.draw(0, 6);
      }
    }
  }

  public static void resetBuffer() {
    Arc2D.ensureInitialized();
    if (buffer != null) {
      buffer.close();
      buffer = null;
    }
    arcOutlineRenderPipeline = null;
  }
}
