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

public final class GlassRenderer implements AutoCloseable {
  private static volatile GlassRenderer INSTANCE;
  public static final RenderPipeline pipeline;
  private final List<GlassCommand> glassCommands = new ArrayList<>(64);
  private final List<BlurVertexLayout> blurVertexLayouts = new ArrayList<>(64);
  private DrawContext drawContext;
  private GpuBuffer gpuBuffer;
  private boolean enabled;

  private GlassRenderer() {
    this.enabled = true;
  }

  public void flush() {
    Object value = null;
    this.drawContext = (DrawContext) value;
  }

  private static float max(float floatValue, float rainGradient, float floatValue2) {
    return Math.max(rainGradient, Math.min(floatValue2, floatValue));
  }

  public static GlassRenderer getGlassRenderer() {
    GlassRenderer glassRenderer = INSTANCE;
    if (glassRenderer != null) {
      return glassRenderer;
    }
    synchronized (GlassRenderer.class) {
      glassRenderer = INSTANCE;
      if (glassRenderer != null) {
        return glassRenderer;
      }
      INSTANCE = (glassRenderer = new GlassRenderer());
      return glassRenderer;
    }
  }

  @Override
  public void close() {
    this.glassCommands.clear();
    Object value = null;
    this.drawContext = (DrawContext) value;
    this.resetGpuBuffer();
  }

  private static Identifier of(String path) {
    return Identifier.of("waterclient", path);
  }

  public void enqueue(GlassCommand glassCommand) {
    DrawContext drawContext2 = this.drawContext;
    this.getMatrices(drawContext2, glassCommand);
  }

  private void getMatrices(DrawContext drawContext2, GlassCommand glassCommand) {
    if (drawContext2 != null && glassCommand != null && glassCommand.visible()) {
      try {
        GlassCommand finite = this.isFinite(glassCommand);
        Matrix3x2f matrices = GuiTransforms.getMatrices(drawContext2);
        BlurVertexLayout blurVertexLayout = new BlurVertexLayout();
        BatchedBlurRenderer.getBatchedBlurRenderer()
            .requestCapture(
                drawContext2,
                new BlurCommand(
                    finite.x(),
                    finite.y(),
                    finite.width(),
                    finite.height(),
                    finite.radiusTopLeft(),
                    finite.radiusTopRight(),
                    finite.radiusBottomRight(),
                    finite.radiusBottomLeft(),
                    1.0F,
                    finite.blurRadius(),
                    -1),
                blurVertexLayout);
        ((DrawContextMixin) drawContext2)
            .waterclient_getGuiRenderState()
            .addSimpleElement(
                new GlassRenderState(matrices, finite, ScissorStack.peek(), blurVertexLayout));
      } catch (RuntimeException failure) {
      }
    }
  }

  private GlassCommand isFinite(GlassCommand glassCommand) {
    float floatValue = Math.max(0.0F, Math.min(glassCommand.width(), glassCommand.height()) * 0.5F);
    float floatValue2 = glassCommand.radiusTopLeft();
    float radiusTopLeft = max(floatValue2, 0.0F, floatValue);
    floatValue2 = glassCommand.radiusTopRight();
    float radiusTopRight = max(floatValue2, 0.0F, floatValue);
    floatValue2 = glassCommand.radiusBottomRight();
    float radiusBottomRight = max(floatValue2, 0.0F, floatValue);
    floatValue2 = glassCommand.radiusBottomLeft();
    float radiusBottomLeft = max(floatValue2, 0.0F, floatValue);
    float floatValue7 = glassCommand.globalAlpha();
    float globalAlpha = max(floatValue7, 0.0F, 1.0F);
    float fresnelPower = Math.max(glassCommand.fresnelPower(), 0.001F);
    float floatValue8 = glassCommand.baseAlpha();
    float baseAlpha = max(floatValue8, 0.0F, 1.0F);
    float floatValue9 = glassCommand.fresnelMix();
    float fresnelMix = max(floatValue9, 0.0F, 1.0F);
    float squirt = Math.max(glassCommand.squirt(), 0.001F);
    if (Float.isFinite(glassCommand.blurRadius())) {
      float floatValue10 = glassCommand.blurRadius();
      floatValue2 = max(floatValue10, 0.1F, 64.0F);
    } else {
      floatValue2 = 0.1F;
    }
    float blurRadius = floatValue2;
    float colorOffset =
        Float.isFinite(glassCommand.colorOffset()) ? glassCommand.colorOffset() : 0.0F;
    colorOffset -= (float) Math.floor(colorOffset);
    return radiusTopLeft == glassCommand.radiusTopLeft()
            && radiusTopRight == glassCommand.radiusTopRight()
            && radiusBottomRight == glassCommand.radiusBottomRight()
            && radiusBottomLeft == glassCommand.radiusBottomLeft()
            && globalAlpha == glassCommand.globalAlpha()
            && fresnelPower == glassCommand.fresnelPower()
            && baseAlpha == glassCommand.baseAlpha()
            && fresnelMix == glassCommand.fresnelMix()
            && squirt == glassCommand.squirt()
            && blurRadius == glassCommand.blurRadius()
            && colorOffset == glassCommand.colorOffset()
        ? glassCommand
        : new GlassCommand(
                glassCommand.x(),
                glassCommand.y(),
                glassCommand.width(),
                glassCommand.height(),
                radiusTopLeft,
                radiusTopRight,
                radiusBottomRight,
                radiusBottomLeft,
                glassCommand.color(),
                globalAlpha,
                fresnelPower,
                glassCommand.fresnelColor(),
                baseAlpha,
                glassCommand.fresnelInvert(),
                fresnelMix,
                glassCommand.distortStrength(),
                squirt,
                glassCommand.z(),
                blurRadius,
                glassCommand.secondColor(),
                colorOffset)
            .withSplitIndex(glassCommand.splitIndex())
            .withPaletteSlot(glassCommand.paletteSlot());
  }

