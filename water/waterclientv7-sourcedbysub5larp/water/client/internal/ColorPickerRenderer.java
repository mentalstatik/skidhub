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

public final class ColorPickerRenderer implements AutoCloseable {
  private static volatile ColorPickerRenderer INSTANCE;
  public static final RenderPipeline pipeline;
  private final List<ColorPickerCommand> colorPickerCommands = new ArrayList<>(64);
  private DrawContext drawContext;
  private GpuBuffer gpuBuffer;
  private boolean enabled;

  private ColorPickerRenderer() {
    this.enabled = true;
  }

  public void flush() {
    Object value = null;
    this.drawContext = (DrawContext) value;
  }

  public static ColorPickerRenderer getColorPickerRenderer() {
    ColorPickerRenderer colorPickerRenderer = INSTANCE;
    if (colorPickerRenderer != null) {
      return colorPickerRenderer;
    }
    synchronized (ColorPickerRenderer.class) {
      colorPickerRenderer = INSTANCE;
      if (colorPickerRenderer != null) {
        return colorPickerRenderer;
      }
      INSTANCE = (colorPickerRenderer = new ColorPickerRenderer());
      return colorPickerRenderer;
    }
  }

  @Override
  public void close() {
    this.colorPickerCommands.clear();
    Object value = null;
    this.drawContext = (DrawContext) value;
    this.resetGpuBuffer();
  }

  private static Identifier of(String path) {
    return Identifier.of("waterclient", path);
  }

  public void enqueue(ColorPickerCommand colorPickerCommand) {
    DrawContext drawContext2 = this.drawContext;
    this.getMatrices(drawContext2, colorPickerCommand);
  }

  private void getMatrices(DrawContext drawContext2, ColorPickerCommand colorPickerCommand) {
    if (drawContext2 != null && colorPickerCommand != null && colorPickerCommand.visible()) {
      try {
        Matrix3x2f matrices = GuiTransforms.getMatrices(drawContext2);
        ((DrawContextMixin) drawContext2)
            .waterclient_getGuiRenderState()
            .addSimpleElement(
                new ColorPickerRenderState(matrices, colorPickerCommand, ScissorStack.peek()));
      } catch (RuntimeException failure) {
      }
    }
  }

  int reserve(ColorPickerCommand colorPickerCommand) {
    int size = this.colorPickerCommands.size();
    if (size == 256) {
      return -1;
    }
    this.colorPickerCommands.add(colorPickerCommand);
    this.enabled = true;
    return size;
  }

  private static void applyColorPickerRenderer(ByteBuffer byteBuffer, int intValue, int intValue2) {
    byteBuffer.putFloat(intValue, (intValue2 >>> 16 & 0xFF) / 255.0F);
    byteBuffer.putFloat(intValue + 4, (intValue2 >>> 8 & 0xFF) / 255.0F);
    byteBuffer.putFloat(intValue + 8, (intValue2 & 0xFF) / 255.0F);
    byteBuffer.putFloat(intValue + 12, (intValue2 >>> 24 & 0xFF) / 255.0F);
  }

  public static void resetINSTANCE() {
    ColorPickerRenderer colorPickerRenderer = INSTANCE;
    if (colorPickerRenderer != null) {
      colorPickerRenderer.close();
      Object value = null;
      INSTANCE = (ColorPickerRenderer) value;
    }
  }

  public void beginGuiFrame() {
    this.colorPickerCommands.clear();
    this.enabled = false;
  }

  public boolean isPickerPipeline(RenderPipeline renderPipeline) {
    return renderPipeline == pipeline;
  }

  public void prepareBuffers() {
    if (!this.colorPickerCommands.isEmpty()) {
      if (this.enabled) {
        GpuBuffer gpuBuffer2 = this.ensureWritableParamsBuffer();
        if (gpuBuffer2 == null) {
          return;
        }
        try (MemoryStack memoryStack = MemoryStack.stackPush()) {
          var colorPickerCommands2 = this.colorPickerCommands;
          MemoryStack memoryStack2 = memoryStack;
          ByteBuffer source = this.calloc(memoryStack2, colorPickerCommands2);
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

  public void draw(DrawContext drawContext2, ColorPickerCommand colorPickerCommand) {
    this.beginFrame(drawContext2);
    this.enqueue(colorPickerCommand);
    this.flush();
  }

  public void bindParams(RenderPass waterclient_currentRenderPass) {
    if (waterclient_currentRenderPass != null) {
      if (!this.colorPickerCommands.isEmpty()) {
        GpuBuffer buffer = this.ensureParamsBuffer();
        if (buffer != null) {
          waterclient_currentRenderPass.setUniform("PickerParamsArray", buffer);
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
          RenderSystem.getDevice().createBuffer(() -> "waterclient_picker_params", 136, 12288L);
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
    for (int index = 0; index < list.size(); index++) {
      ColorPickerCommand colorPickerCommand = (ColorPickerCommand) list.get(index);
      int intValue = index * 3 * 4 * 4;
      byteBuffer.putFloat(intValue, colorPickerCommand.mode());
      byteBuffer.putFloat(intValue + 4, Math.max(colorPickerCommand.radius(), 0.0F));
      byteBuffer.putFloat(intValue + 8, Math.max(colorPickerCommand.smoothness(), 0.5F));
      byteBuffer.putFloat(
          intValue + 12, Math.max(0.0F, Math.min(1.0F, colorPickerCommand.alpha())));
      byteBuffer.putFloat(intValue + 16, colorPickerCommand.w());
      byteBuffer.putFloat(intValue + 20, colorPickerCommand.h());
      byteBuffer.putFloat(intValue + 24, Math.max(colorPickerCommand.checkerPx(), 1.0F));
      byteBuffer.putFloat(intValue + 28, 0.0F);
      int intValue2 = colorPickerCommand.solidColor();
      applyColorPickerRenderer(byteBuffer, (intValue + 32), intValue2);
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
      var colorPickerCommands2 = this.colorPickerCommands;
      MemoryStack memoryStack2 = memoryStack;
      ByteBuffer data = this.calloc(memoryStack2, colorPickerCommands2);
      this.gpuBuffer =
          RenderSystem.getDevice().createBuffer(() -> "waterclient_picker_params", 128, data);
      this.enabled = false;
      return this.gpuBuffer;
    }
  }

  static {
    Builder builder = RenderPipeline.builder();
    builder = builder.withLocation(of("pipeline/picker"));
    builder = builder.withVertexShader(of("core/picker"));
    pipeline =
        builder
            .withFragmentShader(of("core/picker"))
            .withVertexFormat(VertexFormats.POSITION_COLOR_LINE_WIDTH, DrawMode.QUADS)
            .withBlend(BlendFunction.TRANSLUCENT)
            .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
            .withCull(false)
            .withUniform("DynamicTransforms", UniformType.UNIFORM_BUFFER)
            .withUniform("Projection", UniformType.UNIFORM_BUFFER)
            .withUniform("PickerParamsArray", UniformType.UNIFORM_BUFFER)
            .build();
  }

  public static void ensureInitialized() {}
}
