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
import java.util.Arrays;
import java.util.List;
import net.minecraft.client.gl.UniformType;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.util.Identifier;
import org.joml.Matrix3x2f;
import org.lwjgl.system.MemoryStack;
import water.client.mixin.DrawContextMixin;

public final class RectangleRenderer implements AutoCloseable {
  private static volatile RectangleRenderer INSTANCE;
  static final RenderPipeline[] RENDER_PIPELINE_ARRAY = builder();
  public static final RenderPipeline RENDER_PIPELINE = RENDER_PIPELINE_ARRAY[0];
  private final List<List<RectangleCommand>> rectangleCommands = new ArrayList<>();
  private final GpuBuffer[] gpuBufferArray = new GpuBuffer[16];
  private final boolean[] enabledArray = new boolean[16];
  private int count;
  private int commandSuggestionScroll;
  private DrawContext drawContext;

  private RectangleRenderer() {}

  public void flush() {
    Object value = null;
    this.drawContext = (DrawContext) value;
  }

  private static float max(float floatValue, float floatValue2) {
    return Math.max(0.0F, Math.min(floatValue2, floatValue));
  }

  public static RectangleRenderer getRectangleRenderer() {
    RectangleRenderer rectangleRenderer = INSTANCE;
    if (rectangleRenderer != null) {
      return rectangleRenderer;
    }
    synchronized (RectangleRenderer.class) {
      rectangleRenderer = INSTANCE;
      if (rectangleRenderer != null) {
        return rectangleRenderer;
      }
      INSTANCE = (rectangleRenderer = new RectangleRenderer());
      return rectangleRenderer;
    }
  }

  @Override
  public void close() {
    for (List list : this.rectangleCommands) {
      list.clear();
    }
    Object value = null;
    this.drawContext = (DrawContext) value;
    int index = 0;
    while (true) {
      if (index >= this.gpuBufferArray.length) {
        return;
      }
      if (this.gpuBufferArray[index] != null) {
        this.gpuBufferArray[index].close();
        this.gpuBufferArray[index] = null;
      }
      index++;
    }
  }

  private static Identifier of(String path) {
    return Identifier.of("waterclient", path);
  }

  public void enqueue(RectangleCommand rectangleCommand) {
    DrawContext drawContext2 = this.drawContext;
    this.getMatrices(drawContext2, rectangleCommand);
  }

  private void getMatrices(DrawContext drawContext2, RectangleCommand rectangleCommand) {
    if (drawContext2 != null && rectangleCommand != null && rectangleCommand.visible()) {
      try {
        RectangleCommand enabled = this.isEnabled(rectangleCommand);
        Matrix3x2f matrices = GuiTransforms.getMatrices(drawContext2);
        ((DrawContextMixin) drawContext2)
            .waterclient_getGuiRenderState()
            .addSimpleElement(new RectangleRenderState(matrices, enabled, ScissorStack.peek()));
      } catch (RuntimeException failure) {
      }
    }
  }

