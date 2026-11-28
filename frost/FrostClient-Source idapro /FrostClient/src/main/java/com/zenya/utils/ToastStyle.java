package com.zenya.utils;

import com.zenya.utils.renderer.RenderUtil;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.gui.DrawContext;

/** Shared readable typography and restrained surfaces for detection alerts. */
final class ToastStyle {
    private ToastStyle() {}

    static void surface(DrawContext context, int width, int height, int accent, float remaining) {
        RenderUtil.drawRoundedRect(context, 0, 0, width, height, 9f, 0xF0111924, false);
        RenderUtil.drawOutline(context, 0, 0, width, height, 9f, .7f, 0x50000000 | (accent & 0xFFFFFF), false);
        RenderUtil.drawRoundedRect(context, 8, height - 4, width - 16, 1.5f, .75f, 0x18FFFFFF, false);
        float progress = Math.max(0, Math.min(1, remaining));
        if (progress > .001f) RenderUtil.drawRoundedRect(context, 8, height - 4,
                (width - 16) * progress, 1.5f, .75f, 0xB0000000 | (accent & 0xFFFFFF), false);
    }

    static void line(DrawContext context, TextRenderer renderer, String text, int x, int y,
                     int maxWidth, int color, boolean emphasis) {
        if (text == null || maxWidth < 8) return;
        String visible = text;
        if (measure(renderer, visible, emphasis) > maxWidth) {
            while (!visible.isEmpty() && measure(renderer, visible + "…", emphasis) > maxWidth)
                visible = visible.substring(0, visible.offsetByCodePoints(visible.length(), -1));
            visible += "…";
        }
        if (emphasis) ZenyaFont.drawEmphasis(context, renderer, visible, x, y, color, false);
        else ZenyaFont.drawDetail(context, renderer, visible, x, y, color);
    }

    private static int measure(TextRenderer renderer, String text, boolean emphasis) {
        return emphasis ? ZenyaFont.emphasisWidth(renderer, text) : ZenyaFont.detailWidth(renderer, text);
    }
}
