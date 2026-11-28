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

public final class ShapeRenderer implements AutoCloseable {
  private static volatile ShapeRenderer INSTANCE;
  public static final RenderPipeline pipeline;
  private final List<ShapeCommand> shapeCommands = new ArrayList<>(32);
  private final List<BlurVertexLayout> blurVertexLayouts = new ArrayList<>(32);
  private DrawContext drawContext;
  private GpuBuffer gpuBuffer;
  private boolean enabled;

  private ShapeRenderer() {
    this.enabled = true;
  }

  public void flush() {
    Object value = null;
    this.drawContext = (DrawContext) value;
  }

  private static float max(float floatValue, float rainGradient, float floatValue2) {
    return Math.max(rainGradient, Math.min(floatValue2, floatValue));
  }

  public static ShapeRenderer getShapeRenderer() {
    ShapeRenderer shapeRenderer = INSTANCE;
    if (shapeRenderer != null) {
      return shapeRenderer;
    }
    synchronized (ShapeRenderer.class) {
      shapeRenderer = INSTANCE;
      if (shapeRenderer != null) {
        return shapeRenderer;
      }
      INSTANCE = (shapeRenderer = new ShapeRenderer());
      return shapeRenderer;
    }
  }

  @Override
  public void close() {
    this.shapeCommands.clear();
    Object value = null;
    this.drawContext = (DrawContext) value;
    this.resetGpuBuffer();
  }

  private static Identifier of(String path) {
    return Identifier.of("waterclient", path);
  }

  public void enqueue(ShapeCommand shapeCommand) {
    this.submit(this.drawContext, shapeCommand);
  }

