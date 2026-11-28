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

public final class ArcDividerRenderer implements AutoCloseable {
  private static volatile ArcDividerRenderer INSTANCE;
  public static final RenderPipeline pipeline;
  private final List<ArcDividerCommand> arcDividerCommands = new ArrayList<>(64);
  private DrawContext drawContext;
  private GpuBuffer gpuBuffer;
  private boolean enabled;

  private ArcDividerRenderer() {
    this.enabled = true;
  }

  public void flush() {
    Object value = null;
    this.drawContext = (DrawContext) value;
  }

  public static ArcDividerRenderer getArcDividerRenderer() {
    ArcDividerRenderer arcDividerRenderer = INSTANCE;
    if (arcDividerRenderer != null) {
      return arcDividerRenderer;
    }
    synchronized (ArcDividerRenderer.class) {
      arcDividerRenderer = INSTANCE;
      if (arcDividerRenderer != null) {
        return arcDividerRenderer;
      }
      INSTANCE = (arcDividerRenderer = new ArcDividerRenderer());
      return arcDividerRenderer;
    }
  }

  @Override
  public void close() {
    this.arcDividerCommands.clear();
    Object value = null;
    this.drawContext = (DrawContext) value;
    this.resetGpuBuffer();
  }

  private static Identifier of(String path) {
    return Identifier.of("waterclient", path);
  }

  public void enqueue(ArcDividerCommand arcDividerCommand) {
    this.submit(this.drawContext, arcDividerCommand);
  }

  public void submit(DrawContext drawContext2, ArcDividerCommand arcDividerCommand) {
    if (drawContext2 != null && arcDividerCommand != null && arcDividerCommand.visible()) {
      try {
        Matrix3x2f matrices = GuiTransforms.getMatrices(drawContext2);
        ((DrawContextMixin) drawContext2)
            .waterclient_getGuiRenderState()
            .addSimpleElement(
                new ArcDividerRenderState(matrices, arcDividerCommand, ScissorStack.peek()));
      } catch (RuntimeException failure) {
      }
    }
  }

  int reserve(ArcDividerCommand arcDividerCommand) {
    int size = this.arcDividerCommands.size();
    if (size == 256) {
      return -1;
    }
    this.arcDividerCommands.add(arcDividerCommand);
    this.enabled = true;
    return size;
  }

  private static void applyArcDividerRenderer(ByteBuffer byteBuffer, int intValue, int intValue2) {
    byteBuffer.putFloat(intValue, (intValue2 >>> 16 & 0xFF) / 255.0F);
    byteBuffer.putFloat(intValue + 4, (intValue2 >>> 8 & 0xFF) / 255.0F);
    byteBuffer.putFloat(intValue + 8, (intValue2 & 0xFF) / 255.0F);
    byteBuffer.putFloat(intValue + 12, (intValue2 >>> 24 & 0xFF) / 255.0F);
  }

  public static void resetINSTANCE() {
    ArcDividerRenderer arcDividerRenderer = INSTANCE;
    if (arcDividerRenderer != null) {
      arcDividerRenderer.close();
      Object value = null;
      INSTANCE = (ArcDividerRenderer) value;
    }
  }

  public void beginGuiFrame() {
    this.arcDividerCommands.clear();
    this.enabled = false;
  }

  public boolean isArcPipeline(RenderPipeline renderPipeline) {
    return renderPipeline == pipeline;
  }

  public void prepareBuffers() {
    if (!this.arcDividerCommands.isEmpty()) {
      if (this.enabled) {
        GpuBuffer gpuBuffer2 = this.ensureWritableParamsBuffer();
        if (gpuBuffer2 == null) {
          return;
        }
        try (MemoryStack memoryStack = MemoryStack.stackPush()) {
          var arcDividerCommands2 = this.arcDividerCommands;
          MemoryStack memoryStack2 = memoryStack;
          ByteBuffer source = this.calloc(memoryStack2, arcDividerCommands2);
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

  public void bindParams(RenderPass waterclient_currentRenderPass) {
    if (waterclient_currentRenderPass != null) {
      if (!this.arcDividerCommands.isEmpty()) {
        GpuBuffer buffer = this.ensureParamsBuffer();
        if (buffer != null) {
          waterclient_currentRenderPass.setUniform("ArcParamsArray", buffer);
        }
        return;
      }
    }
  }

  private GpuBuffer ensureWritableParamsBuffer() {
    if (this.gpuBuffer != null) {
      if (!this.gpuBuffer.isClosed()) {
        if (this.gpuBuffer.size() >= 8192L) {
          return this.gpuBuffer;
        }
      }
    }
    this.resetGpuBuffer();
    try {
      this.gpuBuffer =
          RenderSystem.getDevice().createBuffer(() -> "waterclient_arc_params", 136, 8192L);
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
    ByteBuffer byteBuffer = memoryStack.calloc(8192);
    for (int index = 0; index < list.size(); index++) {
      ArcDividerCommand arcDividerCommand = (ArcDividerCommand) list.get(index);
      int intValue = index * 2 * 4 * 4;
      byteBuffer.putFloat(intValue, arcDividerCommand.halfWidth());
      byteBuffer.putFloat(intValue + 4, Math.max(arcDividerCommand.lift(), 0.0F));
      byteBuffer.putFloat(intValue + 8, Math.max(arcDividerCommand.thickness(), 0.5F));
      byteBuffer.putFloat(intValue + 12, Math.max(arcDividerCommand.feather(), 0.5F));
      int intValue2 = arcDividerCommand.color();
      applyArcDividerRenderer(byteBuffer, (intValue + 16), intValue2);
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
      var arcDividerCommands2 = this.arcDividerCommands;
      MemoryStack memoryStack2 = memoryStack;
      ByteBuffer data = this.calloc(memoryStack2, arcDividerCommands2);
      this.gpuBuffer =
          RenderSystem.getDevice().createBuffer(() -> "waterclient_arc_params", 128, data);
      this.enabled = false;
      return this.gpuBuffer;
    }
  }

  static {
    Builder builder = RenderPipeline.builder();
    builder = builder.withLocation(of("pipeline/arc_divider"));
    builder = builder.withVertexShader(of("core/arc_divider"));
    pipeline =
        builder
            .withFragmentShader(of("core/arc_divider"))
            .withVertexFormat(VertexFormats.POSITION_COLOR_LINE_WIDTH, DrawMode.QUADS)
            .withBlend(BlendFunction.TRANSLUCENT)
            .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
            .withCull(false)
            .withUniform("DynamicTransforms", UniformType.UNIFORM_BUFFER)
            .withUniform("Projection", UniformType.UNIFORM_BUFFER)
            .withUniform("ArcParamsArray", UniformType.UNIFORM_BUFFER)
            .build();
  }

  public static void ensureInitialized() {}
}
