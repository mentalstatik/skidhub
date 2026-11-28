package water.client.internal;

import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics2D;
import java.awt.Rectangle;
import java.awt.RenderingHints;
import java.awt.font.FontRenderContext;
import java.awt.font.GlyphMetrics;
import java.awt.font.GlyphVector;
import java.awt.font.LineMetrics;
import java.awt.geom.AffineTransform;
import java.awt.geom.Point2D;
import java.awt.image.BufferedImage;
import java.text.Bidi;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;

final class FontLayoutEngine implements AutoCloseable {
  private final FontFallbackResolver fontFallbackResolver;
  private final float fontSize;
  private final int supersampling;
  private final int glyphPadding;
  private final FontRenderContext fontRenderContext;
  private final Map<FontLayoutEngine.GlyphKey, AtlasGlyph> glyphCache = new HashMap<>();
  private final Map<String, TextRun> layoutCache;
  private final Map<String, Float> widthCache;
  private final List<FontAtlasPage> atlasPages;
  private final float ascent;
  private final float lineHeight;
  private final float defaultSpaceAdvance;
  private static final String METRICS_SAMPLE = "Mg";

  FontLayoutEngine(FontFallbackResolver fallbackResolver, float fontSize) {
    FontRenderer.ensureInitialized();
    this.layoutCache =
        new LinkedHashMap<String, TextRun>() {
          @Override
          protected boolean removeEldestEntry(Entry<String, TextRun> entry) {
            FontRenderer.ensureInitialized();
            return this.size() > 2048;
          }
        };
    this.widthCache =
        new LinkedHashMap<String, Float>() {
          @Override
          protected boolean removeEldestEntry(Entry<String, Float> entry2) {
            FontRenderer.ensureInitialized();
            return this.size() > 2048;
          }
        };
    this.atlasPages = new ArrayList<>();
    this.fontFallbackResolver = fallbackResolver;
    this.fontSize = fontSize;
    this.supersampling = TextMetrics.supersamplingForFontSize(fontSize);
    this.glyphPadding = TextMetrics.glyphPaddingForScale(this.supersampling);
    this.fontRenderContext =
        new FontRenderContext(
            new AffineTransform(),
            RenderingHints.VALUE_TEXT_ANTIALIAS_ON,
            RenderingHints.VALUE_FRACTIONALMETRICS_OFF);
    Font font = fallbackResolver.getFont();
    Font font2 = font.deriveFont(0, fontSize * this.supersampling);
    LineMetrics lineMetrics = font2.getLineMetrics(METRICS_SAMPLE, this.fontRenderContext);
    float ascent2 = lineMetrics.getAscent();
    this.ascent = ascent2 / this.supersampling;
    float height = lineMetrics.getHeight();
    this.lineHeight = Math.max(fontSize, height / this.supersampling);
    ascent2 = font2.createGlyphVector(this.fontRenderContext, " ").getGlyphMetrics(0).getAdvance();
    this.defaultSpaceAdvance = Math.max(ascent2 / this.supersampling, fontSize * 0.25F);
  }

  private FontAtlasPage.AtlasAllocation allocateGlyphSpace(int intValue, int intValue2) {
    FontRenderer.ensureInitialized();
    for (FontAtlasPage fontAtlasPage : this.atlasPages) {
      FontAtlasPage.AtlasAllocation atlasAllocation = fontAtlasPage.allocate(intValue, intValue2);
      if (atlasAllocation != null) {
        return atlasAllocation;
      }
    }
    FontAtlasPage fontAtlasPage2 = new FontAtlasPage();
    this.atlasPages.add(fontAtlasPage2);
    return fontAtlasPage2.allocate(intValue, intValue2);
  }

  @Override
  public void close() {
    this.glyphCache.clear();
    FontRenderer.ensureInitialized();
    this.layoutCache.clear();
    this.widthCache.clear();
    for (FontAtlasPage fontAtlasPage : this.atlasPages) {
      fontAtlasPage.close();
    }
    this.atlasPages.clear();
  }

