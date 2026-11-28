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

public final class OutlineRenderer implements AutoCloseable {
  private static volatile OutlineRenderer INSTANCE;
  public static final RenderPipeline pipeline;
  private final List<OutlineCommand> outlineCommands = new ArrayList<>(128);
  private DrawContext drawContext;
  private GpuBuffer gpuBuffer;
  private boolean enabled;

  private OutlineRenderer() {
    this.enabled = true;
  }

  public void flush() {
    Object value = null;
    this.drawContext = (DrawContext) value;
  }

  private static float max(float floatValue, float floatValue2) {
    return Math.max(0.0F, Math.min(floatValue2, floatValue));
  }

  public static OutlineRenderer getOutlineRenderer() {
    OutlineRenderer outlineRenderer = INSTANCE;
    if (outlineRenderer != null) {
      return outlineRenderer;
    }
    synchronized (OutlineRenderer.class) {
      outlineRenderer = INSTANCE;
      if (outlineRenderer != null) {
        return outlineRenderer;
      }
      INSTANCE = (outlineRenderer = new OutlineRenderer());
      return outlineRenderer;
    }
  }

  @Override
  public void close() {
    this.outlineCommands.clear();
    Object value = null;
    this.drawContext = (DrawContext) value;
    this.resetGpuBuffer();
  }

  private static Identifier of(String path) {
    return Identifier.of("waterclient", path);
  }

  public void enqueue(OutlineCommand outlineCommand) {
    DrawContext drawContext2 = this.drawContext;
    this.getMatrices(drawContext2, outlineCommand);
  }

  private void getMatrices(DrawContext drawContext2, OutlineCommand outlineCommand) {
    if (drawContext2 != null && outlineCommand != null && outlineCommand.visible()) {
      try {
        OutlineCommand enabled2 = this.isEnabled(outlineCommand);
        Matrix3x2f matrices = GuiTransforms.getMatrices(drawContext2);
        ((DrawContextMixin) drawContext2)
            .waterclient_getGuiRenderState()
            .addSimpleElement(new OutlineRenderState(matrices, enabled2, ScissorStack.peek()));
      } catch (RuntimeException failure) {
      }
    }
  }

  private OutlineCommand isEnabled(OutlineCommand outlineCommand) {
    float floatValue =
        Math.max(0.0F, Math.max(outlineCommand.width(), outlineCommand.height()) * 0.5F);
    float floatValue2 =
        Math.max(0.0F, Math.min(outlineCommand.width(), outlineCommand.height()) * 0.5F);
    float scissorX = outlineCommand.scissorX();
    float scissorY = outlineCommand.scissorY();
    float scissorWidth = outlineCommand.scissorWidth();
    float scissorHeight = outlineCommand.scissorHeight();
    float scissorRadiusTopLeft = outlineCommand.scissorRadiusTopLeft();
    float scissorRadiusTopRight = outlineCommand.scissorRadiusTopRight();
    float scissorRadiusBottomRight = outlineCommand.scissorRadiusBottomRight();
    float scissorRadiusBottomLeft = outlineCommand.scissorRadiusBottomLeft();
    float scissorCos = outlineCommand.scissorCos();
    float scissorSin = outlineCommand.scissorSin();
    if (GuiRenderTransform.isActive()) {
      scissorX = GuiRenderTransform.getScissorX();
      scissorY = GuiRenderTransform.getScissorY();
      scissorWidth = GuiRenderTransform.getScissorWidth();
      scissorHeight = GuiRenderTransform.getScissorHeight();
      scissorRadiusTopLeft = GuiRenderTransform.getScissorRadiusTopLeft();
      scissorRadiusTopRight = GuiRenderTransform.getScissorRadiusTopRight();
      scissorRadiusBottomRight = GuiRenderTransform.getScissorRadiusBottomRight();
      scissorRadiusBottomLeft = GuiRenderTransform.getScissorRadiusBottomLeft();
      scissorCos = GuiRenderTransform.getScissorCos();
      scissorSin = GuiRenderTransform.getScissorSin();
    }
    float x = outlineCommand.x();
    float y = outlineCommand.y();
    float width = outlineCommand.width();
    float height = outlineCommand.height();
    float radiusTopLeft = outlineCommand.radiusTopLeft();
    radiusTopLeft = max(radiusTopLeft, floatValue);
    float radiusTopRight = outlineCommand.radiusTopRight();
    radiusTopRight = max(radiusTopRight, floatValue);
    float radiusBottomRight = outlineCommand.radiusBottomRight();
    radiusBottomRight = max(radiusBottomRight, floatValue);
    float radiusBottomLeft = outlineCommand.radiusBottomLeft();
    radiusBottomLeft = max(radiusBottomLeft, floatValue);
    float floatValue7 = outlineCommand.thickness();
    return new OutlineCommand(
        x,
        y,
        width,
        height,
        radiusTopLeft,
        radiusTopRight,
        radiusBottomRight,
        radiusBottomLeft,
        max(floatValue7, floatValue2),
        outlineCommand.colorTopLeft(),
        outlineCommand.colorTopRight(),
        outlineCommand.colorBottomRight(),
        outlineCommand.colorBottomLeft(),
        Math.max(outlineCommand.smoothness(), 0.0F),
        scissorX,
        scissorY,
        scissorWidth,
        scissorHeight,
        scissorRadiusTopLeft,
        scissorRadiusTopRight,
        scissorRadiusBottomRight,
        scissorRadiusBottomLeft,
        scissorCos,
        scissorSin);
  }

