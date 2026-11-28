package water.client.internal;

import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderPipeline.Builder;
import com.mojang.blaze3d.platform.DepthTestFunction;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.VertexFormat;
import com.mojang.blaze3d.vertex.VertexFormat.DrawMode;
import com.mojang.blaze3d.vertex.VertexFormatElement;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import net.minecraft.client.gl.UniformType;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.render.state.GuiRenderState;
import net.minecraft.client.texture.TextureSetup;
import net.minecraft.util.Identifier;
import org.joml.Matrix3x2f;
import org.lwjgl.system.MemoryStack;
import water.client.mixin.DrawContextMixin;

public final class HalfIconRectangleRenderer implements AutoCloseable {
  private static final VertexFormat vertexFormat =
      VertexFormat.builder()
          .add("Position", VertexFormatElement.POSITION)
          .add("UV0", VertexFormatElement.UV0)
          .add("Color", VertexFormatElement.COLOR)
          .add("LineWidth", VertexFormatElement.LINE_WIDTH)
          .build();
  private static volatile HalfIconRectangleRenderer INSTANCE;
  public static final RenderPipeline pipeline;
  private final List<HalfIconRectangleCommand> halfIconRectangleCommands = new ArrayList<>(32);
  private final Map<HalfIconRectangleRenderer.BatchKey, HalfIconRectangleRenderState>
      halfIconRectangleRenderStatesByBatchKey = new LinkedHashMap<>(32);
  private DrawContext drawContext;
  private GpuBuffer gpuBuffer;
  private boolean enabled;

  private HalfIconRectangleRenderer() {
    this.enabled = true;
  }

  public void flush() {
    Object value = null;
    this.drawContext = (DrawContext) value;
    this.halfIconRectangleRenderStatesByBatchKey.clear();
  }

  private static float max(float floatValue, float floatValue2) {
    return Math.max(0.0F, Math.min(floatValue2, floatValue));
  }

  public static HalfIconRectangleRenderer getHalfIconRectangleRenderer() {
    HalfIconRectangleRenderer halfIconRectangleRenderer = INSTANCE;
    if (halfIconRectangleRenderer != null) {
      return halfIconRectangleRenderer;
    }
    synchronized (HalfIconRectangleRenderer.class) {
      halfIconRectangleRenderer = INSTANCE;
      if (halfIconRectangleRenderer != null) {
        return halfIconRectangleRenderer;
      }
      INSTANCE = (halfIconRectangleRenderer = new HalfIconRectangleRenderer());
      return halfIconRectangleRenderer;
    }
  }

  @Override
  public void close() {
    this.halfIconRectangleCommands.clear();
    this.halfIconRectangleRenderStatesByBatchKey.clear();
    Object value = null;
    this.drawContext = (DrawContext) value;
    this.resetGpuBuffer();
  }

  private static Identifier of(String path) {
    return Identifier.of("waterclient", path);
  }

  public void enqueue(HalfIconRectangleCommand halfIconRectangleCommand) {
    DrawContext drawContext2 = this.drawContext;
    this.getFontRenderer(drawContext2, halfIconRectangleCommand);
  }

