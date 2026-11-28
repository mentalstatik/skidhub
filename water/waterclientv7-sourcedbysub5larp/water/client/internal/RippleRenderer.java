package water.client.internal;

import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderPipeline.Builder;
import com.mojang.blaze3d.platform.DepthTestFunction;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.VertexFormat;
import com.mojang.blaze3d.vertex.VertexFormat.DrawMode;
import com.mojang.blaze3d.vertex.VertexFormatElement;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.gl.UniformType;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.util.Identifier;
import org.joml.Matrix3x2f;
import org.lwjgl.system.MemoryStack;
import water.client.mixin.DrawContextMixin;

public final class RippleRenderer implements AutoCloseable {
  private static volatile RippleRenderer INSTANCE;
  private static final VertexFormat vertexFormat =
      VertexFormat.builder()
          .add("Position", VertexFormatElement.POSITION)
          .add("UV0", VertexFormatElement.UV0)
          .add("LineWidth", VertexFormatElement.LINE_WIDTH)
          .build();
  public static final RenderPipeline pipeline;
  private final List<RippleCommandBuilder> rippleCommandBuilders = new ArrayList<>(128);
  private DrawContext drawContext;
  private GpuBuffer gpuBuffer;
  private boolean enabled;

  private RippleRenderer() {
    this.enabled = true;
  }

  public void flush() {
    Object value = null;
    this.drawContext = (DrawContext) value;
  }

  public static RippleRenderer getRippleRenderer() {
    RippleRenderer rippleRenderer = INSTANCE;
    if (rippleRenderer != null) {
      return rippleRenderer;
    }
    synchronized (RippleRenderer.class) {
      rippleRenderer = INSTANCE;
      if (rippleRenderer != null) {
        return rippleRenderer;
      }
      INSTANCE = (rippleRenderer = new RippleRenderer());
      return rippleRenderer;
    }
  }

  @Override
  public void close() {
    this.rippleCommandBuilders.clear();
    Object value = null;
    this.drawContext = (DrawContext) value;
    this.resetGpuBuffer();
  }

  private static Identifier of(String path) {
    return Identifier.of("waterclient", path);
  }

  public void enqueue(RippleCommandBuilder rippleCommandBuilder) {
    DrawContext drawContext2 = this.drawContext;
    this.getMatrices(drawContext2, rippleCommandBuilder);
  }

  private void getMatrices(DrawContext drawContext2, RippleCommandBuilder rippleCommandBuilder) {
    if (drawContext2 != null
        && rippleCommandBuilder != null
        && !(rippleCommandBuilder.amount <= 0.0F)
        && !(rippleCommandBuilder.primaryAmount <= 0.0F)) {
      try {
        Matrix3x2f matrices = GuiTransforms.getMatrices(drawContext2);
        ((DrawContextMixin) drawContext2)
            .waterclient_getGuiRenderState()
            .addSimpleElement(
                new RippleRenderState(matrices, rippleCommandBuilder, ScissorStack.peek()));
      } catch (RuntimeException failure) {
      }
    }
  }

  int reserve(RippleCommandBuilder rippleCommandBuilder) {
    int size = this.rippleCommandBuilders.size();
    if (size == 512) {
      return -1;
    }
    this.rippleCommandBuilders.add(rippleCommandBuilder);
    this.enabled = true;
    return size;
  }

  private static void applyRippleRenderer(ByteBuffer byteBuffer, int intValue, int intValue2) {
    byteBuffer.putFloat(intValue, (intValue2 >>> 16 & 0xFF) / 255.0F);
    byteBuffer.putFloat(intValue + 4, (intValue2 >>> 8 & 0xFF) / 255.0F);
    byteBuffer.putFloat(intValue + 8, (intValue2 & 0xFF) / 255.0F);
    byteBuffer.putFloat(intValue + 12, (intValue2 >>> 24 & 0xFF) / 255.0F);
  }

  public static void resetINSTANCE() {
    RippleRenderer rippleRenderer = INSTANCE;
    if (rippleRenderer != null) {
      rippleRenderer.close();
      Object value = null;
      INSTANCE = (RippleRenderer) value;
    }
  }

  public void beginGuiFrame() {
    this.rippleCommandBuilders.clear();
    this.enabled = false;
  }

