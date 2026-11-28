package water.client.internal;

import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderPipeline.Builder;
import com.mojang.blaze3d.platform.DepthTestFunction;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.vertex.VertexFormat;
import com.mojang.blaze3d.vertex.VertexFormat.DrawMode;
import com.mojang.blaze3d.vertex.VertexFormatElement;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gl.UniformType;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.ScreenRect;
import net.minecraft.client.gui.render.state.GuiRenderState;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.client.texture.AbstractTexture;
import net.minecraft.client.texture.TextureManager;
import net.minecraft.client.texture.TextureSetup;
import net.minecraft.util.Identifier;
import org.joml.Matrix3x2f;
import water.client.mixin.DrawContextMixin;

public final class MsdfTextRenderer implements AutoCloseable {
  private static volatile MsdfTextRenderer INSTANCE;
  private static final VertexFormat vertexFormat =
      VertexFormat.builder()
          .add("Position", VertexFormatElement.POSITION)
          .add("UV0", VertexFormatElement.UV0)
          .add("Color", VertexFormatElement.COLOR)
          .add("LineWidth", VertexFormatElement.LINE_WIDTH)
          .build();
  public static final RenderPipeline pipelineMsdfTextRenderPipeline;
  public static final RenderPipeline pipelineMsdfShimmerRenderPipeline;
  public static final RenderPipeline pipeline;
  private final Map<MsdfTextRenderer.BatchKey, MsdfTextRenderState> msdfTextRenderStatesByBatchKey =
      new LinkedHashMap<>(32);
  private final Map<Identifier, MsdfTextRenderer.CachedAtlas> cachedAtlassByIdentifier =
      new HashMap<>();
  private DrawContext drawContext;

  private MsdfTextRenderer() {}

  public void flush() {
    Object value = null;
    this.drawContext = (DrawContext) value;
    this.msdfTextRenderStatesByBatchKey.clear();
  }

  public static MsdfTextRenderer getMsdfTextRenderer() {
    MsdfTextRenderer msdfTextRenderer = INSTANCE;
    if (msdfTextRenderer != null) {
      return msdfTextRenderer;
    }
    synchronized (MsdfTextRenderer.class) {
      msdfTextRenderer = INSTANCE;
      if (msdfTextRenderer != null) {
        return msdfTextRenderer;
      }
      INSTANCE = (msdfTextRenderer = new MsdfTextRenderer());
      return msdfTextRenderer;
    }
  }

  @Override
  public void close() {
    this.clearForMsdfTextRenderStatesByBatchKey();
  }

  private static Identifier of(String path) {
    return Identifier.of("waterclient", path);
  }

  public void enqueue(MsdfTextCommand msdfTextCommand) {
    DrawContext drawContext2 = this.drawContext;
    this.getIdentifier(drawContext2, msdfTextCommand, false, 0.0F, 0.0F, 0.0F, 0.0F, false, 0.0F);
  }

