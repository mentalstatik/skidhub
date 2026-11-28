package water.client.internal;

import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderPipeline.Builder;
import com.mojang.blaze3d.platform.DepthTestFunction;
import com.mojang.blaze3d.vertex.VertexFormat.DrawMode;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import net.minecraft.client.gl.UniformType;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.ScreenRect;
import net.minecraft.client.gui.render.state.GuiRenderState;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.util.Identifier;
import org.joml.Matrix3x2f;
import water.client.mixin.DrawContextMixin;

public final class FontRenderer implements AutoCloseable {
  private static volatile FontRenderer INSTANCE;
  public static final RenderPipeline pipelineTextAtlasRenderPipeline;
  public static final RenderPipeline pipelineTextAtlasFadeRenderPipeline;
  private final FontLoader fontLoader = new FontLoader();
  private final Map<FontRenderer.BatchKey, TextAtlasRenderState> textAtlasRenderStatesByBatchKey =
      new LinkedHashMap<>(64);
  private DrawContext drawContext;

  private FontRenderer() {}

  public void flush() {
    Object value = null;
    this.drawContext = (DrawContext) value;
    this.textAtlasRenderStatesByBatchKey.clear();
  }

  public static FontRenderer getFontRenderer() {
    FontRenderer fontRenderer = INSTANCE;
    if (fontRenderer != null) {
      return fontRenderer;
    }
    synchronized (FontRenderer.class) {
      fontRenderer = INSTANCE;
      if (fontRenderer != null) {
        return fontRenderer;
      }
      INSTANCE = (fontRenderer = new FontRenderer());
      return fontRenderer;
    }
  }

  @Override
  public void close() {
    Object value = null;
    this.drawContext = (DrawContext) value;
    this.textAtlasRenderStatesByBatchKey.clear();
    this.fontLoader.close();
  }

  private static Identifier of(String path) {
    return Identifier.of("waterclient", path);
  }

  public void enqueue(TextCommand textCommand) {
    DrawContext drawContext2 = this.drawContext;
    this.getMatrices(drawContext2, textCommand);
  }

  private void getMatrices(DrawContext drawContext2, TextCommand textCommand) {
    if (drawContext2 != null && textCommand != null) {
      this.matchesState(textCommand);
      if (textCommand.visible()) {
        try {
          FontLayoutEngine fontLayoutEngine =
              this.fontLoader.strike(textCommand.fontName(), textCommand.size());
          Matrix3x2f matrices = GuiTransforms.getMatrices(drawContext2);
          TextRun textRun = fontLayoutEngine.layout(textCommand.text());
          if (textRun.matchesState()) {
            return;
          }
          fontLayoutEngine.uploadDirtyPages();
          GuiRenderState state2 = ((DrawContextMixin) drawContext2).waterclient_getGuiRenderState();
          int layerSerial2 = ((GuiLayerSerialAccess) state2).waterclient_getLayerSerial();
          FontRenderer.PoseKey poseKey = FontRenderer.PoseKey.computePoseKey(matrices);
          ScreenRect scissorArea2 = ScissorStack.peek();
          RenderPipeline pipeline2 =
              textCommand.hasHorizontalFade()
                  ? pipelineTextAtlasFadeRenderPipeline
                  : pipelineTextAtlasRenderPipeline;
          for (TextRun.GlyphPage glyphPage : textRun.getGlyphPages()) {
            if (!glyphPage.glyphs().isEmpty()) {
              FontRenderer.BatchKey batchKey =
                  new FontRenderer.BatchKey(
                      state2, layerSerial2, glyphPage.page(), poseKey, scissorArea2, pipeline2);
              TextAtlasRenderState state3 = this.textAtlasRenderStatesByBatchKey.get(batchKey);
              if (state3 == null) {
                state3 =
                    new TextAtlasRenderState(matrices, glyphPage.page(), scissorArea2, pipeline2);
                this.textAtlasRenderStatesByBatchKey.put(batchKey, state3);
                state2.addPreparedTextElement(state3);
              }
              state3.add(
                  glyphPage.glyphs(),
                  textCommand.x(),
                  textCommand.y(),
                  textCommand.colorTopLeft(),
                  textCommand.colorTopRight(),
                  textCommand.colorBottomRight(),
                  textCommand.colorBottomLeft(),
                  textCommand.rotationDegrees(),
                  textCommand.rotationOriginX(),
                  textCommand.rotationOriginY(),
                  textCommand.fadeLeft(),
                  textCommand.fadeRight(),
                  textCommand.fadeLeftX(),
                  textCommand.fadeRightX(),
                  textCommand.fadeWidth(),
                  textCommand.fadeLeftStrength(),
                  textCommand.fadeRightStrength(),
                  textCommand.snapOrigin());
            }
          }
        } catch (RuntimeException failure) {
          ClientLog.logger.warn(
              "[FontRenderer] Failed to submit text: {}", textCommand.text(), failure);
        }
      }
    }
  }

  private TextCommand computeCount(TextCommand textCommand) {
    String fontName = textCommand.fontName();
    String text = textCommand.text();
    float x = textCommand.x();
    float y = textCommand.y();
    float size = textCommand.size();
    int intValue = textCommand.colorTopLeft();
    int colorTopLeft = matchesState(intValue);
    int intValue2 = textCommand.colorTopRight();
    int colorTopRight = matchesState(intValue2);
    int intValue3 = textCommand.colorBottomRight();
    int colorBottomRight = matchesState(intValue3);
    int intValue4 = textCommand.colorBottomLeft();
    return new TextCommand(
        fontName,
        text,
        x,
        y,
        size,
        colorTopLeft,
        colorTopRight,
        colorBottomRight,
        matchesState(intValue4),
        textCommand.rotationDegrees(),
        textCommand.rotationOriginX(),
        textCommand.rotationOriginY(),
        textCommand.fadeLeft(),
        textCommand.fadeRight(),
        textCommand.fadeLeftX(),
        textCommand.fadeRightX(),
        textCommand.fadeWidth(),
        textCommand.fadeLeftStrength(),
        textCommand.fadeRightStrength(),
        textCommand.snapOrigin());
  }