  int reserve(OutlineCommand outlineCommand) {
    int size = this.outlineCommands.size();
    if (size == 448) {
      return -1;
    }
    this.outlineCommands.add(outlineCommand);
    this.enabled = true;
    return size;
  }

  private static void applyOutlineRenderer(ByteBuffer byteBuffer, int intValue, int intValue2) {
    byteBuffer.putFloat(intValue, (intValue2 >>> 16 & 0xFF) / 255.0F);
    byteBuffer.putFloat(intValue + 4, (intValue2 >>> 8 & 0xFF) / 255.0F);
    byteBuffer.putFloat(intValue + 8, (intValue2 & 0xFF) / 255.0F);
    byteBuffer.putFloat(intValue + 12, (intValue2 >>> 24 & 0xFF) / 255.0F);
  }

  public static void resetINSTANCE() {
    OutlineRenderer outlineRenderer = INSTANCE;
    if (outlineRenderer != null) {
      outlineRenderer.close();
      Object value = null;
      INSTANCE = (OutlineRenderer) value;
    }
  }

  public void beginGuiFrame() {
    this.outlineCommands.clear();
    this.enabled = false;
  }

  public boolean isOutlinePipeline(RenderPipeline renderPipeline) {
    return renderPipeline == pipeline;
  }

  public void prepareBuffers() {
    if (!this.outlineCommands.isEmpty()) {
      if (this.enabled) {
        GpuBuffer gpuBuffer2 = this.ensureWritableParamsBuffer();
        if (gpuBuffer2 == null) {
          return;
        }
        try (MemoryStack memoryStack = MemoryStack.stackPush()) {
          var outlineCommands2 = this.outlineCommands;
          MemoryStack memoryStack2 = memoryStack;
          ByteBuffer source = this.calloc(memoryStack2, outlineCommands2);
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

  public void draw(DrawContext drawContext2, OutlineCommand outlineCommand) {
    this.beginFrame(drawContext2);
    this.enqueue(outlineCommand);
    this.flush();
  }

  public void bindParams(RenderPass waterclient_currentRenderPass) {
    if (waterclient_currentRenderPass != null) {
      if (!this.outlineCommands.isEmpty()) {
        GpuBuffer buffer = this.ensureParamsBuffer();
        if (buffer != null) {
          waterclient_currentRenderPass.setUniform("OutlineParamsArray", buffer);
        }
        return;
      }
    }
  }

  private GpuBuffer ensureWritableParamsBuffer() {
    if (this.gpuBuffer != null) {
      if (!this.gpuBuffer.isClosed()) {
        if (this.gpuBuffer.size() >= 64512L) {
          return this.gpuBuffer;
        }
      }
    }
    this.resetGpuBuffer();
    try {
      this.gpuBuffer =
          RenderSystem.getDevice()
              .createBuffer(() -> "waterclient_outline_default_params", 136, 64512L);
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
    ByteBuffer byteBuffer = memoryStack.calloc(64512);
    for (int index = 0; index < list.size(); index++) {
      OutlineCommand outlineCommand = (OutlineCommand) list.get(index);
      int intValue = index * 9 * 4 * 4;
      byteBuffer.putFloat(intValue, outlineCommand.radiusTopLeft());
      byteBuffer.putFloat(intValue + 4, outlineCommand.radiusTopRight());
      byteBuffer.putFloat(intValue + 8, outlineCommand.radiusBottomRight());
      byteBuffer.putFloat(intValue + 12, outlineCommand.radiusBottomLeft());
      byteBuffer.putFloat(intValue + 16, outlineCommand.width());
      byteBuffer.putFloat(intValue + 20, outlineCommand.height());
      byteBuffer.putFloat(intValue + 24, outlineCommand.thickness());
      byteBuffer.putFloat(intValue + 28, outlineCommand.smoothness());
      int intValue2 = intValue + 32;
      int intValue3 = outlineCommand.colorTopLeft();
      ByteBuffer byteBuffer2 = byteBuffer;
      applyOutlineRenderer(byteBuffer, intValue2, intValue3);
      intValue2 = intValue + 48;
      int intValue5 = outlineCommand.colorTopRight();
      byteBuffer2 = byteBuffer;
      applyOutlineRenderer(byteBuffer, intValue2, intValue5);
      intValue2 = intValue + 64;
      int intValue7 = outlineCommand.colorBottomRight();
      byteBuffer2 = byteBuffer;
      applyOutlineRenderer(byteBuffer, intValue2, intValue7);
      intValue2 = intValue + 80;
      int intValue9 = outlineCommand.colorBottomLeft();
      byteBuffer2 = byteBuffer;
      applyOutlineRenderer(byteBuffer, intValue2, intValue9);
      byteBuffer.putFloat(intValue + 96, outlineCommand.scissorX());
      byteBuffer.putFloat(intValue + 100, outlineCommand.scissorY());
      byteBuffer.putFloat(intValue + 104, outlineCommand.scissorWidth());
      byteBuffer.putFloat(intValue + 108, outlineCommand.scissorHeight());
      byteBuffer.putFloat(intValue + 112, outlineCommand.scissorRadiusTopLeft());
      byteBuffer.putFloat(intValue + 116, outlineCommand.scissorRadiusTopRight());
      byteBuffer.putFloat(intValue + 120, outlineCommand.scissorRadiusBottomRight());
      byteBuffer.putFloat(intValue + 124, outlineCommand.scissorRadiusBottomLeft());
      byteBuffer.putFloat(intValue + 128, outlineCommand.scissorCos());
      byteBuffer.putFloat(intValue + 132, outlineCommand.scissorSin());
      byteBuffer.putFloat(intValue + 136, 0.0F);
      byteBuffer.putFloat(intValue + 140, 0.0F);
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
      var outlineCommands2 = this.outlineCommands;
      MemoryStack memoryStack2 = memoryStack;
      ByteBuffer data = this.calloc(memoryStack2, outlineCommands2);
      this.gpuBuffer =
          RenderSystem.getDevice()
              .createBuffer(() -> "waterclient_outline_default_params", 128, data);
      this.enabled = false;
      return this.gpuBuffer;
    }
  }

  static {
    Builder builder = RenderPipeline.builder();
    builder = builder.withLocation(of("pipeline/outline_default"));
    builder = builder.withVertexShader(of("core/outline_default"));
    pipeline =
        builder
            .withFragmentShader(of("core/outline_default"))
            .withVertexFormat(VertexFormats.POSITION_COLOR_LINE_WIDTH, DrawMode.QUADS)
            .withBlend(BlendFunction.TRANSLUCENT)
            .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
            .withCull(false)
            .withUniform("DynamicTransforms", UniformType.UNIFORM_BUFFER)
            .withUniform("Projection", UniformType.UNIFORM_BUFFER)
            .withUniform("OutlineParamsArray", UniformType.UNIFORM_BUFFER)
            .build();
  }

  public static void ensureInitialized() {}
}
