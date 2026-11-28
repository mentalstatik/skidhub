package com.nexonclient.render;

import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.platform.DepthTestFunction;
import com.mojang.blaze3d.vertex.VertexFormat.DrawMode;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gl.MappableRingBuffer;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.render.BufferBuilder;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.util.Identifier;
import org.joml.Matrix4fc;

public final class FlatOverlay {
   public static final RenderPipeline BOX = RenderPipelines.register(
      RenderPipeline.builder(RenderPipelines.POSITION_COLOR_SNIPPET)
         .withLocation(Identifier.of("nexonclient", "pipeline/overlay_box"))
         .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
         .build()
   );
   public static final RenderPipeline LINES = RenderPipelines.register(
      RenderPipeline.builder(RenderPipelines.POSITION_COLOR_SNIPPET)
         .withLocation(Identifier.of("nexonclient", "pipeline/overlay_lines"))
         .withVertexFormat(VertexFormats.POSITION_COLOR_NORMAL_LINE_WIDTH, DrawMode.LINES)
         .withVertexShader("core/rendertype_lines")
         .withFragmentShader("core/rendertype_lines")
         .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
         .withoutBlend()
         .build()
   );
   private static BufferBuilder quadBuffer;
   private static BufferBuilder lineBuffer;
   private static final MappableRingBuffer[] quadVertexBuffer = new MappableRingBuffer[1];
   private static final MappableRingBuffer[] lineVertexBuffer = new MappableRingBuffer[1];
   private static boolean quadsUsed;
   private static boolean linesUsed;

   private FlatOverlay() {
   }

   public static void fillQuad(Matrix4fc matrix, double x1, double z1, double x2, double z2, float y, int color) {
      if (quadBuffer == null) {
         quadBuffer = new BufferBuilder(OverlayAllocator.ALLOCATOR, BOX.getVertexFormatMode(), BOX.getVertexFormat());
      }

      float ax = (float)x1;
      float az = (float)z1;
      float bx = (float)x2;
      float bz = (float)z2;
      quadBuffer.vertex(matrix, ax, y, az).color(color);
      quadBuffer.vertex(matrix, bx, y, az).color(color);
      quadBuffer.vertex(matrix, bx, y, bz).color(color);
      quadBuffer.vertex(matrix, ax, y, bz).color(color);
      quadsUsed = true;
   }

   public static void edge(Matrix4fc matrix, double x1, double z1, double x2, double z2, float y, int color, float width) {
      if (lineBuffer == null) {
         lineBuffer = new BufferBuilder(OverlayAllocator.ALLOCATOR, LINES.getVertexFormatMode(), LINES.getVertexFormat());
      }

      float ax = (float)x1;
      float az = (float)z1;
      float bx = (float)x2;
      float bz = (float)z2;
      float dx = bx - ax;
      float dz = bz - az;
      float lenSq = dx * dx + dz * dz;
      float nx;
      float nz;
      if (lenSq > 1.0E-9F) {
         float inv = 1.0F / (float)Math.sqrt(lenSq);
         nx = dx * inv;
         nz = dz * inv;
      } else {
         nx = 0.0F;
         nz = 1.0F;
      }

      lineBuffer.vertex(matrix, ax, y, az).color(color).normal(nx, 0.0F, nz).lineWidth(width);
      lineBuffer.vertex(matrix, bx, y, bz).color(color).normal(nx, 0.0F, nz).lineWidth(width);
      linesUsed = true;
   }

   public static void flush(MinecraftClient client) {
      if (quadsUsed) {
         OverlayDrawHelper.draw(client, BOX, quadBuffer, quadVertexBuffer);
      }

      quadBuffer = null;
      if (linesUsed) {
         OverlayDrawHelper.draw(client, LINES, lineBuffer, lineVertexBuffer);
      }

      lineBuffer = null;
      quadsUsed = false;
      linesUsed = false;
   }
}
