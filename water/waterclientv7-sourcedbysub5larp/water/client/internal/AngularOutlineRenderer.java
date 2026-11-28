package water.client.internal;

import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderPipeline.Builder;
import com.mojang.blaze3d.platform.DepthTestFunction;
import com.mojang.blaze3d.systems.CommandEncoder;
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

public final class AngularOutlineRenderer implements AutoCloseable {
  private static volatile AngularOutlineRenderer INSTANCE;
  public static final RenderPipeline pipeline;
  private final List<AngularOutlineCommand> angularOutlineCommands = new ArrayList<>(64);
  private DrawContext drawContext;
  private GpuBuffer buffer;
  private GpuBuffer bufferGpuBuffer;
  private boolean enabled;

  private AngularOutlineRenderer() {
    this.enabled = true;
  }

  public void flush() {
    Object value = null;
    this.drawContext = (DrawContext) value;
  }

  private static float max(float floatValue, float floatValue2) {
    return Math.max(0.0F, Math.min(floatValue2, floatValue));
  }

  public static AngularOutlineRenderer getAngularOutlineRenderer() {
    AngularOutlineRenderer angularOutlineRenderer = INSTANCE;
    if (angularOutlineRenderer != null) {
      return angularOutlineRenderer;
    }
    synchronized (AngularOutlineRenderer.class) {
      angularOutlineRenderer = INSTANCE;
      if (angularOutlineRenderer != null) {
        return angularOutlineRenderer;
      }
      INSTANCE = (angularOutlineRenderer = new AngularOutlineRenderer());
      return angularOutlineRenderer;
    }
  }

  @Override
  public void close() {
    this.angularOutlineCommands.clear();
    Object value = null;
    this.drawContext = (DrawContext) value;
    this.resetBuffer();
  }

  private static Identifier of(String path) {
    return Identifier.of("waterclient", path);
  }

  public void enqueue(AngularOutlineCommand angularOutlineCommand) {
    this.submit(this.drawContext, angularOutlineCommand);
  }

  public void submit(DrawContext drawContext2, AngularOutlineCommand angularOutlineCommand) {
    if (drawContext2 != null && angularOutlineCommand != null && angularOutlineCommand.visible()) {
      try {
        AngularOutlineCommand angularOutlineCommand2 =
            this.computeAngularOutlineCommand(angularOutlineCommand);
        Matrix3x2f matrices = GuiTransforms.getMatrices(drawContext2);
        ((DrawContextMixin) drawContext2)
            .waterclient_getGuiRenderState()
            .addSimpleElement(new AngularOutlineRenderState(matrices, angularOutlineCommand2));
      } catch (RuntimeException failure) {
      }
    }
  }

  private AngularOutlineCommand computeAngularOutlineCommand(
      AngularOutlineCommand angularOutlineCommand) {
    float floatValue =
        Math.max(
            0.0F, Math.min(angularOutlineCommand.width(), angularOutlineCommand.height()) * 0.5F);
    float floatValue2 =
        Math.max(
            0.0F, Math.min(angularOutlineCommand.width(), angularOutlineCommand.height()) * 0.5F);
    float x = angularOutlineCommand.x();
    float y = angularOutlineCommand.y();
    float width = angularOutlineCommand.width();
    float height = angularOutlineCommand.height();
    float radiusTopLeft = angularOutlineCommand.radiusTopLeft();
    radiusTopLeft = max(radiusTopLeft, floatValue);
    float radiusTopRight = angularOutlineCommand.radiusTopRight();
    radiusTopRight = max(radiusTopRight, floatValue);
    float radiusBottomRight = angularOutlineCommand.radiusBottomRight();
    radiusBottomRight = max(radiusBottomRight, floatValue);
    float radiusBottomLeft = angularOutlineCommand.radiusBottomLeft();
    radiusBottomLeft = max(radiusBottomLeft, floatValue);
    float floatValue7 = angularOutlineCommand.thickness();
    return new AngularOutlineCommand(
        x,
        y,
        width,
        height,
        radiusTopLeft,
        radiusTopRight,
        radiusBottomRight,
        radiusBottomLeft,
        max(floatValue7, floatValue2),
        angularOutlineCommand.defaultColor(),
        Math.max(angularOutlineCommand.smoothness(), 0.0F),
        Math.max(angularOutlineCommand.blendDegrees(), 0.0F),
        angularOutlineCommand.angleOffsetDegrees(),
        angularOutlineCommand.ranges());
  }

  int reserve(AngularOutlineCommand angularOutlineCommand) {
    int size = this.angularOutlineCommands.size();
    if (size == 256) {
      return -1;
    }
    this.angularOutlineCommands.add(angularOutlineCommand);
    this.enabled = true;
    return size;
  }

