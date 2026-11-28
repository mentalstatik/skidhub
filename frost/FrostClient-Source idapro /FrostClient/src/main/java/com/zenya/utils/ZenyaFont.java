package com.zenya.utils;

import com.zenya.module.modules.client.ZenyaPlus;
import com.zenya.module.modules.client.CustomFont;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.text.OrderedText;
import net.minecraft.text.Style;
import net.minecraft.text.StyleSpriteSource;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;

public final class ZenyaFont {
    private static boolean hudRendering;

    /**
     * The custom font Identifier matching {@code assets/zenya/font/zenya.json}.
     */
    public static final Identifier ID = Identifier.of("zenya", "zenya");
    /**
     * Larger SemiBold variant — used for headings like the Themes view title.
     */
    public static final Identifier HEADING_ID = Identifier.of("zenya", "zenya_heading");
    /** Instrument Serif Italic display face used for Frost branding. */
    public static final Identifier BRAND_ID = Identifier.of("zenya", "frost_display");
    /** Instrument Serif Italic accent face for decorative secondary brand words. */
    public static final Identifier ACCENT_ID = Identifier.of("zenya", "frost_accent");
    /** Medium-weight face for module names and compact labels. */
    public static final Identifier EMPHASIS_ID = Identifier.of("zenya", "zenya_emphasis");
    /** Light condensed detail face for counts, hints, and tiny metadata only. */
    public static final Identifier DETAIL_ID = Identifier.of("zenya", "zenya_detail");
    /** Inter Black from the user-supplied family; its source face has weight 900. */
    public static final Identifier INTER_BLACK_ID = Identifier.of("zenya", "inter_black");

    private static final StyleSpriteSource.Font FONT_SOURCE = new StyleSpriteSource.Font(ID);
    private static final Style STYLE = Style.EMPTY.withFont(FONT_SOURCE);
    private static final StyleSpriteSource.Font HEADING_FONT_SOURCE = new StyleSpriteSource.Font(HEADING_ID);
    private static final Style HEADING_STYLE = Style.EMPTY.withFont(HEADING_FONT_SOURCE);
    private static final StyleSpriteSource.Font BRAND_FONT_SOURCE = new StyleSpriteSource.Font(BRAND_ID);
    private static final Style BRAND_STYLE = Style.EMPTY.withFont(BRAND_FONT_SOURCE);
    private static final StyleSpriteSource.Font ACCENT_FONT_SOURCE = new StyleSpriteSource.Font(ACCENT_ID);
    private static final Style ACCENT_STYLE = Style.EMPTY.withFont(ACCENT_FONT_SOURCE);
    private static final StyleSpriteSource.Font EMPHASIS_FONT_SOURCE = new StyleSpriteSource.Font(EMPHASIS_ID);
    private static final Style EMPHASIS_STYLE = Style.EMPTY.withFont(EMPHASIS_FONT_SOURCE);
    private static final StyleSpriteSource.Font DETAIL_FONT_SOURCE = new StyleSpriteSource.Font(DETAIL_ID);
    private static final Style DETAIL_STYLE = Style.EMPTY.withFont(DETAIL_FONT_SOURCE);
    private static final Style INTER_BLACK_STYLE = Style.EMPTY.withFont(new StyleSpriteSource.Font(INTER_BLACK_ID));

    private ZenyaFont() {
    }

    private static boolean mc() {
        // Font choice is user-controlled. Freelook and third-person must never
        // silently replace the selected Frost font with Minecraft's default.
        if (CustomFont.isActive()) return false;
        if (hudRendering) return false;
        return ZenyaPlus.useMinecraftFont();
    }

    private static Style selectedStyle(Style fallback) {
        if (!CustomFont.isActive()) return fallback;
        String variant = fallback == HEADING_STYLE ? "heading"
                : fallback == EMPHASIS_STYLE ? "emphasis"
                : fallback == DETAIL_STYLE ? "detail" : "regular";
        return Style.EMPTY.withFont(new StyleSpriteSource.Font(CustomFont.selected(hudRendering, variant)));
    }

    public static void setHudRendering(boolean rendering) {
        hudRendering = rendering;
    }