  private void getFontRenderer(
      DrawContext drawContext2, HalfIconRectangleCommand halfIconRectangleCommand) {
    if (drawContext2 != null
        && halfIconRectangleCommand != null
        && halfIconRectangleCommand.iconsVisible()) {
      try {
        HalfIconRectangleRenderer halfIconRectangleRenderer = this;
        HalfIconRectangleCommand halfIconRectangleCommand2 =
            this.computeHalfIconRectangleCommand(halfIconRectangleCommand);
        TextLayout textLayout =
            FontRenderer.getFontRenderer()
                .glyphLayout(
                    halfIconRectangleCommand2.fontName(),
                    halfIconRectangleCommand2.icon(),
                    halfIconRectangleCommand2.iconSize());
        if (textLayout.empty()) {
          return;
        }
        Matrix3x2f matrices = GuiTransforms.getMatrices(drawContext2);
        GuiRenderState renderState2 =
            ((DrawContextMixin) drawContext2).waterclient_getGuiRenderState();
        int layerSerial2 = ((GuiLayerSerialAccess) renderState2).waterclient_getLayerSerial();
        AffineTransform2D affineTransform2D = AffineTransform2D.computeAffineTransform2D(matrices);
        for (TextLayout.Page page : textLayout.pages()) {
          if (!page.glyphs().isEmpty()) {
            halfIconRectangleRenderer = this;
            List list;
            if (!(list =
                    halfIconRectangleRenderer.computePoint(
                        halfIconRectangleCommand2, textLayout, page))
                .isEmpty()) {
              HalfIconRectangleRenderer.BatchKey batchKey =
                  new HalfIconRectangleRenderer.BatchKey(
                      renderState2, layerSerial2, page.textureSetup(), affineTransform2D);
              HalfIconRectangleRenderState state =
                  this.halfIconRectangleRenderStatesByBatchKey.get(batchKey);
              if (state == null) {
                state = new HalfIconRectangleRenderState(matrices, page.textureSetup());
                state.add(halfIconRectangleCommand2, list);
                this.halfIconRectangleRenderStatesByBatchKey.put(batchKey, state);
                renderState2.addSimpleElement(state);
              } else {
                state.add(halfIconRectangleCommand2, list);
              }
            }
          }
        }
      } catch (RuntimeException failure) {
        ClientLog.logger.warn("[HalfIconRectangle] Failed to submit icon rectangle", failure);
      }
    }
  }

  private static HalfIconRectangleRenderer.Point computePoint(
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      float floatValue5,
      float floatValue6) {
    return new HalfIconRectangleRenderer.Point(
        floatValue3
            + (floatValue - floatValue3) * floatValue6
            - (floatValue2 - floatValue4) * floatValue5,
        floatValue4
            + (floatValue - floatValue3) * floatValue5
            + (floatValue2 - floatValue4) * floatValue6);
  }

  private HalfIconRectangleCommand computeHalfIconRectangleCommand(
      HalfIconRectangleCommand halfIconRectangleCommand) {
    float floatValue =
        Math.max(
            0.0F,
            Math.min(halfIconRectangleCommand.width(), halfIconRectangleCommand.height()) * 0.5F);
    float iconSize = Math.max(halfIconRectangleCommand.iconSize(), 1.0F);
    float x2 = halfIconRectangleCommand.x();
    float y2 = halfIconRectangleCommand.y();
    float width = halfIconRectangleCommand.width();
    float height = halfIconRectangleCommand.height();
    float radiusTopLeft = halfIconRectangleCommand.radiusTopLeft();
    radiusTopLeft = max(radiusTopLeft, floatValue);
    float radiusTopRight = halfIconRectangleCommand.radiusTopRight();
    radiusTopRight = max(radiusTopRight, floatValue);
    float radiusBottomRight = halfIconRectangleCommand.radiusBottomRight();
    radiusBottomRight = max(radiusBottomRight, floatValue);
    float radiusBottomLeft = halfIconRectangleCommand.radiusBottomLeft();
    radiusBottomLeft = max(radiusBottomLeft, floatValue);
    int colorTopLeft = halfIconRectangleCommand.colorTopLeft();
    int colorTopRight = halfIconRectangleCommand.colorTopRight();
    int colorBottomRight = halfIconRectangleCommand.colorBottomRight();
    int colorBottomLeft = halfIconRectangleCommand.colorBottomLeft();
    float smoothness = Math.max(halfIconRectangleCommand.smoothness(), 0.0F);
    String fontName = halfIconRectangleCommand.fontName();
    String icon = halfIconRectangleCommand.icon();
    int iconColor = halfIconRectangleCommand.iconColor();
    float spacingX = Math.max(halfIconRectangleCommand.spacingX(), iconSize);
    float spacingY = Math.max(halfIconRectangleCommand.spacingY(), iconSize);
    float paddingX = Math.max(halfIconRectangleCommand.paddingX(), 0.0F);
    float paddingY = Math.max(halfIconRectangleCommand.paddingY(), 0.0F);
    float jitterX = Math.max(halfIconRectangleCommand.jitterX(), 0.0F);
    float jitterY = Math.max(halfIconRectangleCommand.jitterY(), 0.0F);
    float floatValue6 = halfIconRectangleCommand.rotationMaxDegrees();
    return new HalfIconRectangleCommand(
        x2,
        y2,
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
        fontName,
        icon,
        iconSize,
        iconColor,
        spacingX,
        spacingY,
        paddingX,
        paddingY,
        jitterX,
        jitterY,
        max(floatValue6, 90.0F),
        halfIconRectangleCommand.seed());
  }

