package water.client.internal;

import java.awt.Font;
import java.awt.RenderingHints;
import java.awt.font.FontRenderContext;
import java.awt.font.GlyphVector;
import java.awt.geom.AffineTransform;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.function.IntFunction;
import java.util.function.Supplier;

final class FontFallbackResolver {
  private static final FontRenderContext FONT_RENDER_CONTEXT =
      new FontRenderContext(
          new AffineTransform(),
          RenderingHints.VALUE_TEXT_ANTIALIAS_ON,
          RenderingHints.VALUE_FRACTIONALMETRICS_OFF);
  private final String string;
  private final Supplier<Font> fonts;
  private final List<Supplier<Font>> fontsList;
  private final List<Font> primaryFonts;
  private final IntFunction<List<Font>> fontsIntFunction;
  private final Map<Integer, Font> fontsByInteger = new HashMap<>();
  private Font get;
  private static final String elementCodec = "missing";

  FontFallbackResolver(
      String string2,
      Supplier<Font> fonts2,
      List<Supplier<Font>> list,
      IntFunction<List<Font>> fontsIntFunction2) {
    FontRenderer.ensureInitialized();
    this.string = string2;
    this.fonts = fonts2;
    this.fontsList = new ArrayList<>(list);
    this.primaryFonts = new ArrayList<>(list.size());
    for (int index = 0; index < list.size(); index++) {
      this.primaryFonts.add(null);
    }
    this.fontsIntFunction = fontsIntFunction2;
  }

  String getString() {
    return this.string;
  }

  Font computeIfAbsent(int intValue) {
    var fontsByInteger2 = this.fontsByInteger;
    Integer intValue2 = intValue;
    return fontsByInteger2.computeIfAbsent(intValue2, this::isValidCodePoint);
  }

  private Font isValidCodePoint(int intValue) {
    FontRenderer.ensureInitialized();
    if (!Character.isValidCodePoint(intValue)) {
      return this.getFont();
    }
    Font font = this.getFont();
    Font font2 = font;
    Font font3 = font;
    if (canDisplay(font3, intValue)) {
      return font;
    }
    int index = 0;
    while (true) {
      if (index >= this.fontsList.size()) {
        if (this.fontsIntFunction != null) {
          for (Font font4 : this.fontsIntFunction.apply(intValue)) {
            font2 = font4;
            Font font5 = font4;
            if (canDisplay(font5, intValue)) {
              return font4;
            }
          }
        }
        return font;
      }
      Font font6 = this.primaryFonts.get(index);
      if (font6 == null) {
        font6 = this.fontsList.get(index).get();
        this.primaryFonts.set(index, font6);
      }
      font2 = font6;
      Font font8 = font6;
      if (canDisplay(font8, intValue)) {
        return font6;
      }
      index++;
    }
  }

  static String getPSName(Font font) {
    FontRenderer.ensureInitialized();
    return font == null ? elementCodec : font.getPSName() + "/" + font.getFontName(Locale.ROOT);
  }

  Font getFont() {
    FontRenderer.ensureInitialized();
    if (this.get == null) {
      this.get = this.fonts.get();
    }
    return this.get;
  }

  private static boolean canDisplay(Font font, int intValue) {
    FontRenderer.ensureInitialized();
    try {
      if (font != null && font.canDisplay(intValue)) {
        GlyphVector glyphVector =
            font.createGlyphVector(FONT_RENDER_CONTEXT, new String(Character.toChars(intValue)));
        return glyphVector.getNumGlyphs() > 0
            && glyphVector.getGlyphCode(0) != font.getMissingGlyphCode();
      } else {
        return false;
      }
    } catch (IllegalArgumentException failure) {
      return false;
    }
  }
}