    /**
     * Wrap a plain string in {@link Text}. When the user picked MC font in
     * Zenya+, returns a styleless literal so the vanilla font is used.
     */
    public static Text text(String s) {
        Text base = Text.literal(s == null ? "" : s);
        return mc() ? base : base.copy().setStyle(selectedStyle(STYLE));
    }

    /**
     * Wrap a plain string in {@link Text} with the Zenya HEADING font style.
     * Falls back to a plain literal (vanilla font) when MC font is selected.
     */
    public static Text heading(String s) {
        Text base = Text.literal(s == null ? "" : s);
        return mc() ? base : base.copy().setStyle(selectedStyle(HEADING_STYLE));
    }

    public static void drawHeading(DrawContext context, TextRenderer tr, String s, int x, int y, int color) {
        if (mc()) {
            context.drawText(tr, Text.literal(s == null ? "" : s), x, y, color, false);
            return;
        }
        context.drawText(tr, heading(s), x, y, color, false);
    }

    public static int headingWidth(TextRenderer tr, String s) {
        if (s == null) return 0;
        if (mc()) return tr.getWidth(s);
        return tr.getWidth(heading(s));
    }

    public static Text brand(String s) {
        return Text.literal(s == null ? "" : s).setStyle(selectedStyle(BRAND_STYLE));
    }

    public static void drawBrand(DrawContext context, TextRenderer tr, String s, int x, int y, int color) {
        context.drawText(tr, brand(s), x, y, color, false);
    }

    public static void drawBrandShaded(DrawContext context, TextRenderer tr, String s,
                                       int x, int y, int color, int shadeColor) {
        Text text = brand(s);
        context.drawText(tr, text, x + 1, y + 1, shadeColor, false);
        context.drawText(tr, text, x, y, color, false);
    }

    public static void drawBrandShadedCentered(DrawContext context, TextRenderer tr, String s,
                                               int centerX, int y, int color, int shadeColor) {
        drawBrandShaded(context, tr, s, centerX - brandWidth(tr, s) / 2, y, color, shadeColor);
    }

    public static void drawBrandCentered(DrawContext context, TextRenderer tr, String s,
                                         int centerX, int y, int color) {
        drawBrand(context, tr, s, centerX - brandWidth(tr, s) / 2, y, color);
    }

    /**
     * Draws a stable per-character brand palette. The distribution is derived
     * from the character and its index, so it looks varied without changing or
     * flickering between frames.
     */
    public static void drawBrandPaletteCentered(DrawContext context, TextRenderer tr, String s,
                                                int centerX, int y, int... colors) {
        if (s == null || s.isEmpty() || colors == null || colors.length == 0) return;
        int cursor = centerX - brandWidth(tr, s) / 2;
        int index = 0;
        for (int offset = 0; offset < s.length(); ) {
            int codePoint = s.codePointAt(offset);
            String glyph = new String(Character.toChars(codePoint));
            Text styledGlyph = brand(glyph);
            int paletteIndex = Math.floorMod(codePoint * 31 + index * 17, colors.length);
            context.drawText(tr, styledGlyph, cursor, y, colors[paletteIndex], false);
            cursor += tr.getWidth(styledGlyph);
            offset += Character.charCount(codePoint);
            index++;
        }
    }

    public static int brandWidth(TextRenderer tr, String s) {
        return s == null ? 0 : tr.getWidth(brand(s));
    }

    public static Text accent(String s) {
        return Text.literal(s == null ? "" : s).setStyle(selectedStyle(ACCENT_STYLE));
    }

    public static void drawAccent(DrawContext context, TextRenderer tr, String s, int x, int y, int color) {
        context.drawText(tr, accent(s), x, y, color, false);
    }

    public static Text emphasis(String s) {
        Text base = Text.literal(s == null ? "" : s);
        return mc() ? base : base.copy().setStyle(selectedStyle(EMPHASIS_STYLE));
    }

    public static void drawEmphasis(DrawContext context, TextRenderer tr, String s,
                                    int x, int y, int color, boolean shadow) {
        context.drawText(tr, emphasis(s), x, y, color, shadow);
    }

