package water.client.internal;

import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.platform.DepthTestFunction;
import com.mojang.blaze3d.systems.CommandEncoder;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.vertex.VertexFormat.DrawMode;
import java.awt.Color;
import java.nio.ByteBuffer;
import java.util.List;
import java.util.OptionalInt;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gl.Framebuffer;
import net.minecraft.client.gl.SimpleFramebuffer;
import net.minecraft.client.gl.UniformType;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.util.Identifier;
import org.joml.Matrix4f;
import org.lwjgl.system.MemoryStack;

public final class ChunkGlassRenderer {
  private static RenderPipeline chunkGlassRenderPipeline;
  private static GpuBuffer buffer;
  private static SimpleFramebuffer simpleFramebuffer;
  private static final long h = 112L;

  public static void draw(Matrix4f matrix4f, List<ChunkGlassRenderer.GlassPlane> list) {
    if (!list.isEmpty()) {
      Framebuffer framebuffer = MinecraftClient.getInstance().getFramebuffer();
      if (framebuffer != null && framebuffer.getColorAttachment() != null) {
        if (chunkGlassRenderPipeline == null) {
          chunkGlassRenderPipeline =
              RenderPipeline.builder()
                  .withLocation(Identifier.of("water", "chunk_glass"))
                  .withVertexShader(Identifier.of("waterclient", "chunk_glass"))
                  .withFragmentShader(Identifier.of("waterclient", "chunk_glass"))
                  .withVertexFormat(VertexFormats.EMPTY, DrawMode.TRIANGLES)
                  .withUniform("Glass", UniformType.UNIFORM_BUFFER)
                  .withSampler("Scene")
                  .withBlend(BlendFunction.TRANSLUCENT)
                  .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
                  .withDepthWrite(false)
                  .withCull(false)
                  .build();
          buffer = RenderSystem.getDevice().createBuffer(() -> "Chunk glass uniforms", 136, h);
        }
        if (simpleFramebuffer == null
            || simpleFramebuffer.textureWidth != framebuffer.textureWidth
            || simpleFramebuffer.textureHeight != framebuffer.textureHeight) {
          if (simpleFramebuffer != null) {
            simpleFramebuffer.delete();
          }
          simpleFramebuffer =
              new SimpleFramebuffer(
                  "Water chunk glass scene",
                  framebuffer.textureWidth,
                  framebuffer.textureHeight,
                  false);
        }
        CommandEncoder commandEncoder = RenderSystem.getDevice().createCommandEncoder();
        commandEncoder.copyTextureToTexture(
            framebuffer.getColorAttachment(),
            simpleFramebuffer.getColorAttachment(),
            0,
            0,
            0,
            0,
            0,
            framebuffer.textureWidth,
            framebuffer.textureHeight);
        for (ChunkGlassRenderer.GlassPlane glassPlane : list) {
          try (MemoryStack memoryStack = MemoryStack.stackPush()) {
            ByteBuffer buffer2 = memoryStack.calloc(112);
            matrix4f.get(0, buffer2);
            buffer2
                .putFloat(64, (float) glassPlane.x1)
                .putFloat(68, (float) glassPlane.z1)
                .putFloat(72, (float) glassPlane.x2)
                .putFloat(76, (float) glassPlane.z2);
            buffer2
                .putFloat(80, glassPlane.tint.getRed() / 255.0F)
                .putFloat(84, glassPlane.tint.getGreen() / 255.0F)
                .putFloat(88, glassPlane.tint.getBlue() / 255.0F)
                .putFloat(92, glassPlane.tint.getAlpha() / 255.0F);
            buffer2
                .putFloat(96, (float) glassPlane.y)
                .putFloat(100, glassPlane.intensity)
                .putFloat(104, framebuffer.textureWidth)
                .putFloat(108, framebuffer.textureHeight);
            commandEncoder.writeToBuffer(buffer.slice(), buffer2);
          }
          try (RenderPass renderPass =
              commandEncoder.createRenderPass(
                  () -> "Water refractive chunk glass",
                  framebuffer.getColorAttachmentView(),
                  OptionalInt.empty())) {
            renderPass.setPipeline(chunkGlassRenderPipeline);
            renderPass.setUniform("Glass", buffer);
            renderPass.bindTexture(
                "Scene",
                simpleFramebuffer.getColorAttachmentView(),
                RenderSystem.getSamplerCache().get(FilterMode.LINEAR));
            renderPass.draw(0, 6);
          }
        }
      }
    }
  }

  public record GlassPlane(
      double x1, double y, double z1, double x2, double z2, Color tint, float intensity) {}
}
