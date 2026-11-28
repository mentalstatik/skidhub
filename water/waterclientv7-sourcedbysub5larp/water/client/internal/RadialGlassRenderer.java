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

public final class RadialGlassRenderer implements AutoCloseable {
  private static volatile RadialGlassRenderer INSTANCE;
  public static final RenderPipeline pipeline;
  private final List<RadialGlassCommand> radialGlassCommands = new ArrayList<>(32);
  private final List<BlurVertexLayout> blurVertexLayouts = new ArrayList<>(32);
  private DrawContext drawContext;
  private GpuBuffer gpuBuffer;
  private boolean enabled;

  private RadialGlassRenderer() {
    this.enabled = true;
  }

  public void flush() {
    Object value = null;
    this.drawContext = (DrawContext) value;
  }

  private static float max(float floatValue, float rainGradient, float floatValue2) {
    return Math.max(rainGradient, Math.min(floatValue2, floatValue));
  }

  public static RadialGlassRenderer getRadialGlassRenderer() {
    RadialGlassRenderer radialGlassRenderer = INSTANCE;
    if (radialGlassRenderer != null) {
      return radialGlassRenderer;
    }
    synchronized (RadialGlassRenderer.class) {
      radialGlassRenderer = INSTANCE;
      if (radialGlassRenderer != null) {
        return radialGlassRenderer;
      }
      INSTANCE = (radialGlassRenderer = new RadialGlassRenderer());
      return radialGlassRenderer;
    }
  }

  @Override
  public void close() {
    this.radialGlassCommands.clear();
    this.blurVertexLayouts.clear();
    Object value = null;
    this.drawContext = (DrawContext) value;
    this.resetGpuBuffer();
  }

  private static Identifier of(String path) {
    return Identifier.of("waterclient", path);
  }

  public void enqueue(RadialGlassCommand radialGlassCommand) {
    this.submit(this.drawContext, radialGlassCommand);
  }

  public void submit(DrawContext drawContext2, RadialGlassCommand radialGlassCommand) {
    if (drawContext2 != null && radialGlassCommand != null && radialGlassCommand.visible()) {
      try {
        RadialGlassCommand finite = this.isFinite(radialGlassCommand);
        Matrix3x2f matrices = GuiTransforms.getMatrices(drawContext2);
        float radiusTopLeft = finite.extent();
        BlurVertexLayout blurVertexLayout = new BlurVertexLayout();
        BatchedBlurRenderer.getBatchedBlurRenderer()
            .requestCapture(
                drawContext2,
                new BlurCommand(
                    finite.centerX() - radiusTopLeft,
                    finite.centerY() - radiusTopLeft,
                    radiusTopLeft * 2.0F,
                    radiusTopLeft * 2.0F,
                    radiusTopLeft,
                    radiusTopLeft,
                    radiusTopLeft,
                    radiusTopLeft,
                    1.0F,
                    finite.blurRadius(),
                    -1),
                blurVertexLayout);
        ((DrawContextMixin) drawContext2)
            .waterclient_getGuiRenderState()
            .addSimpleElement(
                new RadialGlassRenderState(
                    matrices, finite, ScissorStack.peek(), blurVertexLayout));
      } catch (RuntimeException failure) {
      }
    }
  }