    public static int emphasisWidth(TextRenderer tr, String s) {
        if (s == null) return 0;
        return mc() ? tr.getWidth(s) : tr.getWidth(emphasis(s));
    }

    public static Text detail(String s) {
        Text base = Text.literal(s == null ? "" : s);
        return mc() ? base : base.copy().setStyle(selectedStyle(DETAIL_STYLE));
    }

    public static void drawDetail(DrawContext context, TextRenderer tr, String s,
                                  int x, int y, int color) {
        context.drawText(tr, detail(s), x, y, color, false);
    }

    public static void drawDetail(DrawContext context, TextRenderer tr, String s,
                                  int x, int y, int color, boolean shadow) {
        context.drawText(tr, detail(s), x, y, color, shadow);
    }

    public static int detailWidth(TextRenderer tr, String s) {
        return s == null ? 0 : tr.getWidth(detail(s));
    }

    /** Always uses the font selected for HUD/world overlays, independent of GUI render state. */
    public static Text hudText(String s) {
        return Text.literal(s == null ? "" : s).setStyle(
                Style.EMPTY.withFont(new StyleSpriteSource.Font(CustomFont.selected(true, "regular"))));
    }

    public static Text interBlack(String s) {
        return Text.literal(s == null ? "" : s).setStyle(INTER_BLACK_STYLE);
    }

    public static int interBlackWidth(TextRenderer tr, String s) {
        return s == null ? 0 : tr.getWidth(interBlack(s));
    }

    public static void drawInterBlack(DrawContext context, TextRenderer tr, String s,
                                      float x, float y, int color) {
        drawFractional(context, tr, interBlack(s), x, y, color, false);
    }

    /**
     * Wrap an existing {@link Text} so the Zenya font is used. Preserves other style bits.
     * When MC font is selected, returns the original Text untouched.
     */
    public static Text wrap(Text t) {
        if (t == null) return null;
        if (mc()) return t;
        Style merged = t.getStyle().withFont(new StyleSpriteSource.Font(
                CustomFont.isActive() ? CustomFont.selected(hudRendering) : ID));
        return t.copy().setStyle(merged);
    }

    /**
     * {@code context.drawText(textRenderer, str, x, y, color, shadow)} but with the Zenya font.
     */
    public static void draw(DrawContext context, TextRenderer tr, String s, int x, int y, int color, boolean shadow) {
        if (mc()) {
            context.drawText(tr, Text.literal(s == null ? "" : s), x, y, color, shadow);
            return;
        }
        context.drawText(tr, text(s), x, y, color, shadow);
    }

    /**
     * Variant for already-styled {@link Text}. Forces the Zenya font onto the text.
     */
    public static void draw(DrawContext context, TextRenderer tr, Text t, int x, int y, int color, boolean shadow) {
        if (mc()) {
            context.drawText(tr, t == null ? Text.empty() : t, x, y, color, shadow);
            return;
        }
        context.drawText(tr, wrap(t), x, y, color, shadow);
    }

    /**
     * Variant for {@link OrderedText}; preserve formatting while selecting the same custom face.
     */
    public static void draw(DrawContext context, TextRenderer tr, OrderedText t, int x, int y, int color, boolean shadow) {
        if (mc()) {
            context.drawText(tr, t, x, y, color, shadow);
            return;
        }
        context.drawText(tr, customOrdered(t), x, y, color, shadow);
    }

    /**
     * {@code context.drawTextWithShadow(textRenderer, str, x, y, color)} but with the Zenya font.
     */
    public static void drawShadow(DrawContext context, TextRenderer tr, String s, int x, int y, int color) {
        if (mc()) {
            context.drawTextWithShadow(tr, Text.literal(s == null ? "" : s), x, y, color);
            return;
        }
        context.drawTextWithShadow(tr, text(s), x, y, color);
    }

    public static void drawShadow(DrawContext context, TextRenderer tr, Text t, int x, int y, int color) {
        if (mc()) {
            context.drawTextWithShadow(tr, t == null ? Text.empty() : t, x, y, color);
            return;
        }
        context.drawTextWithShadow(tr, wrap(t), x, y, color);
    }

