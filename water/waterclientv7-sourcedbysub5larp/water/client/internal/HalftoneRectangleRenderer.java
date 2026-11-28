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

public final class HalftoneRectangleRenderer implements AutoCloseable {
  private static volatile HalftoneRectangleRenderer INSTANCE;
  public static final RenderPipeline pipeline;
  private final List<HalftoneRectangleCommand> halftoneRectangleCommands = new ArrayList<>(64);
  private DrawContext drawContext;
  private GpuBuffer gpuBuffer;
  private boolean enabled;

  private HalftoneRectangleRenderer() {
    this.enabled = true;
  }

  public void flush() {
    Object value = null;
    this.drawContext = (DrawContext) value;
  }

  private static float max(float floatValue, float floatValue2) {
    return Math.max(0.0F, Math.min(floatValue2, floatValue));
  }

  public static HalftoneRectangleRenderer getHalftoneRectangleRenderer() {
    HalftoneRectangleRenderer halftoneRectangleRenderer = INSTANCE;
    if (halftoneRectangleRenderer != null) {
      return halftoneRectangleRenderer;
    }
    synchronized (HalftoneRectangleRenderer.class) {
      halftoneRectangleRenderer = INSTANCE;
      if (halftoneRectangleRenderer != null) {
        return halftoneRectangleRenderer;
      }
      INSTANCE = (halftoneRectangleRenderer = new HalftoneRectangleRenderer());
      return halftoneRectangleRenderer;
    }
  }

  @Override
  public void close() {
    this.halftoneRectangleCommands.clear();
    Object value = null;
    this.drawContext = (DrawContext) value;
    this.resetGpuBuffer();
  }

  private static Identifier of(String path) {
    return Identifier.of("waterclient", path);
  }

  public void enqueue(HalftoneRectangleCommand halftoneRectangleCommand) {
    DrawContext drawContext2 = this.drawContext;
    this.getMatrices(drawContext2, halftoneRectangleCommand);
  }

  private void getMatrices(
      DrawContext drawContext2, HalftoneRectangleCommand halftoneRectangleCommand) {
    if (drawContext2 != null
        && halftoneRectangleCommand != null
        && halftoneRectangleCommand.visible()) {
      try {
        HalftoneRectangleCommand halftoneRectangleCommand2 =
            this.computeHalftoneRectangleCommand(halftoneRectangleCommand);
        Matrix3x2f matrices = GuiTransforms.getMatrices(drawContext2);
        ((DrawContextMixin) drawContext2)
            .waterclient_getGuiRenderState()
            .addSimpleElement(
                new HalftoneRectangleRenderState(matrices, halftoneRectangleCommand2));
      } catch (RuntimeException failure) {
      }
    }
  }

  private HalftoneRectangleCommand computeHalftoneRectangleCommand(
      HalftoneRectangleCommand halftoneRectangleCommand) {
    float x = Math.round(halftoneRectangleCommand.x());
    float y = Math.round(halftoneRectangleCommand.y());
    float width = Math.max(1.0F, Math.round(halftoneRectangleCommand.width()));
    float height = Math.max(1.0F, Math.round(halftoneRectangleCommand.height()));
    float floatValue = Math.max(0.0F, Math.min(width, height) * 0.5F);
    float floatValue2 = Math.max(Math.min(width, height), 0.0F);
    float radiusTopLeft = halftoneRectangleCommand.radiusTopLeft();
    radiusTopLeft = max(radiusTopLeft, floatValue);
    float radiusTopRight = halftoneRectangleCommand.radiusTopRight();
    radiusTopRight = max(radiusTopRight, floatValue);
    float radiusBottomRight = halftoneRectangleCommand.radiusBottomRight();
    radiusBottomRight = max(radiusBottomRight, floatValue);
    float radiusBottomLeft = halftoneRectangleCommand.radiusBottomLeft();
    radiusBottomLeft = max(radiusBottomLeft, floatValue);
    int colorTopLeft = halftoneRectangleCommand.colorTopLeft();
    int colorTopRight = halftoneRectangleCommand.colorTopRight();
    int colorBottomRight = halftoneRectangleCommand.colorBottomRight();
    int colorBottomLeft = halftoneRectangleCommand.colorBottomLeft();
    float smoothness = Math.max(halftoneRectangleCommand.smoothness(), 0.0F);
    int dotColor = halftoneRectangleCommand.dotColor();
    float floatValue7 = halftoneRectangleCommand.dotSize();
    return new HalftoneRectangleCommand(
        x,
        y,
        width,
        height,
        radiusTopLeft,
        radiusTopRight,
        radiusBottomRight,
        radiusBottomLeft,
        colorTopLeft,
        colorTopRight,
        colorBottomRight,
        colorBottomLeft,
        smoothness,
        dotColor,
        max(floatValue7, floatValue2),
        Math.max(halftoneRectangleCommand.dotSpacing(), 0.0F));
  }