  int reserve(GlassCommand glassCommand, BlurVertexLayout blurVertexLayout) {
    int size = this.glassCommands.size();
    if (size == 448) {
      return -1;
    }
    this.glassCommands.add(glassCommand);
    this.blurVertexLayouts.add(blurVertexLayout);
    this.enabled = true;
    return size;
  }

  private static void applyGlassRenderer(ByteBuffer byteBuffer, int intValue, int intValue2) {
    byteBuffer.putFloat(intValue, (intValue2 >>> 16 & 0xFF) / 255.0F);
    byteBuffer.putFloat(intValue + 4, (intValue2 >>> 8 & 0xFF) / 255.0F);
    byteBuffer.putFloat(intValue + 8, (intValue2 & 0xFF) / 255.0F);
    byteBuffer.putFloat(intValue + 12, (intValue2 >>> 24 & 0xFF) / 255.0F);
  }

  public static void resetINSTANCE() {
    GlassRenderer glassRenderer = INSTANCE;
    if (glassRenderer != null) {
      glassRenderer.close();
      Object value = null;
      INSTANCE = (GlassRenderer) value;
    }
  }

  public void beginGuiFrame() {
    this.glassCommands.clear();
    this.blurVertexLayouts.clear();
    this.enabled = false;
  }

  public boolean isGlassPipeline(RenderPipeline renderPipeline) {
    return renderPipeline == pipeline;
  }