  int reserve(HalfIconRectangleCommand halfIconRectangleCommand) {
    int size = this.halfIconRectangleCommands.size();
    if (size == 256) {
      return -1;
    }
    this.halfIconRectangleCommands.add(halfIconRectangleCommand);
    this.enabled = true;
    return size;
  }

  public static void resetINSTANCE() {
    HalfIconRectangleRenderer halfIconRectangleRenderer = INSTANCE;
    if (halfIconRectangleRenderer != null) {
      halfIconRectangleRenderer.close();
      Object value = null;
      INSTANCE = (HalfIconRectangleRenderer) value;
    }
  }

  public void beginGuiFrame() {
    this.halfIconRectangleCommands.clear();
    this.enabled = false;
  }

  public void prepareBuffers() {
    if (!this.halfIconRectangleCommands.isEmpty()) {
      if (this.enabled) {
        GpuBuffer gpuBuffer2 = this.ensureWritableParamsBuffer();
        if (gpuBuffer2 == null) {
          return;
        }
        try (MemoryStack memoryStack = MemoryStack.stackPush()) {
          var halfIconRectangleCommands2 = this.halfIconRectangleCommands;
          MemoryStack memoryStack2 = memoryStack;
          ByteBuffer source = this.calloc(memoryStack2, halfIconRectangleCommands2);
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
    if (this.drawContext != drawContext2) {
      this.halfIconRectangleRenderStatesByBatchKey.clear();
    }
    this.drawContext = drawContext2;
  }

  public void draw(DrawContext drawContext2, HalfIconRectangleCommand halfIconRectangleCommand) {
    this.beginFrame(drawContext2);
    this.enqueue(halfIconRectangleCommand);
    this.flush();
  }

  public void bindParams(RenderPass waterclient_currentRenderPass) {
    if (waterclient_currentRenderPass != null) {
      if (!this.halfIconRectangleCommands.isEmpty()) {
        GpuBuffer buffer = this.ensureParamsBuffer();
        if (buffer != null) {
          waterclient_currentRenderPass.setUniform("RectHalfIconParamsArray", buffer);
        }
        return;
      }
    }
  }

  public boolean isHalfIconRectanglePipeline(RenderPipeline renderPipeline) {
    return renderPipeline == pipeline;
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
          RenderSystem.getDevice()
              .createBuffer(() -> "waterclient_rect_half_icon_params", 136, 12288L);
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
      HalfIconRectangleCommand halfIconRectangleCommand =
          (HalfIconRectangleCommand) list.get(index);
      int intValue = index * 3 * 4 * 4;
      byteBuffer.putFloat(intValue, halfIconRectangleCommand.x());
      byteBuffer.putFloat(intValue + 4, halfIconRectangleCommand.y());
      byteBuffer.putFloat(intValue + 8, halfIconRectangleCommand.width());
      byteBuffer.putFloat(intValue + 12, halfIconRectangleCommand.height());
      byteBuffer.putFloat(intValue + 16, halfIconRectangleCommand.radiusTopLeft());
      byteBuffer.putFloat(intValue + 20, halfIconRectangleCommand.radiusTopRight());
      byteBuffer.putFloat(intValue + 24, halfIconRectangleCommand.radiusBottomRight());
      byteBuffer.putFloat(intValue + 28, halfIconRectangleCommand.radiusBottomLeft());
      byteBuffer.putFloat(intValue + 32, halfIconRectangleCommand.smoothness());
      byteBuffer.putFloat(intValue + 36, 0.0F);
      byteBuffer.putFloat(intValue + 40, 0.0F);
      byteBuffer.putFloat(intValue + 44, 0.0F);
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
      var halfIconRectangleCommands2 = this.halfIconRectangleCommands;
      MemoryStack memoryStack2 = memoryStack;
      ByteBuffer data = this.calloc(memoryStack2, halfIconRectangleCommands2);
      this.gpuBuffer =
          RenderSystem.getDevice()
              .createBuffer(() -> "waterclient_rect_half_icon_params", 128, data);
      this.enabled = false;
      return this.gpuBuffer;
    }
  }

  private List computePoint(
      HalfIconRectangleCommand halfIconRectangleCommand,
      TextLayout textLayout,
      TextLayout.Page page) {
    ArrayList arrayList = new ArrayList(64);
    float floatValue =
        Math.max(halfIconRectangleCommand.spacingX(), Math.max(textLayout.width(), 1.0F));
    float floatValue2 =
        Math.max(halfIconRectangleCommand.spacingY(), Math.max(textLayout.height(), 1.0F));
    float floatValue3 =
        halfIconRectangleCommand.x()
            + halfIconRectangleCommand.paddingX()
            + textLayout.width() * 0.5F;
    float floatValue4 =
        halfIconRectangleCommand.y()
            + halfIconRectangleCommand.paddingY()
            + textLayout.height() * 0.5F;
    float floatValue5 =
        halfIconRectangleCommand.x()
            + halfIconRectangleCommand.width()
            - halfIconRectangleCommand.paddingX()
            - textLayout.width() * 0.5F;
    float floatValue6 =
        halfIconRectangleCommand.y()
            + halfIconRectangleCommand.height()
            - halfIconRectangleCommand.paddingY()
            - textLayout.height() * 0.5F;
    if (!(floatValue5 < floatValue3) && !(floatValue6 < floatValue4)) {
      int intValue =
          Math.min(
              96, Math.max(1, (int) Math.floor((floatValue6 - floatValue4) / floatValue2) + 1));
      int intValue2 =
          Math.min(96, Math.max(1, (int) Math.floor((floatValue5 - floatValue3) / floatValue) + 1));
      for (int index = 0; index < intValue; index++) {
        for (int index2 = 0; index2 < intValue2; index2++) {
          float floatValue7 = floatValue3 + index2 * floatValue;
          long longValue = halfIconRectangleCommand.seed();
          float floatValue8 =
              floatValue7
                  + computeAmount(longValue, index2, index, 1) * halfIconRectangleCommand.jitterX();
          floatValue7 = floatValue4 + index * floatValue2;
          longValue = halfIconRectangleCommand.seed();
          float floatValue9 =
              floatValue7
                  + computeAmount(longValue, index2, index, 2) * halfIconRectangleCommand.jitterY();
          long longValue4 = halfIconRectangleCommand.seed();
          float floatValue10 =
              (float)
                  Math.toRadians(
                      computeAmount(longValue4, index2, index, 3)
                          * halfIconRectangleCommand.rotationMaxDegrees());
          float floatValue11 = (float) Math.sin(floatValue10);
          float floatValue12 = (float) Math.cos(floatValue10);
          float floatValue13 = floatValue8 - textLayout.width() * 0.5F;
          float floatValue14 = floatValue9 - textLayout.height() * 0.5F;
          int intValue9 = halfIconRectangleCommand.iconColor();
          float floatValue15 =
              (floatValue9 - halfIconRectangleCommand.y())
                  / Math.max(halfIconRectangleCommand.height(), 1.0F);
          float floatValue16 = 1.0F - max(floatValue15, 1.0F) * 0.92F;
          int color = computeCount(intValue9, floatValue16);
          for (TextLayout.Glyph glyph : page.glyphs()) {
            float floatValue17 = floatValue13 + glyph.x0();
            float floatValue18 = floatValue14 + glyph.y0();
            float floatValue19 = floatValue13 + glyph.x1();
            float floatValue20 = floatValue14 + glyph.y1();
            HalfIconRectangleRenderer.Point point =
                computePoint(
                    floatValue17,
                    floatValue18,
                    floatValue8,
                    floatValue9,
                    floatValue11,
                    floatValue12);
            HalfIconRectangleRenderer.Point point2 =
                computePoint(
                    floatValue17,
                    floatValue20,
                    floatValue8,
                    floatValue9,
                    floatValue11,
                    floatValue12);
            HalfIconRectangleRenderer.Point point3 =
                computePoint(
                    floatValue19,
                    floatValue20,
                    floatValue8,
                    floatValue9,
                    floatValue11,
                    floatValue12);
            HalfIconRectangleRenderer.Point point4 =
                computePoint(
                    floatValue19,
                    floatValue18,
                    floatValue8,
                    floatValue9,
                    floatValue11,
                    floatValue12);
            arrayList.add(
                new HalfIconRectangleRenderState.IconQuad(
                    point.x(),
                    point.y(),
                    glyph.u0(),
                    glyph.v0(),
                    point2.x(),
                    point2.y(),
                    glyph.u0(),
                    glyph.v1(),
                    point3.x(),
                    point3.y(),
                    glyph.u1(),
                    glyph.v1(),
                    point4.x(),
                    point4.y(),
                    glyph.u1(),
                    glyph.v0(),
                    color));
          }
        }
      }
      return arrayList;
    } else {
      return List.of();
    }
  }

  private static int computeCount(int intValue, float floatValue) {
    float floatValue2 = intValue >>> 24 & 0xFF;
    int intValue2 = Math.round(floatValue2 * max(floatValue, 1.0F));
    return intValue2 << 24 | intValue & 16777215;
  }

  private static float computeAmount(long longValue, int intValue, int intValue2, int intValue3) {
    long longValue2 =
        longValue
            ^ intValue * -7046029254386353131L
            ^ intValue2 * -4658895280553007687L
            ^ intValue3 * -7723592293110705685L;
    longValue2 ^= longValue2 >>> 30;
    longValue2 *= -4658895280553007687L;
    longValue2 ^= longValue2 >>> 27;
    longValue2 *= -7723592293110705685L;
    longValue2 ^= longValue2 >>> 31;
    return (float) (longValue2 & 16777215L) / 1.6777215E7F * 2.0F - 1.0F;
  }

  static {
    Builder builder = RenderPipeline.builder();
    builder = builder.withLocation(of("pipeline/rect_half_icon"));
    builder = builder.withVertexShader(of("core/rect_half_icon"));
    pipeline =
        builder
            .withFragmentShader(of("core/rect_half_icon"))
            .withVertexFormat(vertexFormat, DrawMode.QUADS)
            .withBlend(BlendFunction.TRANSLUCENT)
            .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
            .withCull(false)
            .withSampler("Sampler0")
            .withUniform("DynamicTransforms", UniformType.UNIFORM_BUFFER)
            .withUniform("Projection", UniformType.UNIFORM_BUFFER)
            .withUniform("RectHalfIconParamsArray", UniformType.UNIFORM_BUFFER)
            .build();
  }

  public static void ensureInitialized() {}

  public record BatchKey(
      GuiRenderState renderState,
      int layerSerial,
      TextureSetup textureSetup,
      AffineTransform2D poseKey) {
    public GuiRenderState renderState() {
      return this.renderState;
    }

    public int layerSerial() {
      return this.layerSerial;
    }

    public TextureSetup textureSetup() {
      return this.textureSetup;
    }

    public AffineTransform2D poseKey() {
      return this.poseKey;
    }
  }

  public record Point(float x, float y) {
    public float x() {
      return this.x;
    }

    public float y() {
      return this.y;
    }
  }
}
