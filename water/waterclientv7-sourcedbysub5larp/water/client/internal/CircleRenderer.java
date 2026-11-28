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

public final class CircleRenderer implements AutoCloseable {
  private static volatile CircleRenderer INSTANCE;
  public static final RenderPipeline pipeline;
  private final List<CircleCommand> circleCommands = new ArrayList<>(128);
  private DrawContext drawContext;
  private GpuBuffer gpuBuffer;
  private boolean enabled;

  private CircleRenderer() {
    this.enabled = true;
  }

  public void flush() {
    Object value = null;
    this.drawContext = (DrawContext) value;
  }

  private static float max(float floatValue, float floatValue2) {
    return Math.max(0.0F, Math.min(floatValue2, floatValue));
  }

  public static CircleRenderer getCircleRenderer() {
    CircleRenderer circleRenderer = INSTANCE;
    if (circleRenderer != null) {
      return circleRenderer;
    }
    synchronized (CircleRenderer.class) {
      circleRenderer = INSTANCE;
      if (circleRenderer != null) {
        return circleRenderer;
      }
      INSTANCE = (circleRenderer = new CircleRenderer());
      return circleRenderer;
    }
  }

  @Override
  public void close() {
    this.circleCommands.clear();
    Object value = null;
    this.drawContext = (DrawContext) value;
    this.resetGpuBuffer();
  }

  private static Identifier of(String path) {
    return Identifier.of("waterclient", path);
  }

  public void enqueue(CircleCommand circleCommand) {
    DrawContext drawContext2 = this.drawContext;
    this.getMatrices(drawContext2, circleCommand);
  }

  private void getMatrices(DrawContext drawContext2, CircleCommand circleCommand) {
    if (drawContext2 != null && circleCommand != null && circleCommand.visible()) {
      try {
        CircleCommand circleCommand2 = this.computeCircleCommand(circleCommand);
        Matrix3x2f matrices = GuiTransforms.getMatrices(drawContext2);
        ((DrawContextMixin) drawContext2)
            .waterclient_getGuiRenderState()
            .addSimpleElement(new CircleRenderState(matrices, circleCommand2, ScissorStack.peek()));
      } catch (RuntimeException failure) {
      }
    }
  }

  private CircleCommand computeCircleCommand(CircleCommand circleCommand) {
    float x = circleCommand.x();
    float y = circleCommand.y();
    float radius = Math.max(circleCommand.radius(), 0.0F);
    float floatValue = circleCommand.radius();
    float floatValue2 = circleCommand.thickness();
    return new CircleCommand(
        x,
        y,
        radius,
        max(floatValue2, floatValue),
        Math.max(circleCommand.smoothness(), 0.0F),
        circleCommand.color());
  }

  int reserve(CircleCommand circleCommand) {
    int size = this.circleCommands.size();
    if (size == 512) {
      return -1;
    }
    this.circleCommands.add(circleCommand);
    this.enabled = true;
    return size;
  }

  private static void applyCircleRenderer(ByteBuffer byteBuffer, int intValue, int intValue2) {
    byteBuffer.putFloat(intValue, (intValue2 >>> 16 & 0xFF) / 255.0F);
    byteBuffer.putFloat(intValue + 4, (intValue2 >>> 8 & 0xFF) / 255.0F);
    byteBuffer.putFloat(intValue + 8, (intValue2 & 0xFF) / 255.0F);
    byteBuffer.putFloat(intValue + 12, (intValue2 >>> 24 & 0xFF) / 255.0F);
  }

  public static void resetINSTANCE() {
    CircleRenderer circleRenderer = INSTANCE;
    if (circleRenderer != null) {
      circleRenderer.close();
      Object value = null;
      INSTANCE = (CircleRenderer) value;
    }
  }

  public boolean isCirclePipeline(RenderPipeline renderPipeline) {
    return renderPipeline == pipeline;
  }

  public void beginGuiFrame() {
    this.circleCommands.clear();
    this.enabled = false;
  }

  public void prepareBuffers() {
    if (!this.circleCommands.isEmpty()) {
      if (this.enabled) {
        GpuBuffer gpuBuffer2 = this.ensureWritableParamsBuffer();
        if (gpuBuffer2 == null) {
          return;
        }
        try (MemoryStack memoryStack = MemoryStack.stackPush()) {
          var circleCommands2 = this.circleCommands;
          MemoryStack memoryStack2 = memoryStack;
          ByteBuffer source = this.calloc(memoryStack2, circleCommands2);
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

  public void beginFrame(DrawContext drawContext2) {
    this.drawContext = drawContext2;
  }

  public void draw(DrawContext drawContext2, CircleCommand circleCommand) {
    this.beginFrame(drawContext2);
    this.enqueue(circleCommand);
    this.flush();
  }

  public void bindParams(RenderPass waterclient_currentRenderPass) {
    if (waterclient_currentRenderPass != null) {
      if (!this.circleCommands.isEmpty()) {
        GpuBuffer buffer = this.ensureParamsBuffer();
        if (buffer != null) {
          waterclient_currentRenderPass.setUniform("CircleParamsArray", buffer);
        }
        return;
      }
    }
  }

  private GpuBuffer ensureWritableParamsBuffer() {
    if (this.gpuBuffer != null) {
      if (!this.gpuBuffer.isClosed()) {
        if (this.gpuBuffer.size() >= 16384L) {
          return this.gpuBuffer;
        }
      }
    }
    this.resetGpuBuffer();
    try {
      this.gpuBuffer =
          RenderSystem.getDevice().createBuffer(() -> "waterclient_circle_params", 136, 16384L);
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
    ByteBuffer byteBuffer = memoryStack.calloc(16384);
    for (int index = 0; index < list.size(); index++) {
      CircleCommand circleCommand = (CircleCommand) list.get(index);
      int intValue = index * 2 * 4 * 4;
      byteBuffer.putFloat(intValue, circleCommand.radius());
      byteBuffer.putFloat(intValue + 4, Math.max(circleCommand.smoothness(), 0.0F));
      byteBuffer.putFloat(intValue + 8, circleCommand.thickness());
      byteBuffer.putFloat(intValue + 12, 0.0F);
      int intValue2 = circleCommand.color();
      applyCircleRenderer(byteBuffer, (intValue + 16), intValue2);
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
      var circleCommands2 = this.circleCommands;
      MemoryStack memoryStack2 = memoryStack;
      ByteBuffer data = this.calloc(memoryStack2, circleCommands2);
      this.gpuBuffer =
          RenderSystem.getDevice().createBuffer(() -> "waterclient_circle_params", 128, data);
      this.enabled = false;
      return this.gpuBuffer;
    }
  }

  static {
    Builder builder = RenderPipeline.builder();
    builder = builder.withLocation(of("pipeline/circle"));
    builder = builder.withVertexShader(of("core/circle"));
    pipeline =
        builder
            .withFragmentShader(of("core/circle"))
            .withVertexFormat(VertexFormats.POSITION_COLOR_LINE_WIDTH, DrawMode.QUADS)
            .withBlend(BlendFunction.TRANSLUCENT)
            .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
            .withCull(false)
            .withUniform("DynamicTransforms", UniformType.UNIFORM_BUFFER)
            .withUniform("Projection", UniformType.UNIFORM_BUFFER)
            .withUniform("CircleParamsArray", UniformType.UNIFORM_BUFFER)
            .build();
  }

  public static void ensureInitialized() {}
}