  public void submit(DrawContext drawContext2, ShapeCommand shapeCommand) {
    if (drawContext2 != null && shapeCommand != null && shapeCommand.visible()) {
      try {
        ShapeCommand finite = this.isFinite(shapeCommand);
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
                new ShapeRenderState(matrices, finite, ScissorStack.peek(), blurVertexLayout));
      } catch (RuntimeException failure) {
      }
    }
  }

  private ShapeCommand isFinite(ShapeCommand shapeCommand) {
    float floatValue = Math.max(0.0F, Math.min(shapeCommand.width(), shapeCommand.height()) * 0.5F);
    float floatValue2 = shapeCommand.radiusTopLeft();
    float radiusTopLeft = max(floatValue2, 0.0F, floatValue);
    floatValue2 = shapeCommand.radiusTopRight();
    float radiusTopRight = max(floatValue2, 0.0F, floatValue);
    floatValue2 = shapeCommand.radiusBottomRight();
    float radiusBottomRight = max(floatValue2, 0.0F, floatValue);
    floatValue2 = shapeCommand.radiusBottomLeft();
    float radiusBottomLeft = max(floatValue2, 0.0F, floatValue);
    float floatValue7 = shapeCommand.globalAlpha();
    float globalAlpha = max(floatValue7, 0.0F, 1.0F);
    float fresnelPower = Math.max(shapeCommand.fresnelPower(), 0.001F);
    float floatValue8 = shapeCommand.baseAlpha();
    float baseAlpha = max(floatValue8, 0.0F, 1.0F);
    float floatValue9 = shapeCommand.fresnelMix();
    float fresnelMix = max(floatValue9, 0.0F, 1.0F);
    float squirt = Math.max(shapeCommand.squirt(), 0.001F);
    if (Float.isFinite(shapeCommand.blurRadius())) {
      float floatValue10 = shapeCommand.blurRadius();
      floatValue2 = max(floatValue10, 0.1F, 64.0F);
    } else {
      floatValue2 = 0.1F;
    }
    float blurRadius = floatValue2;
    float colorOffset =
        Float.isFinite(shapeCommand.colorOffset()) ? shapeCommand.colorOffset() : 0.0F;
    colorOffset -= (float) Math.floor(colorOffset);
    return radiusTopLeft == shapeCommand.radiusTopLeft()
            && radiusTopRight == shapeCommand.radiusTopRight()
            && radiusBottomRight == shapeCommand.radiusBottomRight()
            && radiusBottomLeft == shapeCommand.radiusBottomLeft()
            && globalAlpha == shapeCommand.globalAlpha()
            && fresnelPower == shapeCommand.fresnelPower()
            && baseAlpha == shapeCommand.baseAlpha()
            && fresnelMix == shapeCommand.fresnelMix()
            && squirt == shapeCommand.squirt()
            && blurRadius == shapeCommand.blurRadius()
            && colorOffset == shapeCommand.colorOffset()
        ? shapeCommand
        : new ShapeCommand(
            shapeCommand.x(),
            shapeCommand.y(),
            shapeCommand.width(),
            shapeCommand.height(),
            radiusTopLeft,
            radiusTopRight,
            radiusBottomRight,
            radiusBottomLeft,
            shapeCommand.color(),
            globalAlpha,
            fresnelPower,
            shapeCommand.fresnelColor(),
            baseAlpha,
            shapeCommand.fresnelInvert(),
            fresnelMix,
            shapeCommand.distortStrength(),
            squirt,
            shapeCommand.z(),
            shapeCommand.secondColor(),
            colorOffset,
            shapeCommand.splitIndex(),
            shapeCommand.spans(),
            shapeCommand.spanCount(),
            shapeCommand.innerRadius(),
            shapeCommand.leftAligned(),
            shapeCommand.bottomAnchored(),
            blurRadius);
  }

  int reserve(ShapeCommand shapeCommand, BlurVertexLayout blurVertexLayout) {
    int size = this.shapeCommands.size();
    if (size == 16) {
      return -1;
    }
    this.shapeCommands.add(shapeCommand);
    this.blurVertexLayouts.add(blurVertexLayout);
    this.enabled = true;
    return size;
  }

  private static void applyShapeRenderer(ByteBuffer byteBuffer, int intValue, int intValue2) {
    byteBuffer.putFloat(intValue, (intValue2 >>> 16 & 0xFF) / 255.0F);
    byteBuffer.putFloat(intValue + 4, (intValue2 >>> 8 & 0xFF) / 255.0F);
    byteBuffer.putFloat(intValue + 8, (intValue2 & 0xFF) / 255.0F);
    byteBuffer.putFloat(intValue + 12, (intValue2 >>> 24 & 0xFF) / 255.0F);
  }

  public static void resetINSTANCE() {
    ShapeRenderer shapeRenderer = INSTANCE;
    if (shapeRenderer != null) {
      shapeRenderer.close();
      Object value = null;
      INSTANCE = (ShapeRenderer) value;
    }
  }

  public void beginGuiFrame() {
    this.shapeCommands.clear();
    this.blurVertexLayouts.clear();
    this.enabled = false;
  }

  public boolean isShapePipeline(RenderPipeline renderPipeline) {
    return renderPipeline == pipeline;
  }

  public void prepareBuffers() {
    if (!this.shapeCommands.isEmpty()) {
      if (this.enabled) {
        GpuBuffer gpuBuffer2 = this.ensureWritableParamsBuffer();
        if (gpuBuffer2 == null) {
          return;
        }
        try (MemoryStack memoryStack = MemoryStack.stackPush()) {
          var shapeCommands2 = this.shapeCommands;
          MemoryStack memoryStack2 = memoryStack;
          ByteBuffer source = this.calloc(memoryStack2, shapeCommands2);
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

  public void draw(DrawContext drawContext2, ShapeCommand shapeCommand) {
    this.beginFrame(drawContext2);
    this.enqueue(shapeCommand);
    this.flush();
  }

  public void bindParams(RenderPass waterclient_currentRenderPass) {
    if (waterclient_currentRenderPass != null) {
      if (!this.shapeCommands.isEmpty()) {
        GpuBuffer buffer = this.ensureParamsBuffer();
        if (buffer != null) {
          waterclient_currentRenderPass.setUniform("ShapeParamsArray", buffer);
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
        if (this.gpuBuffer.size() >= 18688L) {
          return this.gpuBuffer;
        }
      }
    }
    this.resetGpuBuffer();
    try {
      this.gpuBuffer =
          RenderSystem.getDevice().createBuffer(() -> "waterclient_shape_params", 136, 18688L);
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
    int size = Math.max(1, list.size()) * 73 * 4 * 4;
    ByteBuffer byteBuffer = memoryStack.calloc(size);
    for (int index = 0; index < list.size(); index++) {
      ShapeCommand shapeCommand = (ShapeCommand) list.get(index);
      int intValue = index * 73 * 4 * 4;
      byteBuffer.putFloat(intValue, shapeCommand.radiusTopLeft());
      byteBuffer.putFloat(intValue + 4, shapeCommand.radiusTopRight());
      byteBuffer.putFloat(intValue + 8, shapeCommand.radiusBottomRight());
      byteBuffer.putFloat(intValue + 12, shapeCommand.radiusBottomLeft());
      byteBuffer.putFloat(intValue + 16, shapeCommand.width());
      byteBuffer.putFloat(intValue + 20, shapeCommand.height());
      byteBuffer.putFloat((intValue + 24), computeAmount(shapeCommand));
      byteBuffer.putFloat(intValue + 28, Math.max(shapeCommand.squirt(), 0.001F));
      byteBuffer.putFloat(intValue + 32, shapeCommand.globalAlpha());
      byteBuffer.putFloat(intValue + 36, shapeCommand.fresnelPower());
      byteBuffer.putFloat(intValue + 40, shapeCommand.baseAlpha());
      byteBuffer.putFloat(intValue + 44, shapeCommand.fresnelMix());
      int intValue2 = intValue + 48;
      int intValue3 = shapeCommand.fresnelColor();
      ByteBuffer byteBuffer2 = byteBuffer;
      applyShapeRenderer(byteBuffer, intValue2, intValue3);
      byteBuffer.putFloat(intValue + 48, shapeCommand.splitIndex());
      byteBuffer.putFloat(intValue + 64, shapeCommand.fresnelInvert() ? 1.0F : 0.0F);
      byteBuffer.putFloat(intValue + 68, shapeCommand.distortStrength());
      byteBuffer.putFloat(intValue + 72, shapeCommand.z());
      byteBuffer.putFloat(intValue + 76, shapeCommand.colorOffset());
      intValue2 = intValue + 80;
      int intValue5 = shapeCommand.color();
      byteBuffer2 = byteBuffer;
      applyShapeRenderer(byteBuffer, intValue2, intValue5);
      intValue2 = intValue + 96;
      int intValue7 = shapeCommand.secondColor();
      byteBuffer2 = byteBuffer;
      applyShapeRenderer(byteBuffer, intValue2, intValue7);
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
      int intValue9 = shapeCommand.spanCount();
      byteBuffer.putFloat(intValue + 128, intValue9);
      byteBuffer.putFloat(intValue + 132, shapeCommand.innerRadius());
      byteBuffer.putFloat(intValue + 136, shapeCommand.leftAligned());
      byteBuffer.putFloat(intValue + 140, shapeCommand.bottomAnchored());
      float[] floatValues = shapeCommand.spans();
      int intValue10 = Math.min(intValue9, 64);
      for (int index2 = 0; index2 < intValue10; index2++) {
        int index3 = index2 * 4;
        byteBuffer.putFloat(intValue + 144 + index2 * 16, floatValues[index3]);
        byteBuffer.putFloat(intValue + 144 + index2 * 16 + 4, floatValues[index3 + 1]);
        byteBuffer.putFloat(intValue + 144 + index2 * 16 + 8, floatValues[index3 + 2]);
        byteBuffer.putFloat(intValue + 144 + index2 * 16 + 12, floatValues[index3 + 3]);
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
      var shapeCommands2 = this.shapeCommands;
      MemoryStack memoryStack2 = memoryStack;
      ByteBuffer data = this.calloc(memoryStack2, shapeCommands2);
      this.gpuBuffer =
          RenderSystem.getDevice().createBuffer(() -> "waterclient_shape_params", 128, data);
      this.enabled = false;
      return this.gpuBuffer;
    }
  }

  private static float computeAmount(ShapeCommand shapeCommand) {
    int intValue = Math.min(shapeCommand.spanCount(), 64);
    float[] floatValues = shapeCommand.spans();
    if (intValue > 0 && floatValues != null) {
      float MAX_VALUE = Float.MAX_VALUE;
      for (int index = 0; index < intValue; index++) {
        float floatValue = floatValues[index * 4 + 3];
        float floatValue2 = floatValues[index * 4 + 2];
        if ((floatValue - floatValue2) > 0.001F) {
          MAX_VALUE = Math.min(MAX_VALUE, (floatValue - floatValue2));
        }
      }
      return MAX_VALUE == Float.MAX_VALUE ? 0.0F : Math.max(MAX_VALUE * 0.5F, 1.5F);
    } else {
      return 0.0F;
    }
  }

  static {
    Builder builder = RenderPipeline.builder();
    builder = builder.withLocation(of("pipeline/shape"));
    builder = builder.withVertexShader(of("ui/shape/shape"));
    pipeline =
        builder
            .withFragmentShader(of("ui/shape/shape"))
            .withVertexFormat(VertexFormats.POSITION_COLOR_LINE_WIDTH, DrawMode.QUADS)
            .withBlend(BlendFunction.TRANSLUCENT)
            .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
            .withCull(false)
            .withSampler("Sampler0")
            .withUniform("DynamicTransforms", UniformType.UNIFORM_BUFFER)
            .withUniform("Projection", UniformType.UNIFORM_BUFFER)
            .withUniform("ShapeParamsArray", UniformType.UNIFORM_BUFFER)
            .withUniform("PaletteParams", UniformType.UNIFORM_BUFFER)
            .withUniform("SplitParams", UniformType.UNIFORM_BUFFER)
            .build();
  }

  public static void ensureInitialized() {}
}
