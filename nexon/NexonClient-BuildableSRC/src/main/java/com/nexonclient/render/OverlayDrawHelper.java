package com.nexonclient.render;

import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.buffers.GpuBufferSlice;
import com.mojang.blaze3d.buffers.GpuBuffer.MappedView;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.systems.CommandEncoder;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.systems.RenderSystem.ShapeIndexBuffer;
import com.mojang.blaze3d.vertex.VertexFormat.DrawMode;
import com.mojang.blaze3d.vertex.VertexFormat.IndexType;
import java.util.OptionalDouble;
import java.util.OptionalInt;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gl.MappableRingBuffer;
import net.minecraft.client.render.BufferBuilder;
import net.minecraft.client.render.BuiltBuffer;
import net.minecraft.client.render.BuiltBuffer.DrawParameters;
import org.joml.Matrix4f;
import org.joml.Vector3f;
import org.joml.Vector4f;

public final class OverlayDrawHelper {
   private static final Vector4f COLOR_MODULATOR = new Vector4f(1.0F, 1.0F, 1.0F, 1.0F);
   private static final Vector3f MODEL_OFFSET = new Vector3f();
   private static final Matrix4f TEXTURE_MATRIX = new Matrix4f();

   private OverlayDrawHelper() {
   }

   public static void draw(MinecraftClient client, RenderPipeline pipeline, BufferBuilder buf, MappableRingBuffer[] vb) {
      BuiltBuffer builtBuffer = buf.endNullable();
      if (builtBuffer != null) {
         DrawParameters drawParameters = builtBuffer.getDrawParameters();
         GpuBuffer vertices = upload(builtBuffer, vb);
         GpuBuffer indices;
         IndexType indexType;
         if (pipeline.getVertexFormatMode() == DrawMode.QUADS) {
            builtBuffer.sortQuads(OverlayAllocator.ALLOCATOR, RenderSystem.getProjectionType().getVertexSorter());
            indices = pipeline.getVertexFormat().uploadImmediateIndexBuffer(builtBuffer.getSortedBuffer());
            indexType = builtBuffer.getDrawParameters().indexType();
         } else {
            ShapeIndexBuffer shapeIndexBuffer = RenderSystem.getSequentialBuffer(pipeline.getVertexFormatMode());
            indices = shapeIndexBuffer.getIndexBuffer(drawParameters.indexCount());
            indexType = shapeIndexBuffer.getIndexType();
         }

         GpuBufferSlice dynamicTransforms = RenderSystem.getDynamicUniforms().write(new Matrix4f(), COLOR_MODULATOR, MODEL_OFFSET, TEXTURE_MATRIX);

         try (RenderPass renderPass = RenderSystem.getDevice()
               .createCommandEncoder()
               .createRenderPass(
                  () -> "nexonclient overlay",
                  client.getFramebuffer().getColorAttachmentView(),
                  OptionalInt.empty(),
                  client.getFramebuffer().getDepthAttachmentView(),
                  OptionalDouble.empty()
               )) {
            renderPass.setPipeline(pipeline);
            RenderSystem.bindDefaultUniforms(renderPass);
            renderPass.setUniform("DynamicTransforms", dynamicTransforms);
            renderPass.setVertexBuffer(0, vertices);
            renderPass.setIndexBuffer(indices, indexType);
            renderPass.drawIndexed(0, 0, drawParameters.indexCount(), 1);
         }

         builtBuffer.close();
         vb[0].rotate();
      }
   }

   private static GpuBuffer upload(BuiltBuffer builtBuffer, MappableRingBuffer[] vb) {
      int required = builtBuffer.getBuffer().remaining();
      MappableRingBuffer ring = vb[0];
      if (ring == null || ring.size() <= required) {
         if (ring != null) {
            ring.close();
         }

         ring = new MappableRingBuffer(() -> "nexonclient overlay", 34, bufferSizeFor(required));
         vb[0] = ring;
         System.out.println("[Nexon Client] OverlayDrawHelper ring sized to " + ring.getBlocking().size() + " bytes (required " + required + ")");
      }

      GpuBuffer block = ring.getBlocking();
      if (block.size() < required) {
         long oldSize = block.size();
         ring.close();
         ring = new MappableRingBuffer(() -> "nexonclient overlay", 34, bufferSizeFor(required));
         vb[0] = ring;
         block = ring.getBlocking();
         System.out.println("[Nexon Client] OverlayDrawHelper forced resize: " + oldSize + " -> " + block.size() + " bytes (required " + required + ")");
      }

      CommandEncoder commandEncoder = RenderSystem.getDevice().createCommandEncoder();

      try (MappedView mappedView = commandEncoder.mapBuffer(block.slice(0L, required), false, true)) {
         mappedView.data().put(builtBuffer.getBuffer());
      }

      return block;
   }

   private static int bufferSizeFor(int required) {
      int size = 4096;

      while (size < required + 1024) {
         size <<= 1;
      }

      return size;
   }
}