  float width(String text) {
    FontRenderer.ensureInitialized();
    if (text != null && !text.isEmpty()) {
      return this.widthCache.computeIfAbsent(text, this::max);
    } else {
      return 0.0F;
    }
  }

  void uploadDirtyPages() {
    FontRenderer.ensureInitialized();
    for (FontAtlasPage fontAtlasPage : this.atlasPages) {
      fontAtlasPage.uploadIfDirty();
    }
  }

  Font fontFor(int intValue) {
    return this.fontFallbackResolver.computeIfAbsent(intValue);
  }

  FontLayoutEngine.ShapedRun layoutRun(Font font, String text) {
    FontRenderer.ensureInitialized();
    if (text != null && !text.isEmpty()) {
      Font font2 = this.deriveFont(font);
      char[] chars;
      GlyphVector glyphVector =
          font2.layoutGlyphVector(
              this.fontRenderContext,
              chars = text.toCharArray(),
              0,
              chars.length,
              new Bidi(text, -2).isRightToLeft() ? 1 : 0);
      int numGlyphs = glyphVector.getNumGlyphs();
      if (numGlyphs == 0) {
        return FontLayoutEngine.ShapedRun.INSTANCE;
      }
      ArrayList glyphs2 = new ArrayList(numGlyphs);
      float floatValue = 0.0F;
      float floatValue2 = 0.0F;
      for (int index = 0; index < numGlyphs; index++) {
        Point2D glyphPosition = glyphVector.getGlyphPosition(index);
        Point2D glyphPosition2 = glyphVector.getGlyphPosition(index + 1);
        float floatValue3 = (float) glyphPosition.getX();
        float x2 = floatValue3 / this.supersampling;
        float floatValue4 = (float) glyphPosition.getY();
        float y2 = floatValue4 / this.supersampling;
        float floatValue5 = (float) (glyphPosition2.getX() - glyphPosition.getX());
        float floatValue6 = Math.abs(floatValue5 / this.supersampling);
        int glyphCode2 = glyphVector.getGlyphCode(index);
        AtlasGlyph glyph2 = this.glyph(font, glyphCode2, floatValue6);
        if (glyph2.drawable()) {
          floatValue = Math.min(floatValue, x2 + glyph2.xOffset());
          floatValue2 = Math.max(floatValue2, x2 + glyph2.xOffset() + glyph2.width());
        } else {
          floatValue2 = Math.max(floatValue2, x2 + glyph2.advance());
        }
        glyphs2.add(new FontLayoutEngine.GlyphPosition(glyph2, x2, y2));
      }
      float floatValue7 = (float) glyphVector.getGlyphPosition(numGlyphs).getX();
      float advance2 =
          Math.max(Math.abs(floatValue7 / this.supersampling), floatValue2 - floatValue);
      float floatValue8 = floatValue < 0.0F ? -floatValue : 0.0F;
      if (floatValue8 > 0.0F) {
        ArrayList arrayList = new ArrayList(glyphs2.size());
        for (FontLayoutEngine.GlyphPosition glyphPosition3 :
            (java.lang.Iterable<FontLayoutEngine.GlyphPosition>) (java.lang.Iterable<?>) glyphs2) {
          arrayList.add(
              new FontLayoutEngine.GlyphPosition(
                  glyphPosition3.glyph(), glyphPosition3.x() + floatValue8, glyphPosition3.y()));
        }
        glyphs2 = arrayList;
        advance2 += floatValue8;
      }
      return new FontLayoutEngine.ShapedRun(glyphs2, advance2);
    } else {
      return FontLayoutEngine.ShapedRun.INSTANCE;
    }
  }