  private static void applyAngularOutlineRenderer(
      ByteBuffer byteBuffer, int intValue, int intValue2) {
    byteBuffer.putFloat(intValue, (intValue2 >>> 16 & 0xFF) / 255.0F);
    byteBuffer.putFloat(intValue + 4, (intValue2 >>> 8 & 0xFF) / 255.0F);
    byteBuffer.putFloat(intValue + 8, (intValue2 & 0xFF) / 255.0F);
    byteBuffer.putFloat(intValue + 12, (intValue2 >>> 24 & 0xFF) / 255.0F);
  }

  public static void resetINSTANCE() {
    AngularOutlineRenderer angularOutlineRenderer = INSTANCE;
    if (angularOutlineRenderer != null) {
      angularOutlineRenderer.close();
      Object value = null;
      INSTANCE = (AngularOutlineRenderer) value;
    }
  }

  public void beginGuiFrame() {
    this.angularOutlineCommands.clear();
    this.enabled = false;
  }

  public void prepareBuffers() {
    if (!this.angularOutlineCommands.isEmpty()) {
      if (this.enabled) {
        if (!this.ensureWritableBuffers()) {
          return;
        }
        try (MemoryStack memoryStack = MemoryStack.stackPush()) {
          ByteBuffer source = memoryStack.calloc(16384);
          ByteBuffer source2 = memoryStack.calloc(49152);
          var angularOutlineCommands2 = this.angularOutlineCommands;
          this.applyAngularOutlineRenderer(source, source2, angularOutlineCommands2);
          CommandEncoder commandEncoder = RenderSystem.getDevice().createCommandEncoder();
          commandEncoder.writeToBuffer(this.buffer.slice(0L, source.remaining()), source);
          CommandEncoder commandEncoder2 = RenderSystem.getDevice().createCommandEncoder();
          commandEncoder2.writeToBuffer(
              this.bufferGpuBuffer.slice(0L, source2.remaining()), source2);
          this.enabled = false;
        } catch (RuntimeException failure) {
          this.enabled = true;
        }
        return;
      }
    }
  }

  public boolean isOutline360Pipeline(RenderPipeline renderPipeline) {
    return renderPipeline == pipeline;
  }

  public void beginFrame(DrawContext drawContext2) {
    this.drawContext = drawContext2;
  }

  public void draw(DrawContext drawContext2, AngularOutlineCommand angularOutlineCommand) {
    this.beginFrame(drawContext2);
    this.enqueue(angularOutlineCommand);
    this.flush();
  }

  public void bindParams(RenderPass waterclient_currentRenderPass) {
    if (waterclient_currentRenderPass != null) {
      if (!this.angularOutlineCommands.isEmpty()) {
        this.ensureBuffers();
        if (this.buffer != null) {
          waterclient_currentRenderPass.setUniform("Outline360ParamsArray", this.buffer);
        }
        if (this.bufferGpuBuffer != null) {
          waterclient_currentRenderPass.setUniform("Outline360RangesArray", this.bufferGpuBuffer);
        }
        return;
      }
    }
  }

  private void applyAngularOutlineRenderer(
      ByteBuffer byteBuffer, ByteBuffer byteBuffer2, List list) {
    int intValue = 0;
    for (int index = 0; index < list.size(); index++) {
      AngularOutlineCommand angularOutlineCommand = (AngularOutlineCommand) list.get(index);
      int intValue2 = index * 4 * 4 * 4;
      int intValue3 = Math.min(angularOutlineCommand.ranges().size(), 1024 - intValue);
      byteBuffer.putFloat(intValue2, angularOutlineCommand.radiusTopLeft());
      byteBuffer.putFloat(intValue2 + 4, angularOutlineCommand.radiusTopRight());
      byteBuffer.putFloat(intValue2 + 8, angularOutlineCommand.radiusBottomRight());
      byteBuffer.putFloat(intValue2 + 12, angularOutlineCommand.radiusBottomLeft());
      byteBuffer.putFloat(intValue2 + 16, angularOutlineCommand.width());
      byteBuffer.putFloat(intValue2 + 20, angularOutlineCommand.height());
      byteBuffer.putFloat(intValue2 + 24, angularOutlineCommand.thickness());
      byteBuffer.putFloat(intValue2 + 28, angularOutlineCommand.smoothness());
      int intValue4 = intValue2 + 32;
      int intValue5 = angularOutlineCommand.defaultColor();
      ByteBuffer byteBuffer3 = byteBuffer;
      applyAngularOutlineRenderer(byteBuffer, intValue4, intValue5);
      byteBuffer.putFloat(intValue2 + 48, intValue);
      byteBuffer.putFloat(intValue2 + 52, intValue3);
      byteBuffer.putFloat(intValue2 + 56, angularOutlineCommand.blendDegrees());
      byteBuffer.putFloat(intValue2 + 60, angularOutlineCommand.angleOffsetDegrees());
      for (int index2 = 0; index2 < intValue3; index2++) {
        OutlineColorRange outlineColorRange = angularOutlineCommand.ranges().get(index2);
        int intValue7 = (intValue + index2) * 3 * 4 * 4;
        byteBuffer2.putFloat(intValue7, outlineColorRange.startDegrees());
        byteBuffer2.putFloat(intValue7 + 4, outlineColorRange.endDegrees());
        byteBuffer2.putFloat(intValue7 + 8, outlineColorRange.blendStartDegrees());
        byteBuffer2.putFloat(intValue7 + 12, outlineColorRange.blendEndDegrees());
        intValue4 = intValue7 + 16;
        int intValue8 = outlineColorRange.color();
        byteBuffer3 = byteBuffer2;
        applyAngularOutlineRenderer(byteBuffer2, intValue4, intValue8);
        intValue4 = intValue7 + 32;
        int intValue10 = outlineColorRange.colorEnd();
        byteBuffer3 = byteBuffer2;
        applyAngularOutlineRenderer(byteBuffer2, intValue4, intValue10);
      }
      intValue += intValue3;
    }
    byteBuffer.position(0);
    byteBuffer2.position(0);
  }

