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

public final class ZippyRenderer implements AutoCloseable {
  private static volatile ZippyRenderer INSTANCE;
  public static final RenderPipeline pipeline;
  private final List<ZippyCommand> zippyCommands = new ArrayList<>(32);
  private DrawContext drawContext;
  private GpuBuffer gpuBuffer;
  private boolean enabled;

  private ZippyRenderer() {
    this.enabled = true;
  }

  public void flush() {
    Object value = null;
    this.drawContext = (DrawContext) value;
  }

  private static float max(float floatValue, float floatValue2) {
    return Math.max(0.0F, Math.min(floatValue2, floatValue));
  }

  public static ZippyRenderer getZippyRenderer() {
    ZippyRenderer zippyRenderer = INSTANCE;
    if (zippyRenderer != null) {
      return zippyRenderer;
    }
    synchronized (ZippyRenderer.class) {
      zippyRenderer = INSTANCE;
      if (zippyRenderer != null) {
        return zippyRenderer;
      }
      INSTANCE = (zippyRenderer = new ZippyRenderer());
      return zippyRenderer;
    }
  }

  @Override
  public void close() {
    this.zippyCommands.clear();
    Object value = null;
    this.drawContext = (DrawContext) value;
    this.resetGpuBuffer();
  }

  private static Identifier of(String path) {
    return Identifier.of("waterclient", path);
  }

  public void enqueue(ZippyCommand zippyCommand) {
    DrawContext drawContext2 = this.drawContext;
    this.getMatrices(drawContext2, zippyCommand);
  }

  private void getMatrices(DrawContext drawContext2, ZippyCommand zippyCommand) {
    if (drawContext2 != null && zippyCommand != null && zippyCommand.visible()) {
      try {
        ZippyCommand zippyCommand2 = this.computeZippyCommand(zippyCommand);
        Matrix3x2f matrices = GuiTransforms.getMatrices(drawContext2);
        ((DrawContextMixin) drawContext2)
            .waterclient_getGuiRenderState()
            .addSimpleElement(new ZippyRenderState(matrices, zippyCommand2));
      } catch (RuntimeException failure) {
      }
    }
  }

  private ZippyCommand computeZippyCommand(ZippyCommand zippyCommand) {
    float floatValue = Math.max(0.0F, Math.min(zippyCommand.width(), zippyCommand.height()) * 0.5F);
    float x = zippyCommand.x();
    float y = zippyCommand.y();
    float width = zippyCommand.width();
    float height = zippyCommand.height();
    float radiusTopLeft = zippyCommand.radiusTopLeft();
    radiusTopLeft = max(radiusTopLeft, floatValue);
    float radiusTopRight = zippyCommand.radiusTopRight();
    radiusTopRight = max(radiusTopRight, floatValue);
    float radiusBottomRight = zippyCommand.radiusBottomRight();
    radiusBottomRight = max(radiusBottomRight, floatValue);
    float floatValue5 = zippyCommand.radiusBottomLeft();
    return new ZippyCommand(
        x,
        y,
        width,
        height,
        radiusTopLeft,
        radiusTopRight,
        radiusBottomRight,
        max(floatValue5, floatValue),
        zippyCommand.color(),
        Math.max(zippyCommand.smoothness(), 0.0F),
        zippyCommand.timeOffset());
  }

  int reserve(ZippyCommand zippyCommand) {
    int size = this.zippyCommands.size();
    if (size == 256) {
      return -1;
    }
    this.zippyCommands.add(zippyCommand);
    this.enabled = true;
    return size;
  }

  private static void applyZippyRenderer(ByteBuffer byteBuffer, int intValue, int intValue2) {
    byteBuffer.putFloat(intValue, (intValue2 >>> 16 & 0xFF) / 255.0F);
    byteBuffer.putFloat(intValue + 4, (intValue2 >>> 8 & 0xFF) / 255.0F);
    byteBuffer.putFloat(intValue + 8, (intValue2 & 0xFF) / 255.0F);
    byteBuffer.putFloat(intValue + 12, (intValue2 >>> 24 & 0xFF) / 255.0F);
  }

  public static void resetINSTANCE() {
    ZippyRenderer zippyRenderer = INSTANCE;
    if (zippyRenderer != null) {
      zippyRenderer.close();
      Object value = null;
      INSTANCE = (ZippyRenderer) value;
    }
  }

