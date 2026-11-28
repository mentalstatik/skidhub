package water.client.internal;

import java.util.List;

final class TextRun {
  static final TextRun INSTANCE = new TextRun(List.of(), 0.0F, 0.0F);
  private final List<TextRun.GlyphPage> glyphPages;
  private final float amount;
  private final float primaryAmount;

  TextRun(List<TextRun.GlyphPage> list, float amount2, float primaryAmount2) {
    this.glyphPages = List.copyOf(list);
    this.amount = amount2;
    this.primaryAmount = primaryAmount2;
  }

  boolean matchesState() {
    return this.glyphPages.isEmpty();
  }

  float getAmount() {
    return this.amount;
  }

  float getPrimaryAmount() {
    return this.primaryAmount;
  }

  List<TextRun.GlyphPage> getGlyphPages() {
    return this.glyphPages;
  }

  public record GlyphPage(FontAtlasPage page, List<PositionedGlyph> glyphs) {
    public GlyphPage(FontAtlasPage page, List<PositionedGlyph> glyphs) {
      glyphs = List.copyOf(glyphs);
      this.page = page;
      this.glyphs = glyphs;
    }

    public FontAtlasPage page() {
      return this.page;
    }

    public List<PositionedGlyph> glyphs() {
      return this.glyphs;
    }
  }
}