  private RectangleCommand isEnabled(RectangleCommand rectangleCommand) {
    boolean flag = rectangleCommand.smoothness() < 0.0F;
    float floatValue =
        flag
            ? Float.MAX_VALUE
            : Math.max(0.0F, Math.max(rectangleCommand.width(), rectangleCommand.height()) * 0.5F);
    float scissorCos = 1.0F;
    float scissorSin = 0.0F;
    float scissorX;
    float scissorY;
    float scissorWidth;
    float scissorHeight;
    float scissorRadiusTopLeft;
    float scissorRadiusTopRight;
    float scissorRadiusBottomRight;
    float scissorRadiusBottomLeft;
    if (GuiRenderTransform.isActive()) {
      scissorCos = GuiRenderTransform.getScissorCos();
      scissorSin = GuiRenderTransform.getScissorSin();
      scissorX = GuiRenderTransform.getScissorX();
      scissorY = GuiRenderTransform.getScissorY();
      scissorWidth = GuiRenderTransform.getScissorWidth();
      scissorHeight = GuiRenderTransform.getScissorHeight();
      scissorRadiusTopLeft = GuiRenderTransform.getScissorRadiusTopLeft();
      scissorRadiusTopRight = GuiRenderTransform.getScissorRadiusTopRight();
      scissorRadiusBottomRight = GuiRenderTransform.getScissorRadiusBottomRight();
      scissorRadiusBottomLeft = GuiRenderTransform.getScissorRadiusBottomLeft();
    } else {
      scissorX = rectangleCommand.scissorX();
      scissorY = rectangleCommand.scissorY();
      scissorWidth = rectangleCommand.scissorWidth();
      scissorHeight = rectangleCommand.scissorHeight();
      scissorRadiusTopLeft = rectangleCommand.scissorRadiusTopLeft();
      scissorRadiusTopRight = rectangleCommand.scissorRadiusTopRight();
      scissorRadiusBottomRight = rectangleCommand.scissorRadiusBottomRight();
      scissorRadiusBottomLeft = rectangleCommand.scissorRadiusBottomLeft();
    }
    float x = rectangleCommand.x();
    float y = rectangleCommand.y();
    float width = rectangleCommand.width();
    float height = rectangleCommand.height();
    float radiusTopLeft = rectangleCommand.radiusTopLeft();
    radiusTopLeft = max(radiusTopLeft, floatValue);
    float radiusTopRight = rectangleCommand.radiusTopRight();
    radiusTopRight = max(radiusTopRight, floatValue);
    float radiusBottomRight = rectangleCommand.radiusBottomRight();
    radiusBottomRight = max(radiusBottomRight, floatValue);
    float floatValue5 = rectangleCommand.radiusBottomLeft();
    return new RectangleCommand(
        x,
        y,
        width,
        height,
        radiusTopLeft,
        radiusTopRight,
        radiusBottomRight,
        max(floatValue5, floatValue),
        rectangleCommand.colorTopLeft(),
        rectangleCommand.colorTopRight(),
        rectangleCommand.colorBottomRight(),
        rectangleCommand.colorBottomLeft(),
        rectangleCommand.smoothness(),
        scissorX,
        scissorY,
        scissorWidth,
        scissorHeight,
        scissorRadiusTopLeft,
        scissorRadiusTopRight,
        scissorRadiusBottomRight,
        scissorRadiusBottomLeft,
        rectangleCommand.paletteMode(),
        rectangleCommand.paletteTint(),
        rectangleCommand.paletteAlpha(),
        scissorCos,
        scissorSin);
  }

  int reserve(RectangleCommand rectangleCommand) {
    int count2 = this.count;
    if (count2 >= 7168) {
      return -1;
    }
    int index = count2 / 448;
    while (true) {
      if (this.rectangleCommands.size() > index) {
        this.rectangleCommands.get(index).add(rectangleCommand);
        this.enabledArray[index] = true;
        this.count = (count2 + 1);
        return count2;
      }
      this.rectangleCommands.add(new ArrayList<>(448));
    }
  }

  private static void applyRectangleRenderer(ByteBuffer byteBuffer, int intValue, int intValue2) {
    byteBuffer.putFloat(intValue, (intValue2 >>> 16 & 0xFF) / 255.0F);
    byteBuffer.putFloat(intValue + 4, (intValue2 >>> 8 & 0xFF) / 255.0F);
    byteBuffer.putFloat(intValue + 8, (intValue2 & 0xFF) / 255.0F);
    byteBuffer.putFloat(intValue + 12, (intValue2 >>> 24 & 0xFF) / 255.0F);
  }

  public static void resetINSTANCE() {
    RectangleRenderer rectangleRenderer = INSTANCE;
    if (rectangleRenderer != null) {
      rectangleRenderer.close();
      Object value = null;
      INSTANCE = (RectangleRenderer) value;
    }
  }

  public void beginGuiFrame() {
    for (List list : this.rectangleCommands) {
      list.clear();
    }
    Arrays.fill(this.enabledArray, false);
    this.count = 0;
    this.commandSuggestionScroll = 0;
  }