  private void getIdentifier(
      DrawContext drawContext2,
      MsdfTextCommand msdfTextCommand,
      boolean shimmer2,
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      boolean wave2,
      float wavePhase2) {
    if (drawContext2 != null && msdfTextCommand != null && msdfTextCommand.visible()) {
      MsdfFontData blank = MsdfFonts.isBlank(msdfTextCommand.fontName());
      if (blank != null) {
        Identifier identifier = blank.getIdentifier();
        MsdfTextRenderer msdfTextRenderer = this;
        TextureSetup glTextureView = this.getGlTextureView(identifier);
        if (glTextureView != null) {
          try {
            Matrix3x2f matrices = GuiTransforms.getMatrices(drawContext2);
            GuiRenderState state2 =
                ((DrawContextMixin) drawContext2).waterclient_getGuiRenderState();
            int layerSerial2 = ((GuiLayerSerialAccess) state2).waterclient_getLayerSerial();
            ScreenRect scissorArea2 = ScissorStack.peek();
            int intValue;
            if (shimmer2) {
              intValue = computeCount(floatValue, floatValue2, floatValue3, floatValue4);
            } else {
              intValue = 0;
            }
            int shimmerParams2 = intValue;
            MsdfTextRenderer.BatchKey batchKey =
                new MsdfTextRenderer.BatchKey(
                    state2,
                    layerSerial2,
                    blank.getIdentifier(),
                    MsdfTextRenderer.PoseKey.computePoseKey(matrices),
                    scissorArea2,
                    shimmer2,
                    intValue,
                    wave2,
                    wavePhase2);
            MsdfTextRenderState state3 = this.msdfTextRenderStatesByBatchKey.get(batchKey);
            if (state3 == null) {
              state3 =
                  new MsdfTextRenderState(matrices, glTextureView, scissorArea2, shimmer2, wave2);
              this.msdfTextRenderStatesByBatchKey.put(batchKey, state3);
              state2.addPreparedTextElement(state3);
            }
            float[] localBounds = GuiRenderTransform.getLocalBounds(matrices);
            msdfTextRenderer = this;
            this.computeAmount(
                state3,
                blank,
                msdfTextCommand,
                shimmer2,
                shimmerParams2,
                wave2,
                wavePhase2,
                localBounds);
          } catch (RuntimeException failure) {
            ClientLog.logger.warn(
                "[MSDF] Failed to submit text: {}", msdfTextCommand.text(), failure);
          }
        }
      }
    }
  }

  public float width(String text, String text2, float floatValue) {
    MsdfFontData blank = MsdfFonts.isBlank(text);
    return blank == null ? 0.0F : blank.isWhitespace(text2, floatValue);
  }

  private static float max(float floatValue) {
    return Math.max(0.0F, Math.min(1.0F, floatValue));
  }

  public void enqueueWave(MsdfTextCommand msdfTextCommand, float wavePhase2) {
    DrawContext drawContext2 = this.drawContext;
    this.getIdentifier(
        drawContext2, msdfTextCommand, false, 0.0F, 0.0F, 0.0F, 0.0F, true, wavePhase2);
  }

  public float[] glyphBounds(String text, String text2, float floatValue) {
    MsdfFontData blank = MsdfFonts.isBlank(text);
    float[] floatValues;
    if (blank == null) {
      float[] floatValues2 = new float[] {0.0F, 0.0F};
      floatValues = floatValues2;
      floatValues2[1] = 0.0F;
    } else {
      floatValues = blank.getDrawable(text2, floatValue);
    }
    return floatValues;
  }

  public static void resetINSTANCE() {
    MsdfTextRenderer msdfTextRenderer = INSTANCE;
    if (msdfTextRenderer != null) {
      msdfTextRenderer.close();
      Object value = null;
      INSTANCE = (MsdfTextRenderer) value;
    }
  }

  public static void clear() {
    MsdfTextRenderer msdfTextRenderer = INSTANCE;
    if (msdfTextRenderer != null) {
      msdfTextRenderer.clearForMsdfTextRenderStatesByBatchKey();
    } else {
      MsdfFonts.clear();
    }
  }

  public void enqueueShimmer(
      MsdfTextCommand msdfTextCommand,
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4) {
    DrawContext drawContext2 = this.drawContext;
    this.getIdentifier(
        drawContext2,
        msdfTextCommand,
        true,
        floatValue,
        floatValue2,
        floatValue3,
        floatValue4,
        false,
        0.0F);
  }

  public void beginFrame(DrawContext drawContext2) {
    if (this.drawContext != drawContext2) {
      this.msdfTextRenderStatesByBatchKey.clear();
    }
    this.drawContext = drawContext2;
  }

  private static int round(float floatValue) {
    return Math.round(max(floatValue) * 255.0F);
  }

