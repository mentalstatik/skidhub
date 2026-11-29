package dev.brick.util;

import net.minecraft.client.gui.GuiGraphics;

public final class Draw {
	private Draw() {}

	public static int alpha(int c, int a) { return (Math.max(0, Math.min(255, a)) << 24) | (c & 0xFFFFFF); }

	public static int lerp(int a, int b, float t) {
		t = Math.max(0, Math.min(1, t));
		int r = 0;
		for (int s = 24; s >= 0; s -= 8) {
			int x = (a >>> s) & 255, y = (b >>> s) & 255;
			r |= ((int) (x + (y - x) * t) & 255) << s;
		}
		return r;
	}

	/** Anti-aliased rounded rectangle (edge pixels use partial alpha). */
	public static void round(GuiGraphics g, int x, int y, int w, int h, float r, int c) {
		if (w <= 0 || h <= 0 || (c >>> 24) == 0) return;
		r = Math.min(r, Math.min(w, h) / 2f);
		int ri = (int) Math.ceil(r);
		if (ri <= 0) { g.fill(x, y, x + w, y + h, c); return; }
		int a = c >>> 24, rgb = c & 0xFFFFFF;
		if (h - 2 * ri > 0) g.fill(x, y + ri, x + w, y + h - ri, c);
		for (int i = 0; i < ri; i++) {
			float dy = r - (i + 0.5f);
			float inset = r - (float) Math.sqrt(Math.max(0, r * r - dy * dy));
			int k = (int) Math.floor(inset);
			float cov = k + 1 - inset;
			int fa = ((int) (a * cov) << 24) | rgb;
			int x1 = x + k + 1, x2 = x + w - k - 1;
			int top = y + i, bot = y + h - 1 - i;
			for (int row : (bot != top ? new int[]{top, bot} : new int[]{top})) {
				if (x2 > x1) g.fill(x1, row, x2, row + 1, c);
				g.fill(x + k, row, x + k + 1, row + 1, fa);
				g.fill(x + w - k - 1, row, x + w - k, row + 1, fa);
			}
		}
	}

	/** Soft glow behind an element. Draw this before the element itself. */
	public static void glow(GuiGraphics g, int x, int y, int w, int h, float r, int color, int layers, float strength) {
		for (int i = layers; i >= 1; i--) {
			int a = (int) (strength * 20 * (layers - i + 1) / layers);
			if (a > 0) round(g, x - i, y - i, w + 2 * i, h + 2 * i, r + i, alpha(color, a));
		}
	}

	public static void gradH(GuiGraphics g, int x, int y, int w, int h, int c1, int c2) {
		for (int i = 0; i < w; i++) g.fill(x + i, y, x + i + 1, y + h, lerp(c1, c2, w <= 1 ? 0 : i / (float) (w - 1)));
	}

	public static boolean in(double mx, double my, int x, int y, int w, int h) {
		return mx >= x && mx < x + w && my >= y && my < y + h;
	}

	public static void toggle(GuiGraphics g, int x, int y, float t) {
		round(g, x, y, 26, 14, 7, lerp(0xFF3A3A48, Theme.c1(), t));
		round(g, x + 2 + (int) (10 * t), y + 2, 10, 10, 5, 0xFFFFFFFF);
	}

	/** Large toggle used on module cards: magenta pill with white knob when on, grey when off. */
	public static void toggleL(GuiGraphics g, int x, int y, float t) {
		round(g, x, y, 30, 16, 8, lerp(0xFF3A3640, Theme.c1(), t));
		round(g, x + 2 + (int) (14 * t), y + 2, 12, 12, 6, lerp(0xFFB9B4C2, 0xFFFFFFFF, t));
	}
}