  private RadialGlassCommand isFinite(RadialGlassCommand radialGlassCommand) {
    float outerRadius = Math.max(radialGlassCommand.outerRadius(), 0.0F);
    float floatValue = radialGlassCommand.innerRadius();
    float innerRadius = max(floatValue, 0.0F, outerRadius);
    float floatValue3 = radialGlassCommand.halfAngle();
    float halfAngle = max(floatValue3, 0.0F, 1.45F);
    float floatValue4 =
        (innerRadius + ((outerRadius - innerRadius) * 0.5F))
            * (float) Math.tan(Math.min(halfAngle, 1.3F));
    floatValue = radialGlassCommand.corner();
    float floatValue5 =
        Math.max(0.0F, Math.min(((outerRadius - innerRadius) * 0.5F), floatValue4) - 0.1F);
    float corner = max(floatValue, 0.0F, floatValue5);
    if (Float.isFinite(radialGlassCommand.blurRadius())) {
      float floatValue7 = radialGlassCommand.blurRadius();
      floatValue = max(floatValue7, 0.1F, 64.0F);
    } else {
      floatValue = 0.1F;
    }
    float blurRadius = floatValue;
    float colorOffset =
        Float.isFinite(radialGlassCommand.colorOffset()) ? radialGlassCommand.colorOffset() : 0.0F;
    colorOffset -= (float) Math.floor(colorOffset);
    float centerX = radialGlassCommand.centerX();
    float centerY = radialGlassCommand.centerY();
    float midAngle = radialGlassCommand.midAngle();
    float feather = Math.max(radialGlassCommand.feather(), 0.2F);
    int color = radialGlassCommand.color();
    int secondColor = radialGlassCommand.secondColor();
    float floatValue8 = radialGlassCommand.globalAlpha();
    float globalAlpha = max(floatValue8, 0.0F, 1.0F);
    float fresnelPower = Math.max(radialGlassCommand.fresnelPower(), 0.001F);
    int fresnelColor = radialGlassCommand.fresnelColor();
    float floatValue9 = radialGlassCommand.baseAlpha();
    float baseAlpha = max(floatValue9, 0.0F, 1.0F);
    boolean fresnelInvert = radialGlassCommand.fresnelInvert();
    float floatValue10 = radialGlassCommand.fresnelMix();
    float fresnelMix = max(floatValue10, 0.0F, 1.0F);
    float floatValue11 = radialGlassCommand.highlight();
    return new RadialGlassCommand(
        centerX,
        centerY,
        innerRadius,
        outerRadius,
        midAngle,
        halfAngle,
        corner,
        feather,
        color,
        secondColor,
        colorOffset,
        globalAlpha,
        fresnelPower,
        fresnelColor,
        baseAlpha,
        fresnelInvert,
        fresnelMix,
        radialGlassCommand.distortStrength(),
        blurRadius,
        radialGlassCommand.highlightColor(),
        max(floatValue11, 0.0F, 1.0F),
        radialGlassCommand.z());
  }

  int reserve(RadialGlassCommand radialGlassCommand, BlurVertexLayout blurVertexLayout) {
    int size = this.radialGlassCommands.size();
    if (size == 48) {
      return -1;
    }
    this.radialGlassCommands.add(radialGlassCommand);
    this.blurVertexLayouts.add(blurVertexLayout);
    this.enabled = true;
    return size;
  }

  private static void applyRadialGlassRenderer(ByteBuffer byteBuffer, int intValue, int intValue2) {
    byteBuffer.putFloat(intValue, (intValue2 >>> 16 & 0xFF) / 255.0F);
    byteBuffer.putFloat(intValue + 4, (intValue2 >>> 8 & 0xFF) / 255.0F);
    byteBuffer.putFloat(intValue + 8, (intValue2 & 0xFF) / 255.0F);
    byteBuffer.putFloat(intValue + 12, (intValue2 >>> 24 & 0xFF) / 255.0F);
  }

  public static void resetINSTANCE() {
    RadialGlassRenderer radialGlassRenderer = INSTANCE;
    if (radialGlassRenderer != null) {
      radialGlassRenderer.close();
      Object value = null;
      INSTANCE = (RadialGlassRenderer) value;
    }
  }

  public void beginGuiFrame() {
    this.radialGlassCommands.clear();
    this.blurVertexLayouts.clear();
    this.enabled = false;
  }

  public boolean isRadialGlassPipeline(RenderPipeline renderPipeline) {
    return renderPipeline == pipeline;
  }

