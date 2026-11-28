package com.zenya.gui;

import com.zenya.utils.renderer.RenderUtil;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.util.Identifier;

import java.util.Map;

/**
 * Tinted icon glyphs for the HUD and Click GUI.
 *
 * <p>Each name maps to a 24x24 line-art texture in
 * {@code assets/zenya/textures/gui/icons}. One textured quad replaces the dozen
 * or more rounded-rect draws a code-drawn glyph needed, which matters because
 * every primitive here costs its own GPU draw: an eight-chip HUD strip went
 * from roughly a hundred draws per frame to eight.
 *
 * <p>Positions and sizes are snapped to whole pixels before drawing. Sampling a
 * 24px source at a fractional offset is what made the previous icons look soft,
 * and the snap costs nothing.
 */
public final class FrostIcons {

    private static final Map<String, Identifier> TEXTURES = Map.ofEntries(
            Map.entry("keyboard", icon("keyboard")),
            Map.entry("snowflake", icon("snowflake")),
            Map.entry("user", icon("user")),
            Map.entry("user-star", icon("user-star")),
            Map.entry("globe", icon("globe-check")),
            Map.entry("clock", icon("clock-12")),
            Map.entry("rocket", icon("rocket")),
            Map.entry("flame", icon("flame-kindling")),
            Map.entry("package", icon("package-minus")),
            Map.entry("download", icon("book-down")),
            Map.entry("file", icon("file-check")),
            Map.entry("notes", icon("sticky-notes")),
            Map.entry("torus", icon("torus")),
            Map.entry("donut", icon("donut")),
            Map.entry("check", icon("check-check")));

    private FrostIcons() {
    }

    private static Identifier icon(String name) {
        return Identifier.of("zenya", "textures/gui/icons/" + name + ".png");
    }

    public static boolean has(String icon) {
        return TEXTURES.containsKey(icon);
    }

    /** Draws {@code icon} into a {@code size}x{@code size} box at (x, y). */
    public static void draw(DrawContext ctx, String icon, float x, float y, float size, int color) {
        if (size <= 0f || ((color >>> 24) & 0xFF) == 0) return;
        Identifier texture = TEXTURES.get(icon);
        if (texture == null) {
            drawVector(ctx, icon, x, y, size, color);
            return;
        }
        // Whole-pixel placement keeps the 24px source aligned to the screen grid.
        RenderUtil.drawTexture(ctx, Math.round(x), Math.round(y), Math.round(size), texture, color, 0f, false);
    }

    // ── fallback glyphs ───────────────────────────────────────────────────────
    // Only names without artwork reach this path. It is deliberately small:
    // anything drawn every frame belongs in the texture set above.

    private static void drawVector(DrawContext ctx, String icon, float x, float y, float size, int color) {
        float scale = size / 16f;
        ctx.getMatrices().pushMatrix();
        ctx.getMatrices().translate(x, y);
        ctx.getMatrices().scale(scale, scale);
        switch (icon) {
            case "search" -> search(ctx, color);
            case "signal" -> signal(ctx, color);
            default -> dot(ctx, 8f, 8f, 2f, color);
        }
        ctx.getMatrices().popMatrix();
    }

    /** Lens and handle. */
    private static void search(DrawContext ctx, int color) {
        RenderUtil.drawOutline(ctx, 2.4f, 2.4f, 9.4f, 9.4f, 4.7f, 1.4f, color, false);
        line(ctx, 10.9f, 10.9f, 13.8f, 13.8f, 1.6f, color);
    }

    /** Four ascending connection bars. */
    private static void signal(DrawContext ctx, int color) {
        for (int i = 0; i < 4; i++) {
            float height = 2.6f + i * 2.9f;
            RenderUtil.drawRoundedRect(ctx, 1.9f + i * 3.4f, 13.4f - height, 2.1f, height, 1.05f, color, false);
        }
    }

    private static void dot(DrawContext ctx, float cx, float cy, float radius, int color) {
        RenderUtil.drawRoundedRect(ctx, cx - radius, cy - radius, radius * 2f, radius * 2f, radius, color, false);
    }

    private static void line(DrawContext ctx, float x1, float y1, float x2, float y2, float thickness, int color) {
        float dx = x2 - x1;
        float dy = y2 - y1;
        float length = (float) Math.sqrt(dx * dx + dy * dy);
        if (length <= 0.0001f) return;
        ctx.getMatrices().pushMatrix();
        ctx.getMatrices().translate(x1, y1);
        ctx.getMatrices().rotate((float) Math.atan2(dy, dx));
        RenderUtil.drawRoundedRect(ctx, 0f, -thickness / 2f, length, thickness, thickness / 2f, color, false);
        ctx.getMatrices().popMatrix();
    }
}
