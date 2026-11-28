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

public final class GlassOutlineRenderer implements AutoCloseable {
  private static volatile GlassOutlineRenderer INSTANCE;
  public static final RenderPipeline pipeline;
  private final List<GlassOutlineCommand> glassOutlineCommands = new ArrayList<>(128);
  private final List<BlurVertexLayout> blurVertexLayouts = new ArrayList<>(128);
  private DrawContext drawContext;
  private GpuBuffer gpuBuffer;
  private boolean enabled;

  private GlassOutlineRenderer() {
    this.enabled = true;
  }

  public void flush() {
    Object value = null;
    this.drawContext = (DrawContext) value;
  }

  private static float max(float floatValue, float floatValue2) {
    return Math.max(0.0F, Math.min(floatValue2, floatValue));
  }

  public static GlassOutlineRenderer getGlassOutlineRenderer() {
    GlassOutlineRenderer glassOutlineRenderer = INSTANCE;
    if (glassOutlineRenderer != null) {
      return glassOutlineRenderer;
    }
    synchronized (GlassOutlineRenderer.class) {
      glassOutlineRenderer = INSTANCE;
      if (glassOutlineRenderer != null) {
        return glassOutlineRenderer;
      }
      INSTANCE = (glassOutlineRenderer = new GlassOutlineRenderer());
      return glassOutlineRenderer;
    }
  }

  @Override
  public void close() {
    this.glassOutlineCommands.clear();
    this.blurVertexLayouts.clear();
    Object value = null;
    this.drawContext = (DrawContext) value;
    this.resetGpuBuffer();
  }

  private static Identifier of(String path) {
    return Identifier.of("waterclient", path);
  }

  public void enqueue(GlassOutlineCommand glassOutlineCommand) {
    DrawContext drawContext2 = this.drawContext;
    this.getMatrices(drawContext2, glassOutlineCommand);
  }

  private void getMatrices(DrawContext drawContext2, GlassOutlineCommand glassOutlineCommand) {
    if (drawContext2 != null && glassOutlineCommand != null && glassOutlineCommand.visible()) {
      try {
        GlassOutlineCommand glassOutlineCommand2 =
            this.computeGlassOutlineCommand(glassOutlineCommand);
        Matrix3x2f matrices = GuiTransforms.getMatrices(drawContext2);
        BlurVertexLayout blurVertexLayout = new BlurVertexLayout();
        BatchedBlurRenderer.getBatchedBlurRenderer()
            .requestCapture(
                drawContext2,
                new BlurCommand(
                    glassOutlineCommand2.x(),
                    glassOutlineCommand2.y(),
                    glassOutlineCommand2.width(),
                    glassOutlineCommand2.height(),
                    glassOutlineCommand2.radiusTopLeft(),
                    glassOutlineCommand2.radiusTopRight(),
                    glassOutlineCommand2.radiusBottomRight(),
                    glassOutlineCommand2.radiusBottomLeft(),
                    1.0F,
                    30.0F,
                    -1),
                blurVertexLayout);
        ((DrawContextMixin) drawContext2)
            .waterclient_getGuiRenderState()
            .addSimpleElement(
                new GlassOutlineRenderState(
                    matrices, glassOutlineCommand2, ScissorStack.peek(), blurVertexLayout));
      } catch (RuntimeException failure) {
      }
    }
  }

