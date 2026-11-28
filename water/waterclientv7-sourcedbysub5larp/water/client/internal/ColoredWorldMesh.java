package water.client.internal;

import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderPipeline.Snippet;
import com.mojang.blaze3d.platform.DepthTestFunction;
import com.mojang.blaze3d.systems.GpuDevice;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.VertexFormat.DrawMode;
import java.awt.Color;
import java.util.OptionalDouble;
import java.util.OptionalInt;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gl.Framebuffer;
import net.minecraft.client.gl.UniformType;
import net.minecraft.client.render.BufferBuilder;
import net.minecraft.client.render.BuiltBuffer;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.client.util.BufferAllocator;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.Identifier;
import org.joml.Matrix4f;
import org.lwjgl.system.MemoryStack;

public final class ColoredWorldMesh implements AutoCloseable {
  private static final RenderPipeline[] RENDER_PIPELINE_ARRAY;
  private final BufferAllocator allocator = new BufferAllocator(1048576);
  private final boolean enabled;
  private BufferBuilder bufferBuilder;
  private Matrix4f matrix4F;

  public static boolean matchesRenderPipeline(RenderPipeline renderPipeline) {
    Immediate2D.ensureInitialized();
    return renderPipeline == RENDER_PIPELINE_ARRAY[1] || renderPipeline == RENDER_PIPELINE_ARRAY[3];
  }

  public ColoredWorldMesh(boolean enabled2) {
    this.enabled = enabled2;
  }

  public void begin(MatrixStack matrixStack) {
    this.matrix4F = new Matrix4f(WorldToScreen.mat).mul(matrixStack.peek().getPositionMatrix());
    this.bufferBuilder =
        new BufferBuilder(
            this.allocator,
            this.enabled ? DrawMode.DEBUG_LINES : DrawMode.TRIANGLES,
            VertexFormats.POSITION_COLOR);
  }

  public void vertex(double x, double doubleValue, double z, Color color) {
    this.bufferBuilder.vertex((float) x, (float) doubleValue, (float) z).color(color.getRGB());
  }

  public void box(
      double doubleValue,
      double doubleValue2,
      double doubleValue3,
      double doubleValue4,
      double doubleValue5,
      double doubleValue6,
      Color color) {
    Immediate2D.ensureInitialized();
    double[][] doubleValuesArray =
        new double[][] {
          {doubleValue, doubleValue2, doubleValue3},
          {doubleValue4, doubleValue2, doubleValue3},
          {doubleValue4, doubleValue2, doubleValue6},
          {doubleValue, doubleValue2, doubleValue6},
          {doubleValue, doubleValue5, doubleValue3},
          {doubleValue4, doubleValue5, doubleValue3},
          {doubleValue4, doubleValue5, doubleValue6},
          {doubleValue, doubleValue5, doubleValue6}
        };
    for (int index : this.enabled ? BoxIndices.COUNT_ARRAY : BoxIndices.COUNT_ARRAYCountArray) {
      double[] doubleValues = doubleValuesArray[index];
      this.vertex(doubleValues[0], doubleValues[1], doubleValues[2], color);
    }
  }

  public void flush(boolean flag) {
    Immediate2D.ensureInitialized();
    try (BuiltBuffer builtBuffer = this.bufferBuilder.endNullable()) {
      if (builtBuffer == null) {
        return;
      }
      GpuDevice device = RenderSystem.getDevice();
      Framebuffer framebuffer = MinecraftClient.getInstance().getFramebuffer();
      try (MemoryStack memoryStack = MemoryStack.stackPush();
          GpuBuffer buffer =
              device.createBuffer(
                  () -> "World mesh transform", 128, this.matrix4F.get(0, memoryStack.malloc(64)));
          GpuBuffer buffer2 =
              device.createBuffer(() -> "World colored mesh", 32, builtBuffer.getBuffer());
          RenderPass renderPass =
              device
                  .createCommandEncoder()
                  .createRenderPass(
                      () -> "Water colored geometry",
                      framebuffer.getColorAttachmentView(),
                      OptionalInt.empty(),
                      flag ? framebuffer.getDepthAttachmentView() : null,
                      OptionalDouble.empty()); ) {
        renderPass.setPipeline(RENDER_PIPELINE_ARRAY[(flag ? 2 : 0) + (this.enabled ? 1 : 0)]);
        renderPass.setUniform("TracerMatrices", buffer);
        renderPass.setVertexBuffer(0, buffer2);
        renderPass.draw(0, builtBuffer.getDrawParameters().vertexCount());
      }
    }
  }

  @Override
  public void close() {
    this.allocator.close();
  }

  static {
    RenderPipeline[] renderPipelineArray;
    RENDER_PIPELINE_ARRAY = renderPipelineArray = new RenderPipeline[4];
    int index = 0;
    RenderPipeline[] renderPipelineArray2 = renderPipelineArray;
    int index2 = 0;
    Snippet[] snippets = new Snippet[0];
    while (true) {
      renderPipelineArray2[index2] =
          RenderPipeline.builder(snippets)
              .withLocation(Identifier.of("water", "colored_mesh_" + index))
              .withVertexShader(Identifier.of("waterclient", "storage_tracer_overlay"))
              .withFragmentShader(Identifier.of("waterclient", "storage_tracer_overlay"))
              .withUniform("TracerMatrices", UniformType.UNIFORM_BUFFER)
              .withVertexFormat(
                  VertexFormats.POSITION_COLOR,
                  (index & 1) == 0 ? DrawMode.TRIANGLES : DrawMode.DEBUG_LINES)
              .withBlend(BlendFunction.TRANSLUCENT)
              .withCull(false)
              .withDepthWrite(false)
              .withDepthTestFunction(
                  (index & 2) == 0
                      ? DepthTestFunction.NO_DEPTH_TEST
                      : DepthTestFunction.LEQUAL_DEPTH_TEST)
              .build();
      if (++index >= 4) {
        break;
      }
      renderPipelineArray2 = RENDER_PIPELINE_ARRAY;
      index2 = index;
      snippets = new Snippet[0];
    }
  }
}
