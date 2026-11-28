package water.client.internal;

import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.systems.GpuDevice;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.VertexFormat.DrawMode;
import net.minecraft.client.render.BufferBuilder;
import net.minecraft.client.render.BuiltBuffer;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.client.util.BufferAllocator;

public final class FullscreenQuad {
  private static final int COUNT = 6 * VertexFormats.POSITION.getVertexSize();
  private static GpuBuffer gpuBuffer;
  private static final String elementCodec = "waterclient:fullscreen_quad";

  private FullscreenQuad() {}

  public static void resetGpuBuffer() {
    GuiSamplers.ensureInitialized();
    if (gpuBuffer != null) {
      gpuBuffer.close();
      Object value = null;
      gpuBuffer = (GpuBuffer) value;
    }
  }

  public static GpuBuffer getOrCreate() {
    GuiSamplers.ensureInitialized();
    GpuDevice gpuDevice = RenderSystem.tryGetDevice();
    if (gpuDevice == null) {
      return null;
    }
    if (gpuBuffer != null && !gpuBuffer.isClosed()) {
      return gpuBuffer;
    }
    try (BufferAllocator bufferAllocator = new BufferAllocator(COUNT)) {
      BufferAllocator allocator = bufferAllocator;
      BuiltBuffer builtBuffer = end(allocator);
      GpuBuffer gpuBuffer2;
      try {
        GpuBuffer gpuBuffer3;
        GpuBuffer gpuBuffer4 =
            gpuBuffer3 = gpuDevice.createBuffer(() -> elementCodec, 32, builtBuffer.getBuffer());
        gpuBuffer = gpuBuffer3;
        gpuBuffer2 = gpuBuffer4;
        if (builtBuffer == null) {
          return gpuBuffer2;
        }
      } catch (Throwable failure) {
        if (builtBuffer != null) {
          try {
            builtBuffer.close();
          } catch (Throwable failure2) {
            failure.addSuppressed(failure2);
          }
        }
        throw failure;
      }
      builtBuffer.close();
      return gpuBuffer2;
    }
  }

  private static BuiltBuffer end(BufferAllocator allocator) {
    BufferBuilder bufferBuilder =
        new BufferBuilder(allocator, DrawMode.TRIANGLES, VertexFormats.POSITION);
    bufferBuilder.vertex(-1.0F, -1.0F, 0.0F);
    bufferBuilder.vertex(1.0F, -1.0F, 0.0F);
    bufferBuilder.vertex(1.0F, 1.0F, 0.0F);
    bufferBuilder.vertex(-1.0F, -1.0F, 0.0F);
    bufferBuilder.vertex(1.0F, 1.0F, 0.0F);
    bufferBuilder.vertex(-1.0F, 1.0F, 0.0F);
    return bufferBuilder.end();
  }
}