  int reserve(HalftoneRectangleCommand halftoneRectangleCommand) {
    int size = this.halftoneRectangleCommands.size();
    if (size == 384) {
      return -1;
    }
    this.halftoneRectangleCommands.add(halftoneRectangleCommand);
    this.enabled = true;
    return size;
  }

  private static void applyHalftoneRectangleRenderer(
      ByteBuffer byteBuffer, int intValue, int intValue2) {
    byteBuffer.putFloat(intValue, (intValue2 >>> 16 & 0xFF) / 255.0F);
    byteBuffer.putFloat(intValue + 4, (intValue2 >>> 8 & 0xFF) / 255.0F);
    byteBuffer.putFloat(intValue + 8, (intValue2 & 0xFF) / 255.0F);
    byteBuffer.putFloat(intValue + 12, (intValue2 >>> 24 & 0xFF) / 255.0F);
  }

  public static void resetINSTANCE() {
    HalftoneRectangleRenderer halftoneRectangleRenderer = INSTANCE;
    if (halftoneRectangleRenderer != null) {
      halftoneRectangleRenderer.close();
      Object value = null;
      INSTANCE = (HalftoneRectangleRenderer) value;
    }
  }

  public void beginGuiFrame() {
    this.halftoneRectangleCommands.clear();
    this.enabled = false;
  }

