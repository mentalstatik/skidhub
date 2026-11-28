package com.zenya.utils.media;

import com.zenya.module.modules.misc.SpotifyHUD;
import com.zenya.utils.renderer.RenderUtil;
import net.minecraft.client.gui.DrawContext;

/** Shared transport controls. Capabilities always come from the selected Windows session. */
public final class MediaControls {
    private MediaControls() {}

    public static void draw(DrawContext context, int x, int y, int width, int height,
                            SpotifyHUD.MediaState state, int accent, float opacity, double mx, double my) {
        int gap = Math.max(2, height / 5), button = (width - gap * 2) / 3;
        for (int i = 0; i < 3; i++) {
            int bx = x + i * (button + gap);
            boolean enabled = !state.busy() && (i == 0 ? state.previous() : i == 1 ? state.toggle() : state.next());
            boolean hovered = SpotifyHUD.controlsAvailable() && inside(mx, my, bx, y, button, height);
            int tint = i == 1 ? accent & 0xFFFFFF : 0xFFFFFF;
            int fillAlpha = Math.round(opacity * (i == 1 ? hovered ? 110 : 70 : hovered ? 38 : 16));
            RenderUtil.drawRoundedRect(context, bx, y, button, height, Math.max(3, height * .32f),
                    fillAlpha << 24 | tint, false);
            int color = Math.round(opacity * (enabled ? 240 : 76)) << 24 | 0xF3F7FF;
            int cx = bx + button / 2, cy = y + height / 2;
            int unit = Math.max(1, height / 13), r = Math.max(3, height / 5);
            if (i == 1 && state.playing()) {
                RenderUtil.drawRoundedRect(context, cx - unit * 3, cy - r, unit * 2, r * 2, unit * .6f, color, false);
                RenderUtil.drawRoundedRect(context, cx + unit, cy - r, unit * 2, r * 2, unit * .6f, color, false);
            } else {
                boolean left = i == 0;
                for (int row = -r; row <= r; row++) {
                    int span = Math.max(1, Math.round((r - Math.abs(row)) * 1.35f));
                    if (left) context.fill(cx + r / 2 - span, cy + row, cx + r / 2 + 1, cy + row + 1, color);
                    else context.fill(cx - r / 2, cy + row, cx - r / 2 + span, cy + row + 1, color);
                }
                if (i != 1) {
                    int barX = left ? cx - r - unit : cx + r;
                    RenderUtil.drawRoundedRect(context, barX, cy - r, unit, r * 2 + 1, .5f, color, false);
                }
            }
        }
    }

    public static boolean click(double mx, double my, int x, int y, int width, int height, SpotifyHUD.MediaState state) {
        if (!inside(mx, my, x, y, width, height)) return false;
        int gap = Math.max(2, height / 5), button = (width - gap * 2) / 3;
        for (int i = 0; i < 3; i++) {
            if (inside(mx, my, x + i * (button + gap), y, button, height)) {
                if (state.busy() || !(i == 0 ? state.previous() : i == 1 ? state.toggle() : state.next())) return true;
                SpotifyHUD.runAction(i == 0 ? "prev" : i == 1 ? "toggle" : "next");
                return true;
            }
        }
        return true;
    }

    private static boolean inside(double mx, double my, int x, int y, int width, int height) {
        return mx >= x && my >= y && mx < x + width && my < y + height;
    }
}