  public float width(String text, String text2, float floatValue) {
    if (text2 != null && !text2.isEmpty()) {
      return this.fontLoader.strike(text, floatValue).width(text2);
    } else {
      return 0.0F;
    }
  }

  public TextLayout glyphLayout(String text, String text2, float floatValue) {
    if (text2 != null && !text2.isEmpty() && !(floatValue <= 0.0F)) {
      try {
        FontLayoutEngine fontLayoutEngine = this.fontLoader.strike(text, floatValue);
        TextRun textRun = fontLayoutEngine.layout(text2);
        if (textRun.matchesState()) {
          return TextLayout.INSTANCE;
        }
        fontLayoutEngine.uploadDirtyPages();
        ArrayList pages = new ArrayList(textRun.getGlyphPages().size());
        for (TextRun.GlyphPage glyphPage : textRun.getGlyphPages()) {
          ArrayList glyphs = new ArrayList(glyphPage.glyphs().size());
          for (PositionedGlyph positionedGlyph : glyphPage.glyphs()) {
            glyphs.add(
                new TextLayout.Glyph(
                    positionedGlyph.x0(),
                    positionedGlyph.y0(),
                    positionedGlyph.x1(),
                    positionedGlyph.y1(),
                    positionedGlyph.u0(),
                    positionedGlyph.v0(),
                    positionedGlyph.u1(),
                    positionedGlyph.v1()));
          }
          pages.add(new TextLayout.Page(glyphPage.page().textureSetup(), glyphs));
        }
        return new TextLayout(pages, textRun.getAmount(), textRun.getPrimaryAmount());
      } catch (RuntimeException failure) {
        ClientLog.logger.warn("[FontRenderer] Failed to layout glyph pattern: {}", text2, failure);
        return TextLayout.INSTANCE;
      }
    } else {
      return TextLayout.INSTANCE;
    }
  }

  private static int matchesState(int intValue) {
    matchesState();
    return intValue;
  }

  private static boolean matchesState() {
    return false;
  }

  private boolean matchesState(TextCommand textCommand) {
    textCommand.colorTopLeft();
    matchesState();
    textCommand.colorTopRight();
    matchesState();
    textCommand.colorBottomRight();
    matchesState();
    textCommand.colorBottomLeft();
    matchesState();
    return false;
  }

  public static void resetINSTANCE() {
    FontRenderer fontRenderer = INSTANCE;
    if (fontRenderer != null) {
      fontRenderer.close();
      Object value = null;
      INSTANCE = (FontRenderer) value;
    }
  }

  public void beginFrame(DrawContext drawContext2) {
    if (this.drawContext != drawContext2) {
      this.textAtlasRenderStatesByBatchKey.clear();
    }
    this.drawContext = drawContext2;
  }

  public void draw(DrawContext drawContext2, TextCommand textCommand) {
    this.beginFrame(drawContext2);
    this.enqueue(textCommand);
    this.flush();
  }

  static {
    Builder builder = RenderPipeline.builder();
    builder = builder.withLocation(of("pipeline/text_atlas"));
    builder = builder.withVertexShader(of("core/text_atlas"));
    pipelineTextAtlasRenderPipeline =
        builder
            .withFragmentShader(of("core/text_atlas"))
            .withVertexFormat(VertexFormats.POSITION_TEXTURE_COLOR, DrawMode.QUADS)
            .withBlend(BlendFunction.TRANSLUCENT)
            .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
            .withCull(false)
            .withSampler("Sampler0")
            .withUniform("DynamicTransforms", UniformType.UNIFORM_BUFFER)
            .withUniform("Projection", UniformType.UNIFORM_BUFFER)
            .build();
    builder = RenderPipeline.builder();
    builder = builder.withLocation(of("pipeline/text_atlas_fade"));
    builder = builder.withVertexShader(of("core/text_atlas_fade"));
    pipelineTextAtlasFadeRenderPipeline =
        builder
            .withFragmentShader(of("core/text_atlas_fade"))
            .withVertexFormat(VertexFormats.POSITION_TEXTURE_COLOR, DrawMode.QUADS)
            .withBlend(BlendFunction.TRANSLUCENT)
            .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
            .withCull(false)
            .withSampler("Sampler0")
            .withUniform("DynamicTransforms", UniformType.UNIFORM_BUFFER)
            .withUniform("Projection", UniformType.UNIFORM_BUFFER)
            .build();
  }

  public static void ensureInitialized() {}

  public record BatchKey(
      GuiRenderState state,
      int layerSerial,
      FontAtlasPage page,
      FontRenderer.PoseKey pose,
      ScreenRect scissorArea,
      RenderPipeline pipeline) {
    public GuiRenderState state() {
      return this.state;
    }

    public int layerSerial() {
      return this.layerSerial;
    }

    public FontAtlasPage page() {
      return this.page;
    }

    public FontRenderer.PoseKey pose() {
      return this.pose;
    }

    public ScreenRect scissorArea() {
      return this.scissorArea;
    }

    public RenderPipeline pipeline() {
      return this.pipeline;
    }
  }

  public record PoseKey(float m00, float m01, float m10, float m11, float m20, float m21) {
    static FontRenderer.PoseKey computePoseKey(Matrix3x2f matrix3x2f) {
      return new FontRenderer.PoseKey(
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