  public void prepareBuffers() {
    if (!this.halftoneRectangleCommands.isEmpty()) {
      if (this.enabled) {
        GpuBuffer gpuBuffer2 = this.ensureWritableParamsBuffer();
        if (gpuBuffer2 == null) {
          return;
        }
        try (MemoryStack memoryStack = MemoryStack.stackPush()) {
          var halftoneRectangleCommands2 = this.halftoneRectangleCommands;
          MemoryStack memoryStack2 = memoryStack;
          ByteBuffer source = this.calloc(memoryStack2, halftoneRectangleCommands2);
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

  public void draw(DrawContext drawContext2, HalftoneRectangleCommand halftoneRectangleCommand) {
    this.beginFrame(drawContext2);
    this.enqueue(halftoneRectangleCommand);
    this.flush();
  }

  public void bindParams(RenderPass waterclient_currentRenderPass) {
    if (waterclient_currentRenderPass != null) {
      if (!this.halftoneRectangleCommands.isEmpty()) {
        GpuBuffer buffer = this.ensureParamsBuffer();
        if (buffer != null) {
          waterclient_currentRenderPass.setUniform("HalftoneRectangleParamsArray", buffer);
        }
        return;
      }
    }
  }

  public boolean isHalftoneRectanglePipeline(RenderPipeline renderPipeline) {
    return renderPipeline == pipeline;
  }

  private GpuBuffer ensureWritableParamsBuffer() {
    if (this.gpuBuffer != null) {
      if (!this.gpuBuffer.isClosed()) {
        if (this.gpuBuffer.size() >= 49152L) {
          return this.gpuBuffer;
        }
      }
    }
    this.resetGpuBuffer();
    try {
      this.gpuBuffer =
          RenderSystem.getDevice()
              .createBuffer(() -> "waterclient_rect_halftone_params", 136, 49152L);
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
    ByteBuffer byteBuffer = memoryStack.calloc(49152);
    for (int index = 0; index < list.size(); index++) {
      HalftoneRectangleCommand halftoneRectangleCommand =
          (HalftoneRectangleCommand) list.get(index);
      int intValue = index * 8 * 4 * 4;
      byteBuffer.putFloat(intValue, halftoneRectangleCommand.radiusTopLeft());
      byteBuffer.putFloat(intValue + 4, halftoneRectangleCommand.radiusTopRight());
      byteBuffer.putFloat(intValue + 8, halftoneRectangleCommand.radiusBottomRight());
      byteBuffer.putFloat(intValue + 12, halftoneRectangleCommand.radiusBottomLeft());
      byteBuffer.putFloat(intValue + 16, halftoneRectangleCommand.width());
      byteBuffer.putFloat(intValue + 20, halftoneRectangleCommand.height());
      byteBuffer.putFloat(intValue + 24, halftoneRectangleCommand.smoothness());
      byteBuffer.putFloat(intValue + 28, halftoneRectangleCommand.dotSize());
      int intValue2 = intValue + 32;
      int intValue3 = halftoneRectangleCommand.colorTopLeft();
      ByteBuffer byteBuffer2 = byteBuffer;
      applyHalftoneRectangleRenderer(byteBuffer, intValue2, intValue3);
      intValue2 = intValue + 48;
      int intValue5 = halftoneRectangleCommand.colorTopRight();
      byteBuffer2 = byteBuffer;
      applyHalftoneRectangleRenderer(byteBuffer, intValue2, intValue5);
      intValue2 = intValue + 64;
      int intValue7 = halftoneRectangleCommand.colorBottomRight();
      byteBuffer2 = byteBuffer;
      applyHalftoneRectangleRenderer(byteBuffer, intValue2, intValue7);
      intValue2 = intValue + 80;
      int intValue9 = halftoneRectangleCommand.colorBottomLeft();
      byteBuffer2 = byteBuffer;
      applyHalftoneRectangleRenderer(byteBuffer, intValue2, intValue9);
      intValue2 = intValue + 96;
      int intValue11 = halftoneRectangleCommand.dotColor();
      byteBuffer2 = byteBuffer;
      applyHalftoneRectangleRenderer(byteBuffer, intValue2, intValue11);
      byteBuffer.putFloat(intValue + 112, halftoneRectangleCommand.dotSpacing());
      byteBuffer.putFloat(intValue + 116, halftoneRectangleCommand.x());
      byteBuffer.putFloat(intValue + 120, halftoneRectangleCommand.y());
      byteBuffer.putFloat(intValue + 124, 0.0F);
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
      var halftoneRectangleCommands2 = this.halftoneRectangleCommands;
      MemoryStack memoryStack2 = memoryStack;
      ByteBuffer data = this.calloc(memoryStack2, halftoneRectangleCommands2);
      this.gpuBuffer =
          RenderSystem.getDevice()
              .createBuffer(() -> "waterclient_rect_halftone_params", 128, data);
      this.enabled = false;
      return this.gpuBuffer;
    }
  }

  static {
    Builder builder = RenderPipeline.builder();
    builder = builder.withLocation(of("pipeline/rect_halftone"));
    builder = builder.withVertexShader(of("core/rect_halftone"));
    pipeline =
        builder
            .withFragmentShader(of("core/rect_halftone"))
            .withVertexFormat(VertexFormats.POSITION_COLOR_LINE_WIDTH, DrawMode.QUADS)
            .withBlend(BlendFunction.TRANSLUCENT)
            .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
            .withCull(false)
            .withUniform("DynamicTransforms", UniformType.UNIFORM_BUFFER)
            .withUniform("Projection", UniformType.UNIFORM_BUFFER)
            .withUniform("HalftoneRectangleParamsArray", UniformType.UNIFORM_BUFFER)
            .build();
  }

  public static void ensureInitialized() {}
}