  private float getX(Font font, String text) {
    FontRenderer.ensureInitialized();
    if (text != null && !text.isEmpty()) {
      Font font2 = this.deriveFont(font);
      char[] chars;
      GlyphVector glyphVector =
          font2.layoutGlyphVector(
              this.fontRenderContext,
              chars = text.toCharArray(),
              0,
              chars.length,
              new Bidi(text, -2).isRightToLeft() ? 1 : 0);
      int numGlyphs = glyphVector.getNumGlyphs();
      if (numGlyphs == 0) {
        return 0.0F;
      }
      float floatValue = 0.0F;
      float floatValue2 = 0.0F;
      for (int index = 0; index < numGlyphs; index++) {
        Point2D glyphPosition = glyphVector.getGlyphPosition(index);
        Point2D glyphPosition2 = glyphVector.getGlyphPosition(index + 1);
        float floatValue3 = (float) glyphPosition.getX();
        float floatValue4 = floatValue3 / this.supersampling;
        float floatValue5 = (float) (glyphPosition2.getX() - glyphPosition.getX());
        float floatValue6 = Math.abs(floatValue5 / this.supersampling);
        int glyphCode2 = glyphVector.getGlyphCode(index);
        AtlasGlyph atlasGlyph = this.glyph(font, glyphCode2, floatValue6);
        if (atlasGlyph.drawable()) {
          floatValue = Math.min(floatValue, floatValue4 + atlasGlyph.xOffset());
          floatValue2 =
              Math.max(floatValue2, floatValue4 + atlasGlyph.xOffset() + atlasGlyph.width());
        } else {
          floatValue2 = Math.max(floatValue2, floatValue4 + atlasGlyph.advance());
        }
      }
      float floatValue7 = floatValue < 0.0F ? -floatValue : 0.0F;
      float floatValue8 = (float) glyphVector.getGlyphPosition(numGlyphs).getX();
      return Math.max(Math.abs(floatValue8 / this.supersampling), floatValue2 - floatValue)
          + floatValue7;
    } else {
      return 0.0F;
    }
  }