  private static float computeAmount(float floatValue, int intValue) {
    int intValue2 = Math.round(max(floatValue) * 63.0F);
    int intValue3 = Math.round((intValue >>> 16 & 0xFF) / 255.0F * 63.0F);
    int intValue4 = Math.round((intValue >>> 8 & 0xFF) / 255.0F * 63.0F);
    int intValue5 = Math.round((intValue & 0xFF) / 255.0F * 63.0F);
    return intValue2 + intValue5 * 64 + intValue4 * 4096 + intValue3 * 262144;
  }

  private void clearForMsdfTextRenderStatesByBatchKey() {
    Object value = null;
    this.drawContext = (DrawContext) value;
    this.msdfTextRenderStatesByBatchKey.clear();
    this.cachedAtlassByIdentifier.clear();
    MsdfFonts.clear();
  }

  private static int computeCount(
      float floatValue, float floatValue2, float floatValue3, float floatValue4) {
    int intValue = round(floatValue4);
    float floatValue5 = (floatValue + 0.5F) / 2.0F;
    int intValue2 = round(floatValue5);
    int intValue3 = round(floatValue2);
    int intValue4 = round(floatValue3);
    return intValue << 24 | intValue2 << 16 | intValue3 << 8 | intValue4;
  }

  private TextureSetup getGlTextureView(Identifier id) {
    MinecraftClient instance = MinecraftClient.getInstance();
    if (instance == null) {
      return null;
    }
    TextureManager textureManager = instance.getTextureManager();
    if (textureManager == null) {
      return null;
    }
    AbstractTexture texture2 = textureManager.getTexture(id);
    if (texture2 != null && texture2.getGlTextureView() != null) {
      MsdfTextRenderer.CachedAtlas cachedAtlas = this.cachedAtlassByIdentifier.get(id);
      if (cachedAtlas != null && cachedAtlas.texture() == texture2) {
        return cachedAtlas.setup();
      }
      TextureSetup setup2 =
          TextureSetup.of(
              texture2.getGlTextureView(), RenderSystem.getSamplerCache().get(FilterMode.LINEAR));
      this.cachedAtlassByIdentifier.put(id, new MsdfTextRenderer.CachedAtlas(texture2, setup2));
      return setup2;
    } else {
      return null;
    }
  }

  private float[] isWhitespace(MsdfFontData msdfFontData, String text, float floatValue) {
    int index = 1;
    for (int index2 = 0; index2 < text.length(); index2++) {
      if (text.charAt(index2) == '\n') {
        index++;
      }
    }
    float[] floatValues = new float[index];
    int index3 = 0;
    int intValue = -1;
    int intValue2 = 0;
    while (intValue2 < text.length()) {
      int intValue3 = text.codePointAt(intValue2);
      intValue2 += Character.charCount(intValue3);
      if (intValue3 == 10) {
        floatValues[index3] = Math.max(floatValues[index3], 1.0F);
        index3++;
        intValue = -1;
      } else {
        MsdfGlyph whitespace = msdfFontData.isWhitespace(intValue3);
        if (intValue != -1) {
          int index4 = index3;
          floatValues[index4] += msdfFontData.computeAmount(intValue, intValue3) * floatValue;
        }
        int index5 = index3;
        floatValues[index5] += whitespace.advance() * floatValue;
        intValue = intValue3;
      }
    }
    for (int index6 = 0; index6 < floatValues.length; index6++) {
      floatValues[index6] = Math.max(floatValues[index6], 1.0F);
    }
    return floatValues;
  }