  public void prepareBuffers() {
    if (!this.rippleCommandBuilders.isEmpty()) {
      if (this.enabled) {
        GpuBuffer gpuBuffer2 = this.ensureWritableParamsBuffer();
        if (gpuBuffer2 == null) {
          return;
        }
        try (MemoryStack memoryStack = MemoryStack.stackPush()) {
          var rippleCommandBuilders2 = this.rippleCommandBuilders;
          MemoryStack memoryStack2 = memoryStack;
          ByteBuffer source = this.calloc(memoryStack2, rippleCommandBuilders2);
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

  public boolean isRipplePipeline(RenderPipeline renderPipeline) {
    return renderPipeline == pipeline;
  }

  public void beginFrame(DrawContext drawContext2) {
    this.drawContext = drawContext2;
  }

  public void bindParams(RenderPass waterclient_currentRenderPass) {
    if (waterclient_currentRenderPass != null) {
      if (!this.rippleCommandBuilders.isEmpty()) {
        GpuBuffer buffer = this.ensureParamsBuffer();
        if (buffer != null) {
          waterclient_currentRenderPass.setUniform("RippleParamsArray", buffer);
        }
        return;
      }
    }
  }

  private GpuBuffer ensureWritableParamsBuffer() {
    if (this.gpuBuffer != null) {
      if (!this.gpuBuffer.isClosed()) {
        if (this.gpuBuffer.size() >= 40960L) {
          return this.gpuBuffer;
        }
      }
    }
    this.resetGpuBuffer();
    try {
      this.gpuBuffer =
          RenderSystem.getDevice().createBuffer(() -> "waterclient_ripple_params", 136, 40960L);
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
    ByteBuffer byteBuffer = memoryStack.calloc(40960);
    for (int index = 0; index < list.size(); index++) {
      RippleCommandBuilder rippleCommandBuilder = (RippleCommandBuilder) list.get(index);
      int intValue = index * 5 * 4 * 4;
      byteBuffer.putFloat(intValue, rippleCommandBuilder.intensity);
      byteBuffer.putFloat(intValue + 4, rippleCommandBuilder.intensityAmount);
      byteBuffer.putFloat(intValue + 8, rippleCommandBuilder.primaryIntensity);
      byteBuffer.putFloat(intValue + 12, rippleCommandBuilder.secondaryIntensity);
      byteBuffer.putFloat(intValue + 16, rippleCommandBuilder.amount);
      byteBuffer.putFloat(intValue + 20, rippleCommandBuilder.primaryAmount);
      byteBuffer.putFloat(intValue + 24, rippleCommandBuilder.tertiaryIntensity);
      byteBuffer.putFloat(intValue + 28, rippleCommandBuilder.enabled ? 1.0F : 0.0F);
      byteBuffer.putFloat(intValue + 32, rippleCommandBuilder.quaternaryIntensity);
      byteBuffer.putFloat(intValue + 36, rippleCommandBuilder.quinaryIntensity);
      byteBuffer.putFloat(intValue + 40, rippleCommandBuilder.senaryIntensity);
      byteBuffer.putFloat(intValue + 44, rippleCommandBuilder.septenaryIntensity);
      int intValue2 = intValue + 48;
      int count = rippleCommandBuilder.count;
      ByteBuffer byteBuffer2 = byteBuffer;
      applyRippleRenderer(byteBuffer, intValue2, count);
      intValue2 = intValue + 64;
      int primaryCount = rippleCommandBuilder.primaryCount;
      byteBuffer2 = byteBuffer;
      applyRippleRenderer(byteBuffer, intValue2, primaryCount);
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
      var rippleCommandBuilders2 = this.rippleCommandBuilders;
      MemoryStack memoryStack2 = memoryStack;
      ByteBuffer data = this.calloc(memoryStack2, rippleCommandBuilders2);
      this.gpuBuffer =
          RenderSystem.getDevice().createBuffer(() -> "waterclient_ripple_params", 128, data);
      this.enabled = false;
      return this.gpuBuffer;
    }
  }

  static {
    Builder builder = RenderPipeline.builder();
    builder = builder.withLocation(of("pipeline/ripple"));
    builder = builder.withVertexShader(of("core/ripple"));
    pipeline =
        builder
            .withFragmentShader(of("core/ripple"))
            .withVertexFormat(vertexFormat, DrawMode.QUADS)
            .withBlend(BlendFunction.TRANSLUCENT)
            .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
            .withCull(false)
            .withUniform("DynamicTransforms", UniformType.UNIFORM_BUFFER)
            .withUniform("Projection", UniformType.UNIFORM_BUFFER)
            .withUniform("RippleParamsArray", UniformType.UNIFORM_BUFFER)
            .build();
  }

  public static void ensureInitialized() {}
}