  public void prepareBuffers() {
    if (!this.glassCommands.isEmpty()) {
      if (this.enabled) {
        GpuBuffer gpuBuffer2 = this.ensureWritableParamsBuffer();
        if (gpuBuffer2 == null) {
          return;
        }
        try (MemoryStack memoryStack = MemoryStack.stackPush()) {
          var glassCommands2 = this.glassCommands;
          MemoryStack memoryStack2 = memoryStack;
          ByteBuffer source = this.calloc(memoryStack2, glassCommands2);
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

  public void draw(DrawContext drawContext2, GlassCommand glassCommand) {
    this.beginFrame(drawContext2);
    this.enqueue(glassCommand);
    this.flush();
  }

  public void bindParams(RenderPass waterclient_currentRenderPass) {
    if (waterclient_currentRenderPass != null) {
      if (!this.glassCommands.isEmpty()) {
        GpuBuffer buffer = this.ensureParamsBuffer();
        if (buffer != null) {
          waterclient_currentRenderPass.setUniform("GlassParamsArray", buffer);
        }
        GpuBuffer buffer2;
        if ((buffer2 = ClientPaletteBuffer.ensureBufferForClientPaletteBuffer()) != null) {
          waterclient_currentRenderPass.setUniform("PaletteParams", buffer2);
        }
        GpuBuffer buffer3;
        if ((buffer3 = ClientSplitBuffer.ensureBufferForClientSplitBuffer()) != null) {
          waterclient_currentRenderPass.setUniform("SplitParams", buffer3);
        }
        return;
      }
    }
  }

  private GpuBuffer ensureWritableParamsBuffer() {
    if (this.gpuBuffer != null) {
      if (!this.gpuBuffer.isClosed()) {
        if (this.gpuBuffer.size() >= 57344L) {
          return this.gpuBuffer;
        }
      }
    }
    this.resetGpuBuffer();
    try {
      this.gpuBuffer =
          RenderSystem.getDevice().createBuffer(() -> "waterclient_glass_params", 136, 57344L);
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
    int size = Math.max(1, list.size()) * 8 * 4 * 4;
    ByteBuffer byteBuffer = memoryStack.calloc(size);
    for (int index = 0; index < list.size(); index++) {
      GlassCommand glassCommand = (GlassCommand) list.get(index);
      int intValue = index * 8 * 4 * 4;
      byteBuffer.putFloat(intValue, glassCommand.radiusTopLeft());
      byteBuffer.putFloat(intValue + 4, glassCommand.radiusTopRight());
      byteBuffer.putFloat(intValue + 8, glassCommand.radiusBottomRight());
      byteBuffer.putFloat(intValue + 12, glassCommand.radiusBottomLeft());
      byteBuffer.putFloat(intValue + 16, glassCommand.width());
      byteBuffer.putFloat(intValue + 20, glassCommand.height());
      byteBuffer.putFloat(intValue + 24, glassCommand.splitIndex());
      byteBuffer.putFloat(intValue + 28, Math.max(glassCommand.squirt(), 0.001F));
      byteBuffer.putFloat(intValue + 32, glassCommand.globalAlpha());
      byteBuffer.putFloat(intValue + 36, glassCommand.fresnelPower());
      byteBuffer.putFloat(intValue + 40, glassCommand.baseAlpha());
      byteBuffer.putFloat(intValue + 44, glassCommand.fresnelMix());
      int intValue2 = intValue + 48;
      int intValue3 = glassCommand.fresnelColor();
      ByteBuffer byteBuffer2 = byteBuffer;
      applyGlassRenderer(byteBuffer, intValue2, intValue3);
      byteBuffer.putFloat(intValue + 64, glassCommand.fresnelInvert() ? 1.0F : 0.0F);
      byteBuffer.putFloat(intValue + 68, glassCommand.distortStrength());
      byteBuffer.putFloat(
          intValue + 72,
          glassCommand.paletteSlot() > 0 ? 10.0F + glassCommand.paletteSlot() : glassCommand.z());
      byteBuffer.putFloat(intValue + 76, glassCommand.colorOffset());
      intValue2 = intValue + 80;
      int intValue5 = glassCommand.color();
      byteBuffer2 = byteBuffer;
      applyGlassRenderer(byteBuffer, intValue2, intValue5);
      intValue2 = intValue + 96;
      int intValue7 = glassCommand.secondColor();
      byteBuffer2 = byteBuffer;
      applyGlassRenderer(byteBuffer, intValue2, intValue7);
      BlurVertexLayout blurVertexLayout;
      if (index < this.blurVertexLayouts.size()) {
        blurVertexLayout = this.blurVertexLayouts.get(index);
      } else {
        blurVertexLayout = null;
      }
      BlurVertexLayout blurVertexLayout2 = blurVertexLayout;
      if (blurVertexLayout2 != null) {
        byteBuffer.putFloat(intValue + 112, blurVertexLayout2.intensity);
        byteBuffer.putFloat(intValue + 116, blurVertexLayout2.intensityAmount);
        byteBuffer.putFloat(intValue + 120, blurVertexLayout2.primaryIntensity);
        byteBuffer.putFloat(intValue + 124, blurVertexLayout2.secondaryIntensity);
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
      var glassCommands2 = this.glassCommands;
      MemoryStack memoryStack2 = memoryStack;
      ByteBuffer data = this.calloc(memoryStack2, glassCommands2);
      this.gpuBuffer =
          RenderSystem.getDevice().createBuffer(() -> "waterclient_glass_params", 128, data);
      this.enabled = false;
      return this.gpuBuffer;
    }
  }

  static {
    Builder builder = RenderPipeline.builder();
    builder = builder.withLocation(of("pipeline/glass"));
    builder = builder.withVertexShader(of("ui/glass/glass"));
    pipeline =
        builder
            .withFragmentShader(of("ui/glass/glass"))
            .withVertexFormat(VertexFormats.POSITION_COLOR_LINE_WIDTH, DrawMode.QUADS)
            .withBlend(BlendFunction.TRANSLUCENT)
            .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
            .withCull(false)
            .withSampler("Sampler0")
            .withUniform("DynamicTransforms", UniformType.UNIFORM_BUFFER)
            .withUniform("Projection", UniformType.UNIFORM_BUFFER)
            .withUniform("GlassParamsArray", UniformType.UNIFORM_BUFFER)
            .withUniform("PaletteParams", UniformType.UNIFORM_BUFFER)
            .withUniform("SplitParams", UniformType.UNIFORM_BUFFER)
            .build();
  }
}