  private void computeAmount(
      MsdfTextRenderState msdfTextRenderState,
      MsdfFontData msdfFontData,
      MsdfTextCommand msdfTextCommand,
      boolean flag,
      int intValue,
      boolean flag2,
      float floatValue,
      float[] floatValues) {
    float size = msdfTextCommand.size();
    float floatValue2 = msdfTextCommand.x();
    float floatValue3 = msdfTextCommand.y() + msdfFontData.computeAmount(size);
    float amountWithAmount = msdfFontData.computeAmountWithAmount(size);
    String text = msdfTextCommand.text();
    MsdfTextRenderer msdfTextRenderer = this;
    float[] whitespace = this.isWhitespace(msdfFontData, text, size);
    float floatValue4 = floatValue2;
    float floatValue5 = floatValue3;
    int index = 0;
    int intValue2 = -1;
    String text2 = msdfTextCommand.text();
    int intValue3 = 0;
    while (intValue3 < text2.length()) {
      int intValue4 = text2.codePointAt(intValue3);
      intValue3 += Character.charCount(intValue4);
      if (intValue4 == 10) {
        floatValue4 = floatValue2;
        floatValue5 += amountWithAmount;
        index++;
        intValue2 = -1;
      } else {
        MsdfGlyph whitespace2 = msdfFontData.isWhitespace(intValue4);
        if (intValue2 != -1) {
          floatValue4 += msdfFontData.computeAmount(intValue2, intValue4) * size;
        }
        if (whitespace2.drawable()) {
          float floatValue6 = floatValue4 + whitespace2.planeLeft() * size;
          float floatValue7 = floatValue4 + whitespace2.planeRight() * size;
          float floatValue8 = floatValue5 - whitespace2.planeTop() * size;
          float floatValue9 = floatValue5 - whitespace2.planeBottom() * size;
          float floatValue10 = index < whitespace.length ? whitespace[index] : 1.0F;
          int colorBottomLeft;
          int colorBottomRight;
          int colorTopRight;
          int colorTopLeft;
          float l1;
          float l0;
          if (flag2) {
            l0 = floatValue;
            l1 = floatValue;
            int intValue5 = msdfTextCommand.colorTopLeft();
            msdfTextRenderer = this;
            colorTopLeft = this.hasHorizontalFade(intValue5, floatValue6, msdfTextCommand);
            int intValue6 = msdfTextCommand.colorTopRight();
            msdfTextRenderer = this;
            colorTopRight = this.hasHorizontalFade(intValue6, floatValue7, msdfTextCommand);
            int intValue7 = msdfTextCommand.colorBottomRight();
            msdfTextRenderer = this;
            colorBottomRight = this.hasHorizontalFade(intValue7, floatValue7, msdfTextCommand);
            int intValue8 = msdfTextCommand.colorBottomLeft();
            msdfTextRenderer = this;
            colorBottomLeft = this.hasHorizontalFade(intValue8, floatValue6, msdfTextCommand);
          } else if (flag) {
            int intValue9 = msdfTextCommand.colorTopLeft();
            float floatValue15 = (floatValue6 - floatValue2) / floatValue10;
            float floatValue16 = max(floatValue15);
            l0 = computeAmount(floatValue16, intValue9);
            float floatValue17 = (floatValue7 - floatValue2) / floatValue10;
            float floatValue18 = max(floatValue17);
            l1 = computeAmount(floatValue18, intValue9);
            colorTopLeft = intValue;
            colorTopRight = intValue;
            colorBottomRight = intValue;
            colorBottomLeft = intValue;
          } else {
            l0 = 0.0F;
            l1 = 0.0F;
            int intValue10 = msdfTextCommand.colorTopLeft();
            msdfTextRenderer = this;
            colorTopLeft = this.hasHorizontalFade(intValue10, floatValue6, msdfTextCommand);
            int intValue11 = msdfTextCommand.colorTopRight();
            msdfTextRenderer = this;
            colorTopRight = this.hasHorizontalFade(intValue11, floatValue7, msdfTextCommand);
            int intValue12 = msdfTextCommand.colorBottomRight();
            msdfTextRenderer = this;
            colorBottomRight = this.hasHorizontalFade(intValue12, floatValue7, msdfTextCommand);
            int intValue13 = msdfTextCommand.colorBottomLeft();
            msdfTextRenderer = this;
            colorBottomLeft = this.hasHorizontalFade(intValue13, floatValue6, msdfTextCommand);
          }
          float u0 = whitespace2.u0();
          float v0 = whitespace2.v0();
          float u1 = whitespace2.u1();
          float v1 = whitespace2.v1();
          boolean flag3 = true;
          if (floatValues != null) {
            float floatValue23 = floatValues[0];
            float floatValue24 = floatValues[1];
            float floatValue25 = floatValues[2];
            float floatValue26 = floatValues[3];
            float floatValue27 = floatValue7 - floatValue6;
            float floatValue28 = floatValue9 - floatValue8;
            if (!(floatValue7 <= floatValue23)
                && !(floatValue6 >= floatValue25)
                && !(floatValue9 <= floatValue24)
                && !(floatValue8 >= floatValue26)
                && !(floatValue27 <= 0.0F)
                && !(floatValue28 <= 0.0F)) {
              float floatValue29 = Math.max(floatValue6, floatValue23);
              float floatValue30 = Math.min(floatValue7, floatValue25);
              float floatValue31 = Math.max(floatValue8, floatValue24);
              float floatValue32 = Math.min(floatValue9, floatValue26);
              float floatValue33 = u1 - u0;
              float floatValue34 = v1 - v0;
              u0 += (floatValue29 - floatValue6) / floatValue27 * floatValue33;
              u1 -= (floatValue7 - floatValue30) / floatValue27 * floatValue33;
              v0 += (floatValue31 - floatValue8) / floatValue28 * floatValue34;
              v1 -= (floatValue9 - floatValue32) / floatValue28 * floatValue34;
              floatValue6 = floatValue29;
              floatValue7 = floatValue30;
              floatValue8 = floatValue31;
              floatValue9 = floatValue32;
            } else {
              flag3 = false;
            }
          }
          if (flag3) {
            msdfTextRenderState.addGlyph(
                floatValue6,
                floatValue8,
                floatValue7,
                floatValue9,
                u0,
                v0,
                u1,
                v1,
                colorTopLeft,
                colorTopRight,
                colorBottomRight,
                colorBottomLeft,
                l0,
                l1,
                msdfTextCommand.rotationDegrees(),
                msdfTextCommand.rotationOriginX(),
                msdfTextCommand.rotationOriginY());
          }
        }
        floatValue4 += whitespace2.advance() * size;
        intValue2 = intValue4;
      }
    }
  }