  public boolean isRectanglePipeline(RenderPipeline renderPipeline) {
    for (int index = 0; index < RENDER_PIPELINE_ARRAY.length; index++) {
      if (renderPipeline == RENDER_PIPELINE_ARRAY[index]) {
        this.commandSuggestionScroll = index;
        return true;
      }
    }
    return false;
  }

  public void prepareBuffers() {
    int index = 0;
    while (true) {
      if (index >= this.rectangleCommands.size()) {
        return;
      }
      if (this.enabledArray[index]) {
        if (!this.rectangleCommands.get(index).isEmpty()) {
          this.ensurePageBuffer(index);
        }
      }
      index++;
    }
  }

  public void beginFrame(DrawContext drawContext2) {
    this.drawContext = drawContext2;
  }

  public void draw(DrawContext drawContext2, RectangleCommand rectangleCommand) {
    this.beginFrame(drawContext2);
    this.enqueue(rectangleCommand);
    this.flush();
  }

  public void bindParams(RenderPass waterclient_currentRenderPass) {
    if (waterclient_currentRenderPass != null) {
      int commandSuggestionScroll2 = this.commandSuggestionScroll;
      if (commandSuggestionScroll2 >= 0) {
        if (commandSuggestionScroll2 < this.rectangleCommands.size()) {
          if (!this.rectangleCommands.get(commandSuggestionScroll2).isEmpty()) {
            GpuBuffer buffer = this.ensurePageBuffer(commandSuggestionScroll2);
            if (buffer != null) {
              waterclient_currentRenderPass.setUniform("RectangleParamsArray", buffer);
            }
            GpuBuffer buffer2;
            if ((buffer2 = ClientPaletteBuffer.ensureBufferForClientPaletteBuffer()) != null) {
              waterclient_currentRenderPass.setUniform("PaletteParams", buffer2);
            }
            return;
          }
        }
      }
    }
  }

  private ByteBuffer calloc(MemoryStack memoryStack, List list) {
    ByteBuffer byteBuffer = memoryStack.calloc(64512);
    for (int index = 0; index < list.size(); index++) {
      RectangleCommand rectangleCommand = (RectangleCommand) list.get(index);
      int intValue = index * 9 * 4 * 4;
      byteBuffer.putFloat(intValue, rectangleCommand.radiusTopLeft());
      byteBuffer.putFloat(intValue + 4, rectangleCommand.radiusTopRight());
      byteBuffer.putFloat(intValue + 8, rectangleCommand.radiusBottomRight());
      byteBuffer.putFloat(intValue + 12, rectangleCommand.radiusBottomLeft());
      byteBuffer.putFloat(intValue + 16, rectangleCommand.width());
      byteBuffer.putFloat(intValue + 20, rectangleCommand.height());
      byteBuffer.putFloat(intValue + 24, rectangleCommand.smoothness());
      byteBuffer.putFloat(intValue + 28, rectangleCommand.paletteMode());
      if (rectangleCommand.paletteMode() != 0) {
        byteBuffer.putFloat(intValue + 32, rectangleCommand.paletteTint());
        byteBuffer.putFloat(intValue + 36, rectangleCommand.paletteAlpha());
      } else {
        int intValue2 = intValue + 32;
        int intValue3 = rectangleCommand.colorTopLeft();
        ByteBuffer byteBuffer2 = byteBuffer;
        applyRectangleRenderer(byteBuffer, intValue2, intValue3);
        intValue2 = intValue + 48;
        int intValue5 = rectangleCommand.colorTopRight();
        byteBuffer2 = byteBuffer;
        applyRectangleRenderer(byteBuffer, intValue2, intValue5);
        intValue2 = intValue + 64;
        int intValue7 = rectangleCommand.colorBottomRight();
        byteBuffer2 = byteBuffer;
        applyRectangleRenderer(byteBuffer, intValue2, intValue7);
        intValue2 = intValue + 80;
        int intValue9 = rectangleCommand.colorBottomLeft();
        byteBuffer2 = byteBuffer;
        applyRectangleRenderer(byteBuffer, intValue2, intValue9);
      }
      byteBuffer.putFloat(intValue + 96, rectangleCommand.scissorX());
      byteBuffer.putFloat(intValue + 100, rectangleCommand.scissorY());
      byteBuffer.putFloat(intValue + 104, rectangleCommand.scissorWidth());
      byteBuffer.putFloat(intValue + 108, rectangleCommand.scissorHeight());
      byteBuffer.putFloat(intValue + 112, rectangleCommand.scissorRadiusTopLeft());
      byteBuffer.putFloat(intValue + 116, rectangleCommand.scissorRadiusTopRight());
      byteBuffer.putFloat(intValue + 120, rectangleCommand.scissorRadiusBottomRight());
      byteBuffer.putFloat(intValue + 124, rectangleCommand.scissorRadiusBottomLeft());
      byteBuffer.putFloat(intValue + 128, rectangleCommand.scissorCos());
      byteBuffer.putFloat(intValue + 132, rectangleCommand.scissorSin());
      byteBuffer.putFloat(intValue + 136, 0.0F);
      byteBuffer.putFloat(intValue + 140, 0.0F);
    }
    byteBuffer.position(0);
    return byteBuffer;
  }