  public void beginGuiFrame() {
    this.zippyCommands.clear();
    this.enabled = false;
  }

  public boolean isZippyPipeline(RenderPipeline renderPipeline) {
    return renderPipeline == pipeline;
  }

  public void prepareBuffers() {
    if (!this.zippyCommands.isEmpty()) {
      if (this.enabled) {
        GpuBuffer gpuBuffer2 = this.ensureWritableParamsBuffer();
        if (gpuBuffer2 == null) {
          return;
        }
        try (MemoryStack memoryStack = MemoryStack.stackPush()) {
          var zippyCommands2 = this.zippyCommands;
          MemoryStack memoryStack2 = memoryStack;
          ByteBuffer source = this.calloc(memoryStack2, zippyCommands2);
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

  public void draw(DrawContext drawContext2, ZippyCommand zippyCommand) {
    this.beginFrame(drawContext2);
    this.enqueue(zippyCommand);
    this.flush();
  }

  public void bindParams(RenderPass waterclient_currentRenderPass) {
    if (waterclient_currentRenderPass != null) {
      if (!this.zippyCommands.isEmpty()) {
        GpuBuffer buffer = this.ensureParamsBuffer();
        if (buffer != null) {
          waterclient_currentRenderPass.setUniform("ZippyParamsArray", buffer);
        }
        return;
      }
    }
  }

  private GpuBuffer ensureWritableParamsBuffer() {
    if (this.gpuBuffer != null) {
      if (!this.gpuBuffer.isClosed()) {
        if (this.gpuBuffer.size() >= 12288L) {
          return this.gpuBuffer;
        }
      }
    }
    this.resetGpuBuffer();
    try {
      this.gpuBuffer =
          RenderSystem.getDevice().createBuffer(() -> "waterclient_zippy_params", 136, 12288L);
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
    ByteBuffer byteBuffer = memoryStack.calloc(12288);
    float floatValue = (float) (System.currentTimeMillis() % 120000L) / 1000.0F;
    for (int index = 0; index < list.size(); index++) {
      ZippyCommand zippyCommand = (ZippyCommand) list.get(index);
      int intValue = index * 3 * 4 * 4;
      byteBuffer.putFloat(intValue, zippyCommand.radiusTopLeft());
      byteBuffer.putFloat(intValue + 4, zippyCommand.radiusTopRight());
      byteBuffer.putFloat(intValue + 8, zippyCommand.radiusBottomRight());
      byteBuffer.putFloat(intValue + 12, zippyCommand.radiusBottomLeft());
      byteBuffer.putFloat(intValue + 16, zippyCommand.width());
      byteBuffer.putFloat(intValue + 20, zippyCommand.height());
      byteBuffer.putFloat(intValue + 24, zippyCommand.smoothness());
      byteBuffer.putFloat(intValue + 28, floatValue + zippyCommand.timeOffset());
      int intValue2 = zippyCommand.color();
      applyZippyRenderer(byteBuffer, (intValue + 32), intValue2);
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
      var zippyCommands2 = this.zippyCommands;
      MemoryStack memoryStack2 = memoryStack;
      ByteBuffer data = this.calloc(memoryStack2, zippyCommands2);
      this.gpuBuffer =
          RenderSystem.getDevice().createBuffer(() -> "waterclient_zippy_params", 128, data);
      this.enabled = false;
      return this.gpuBuffer;
    }
  }

  static {
    Builder builder = RenderPipeline.builder();
    builder = builder.withLocation(of("pipeline/zippy"));
    builder = builder.withVertexShader(of("core/zippy"));
    pipeline =
        builder
            .withFragmentShader(of("core/zippy"))
            .withVertexFormat(VertexFormats.POSITION_COLOR_LINE_WIDTH, DrawMode.QUADS)
            .withBlend(BlendFunction.TRANSLUCENT)
            .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
            .withCull(false)
            .withUniform("DynamicTransforms", UniformType.UNIFORM_BUFFER)
            .withUniform("Projection", UniformType.UNIFORM_BUFFER)
            .withUniform("ZippyParamsArray", UniformType.UNIFORM_BUFFER)
            .build();
  }

  public static void ensureInitialized() {}
}