  private int hasHorizontalFade(int intValue, float floatValue, MsdfTextCommand msdfTextCommand) {
    if (!msdfTextCommand.hasHorizontalFade()) {
      return intValue;
    }
    float floatValue2 = 1.0F;
    if (msdfTextCommand.fadeLeftStrength() > 0.001F) {
      float floatValue3 = (floatValue - msdfTextCommand.fadeLeftX()) / msdfTextCommand.fadeWidth();
      float floatValue4 = max(floatValue3);
      float floatValue5 = computeAmount(floatValue4);
      floatValue2 =
          Math.min(1.0F, 1.0F - msdfTextCommand.fadeLeftStrength() * (1.0F - floatValue5));
    }
    if (msdfTextCommand.fadeRightStrength() > 0.001F) {
      float floatValue6 = (msdfTextCommand.fadeRightX() - floatValue) / msdfTextCommand.fadeWidth();
      float floatValue7 = max(floatValue6);
      float floatValue8 = computeAmount(floatValue7);
      floatValue2 =
          Math.min(floatValue2, 1.0F - msdfTextCommand.fadeRightStrength() * (1.0F - floatValue8));
    }
    return Math.round((intValue >>> 24 & 0xFF) * floatValue2) << 24 | intValue & 16777215;
  }

  private static float computeAmount(float floatValue) {
    return floatValue * floatValue * (3.0F - 2.0F * floatValue);
  }