  private GpuBuffer ensurePageBuffer(int commandSuggestionScroll2) {
    GpuBuffer gpuBuffer = this.gpuBufferArray[commandSuggestionScroll2];
    if (gpuBuffer == null || gpuBuffer.isClosed() || gpuBuffer.size() < 64512L) {
      if (gpuBuffer != null && !gpuBuffer.isClosed()) {
        gpuBuffer.close();
      }
      try {
        gpuBuffer =
            RenderSystem.getDevice()
                .createBuffer(() -> "waterclient_rect_default_params", 136, 64512L);
      } catch (RuntimeException failure) {
        this.gpuBufferArray[commandSuggestionScroll2] = null;
        return null;
      }
      this.gpuBufferArray[commandSuggestionScroll2] = gpuBuffer;
      this.enabledArray[commandSuggestionScroll2] = true;
    }
    if (this.enabledArray[commandSuggestionScroll2]) {
      try (MemoryStack memoryStack = MemoryStack.stackPush()) {
        var list = this.rectangleCommands.get(commandSuggestionScroll2);
        MemoryStack memoryStack2 = memoryStack;
        ByteBuffer source = this.calloc(memoryStack2, list);
        RenderSystem.getDevice()
            .createCommandEncoder()
            .writeToBuffer(gpuBuffer.slice(0L, source.remaining()), source);
        this.enabledArray[commandSuggestionScroll2] = false;
      } catch (RuntimeException failure2) {
        this.enabledArray[commandSuggestionScroll2] = true;
      }
    }
    return gpuBuffer;
  }

  private static RenderPipeline[] builder() {
    RenderPipeline[] renderPipelineArray = new RenderPipeline[16];
    for (int index = 0; index < 16; index++) {
      Builder builder2 = RenderPipeline.builder();
      String path = index == 0 ? "pipeline/rect_default" : "pipeline/rect_default_" + index;
      builder2 = builder2.withLocation(of(path));
      builder2 = builder2.withVertexShader(of("core/rect_default"));
      renderPipelineArray[index] =
          builder2
              .withFragmentShader(of("core/rect_default"))
              .withVertexFormat(VertexFormats.POSITION_COLOR_LINE_WIDTH, DrawMode.QUADS)
              .withBlend(BlendFunction.TRANSLUCENT)
              .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
              .withCull(false)
              .withUniform("DynamicTransforms", UniformType.UNIFORM_BUFFER)
              .withUniform("Projection", UniformType.UNIFORM_BUFFER)
              .withUniform("RectangleParamsArray", UniformType.UNIFORM_BUFFER)
              .withUniform("PaletteParams", UniformType.UNIFORM_BUFFER)
              .build();
    }
    return renderPipelineArray;
  }

  static int computeCount(int intValue) {
    return intValue / 448;
  }

  static int computeCountWithCount(int intValue) {
    return intValue % 448;
  }
}