  private GlassOutlineCommand computeGlassOutlineCommand(GlassOutlineCommand glassOutlineCommand) {
    float floatValue =
        Math.max(0.0F, Math.min(glassOutlineCommand.width(), glassOutlineCommand.height()) * 0.5F);
    float floatValue2 =
        Math.max(0.0F, Math.min(glassOutlineCommand.width(), glassOutlineCommand.height()) * 0.5F);
    float x = glassOutlineCommand.x();
    float y = glassOutlineCommand.y();
    float width = glassOutlineCommand.width();
    float height = glassOutlineCommand.height();
    float radiusTopLeft = glassOutlineCommand.radiusTopLeft();
    radiusTopLeft = max(radiusTopLeft, floatValue);
    float radiusTopRight = glassOutlineCommand.radiusTopRight();
    radiusTopRight = max(radiusTopRight, floatValue);
    float radiusBottomRight = glassOutlineCommand.radiusBottomRight();
    radiusBottomRight = max(radiusBottomRight, floatValue);
    float radiusBottomLeft = glassOutlineCommand.radiusBottomLeft();
    radiusBottomLeft = max(radiusBottomLeft, floatValue);
    float thickness = glassOutlineCommand.thickness();
    thickness = max(thickness, floatValue2);
    int color = glassOutlineCommand.color();
    float floatValue8 = glassOutlineCommand.globalAlpha();
    float globalAlpha = max(floatValue8, 1.0F);
    float fresnelPower = Math.max(glassOutlineCommand.fresnelPower(), 0.001F);
    int fresnelColor = glassOutlineCommand.fresnelColor();
    float floatValue9 = glassOutlineCommand.baseAlpha();
    float baseAlpha = max(floatValue9, 1.0F);
    boolean fresnelInvert = glassOutlineCommand.fresnelInvert();
    float floatValue10 = glassOutlineCommand.fresnelMix();
    return new GlassOutlineCommand(
        x,
        y,
        width,
        height,
        radiusTopLeft,
        radiusTopRight,
        radiusBottomRight,
        radiusBottomLeft,
        thickness,
        color,
        globalAlpha,
        fresnelPower,
        fresnelColor,
        baseAlpha,
        fresnelInvert,
        max(floatValue10, 1.0F),
        glassOutlineCommand.distortStrength(),
        Math.max(glassOutlineCommand.squirt(), 0.001F),
        Math.max(glassOutlineCommand.smoothness(), 0.0F),
        glassOutlineCommand.z());
  }

  int reserve(GlassOutlineCommand glassOutlineCommand, BlurVertexLayout blurVertexLayout) {
    int size = this.glassOutlineCommands.size();
    if (size == 438) {
      return -1;
    }
    this.glassOutlineCommands.add(glassOutlineCommand);
    this.blurVertexLayouts.add(blurVertexLayout);
    this.enabled = true;
    return size;
  }

  private static void applyGlassOutlineRenderer(
      ByteBuffer byteBuffer, int intValue, int intValue2) {
    byteBuffer.putFloat(intValue, (intValue2 >>> 16 & 0xFF) / 255.0F);
    byteBuffer.putFloat(intValue + 4, (intValue2 >>> 8 & 0xFF) / 255.0F);
    byteBuffer.putFloat(intValue + 8, (intValue2 & 0xFF) / 255.0F);
    byteBuffer.putFloat(intValue + 12, (intValue2 >>> 24 & 0xFF) / 255.0F);
  }

  public static void resetINSTANCE() {
    GlassOutlineRenderer glassOutlineRenderer = INSTANCE;
    if (glassOutlineRenderer != null) {
      glassOutlineRenderer.close();
      Object value = null;
      INSTANCE = (GlassOutlineRenderer) value;
    }
  }

  public void beginGuiFrame() {
    this.glassOutlineCommands.clear();
    this.blurVertexLayouts.clear();
    this.enabled = false;
  }

  public boolean isGlassOutlinePipeline(RenderPipeline renderPipeline) {
    return renderPipeline == pipeline;
  }