  static {
    Builder builder = RenderPipeline.builder();
    builder = builder.withLocation(of("pipeline/msdf_text"));
    builder = builder.withVertexShader(of("core/msdf_text"));
    pipelineMsdfTextRenderPipeline =
        builder
            .withFragmentShader(of("core/msdf_text"))
            .withVertexFormat(VertexFormats.POSITION_TEXTURE_COLOR, DrawMode.QUADS)
            .withBlend(BlendFunction.TRANSLUCENT)
            .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
            .withCull(false)
            .withUniform("DynamicTransforms", UniformType.UNIFORM_BUFFER)
            .withUniform("Projection", UniformType.UNIFORM_BUFFER)
            .withSampler("Sampler0")
            .build();
    builder = RenderPipeline.builder();
    builder = builder.withLocation(of("pipeline/msdf_shimmer"));
    builder = builder.withVertexShader(of("core/msdf_shimmer"));
    pipelineMsdfShimmerRenderPipeline =
        builder
            .withFragmentShader(of("core/msdf_shimmer"))
            .withVertexFormat(vertexFormat, DrawMode.QUADS)
            .withBlend(BlendFunction.TRANSLUCENT)
            .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
            .withCull(false)
            .withUniform("DynamicTransforms", UniformType.UNIFORM_BUFFER)
            .withUniform("Projection", UniformType.UNIFORM_BUFFER)
            .withSampler("Sampler0")
            .build();
    builder = RenderPipeline.builder();
    builder = builder.withLocation(of("pipeline/msdf_wave"));
    builder = builder.withVertexShader(of("core/msdf_wave"));
    pipeline =
        builder
            .withFragmentShader(of("core/msdf_wave"))
            .withVertexFormat(vertexFormat, DrawMode.QUADS)
            .withBlend(BlendFunction.TRANSLUCENT)
            .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
            .withCull(false)
            .withUniform("DynamicTransforms", UniformType.UNIFORM_BUFFER)
            .withUniform("Projection", UniformType.UNIFORM_BUFFER)
            .withSampler("Sampler0")
            .build();
  }

  public static void ensureInitialized() {}

  public record BatchKey(
      GuiRenderState state,
      int layerSerial,
      Identifier atlas,
      MsdfTextRenderer.PoseKey pose,
      ScreenRect scissorArea,
      boolean shimmer,
      int shimmerParams,
      boolean wave,
      float wavePhase) {
    public GuiRenderState state() {
      return this.state;
    }

    public int layerSerial() {
      return this.layerSerial;
    }

    public Identifier atlas() {
      return this.atlas;
    }

    public MsdfTextRenderer.PoseKey pose() {
      return this.pose;
    }

    public ScreenRect scissorArea() {
      return this.scissorArea;
    }

    public boolean shimmer() {
      return this.shimmer;
    }

    public int shimmerParams() {
      return this.shimmerParams;
    }

    public boolean wave() {
      return this.wave;
    }

    public float wavePhase() {
      return this.wavePhase;
    }
  }

  public record CachedAtlas(AbstractTexture texture, TextureSetup setup) {
    public AbstractTexture texture() {
      return this.texture;
    }

    public TextureSetup setup() {
      return this.setup;
    }
  }

  public record PoseKey(float m00, float m01, float m10, float m11, float m20, float m21) {
    static MsdfTextRenderer.PoseKey computePoseKey(Matrix3x2f matrix3x2f) {
      return new MsdfTextRenderer.PoseKey(
          matrix3x2f.m00(),
          matrix3x2f.m01(),
          matrix3x2f.m10(),
          matrix3x2f.m11(),
          matrix3x2f.m20(),
          matrix3x2f.m21());
    }

    public float m00() {
      return this.m00;
    }

    public float m01() {
      return this.m01;
    }

    public float m10() {
      return this.m10;
    }

    public float m11() {
      return this.m11;
    }

    public float m20() {
      return this.m20;
    }

    public float m21() {
      return this.m21;
    }
  }
}