    public static void drawShadow(DrawContext context, TextRenderer tr, OrderedText t, int x, int y, int color) {
        if (mc()) {
            context.drawTextWithShadow(tr, t, x, y, color);
            return;
        }
        context.drawTextWithShadow(tr, customOrdered(t), x, y, color);
    }

    /**
     * Centred draw helper — many of our HUD components draw text centred at a given point.
     */
    public static void drawCentered(DrawContext context, TextRenderer tr, String s, int centerX, int y, int color, boolean shadow) {
        int w = width(tr, s);
        if (mc()) {
            context.drawText(tr, Text.literal(s == null ? "" : s), centerX - w / 2, y, color, shadow);
            return;
        }
        Text t = text(s);
        drawFractional(context, tr, t, centerX - w * 0.5f, y, color, shadow);
    }

    /**
     * Width of a string when laid out in the Zenya font.
     */
    public static int width(TextRenderer tr, String s) {
        if (s == null) return 0;
        if (mc()) return tr.getWidth(s);
        return tr.getWidth(text(s));
    }

    public static int width(TextRenderer tr, Text t) {
        if (t == null) return 0;
        if (mc()) return tr.getWidth(t);
        return tr.getWidth(wrap(t));
    }

    public static int width(TextRenderer tr, OrderedText t) {
        if (t == null) return 0;
        if (mc()) return tr.getWidth(t);
        return tr.getWidth(customOrdered(t));
    }

    private static OrderedText customOrdered(OrderedText text) {
        if (text == null) return OrderedText.EMPTY;
        var font = selectedStyle(STYLE).getFont();
        return visitor -> text.accept((index, style, codePoint) -> {
            // Retain explicit heading/detail fonts and inline sprites. Only
            // unstyled vanilla text should inherit the selected Frost face.
            boolean vanilla = style.getFont() instanceof StyleSpriteSource.Font source
                    && source.id().equals(Identifier.ofVanilla("default"));
            return visitor.accept(index, vanilla ? style.withFont(font) : style, codePoint);
        });
    }

    /**
     * Convert a plain string to an {@link OrderedText} suitable for the {@code drawTrimmed} family.
     */
    public static OrderedText ordered(String s) {
        return text(s).asOrderedText();
    }

    /** Fractional origin with native glyph metrics; DrawContext snapshots the translated pose. */
    private static void drawFractional(DrawContext ctx, TextRenderer tr, Text text,
                                       float x, float y, int color, boolean shadow) {
        ctx.getMatrices().pushMatrix();
        try {
            ctx.getMatrices().translate(x, y);
            ctx.drawText(tr, text, 0, 0, color, shadow);
        } finally {
            ctx.getMatrices().popMatrix();
        }
    }

    public static void draw(DrawContext ctx, TextRenderer tr, String s,
                            float x, float y, int color, boolean shadow) {
        drawFractional(ctx, tr, text(s), x, y, color, shadow);
    }
    public static void draw(DrawContext ctx, TextRenderer tr, Text t,
                            float x, float y, int color, boolean shadow) {
        drawFractional(ctx, tr, t == null ? Text.empty() : wrap(t), x, y, color, shadow);
    }
    public static void drawHeading(DrawContext ctx, TextRenderer tr, String s,
                                   float x, float y, int color) {
        drawFractional(ctx, tr, heading(s), x, y, color, false);
    }
    public static void drawEmphasis(DrawContext ctx, TextRenderer tr, String s,
                                    float x, float y, int color, boolean shadow) {
        drawFractional(ctx, tr, emphasis(s), x, y, color, shadow);
    }
    public static void drawDetail(DrawContext ctx, TextRenderer tr, String s,
                                  float x, float y, int color) {
        drawFractional(ctx, tr, detail(s), x, y, color, false);
    }
    public static void drawCentered(DrawContext ctx, TextRenderer tr, String s,
                                    float centerX, float y, int color, boolean shadow) {
        drawFractional(ctx, tr, text(s), centerX - width(tr, s) * 0.5f, y, color, shadow);
    }
}