  public void prepareBuffers() {
    if (!this.radialGlassCommands.isEmpty()) {
      if (this.enabled) {
        GpuBuffer gpuBuffer2 = this.ensureWritableParamsBuffer();
        if (gpuBuffer2 == null) {
          return;
        }
        try (MemoryStack memoryStack = MemoryStack.stackPush()) {
          var radialGlassCommands2 = this.radialGlassCommands;
          MemoryStack memoryStack2 = memoryStack;
          ByteBuffer source = this.calloc(memoryStack2, radialGlassCommands2);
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
      if (!this.radialGlassCommands.isEmpty()) {
        GpuBuffer buffer = this.ensureParamsBuffer();
        if (buffer != null) {
          waterclient_currentRenderPass.setUniform("RadialGlassParamsArray", buffer);
        }
        GpuBuffer buffer2;
        if ((buffer2 = ClientPaletteBuffer.ensureBufferForClientPaletteBuffer()) != null) {
          waterclient_currentRenderPass.setUniform("PaletteParams", buffer2);
        }
        return;
      }
    }
  }

  private GpuBuffer ensureWritableParamsBuffer() {
    if (this.gpuBuffer != null) {
      if (!this.gpuBuffer.isClosed()) {
        if (this.gpuBuffer.size() >= 7680L) {
          return this.gpuBuffer;
        }
      }
    }
    this.resetGpuBuffer();
    try {
      this.gpuBuffer =
          RenderSystem.getDevice()
              .createBuffer(() -> "waterclient_radial_glass_params", 136, 7680L);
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
    ByteBuffer byteBuffer = memoryStack.calloc(7680);
    for (int index = 0; index < list.size(); index++) {
      RadialGlassCommand radialGlassCommand = (RadialGlassCommand) list.get(index);
      int intValue = index * 10 * 4 * 4;
      byteBuffer.putFloat(intValue, radialGlassCommand.outerRadius());
      byteBuffer.putFloat(intValue + 4, radialGlassCommand.innerRadius());
      byteBuffer.putFloat(intValue + 8, radialGlassCommand.midAngle());
      byteBuffer.putFloat(intValue + 12, radialGlassCommand.halfAngle());
      byteBuffer.putFloat(intValue + 16, radialGlassCommand.extent());
      byteBuffer.putFloat(intValue + 20, radialGlassCommand.corner());
      byteBuffer.putFloat(intValue + 24, radialGlassCommand.feather());
      byteBuffer.putFloat(intValue + 28, radialGlassCommand.highlight());
      byteBuffer.putFloat(intValue + 32, radialGlassCommand.globalAlpha());
      byteBuffer.putFloat(intValue + 36, radialGlassCommand.fresnelPower());
      byteBuffer.putFloat(intValue + 40, radialGlassCommand.baseAlpha());
      byteBuffer.putFloat(intValue + 44, radialGlassCommand.fresnelMix());
      int intValue2 = intValue + 48;
      int intValue3 = radialGlassCommand.fresnelColor();
      ByteBuffer byteBuffer2 = byteBuffer;
      applyRadialGlassRenderer(byteBuffer, intValue2, intValue3);
      byteBuffer.putFloat(intValue + 64, radialGlassCommand.fresnelInvert() ? 1.0F : 0.0F);
      byteBuffer.putFloat(intValue + 68, radialGlassCommand.distortStrength());
      byteBuffer.putFloat(intValue + 72, radialGlassCommand.z());
      byteBuffer.putFloat(intValue + 76, radialGlassCommand.colorOffset());
      intValue2 = intValue + 80;
      int intValue5 = radialGlassCommand.color();
      byteBuffer2 = byteBuffer;
      applyRadialGlassRenderer(byteBuffer, intValue2, intValue5);
      intValue2 = intValue + 96;
      int intValue7 = radialGlassCommand.secondColor();
      byteBuffer2 = byteBuffer;
      applyRadialGlassRenderer(byteBuffer, intValue2, intValue7);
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
      intValue2 = intValue + 128;
      int intValue9 = radialGlassCommand.highlightColor();
      byteBuffer2 = byteBuffer;
      applyRadialGlassRenderer(byteBuffer, intValue2, intValue9);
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
      var radialGlassCommands2 = this.radialGlassCommands;
      MemoryStack memoryStack2 = memoryStack;
      ByteBuffer data = this.calloc(memoryStack2, radialGlassCommands2);
      this.gpuBuffer =
          RenderSystem.getDevice().createBuffer(() -> "waterclient_radial_glass_params", 128, data);
      this.enabled = false;
      return this.gpuBuffer;
    }
  }

  static {
    Builder builder = RenderPipeline.builder();
    builder = builder.withLocation(of("pipeline/radial_glass"));
    builder = builder.withVertexShader(of("ui/radialglass/radialglass"));
    pipeline =
        builder
            .withFragmentShader(of("ui/radialglass/radialglass"))
            .withVertexFormat(VertexFormats.POSITION_COLOR_LINE_WIDTH, DrawMode.QUADS)
            .withBlend(BlendFunction.TRANSLUCENT)
            .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
            .withCull(false)
            .withSampler("Sampler0")
            .withUniform("DynamicTransforms", UniformType.UNIFORM_BUFFER)
            .withUniform("Projection", UniformType.UNIFORM_BUFFER)
            .withUniform("RadialGlassParamsArray", UniformType.UNIFORM_BUFFER)
            .withUniform("PaletteParams", UniformType.UNIFORM_BUFFER)
            .build();
  }

  public static void ensureInitialized() {}
}