  public void prepareBuffers() {
    if (!this.glassOutlineCommands.isEmpty()) {
      if (this.enabled) {
        GpuBuffer gpuBuffer2 = this.ensureWritableParamsBuffer();
        if (gpuBuffer2 == null) {
          return;
        }
        try (MemoryStack memoryStack = MemoryStack.stackPush()) {
          var glassOutlineCommands2 = this.glassOutlineCommands;
          MemoryStack memoryStack2 = memoryStack;
          ByteBuffer source = this.calloc(memoryStack2, glassOutlineCommands2);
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

  public void draw(DrawContext drawContext2, GlassOutlineCommand glassOutlineCommand) {
    this.beginFrame(drawContext2);
    this.enqueue(glassOutlineCommand);
    this.flush();
  }

  public void bindParams(RenderPass waterclient_currentRenderPass) {
    if (waterclient_currentRenderPass != null) {
      if (!this.glassOutlineCommands.isEmpty()) {
        GpuBuffer buffer = this.ensureParamsBuffer();
        if (buffer != null) {
          waterclient_currentRenderPass.setUniform("GlassOutlineParamsArray", buffer);
        }
        return;
      }
    }
  }

  private GpuBuffer ensureWritableParamsBuffer() {
    if (this.gpuBuffer != null) {
      if (!this.gpuBuffer.isClosed()) {
        if (this.gpuBuffer.size() >= 49056L) {
          return this.gpuBuffer;
        }
      }
    }
    this.resetGpuBuffer();
    try {
      this.gpuBuffer =
          RenderSystem.getDevice()
              .createBuffer(() -> "waterclient_outline_glass_params", 136, 49056L);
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
    ByteBuffer byteBuffer = memoryStack.calloc(49056);
    for (int index = 0; index < list.size(); index++) {
      GlassOutlineCommand glassOutlineCommand = (GlassOutlineCommand) list.get(index);
      int intValue = index * 7 * 4 * 4;
      byteBuffer.putFloat(intValue, glassOutlineCommand.radiusTopLeft());
      byteBuffer.putFloat(intValue + 4, glassOutlineCommand.radiusTopRight());
      byteBuffer.putFloat(intValue + 8, glassOutlineCommand.radiusBottomRight());
      byteBuffer.putFloat(intValue + 12, glassOutlineCommand.radiusBottomLeft());
      byteBuffer.putFloat(intValue + 16, glassOutlineCommand.width());
      byteBuffer.putFloat(intValue + 20, glassOutlineCommand.height());
      byteBuffer.putFloat(intValue + 24, glassOutlineCommand.thickness());
      byteBuffer.putFloat(intValue + 28, glassOutlineCommand.smoothness());
      byteBuffer.putFloat(intValue + 32, glassOutlineCommand.globalAlpha());
      byteBuffer.putFloat(intValue + 36, glassOutlineCommand.fresnelPower());
      byteBuffer.putFloat(intValue + 40, glassOutlineCommand.baseAlpha());
      byteBuffer.putFloat(intValue + 44, glassOutlineCommand.fresnelMix());
      int intValue2 = intValue + 48;
      int intValue3 = glassOutlineCommand.fresnelColor();
      ByteBuffer byteBuffer2 = byteBuffer;
      applyGlassOutlineRenderer(byteBuffer, intValue2, intValue3);
      byteBuffer.putFloat(intValue + 64, glassOutlineCommand.fresnelInvert() ? 1.0F : 0.0F);
      byteBuffer.putFloat(intValue + 68, glassOutlineCommand.distortStrength());
      byteBuffer.putFloat(intValue + 72, glassOutlineCommand.z());
      byteBuffer.putFloat(intValue + 76, Math.max(glassOutlineCommand.squirt(), 0.001F));
      intValue2 = intValue + 80;
      int intValue5 = glassOutlineCommand.color();
      byteBuffer2 = byteBuffer;
      applyGlassOutlineRenderer(byteBuffer, intValue2, intValue5);
      BlurVertexLayout blurVertexLayout;
      if (index < this.blurVertexLayouts.size()) {
        blurVertexLayout = this.blurVertexLayouts.get(index);
      } else {
        blurVertexLayout = null;
      }
      BlurVertexLayout blurVertexLayout2 = blurVertexLayout;
      if (blurVertexLayout2 != null) {
        byteBuffer.putFloat(intValue + 96, blurVertexLayout2.intensity);
        byteBuffer.putFloat(intValue + 100, blurVertexLayout2.intensityAmount);
        byteBuffer.putFloat(intValue + 104, blurVertexLayout2.primaryIntensity);
        byteBuffer.putFloat(intValue + 108, blurVertexLayout2.secondaryIntensity);
      }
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
      var glassOutlineCommands2 = this.glassOutlineCommands;
      MemoryStack memoryStack2 = memoryStack;
      ByteBuffer data = this.calloc(memoryStack2, glassOutlineCommands2);
      this.gpuBuffer =
          RenderSystem.getDevice()
              .createBuffer(() -> "waterclient_outline_glass_params", 128, data);
      this.enabled = false;
      return this.gpuBuffer;
    }
  }

  static {
    Builder builder = RenderPipeline.builder();
    builder = builder.withLocation(of("pipeline/outline_glass"));
    builder = builder.withVertexShader(of("core/outline_glass"));
    pipeline =
        builder
            .withFragmentShader(of("core/outline_glass"))
            .withVertexFormat(VertexFormats.POSITION_COLOR_LINE_WIDTH, DrawMode.QUADS)
            .withBlend(BlendFunction.TRANSLUCENT)
            .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
            .withCull(false)
            .withSampler("Sampler0")
            .withUniform("DynamicTransforms", UniformType.UNIFORM_BUFFER)
            .withUniform("Projection", UniformType.UNIFORM_BUFFER)
            .withUniform("GlassOutlineParamsArray", UniformType.UNIFORM_BUFFER)
            .build();
  }

  public static void ensureInitialized() {}
}
