package water.client.internal;

import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderPipeline.Builder;
import com.mojang.blaze3d.platform.DepthTestFunction;
import com.mojang.blaze3d.systems.GpuDevice;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.VertexFormat;
import com.mojang.blaze3d.vertex.VertexFormat.DrawMode;
import com.mojang.blaze3d.vertex.VertexFormatElement;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Supplier;
import net.minecraft.client.gl.UniformType;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.ScreenRect;
import net.minecraft.client.gui.render.state.GuiRenderState;
import net.minecraft.util.Identifier;
import org.joml.Matrix3x2f;
import org.lwjgl.system.MemoryStack;
import water.client.mixin.DrawContextMixin;

public final class ShimmerRenderer implements AutoCloseable {
  private static volatile ShimmerRenderer INSTANCE;
  private static final VertexFormat vertexFormat =
      VertexFormat.builder()
          .add("Position", VertexFormatElement.POSITION)
          .add("UV0", VertexFormatElement.UV0)
          .add("Color", VertexFormatElement.COLOR)
          .add("LineWidth", VertexFormatElement.LINE_WIDTH)
          .build();
  public static final RenderPipeline pipeline;
  private final List<ShimmerCommand> shimmerCommands = new ArrayList<>(32);
  private final Map<ShimmerRenderer.BatchKey, ShimmerRenderState> shimmerRenderStatesByBatchKey =
      new LinkedHashMap<>(16);
  private DrawContext drawContext;
  private GpuBuffer gpuBuffer;
  private boolean enabled;

  private ShimmerRenderer() {}

  public void flush() {
    Object value = null;
    this.drawContext = (DrawContext) value;
    this.shimmerRenderStatesByBatchKey.clear();
  }

  public static ShimmerRenderer getShimmerRenderer() {
    ShimmerRenderer shimmerRenderer = INSTANCE;
    if (shimmerRenderer != null) {
      return shimmerRenderer;
    }
    synchronized (ShimmerRenderer.class) {
      shimmerRenderer = INSTANCE;
      if (shimmerRenderer != null) {
        return shimmerRenderer;
      }
      INSTANCE = (shimmerRenderer = new ShimmerRenderer());
      return shimmerRenderer;
    }
  }

  @Override
  public void close() {
    this.shimmerCommands.clear();
    this.shimmerRenderStatesByBatchKey.clear();
    this.resetGpuBuffer();
    Object value = null;
    this.drawContext = (DrawContext) value;
  }

  private static Identifier of(String path) {
    return Identifier.of("waterclient", path);
  }

  public void enqueue(ShimmerCommand shimmer) {
    if (this.drawContext != null && shimmer != null) {
      try {
        GuiRenderState state2 =
            ((DrawContextMixin) this.drawContext).waterclient_getGuiRenderState();
        int layer2 = ((GuiLayerSerialAccess) state2).waterclient_getLayerSerial();
        Matrix3x2f matrices = GuiTransforms.getMatrices(this.drawContext);
        ScreenRect scissor2 = ScissorStack.peek();
        ShimmerRenderer.BatchKey batchKey = new ShimmerRenderer.BatchKey(state2, layer2, scissor2);
        ShimmerRenderState state3 = this.shimmerRenderStatesByBatchKey.get(batchKey);
        if (state3 == null) {
          state3 = new ShimmerRenderState(matrices, shimmer, scissor2);
          this.shimmerRenderStatesByBatchKey.put(batchKey, state3);
          state2.addSimpleElement(state3);
        }
      } catch (RuntimeException failure) {
        ClientLog.logger.warn("[ShimmerRenderer] submit failed", failure);
      }
    }
  }

  int reserve(ShimmerRenderState shimmerRenderState) {
    int size = this.shimmerCommands.size();
    if (size >= 256) {
      return -1;
    }
    this.shimmerCommands.add(shimmerRenderState.shimmer());
    this.enabled = true;
    return size;
  }

  public static void resetINSTANCE() {
    ShimmerRenderer shimmerRenderer = INSTANCE;
    if (shimmerRenderer != null) {
      shimmerRenderer.close();
      Object value = null;
      INSTANCE = (ShimmerRenderer) value;
    }
  }

