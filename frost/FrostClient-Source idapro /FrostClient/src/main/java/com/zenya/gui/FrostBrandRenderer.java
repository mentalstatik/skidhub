package com.zenya.gui;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.util.Identifier;

/**
 * Shared renderer for the official Frost "Fr" mark.
 */
public final class FrostBrandRenderer {
    private static final Identifier LOGO = Identifier.of("zenya", "textures/gui/frost_icon.png");

    private FrostBrandRenderer() {
    }

    public static void draw(DrawContext context, int x, int y, int width, int height) {
        draw(context, x, y, width, height, 0xFFFFFFFF);
    }

    public static void draw(DrawContext context, int x, int y, int width, int height, int color) {
        // drawTexturedQuad binds a standalone resource directly. The newer
        // drawTexture overload can silently sample an unregistered GUI-atlas
        // entry here, which is why the watermark tile appeared empty in-game.
        int size = Math.min(width, height);
        int left = x + (width - size) / 2;
        int top = y + (height - size) / 2;
        drawTinted(context, left, top, size, color);
    }

    /**
     * Draws the tightly-cropped mark supplied specifically for the HUD watermark.
     */
    public static void drawHud(DrawContext context, int x, int y, int width, int height) {
        drawHud(context, x, y, width, height, 0xFFFFFFFF);
    }

    public static void drawHud(DrawContext context, int x, int y, int width, int height, int color) {
        int size = Math.min(width, height);
        int left = x + (width - size) / 2;
        int top = y + (height - size) / 2;
        drawTinted(context, left, top, size, color);
    }

    private static void drawTinted(DrawContext context, int x, int y, int size, int color) {
        // Use the GUI texture pipeline's explicit tint overload. The older
        // normalized-UV helper has no colour parameter and always rendered
        // this white mask as white.
        context.drawTexture(RenderPipelines.GUI_TEXTURED, LOGO, x, y,
                0f, 0f, size, size, size, size, color);
    }
}
