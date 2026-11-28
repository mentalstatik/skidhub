package water.client.internal;

import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderPipeline.Builder;
import com.mojang.blaze3d.platform.DepthTestFunction;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.VertexFormat.DrawMode;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.gl.UniformType;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.util.Identifier;
import org.joml.Matrix3x2f;
import org.lwjgl.system.MemoryStack;
import water.client.mixin.DrawContextMixin;

public final class LineRenderer implements AutoCloseable {
  private static volatile LineRenderer INSTANCE;
  public static final RenderPipeline pipeline;
  private final List<LineCommand> lineCommands = new ArrayList<>(128);
  private DrawContext drawContext;
  private GpuBuffer gpuBuffer;
  private boolean enabled;

  private LineRenderer() {
    this.enabled = true;
  }

  public void flush() {
    Object value = null;
    this.drawContext = (DrawContext) value;
  }

  public static LineRenderer getLineRenderer() {
    LineRenderer lineRenderer = INSTANCE;
    if (lineRenderer != null) {
      return lineRenderer;
    }
    synchronized (LineRenderer.class) {
      lineRenderer = INSTANCE;
      if (lineRenderer != null) {
        return lineRenderer;
      }
      INSTANCE = (lineRenderer = new LineRenderer());
      return lineRenderer;
    }
  }

  @Override
  public void close() {
    this.lineCommands.clear();
    Object value = null;
    this.drawContext = (DrawContext) value;
    this.resetGpuBuffer();
  }

  private static Identifier of(String path) {
    return Identifier.of("waterclient", path);
  }

  public void enqueue(LineCommand lineCommand) {
    this.submit(this.drawContext, lineCommand);
  }

  public void submit(DrawContext drawContext2, LineCommand lineCommand) {
    if (drawContext2 != null && lineCommand != null && lineCommand.visible()) {
      try {
        Matrix3x2f matrices = GuiTransforms.getMatrices(drawContext2);
        ((DrawContextMixin) drawContext2)
            .waterclient_getGuiRenderState()
            .addSimpleElement(new LineRenderState(matrices, lineCommand, ScissorStack.peek()));
      } catch (RuntimeException failure) {
      }
    }
  }

  int reserve(LineCommand lineCommand) {
    int size = this.lineCommands.size();
    if (size == 2048) {
      return -1;
    }
    this.lineCommands.add(lineCommand);
    this.enabled = true;
    return size;
  }

  public static void resetINSTANCE() {
    LineRenderer lineRenderer = INSTANCE;
    if (lineRenderer != null) {
      lineRenderer.close();
      Object value = null;
      INSTANCE = (LineRenderer) value;
    }
  }

  public void beginGuiFrame() {
    this.lineCommands.clear();
    this.enabled = false;
  }

  public void prepareBuffers() {
    if (!this.lineCommands.isEmpty()) {
      if (this.enabled) {
        GpuBuffer gpuBuffer2 = this.ensureWritableParamsBuffer();
        if (gpuBuffer2 == null) {
          return;
        }
        try (MemoryStack memoryStack = MemoryStack.stackPush()) {
          var lineCommands2 = this.lineCommands;
          MemoryStack memoryStack2 = memoryStack;
          ByteBuffer source = this.calloc(memoryStack2, lineCommands2);
          RenderSystem.getDevice()
              .createCommandEncoder()
              .writeToBuffer(gpuBuffer2.slice(0L, source.remaining()), source);
          this.enabled = false;
        } catch (RuntimeException failure) {
          this.enabled = true;
        }
        return;
      }
    }
  }

  public boolean isLinePipeline(RenderPipeline renderPipeline) {
    return renderPipeline == pipeline;
  }

  public void beginFrame(DrawContext drawContext2) {
    this.drawContext = drawContext2;
  }

  public void bindParams(RenderPass waterclient_currentRenderPass) {
    if (waterclient_currentRenderPass != null) {
      if (!this.lineCommands.isEmpty()) {
        GpuBuffer buffer = this.ensureParamsBuffer();
        if (buffer != null) {
          waterclient_currentRenderPass.setUniform("LineParamsArray", buffer);
        }
        return;
      }
    }
  }

  private GpuBuffer ensureWritableParamsBuffer() {
    if (this.gpuBuffer != null) {
      if (!this.gpuBuffer.isClosed()) {
        if (this.gpuBuffer.size() >= 65536L) {
          return this.gpuBuffer;
        }
      }
    }
    this.resetGpuBuffer();
    try {
      this.gpuBuffer =
          RenderSystem.getDevice().createBuffer(() -> "waterclient_line_params", 136, 65536L);
      return this.gpuBuffer;
    } catch (RuntimeException failure) {
      return null;
    }
  }

  private void resetGpuBuffer() {
    if (this.gpuBuffer != null) {
      this.gpuBuffer.close();
      Object value = null;
      this.gpuBuffer = (GpuBuffer) value;
    }
  }

  private ByteBuffer calloc(MemoryStack memoryStack, List list) {
    ByteBuffer byteBuffer = memoryStack.calloc(65536);
    for (int index = 0; index < list.size(); index++) {
      LineCommand lineCommand = (LineCommand) list.get(index);
      int intValue = lineCommand.color();
      int intValue2 = index * 2 * 4 * 4;
      byteBuffer.putFloat(intValue2, (intValue >>> 16 & 0xFF) / 255.0F);
      byteBuffer.putFloat(intValue2 + 4, (intValue >>> 8 & 0xFF) / 255.0F);
      byteBuffer.putFloat(intValue2 + 8, (intValue & 0xFF) / 255.0F);
      byteBuffer.putFloat(intValue2 + 12, (intValue >>> 24 & 0xFF) / 255.0F);
      byteBuffer.putFloat(intValue2 + 16, lineCommand.length());
      byteBuffer.putFloat(intValue2 + 20, lineCommand.thickness());
      byteBuffer.putFloat(intValue2 + 24, lineCommand.fadeStart());
      byteBuffer.putFloat(intValue2 + 28, lineCommand.fadeEnd());
    }
    byteBuffer.position(0);
    return byteBuffer;
  }

  private GpuBuffer ensureParamsBuffer() {
    if (!this.enabled) {
      if (this.gpuBuffer != null) {
        return this.gpuBuffer;
      }
    }
    this.prepareBuffers();
    if (!this.enabled) {
      if (this.gpuBuffer != null) {
        return this.gpuBuffer;
      }
    }
    this.resetGpuBuffer();
    try (MemoryStack memoryStack = MemoryStack.stackPush()) {
      var lineCommands2 = this.lineCommands;
      MemoryStack memoryStack2 = memoryStack;
      ByteBuffer data = this.calloc(memoryStack2, lineCommands2);
      this.gpuBuffer =
          RenderSystem.getDevice().createBuffer(() -> "waterclient_line_params", 128, data);
      this.enabled = false;
      return this.gpuBuffer;
    }
  }

  static {
    Builder builder = RenderPipeline.builder();
    builder = builder.withLocation(of("pipeline/line"));
    builder = builder.withVertexShader(of("core/line"));
    pipeline =
        builder
            .withFragmentShader(of("core/line"))
            .withVertexFormat(VertexFormats.POSITION_COLOR_LINE_WIDTH, DrawMode.QUADS)
            .withBlend(BlendFunction.TRANSLUCENT)
            .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
            .withCull(false)
            .withUniform("DynamicTransforms", UniformType.UNIFORM_BUFFER)
            .withUniform("Projection", UniformType.UNIFORM_BUFFER)
            .withUniform("LineParamsArray", UniformType.UNIFORM_BUFFER)
            .build();
  }

  public static void ensureInitialized() {}
}