  private void resetGpuBuffer() {
    if (this.gpuBuffer != null) {
      this.gpuBuffer.close();
      Object value = null;
      this.gpuBuffer = (GpuBuffer) value;
    }
  }

  public void beginGuiFrame() {
    this.shimmerCommands.clear();
    this.enabled = false;
  }

  public void prepareBuffers() {
    if (!this.shimmerCommands.isEmpty()) {
      if (this.enabled) {
        GpuBuffer gpuBuffer2 = this.ensureWritableBuffer();
        if (gpuBuffer2 == null) {
          return;
        }
        try (MemoryStack memoryStack = MemoryStack.stackPush()) {
          MemoryStack memoryStack2 = memoryStack;
          ByteBuffer source = this.calloc(memoryStack2);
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

  public boolean isShimmerPipeline(RenderPipeline renderPipeline) {
    return renderPipeline == pipeline;
  }

  public void beginFrame(DrawContext drawContext2) {
    if (this.drawContext != drawContext2) {
      this.shimmerRenderStatesByBatchKey.clear();
    }
    this.drawContext = drawContext2;
  }

  public void bindParams(RenderPass waterclient_currentRenderPass) {
    if (waterclient_currentRenderPass != null) {
      if (!this.shimmerCommands.isEmpty()) {
        GpuBuffer buffer = this.ensureParamsBuffer();
        if (buffer != null) {
          waterclient_currentRenderPass.setUniform("ShimmerParamsArray", buffer);
        }
        return;
      }
    }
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
      GpuDevice device = RenderSystem.getDevice();
      Supplier labelGetter = () -> "waterclient_shimmer_params";
      MemoryStack memoryStack2 = memoryStack;
      this.gpuBuffer = device.createBuffer(labelGetter, 128, this.calloc(memoryStack2));
      this.enabled = false;
      return this.gpuBuffer;
    }
  }

  private ByteBuffer calloc(MemoryStack memoryStack) {
    ByteBuffer byteBuffer = memoryStack.calloc(4096);
    int index = 0;
    while (true) {
      if (index >= this.shimmerCommands.size()) {
        byteBuffer.position(0);
        return byteBuffer;
      }
      ShimmerCommand shimmerCommand = this.shimmerCommands.get(index);
      int intValue = index * 4 * 4;
      byteBuffer.putFloat(intValue, shimmerCommand.progress());
      byteBuffer.putFloat(intValue + 4, shimmerCommand.halfWidth());
      byteBuffer.putFloat(intValue + 8, shimmerCommand.intensity());
      byteBuffer.putFloat(intValue + 12, 0.0F);
      index++;
    }
  }

  private GpuBuffer ensureWritableBuffer() {
    if (this.gpuBuffer != null) {
      if (!this.gpuBuffer.isClosed()) {
        if (this.gpuBuffer.size() >= 4096L) {
          return this.gpuBuffer;
        }
      }
    }
    this.resetGpuBuffer();
    try {
      this.gpuBuffer =
          RenderSystem.getDevice().createBuffer(() -> "waterclient_shimmer_params", 136, 4096L);
      return this.gpuBuffer;
    } catch (RuntimeException failure) {
      return null;
    }
  }

  static {
    Builder builder = RenderPipeline.builder();
    builder = builder.withLocation(of("pipeline/shimmer"));
    builder = builder.withVertexShader(of("core/shimmer"));
    pipeline =
        builder
            .withFragmentShader(of("core/shimmer"))
            .withVertexFormat(vertexFormat, DrawMode.QUADS)
            .withBlend(BlendFunction.TRANSLUCENT)
            .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
            .withCull(false)
            .withUniform("DynamicTransforms", UniformType.UNIFORM_BUFFER)
            .withUniform("Projection", UniformType.UNIFORM_BUFFER)
            .withUniform("ShimmerParamsArray", UniformType.UNIFORM_BUFFER)
            .build();
  }

  public static void ensureInitialized() {}

  public record BatchKey(GuiRenderState state, int layer, ScreenRect scissor) {
    public GuiRenderState state() {
      return this.state;
    }

    public int layer() {
      return this.layer;
    }

    public ScreenRect scissor() {
      return this.scissor;
    }
  }
}