  private void ensureBuffers() {
    if (!this.enabled) {
      if (this.buffer != null) {
        if (this.bufferGpuBuffer != null) {
          return;
        }
      }
    }
    this.prepareBuffers();
    if (!this.enabled) {
      if (this.buffer != null) {
        if (this.bufferGpuBuffer != null) {
          return;
        }
      }
    }
    this.resetBuffer();
    try (MemoryStack memoryStack = MemoryStack.stackPush()) {
      ByteBuffer data = memoryStack.calloc(16384);
      ByteBuffer data2 = memoryStack.calloc(49152);
      var angularOutlineCommands2 = this.angularOutlineCommands;
      this.applyAngularOutlineRenderer(data, data2, angularOutlineCommands2);
      this.buffer =
          RenderSystem.getDevice().createBuffer(() -> "waterclient_outline_360_params", 128, data);
      this.bufferGpuBuffer =
          RenderSystem.getDevice().createBuffer(() -> "waterclient_outline_360_ranges", 128, data2);
      this.enabled = false;
    }
  }

  private void resetBuffer() {
    if (this.buffer != null) {
      this.buffer.close();
      Object value = null;
      this.buffer = (GpuBuffer) value;
    }
    if (this.bufferGpuBuffer != null) {
      this.bufferGpuBuffer.close();
      Object value2 = null;
      this.bufferGpuBuffer = (GpuBuffer) value2;
    }
  }

  private boolean ensureWritableBuffers() {
    boolean flag;
    label38:
    {
      if (this.buffer != null) {
        if (!this.buffer.isClosed()) {
          if (this.buffer.size() >= 16384L) {
            flag = true;
            break label38;
          }
        }
      }
      flag = false;
    }
    boolean flag2;
    label32:
    {
      flag2 = flag;
      if (this.bufferGpuBuffer != null) {
        if (!this.bufferGpuBuffer.isClosed()) {
          if (this.bufferGpuBuffer.size() >= 49152L) {
            flag = true;
            break label32;
          }
        }
      }
      flag = false;
    }
    boolean flag3 = flag;
    if (flag2 && flag3) {
      return true;
    }
    this.resetBuffer();
    try {
      this.buffer =
          RenderSystem.getDevice()
              .createBuffer(() -> "waterclient_outline_360_params", 136, 16384L);
      this.bufferGpuBuffer =
          RenderSystem.getDevice()
              .createBuffer(() -> "waterclient_outline_360_ranges", 136, 49152L);
      return true;
    } catch (RuntimeException failure) {
      this.resetBuffer();
      return false;
    }
  }

  static {
    Builder builder = RenderPipeline.builder();
    builder = builder.withLocation(of("pipeline/outline_360"));
    builder = builder.withVertexShader(of("core/outline_360"));
    pipeline =
        builder
            .withFragmentShader(of("core/outline_360"))
            .withVertexFormat(VertexFormats.POSITION_COLOR_LINE_WIDTH, DrawMode.QUADS)
            .withBlend(BlendFunction.TRANSLUCENT)
            .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
            .withCull(false)
            .withUniform("DynamicTransforms", UniformType.UNIFORM_BUFFER)
            .withUniform("Projection", UniformType.UNIFORM_BUFFER)
            .withUniform("Outline360ParamsArray", UniformType.UNIFORM_BUFFER)
            .withUniform("Outline360RangesArray", UniformType.UNIFORM_BUFFER)
            .build();
  }

  public static void ensureInitialized() {}
}