  private AtlasGlyph rasterizeGlyph(Font font, int intValue, float floatValue) {
    Font font2 = this.deriveFont(font);
    FontRenderer.ensureInitialized();
    GlyphVector glyphVector = font2.createGlyphVector(this.fontRenderContext, new int[] {intValue});
    GlyphMetrics glyphMetrics = glyphVector.getGlyphMetrics(0);
    float floatValue2;
    if (floatValue > 0.0F) {
      floatValue2 = floatValue;
    } else {
      float advance2 = glyphMetrics.getAdvance();
      floatValue2 = advance2 / this.supersampling;
    }
    float advance3 = Math.max(floatValue2, 0.0F);
    Rectangle pixelBounds = glyphVector.getPixelBounds(this.fontRenderContext, 0.0F, 0.0F);
    if (pixelBounds.width > 0 && pixelBounds.height > 0) {
      int intValue2 = pixelBounds.width + this.glyphPadding * 2;
      int intValue3 = pixelBounds.height + this.glyphPadding * 2;
      if (intValue2 > 0 && intValue3 > 0 && intValue2 <= 2048 && intValue3 <= 2048) {
        BufferedImage bufferedImage = new BufferedImage(intValue2, intValue3, 2);
        Graphics2D graphics = bufferedImage.createGraphics();
        graphics.setRenderingHint(
            RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
        graphics.setRenderingHint(
            RenderingHints.KEY_FRACTIONALMETRICS, RenderingHints.VALUE_FRACTIONALMETRICS_OFF);
        graphics.setRenderingHint(
            RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);
        graphics.setRenderingHint(
            RenderingHints.KEY_ALPHA_INTERPOLATION,
            RenderingHints.VALUE_ALPHA_INTERPOLATION_QUALITY);
        graphics.setRenderingHint(
            RenderingHints.KEY_COLOR_RENDERING, RenderingHints.VALUE_COLOR_RENDER_QUALITY);
        graphics.setRenderingHint(
            RenderingHints.KEY_STROKE_CONTROL, RenderingHints.VALUE_STROKE_NORMALIZE);
        graphics.setColor(Color.WHITE);
        float floatValue3 = this.glyphPadding - pixelBounds.x;
        graphics.drawGlyphVector(glyphVector, floatValue3, this.glyphPadding - pixelBounds.y);
        graphics.dispose();
        FontAtlasPage.AtlasAllocation atlasAllocation =
            this.allocateGlyphSpace(intValue2, intValue3);
        if (atlasAllocation == null) {
          return AtlasGlyph.computeAtlasGlyph(advance3);
        }
        atlasAllocation.page().copy(bufferedImage, atlasAllocation.x(), atlasAllocation.y());
        float floatValue4 = pixelBounds.x - this.glyphPadding;
        float xOffset = floatValue4 / this.supersampling;
        float floatValue5 = pixelBounds.y - this.glyphPadding;
        float yOffset = floatValue5 / this.supersampling;
        float floatValue6 = intValue2;
        float width2 = floatValue6 / this.supersampling;
        float floatValue7 = intValue3;
        float height = floatValue7 / this.supersampling;
        return new AtlasGlyph(
            atlasAllocation.page(),
            atlasAllocation.u0(),
            atlasAllocation.v0(),
            atlasAllocation.u1(),
            atlasAllocation.v1(),
            xOffset,
            yOffset,
            width2,
            height,
            advance3);
      } else {
        return AtlasGlyph.computeAtlasGlyph(advance3);
      }
    } else {
      return AtlasGlyph.computeAtlasGlyph(advance3);
    }
  }

  TextRun layout(String text) {
    FontRenderer.ensureInitialized();
    if (text != null && !text.isEmpty()) {
      return this.layoutCache.computeIfAbsent(text, this::buildLayout);
    } else {
      return TextRun.INSTANCE;
    }
  }

  private AtlasGlyph glyph(Font font, int glyphCode2, float floatValue) {
    FontLayoutEngine.GlyphKey glyphKey =
        new FontLayoutEngine.GlyphKey(FontFallbackResolver.getPSName(font), glyphCode2);
    return this.glyphCache.computeIfAbsent(
        glyphKey,
        glyphKey2 -> {
          return this.rasterizeGlyph(font, glyphCode2, floatValue);
        });
  }

  AtlasGlyph glyph(int intValue) {
    if (intValue == 9) {
      AtlasGlyph atlasGlyph = this.glyph(32);
      return atlasGlyph.withAdvance(atlasGlyph.advance() * 4.0F);
    } else {
      Font ifAbsent = this.fontFallbackResolver.computeIfAbsent(intValue);
      Font font = this.deriveFont(ifAbsent);
      GlyphVector glyphVector =
          font.createGlyphVector(this.fontRenderContext, new String(Character.toChars(intValue)));
      int glyphCode2 = glyphVector.getGlyphCode(0);
      float advance2 = glyphVector.getGlyphMetrics(0).getAdvance();
      float floatValue = advance2 / this.supersampling;
      return this.glyph(ifAbsent, glyphCode2, floatValue);
    }
  }

  float ascent() {
    return this.ascent;
  }

  private float max(String text) {
    float floatValue = 0.0F;
    FontRenderer.ensureInitialized();
    float floatValue2 = 0.0F;
    int intValue = 0;
    while (intValue < text.length()) {
      int intValue2 = text.codePointAt(intValue);
      if (intValue2 == 10) {
        intValue += Character.charCount(intValue2);
        floatValue2 = Math.max(floatValue2, floatValue);
        floatValue = 0.0F;
      } else if (intValue2 == 9) {
        intValue += Character.charCount(intValue2);
        floatValue += this.defaultSpaceAdvance * 4.0F;
      } else if (Character.isISOControl(intValue2)) {
        intValue += Character.charCount(intValue2);
      } else {
        Font font = this.fontFor(intValue2);
        int intValue3 = intValue;
        intValue += Character.charCount(intValue2);
        while (true) {
          int intValue4;
          if (intValue < text.length()
              && (intValue4 = text.codePointAt(intValue)) != 10
              && intValue4 != 9
              && !Character.isISOControl(intValue4)) {
            Font font2 = this.fontFor(intValue4);
            if (FontFallbackResolver.getPSName(font)
                .equals(FontFallbackResolver.getPSName(font2))) {
              intValue += Character.charCount(intValue4);
              continue;
            }
          }
          String text2 = text.substring(intValue3, intValue);
          floatValue += this.getX(font, text2);
          break;
        }
      }
    }
    return Math.max(floatValue2, floatValue);
  }

  private TextRun buildLayout(String text) {
    LinkedHashMap<FontAtlasPage, List<PositionedGlyph>> linkedHashMap = new LinkedHashMap<>();
    FontRenderer.ensureInitialized();
    float floatValue = 0.0F;
    float floatValue2 = 0.0F;
    float floatValue3 = 0.0F;
    float ascent2 = this.ascent;
    int intValue = 0;
    while (intValue < text.length()) {
      int intValue2 = text.codePointAt(intValue);
      if (intValue2 == 10) {
        intValue += Character.charCount(intValue2);
        floatValue3 = Math.max(floatValue3, floatValue);
        floatValue = 0.0F;
        floatValue2 += this.lineHeight;
      } else if (intValue2 == 9) {
        intValue += Character.charCount(intValue2);
        floatValue += this.glyph(9).advance();
      } else if (Character.isISOControl(intValue2)) {
        intValue += Character.charCount(intValue2);
      } else {
        Font font = this.fontFor(intValue2);
        int intValue3 = intValue;
        intValue += Character.charCount(intValue2);
        int intValue4;
        while (intValue < text.length()
            && (intValue4 = text.codePointAt(intValue)) != 10
            && intValue4 != 9
            && !Character.isISOControl(intValue4)) {
          Font font2 = this.fontFor(intValue4);
          if (!FontFallbackResolver.getPSName(font).equals(FontFallbackResolver.getPSName(font2))) {
            break;
          }
          intValue += Character.charCount(intValue4);
        }
        FontLayoutEngine.ShapedRun shapedRun =
            this.layoutRun(font, text.substring(intValue3, intValue));
        for (FontLayoutEngine.GlyphPosition glyphPosition : shapedRun.glyphs()) {
          AtlasGlyph atlasGlyph = glyphPosition.glyph();
          if (atlasGlyph.drawable()) {
            float x0 = floatValue + glyphPosition.x() + atlasGlyph.xOffset();
            float y0 = ascent2 + floatValue2 + glyphPosition.y() + atlasGlyph.yOffset();
            float x1 = x0 + atlasGlyph.width();
            float y1 = y0 + atlasGlyph.height();
            linkedHashMap
                .computeIfAbsent(atlasGlyph.page(), fontAtlasPage -> new ArrayList<>())
                .add(
                    new PositionedGlyph(
                        atlasGlyph.page(),
                        x0,
                        y0,
                        x1,
                        y1,
                        atlasGlyph.u0(),
                        atlasGlyph.v0(),
                        atlasGlyph.u1(),
                        atlasGlyph.v1()));
          }
        }
        floatValue += shapedRun.advance();
      }
    }
    floatValue3 = Math.max(floatValue3, floatValue);
    ArrayList arrayList = new ArrayList(linkedHashMap.size());
    for (Entry entry :
        (java.lang.Iterable<Entry>) (java.lang.Iterable<?>) linkedHashMap.entrySet()) {
      arrayList.add(
          new TextRun.GlyphPage(
              (FontAtlasPage) entry.getKey(), (List<PositionedGlyph>) entry.getValue()));
    }
    return new TextRun(arrayList, floatValue3, floatValue2 + this.lineHeight);
  }

  float lineHeight() {
    return this.lineHeight;
  }

  private Font deriveFont(Font font) {
    return font.deriveFont(0, this.fontSize * this.supersampling);
  }

  public record GlyphKey(String fontKey, int glyphCode) {
    public String fontKey() {
      return this.fontKey;
    }

    public int glyphCode() {
      return this.glyphCode;
    }
  }

  public record GlyphPosition(AtlasGlyph glyph, float x, float y) {
    public AtlasGlyph glyph() {
      return this.glyph;
    }

    public float x() {
      return this.x;
    }

    public float y() {
      return this.y;
    }
  }

  public record ShapedRun(List<FontLayoutEngine.GlyphPosition> glyphs, float advance) {
    static final FontLayoutEngine.ShapedRun INSTANCE =
        new FontLayoutEngine.ShapedRun(List.of(), 0.0F);

    public List<FontLayoutEngine.GlyphPosition> glyphs() {
      return this.glyphs;
    }

    public float advance() {
      return this.advance;
    }
  }
}
