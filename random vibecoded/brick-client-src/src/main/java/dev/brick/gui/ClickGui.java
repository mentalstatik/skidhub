package dev.brick.gui;

import dev.brick.module.Category;
import dev.brick.module.Module;
import dev.brick.module.ModuleManager;
import dev.brick.setting.Setting;
import dev.brick.setting.Setting.*;
import dev.brick.BrickConfig;
import dev.brick.util.Draw;
import dev.brick.util.Icons;
import dev.brick.util.Friends;
import dev.brick.util.Keys;
import dev.brick.util.Fonts;
import dev.brick.util.Theme;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.input.CharacterEvent;
import net.minecraft.client.input.KeyEvent;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import org.lwjgl.glfw.GLFW;

import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class ClickGui extends Screen {
	private static final int SIDE = 154;
	private static final int TEXT = 0xFFF2EEF8, DIM = 0xFFA79BBB;
	private static int CARD, CARD_HOV, BASE = 0xFF0B0713;
	private static final java.util.Set<String> RISKY = java.util.Set.of("Kill Aura", "Criticals", "Velocity", "HitBox", "Static HitBoxes", "Aim Assist", "Trigger Bot", "Auto Clicker", "Anchor Macro", "Auto Hit Crystal", "Mace Swap");
	private String tipText; private int tipX, tipY;

	private enum Page {
		COMBAT("Combat", "MODULES", Category.COMBAT, "Fight smarter"),
		MOVEMENT("Movement", "MODULES", Category.MOVEMENT, "Get around"),
		DONUT("DonutSMP", "MODULES", Category.DONUT, "DonutSMP helpers"),
		VISUALS("Visuals", "MODULES", Category.VISUALS, "Make it pretty"),
		UTIL("Util", "MODULES", Category.UTIL, "Handy tools"),
		MISC("Misc", "MODULES", Category.MISC, "Everything else"),
		BOTS("Bots", "MODULES", Category.BOTS, "Autonomous players"),
		SETTINGS("Settings", "GENERAL", null, "Client preferences"),
		CONFIGS("Configs", "GENERAL", null, "Save your loadouts"),
		THEMES("Theme", "GENERAL", null, "Pick your accent"),
		SOCIAL("Socials", "GENERAL", null, "Friends and hosting");
		final String label, group, sub; final Category cat;
		Page(String l, String g, Category c, String s) { label = l; group = g; cat = c; sub = s; }
	}

	private interface Click { void on(int btn, double mx, double my); }
	private interface Drag { void on(double mx, double my); }

	private static final class Hit {
		final int x, y, w, h; final int[] clip; Click click; Drag drag;
		Hit(int x, int y, int w, int h, int[] clip) { this.x = x; this.y = y; this.w = w; this.h = h; this.clip = clip; }
		boolean contains(double mx, double my) {
			if (!Draw.in(mx, my, x, y, w, h)) return false;
			return clip == null || Draw.in(mx, my, clip[0], clip[1], clip[2] - clip[0], clip[3] - clip[1]);
		}
	}

	private final List<Hit> hits = new ArrayList<>();
	private int[] clip;
	private Page page = Page.COMBAT;
	private final float[] scrollTarget = new float[Page.values().length];
	private float scrollAnim, maxScroll;
	private Module popup, listening;
	private int popX, popY;
	private float popScroll;
	private final int[] popRect = new int[4];
	private Hit active;
	private String search = ""; private boolean searchFocus; private int botSel;
	private final long openedAt = System.currentTimeMillis();
	private String flash = ""; private long flashAt;
	private int px, py, pw, ph;

	public ClickGui() { super(Component.literal("Brick Client")); }

	@Override public boolean isPauseScreen() { return false; }

	private Hit hit(int x, int y, int w, int h, Click c) { Hit t = new Hit(x, y, w, h, clip); t.click = c; hits.add(t); return t; }

	// ------------------------------------------------------------------ render
	@Override
	public void render(GuiGraphics g, int mx, int my, float pt) {
		hits.clear(); clip = null; tipText = null;
		CARD = Draw.lerp(BASE, Theme.c2(), 0.10f);
		CARD_HOV = Draw.lerp(BASE, Theme.c2(), 0.18f);
		int a = (int) (GeneralSettings.OPACITY.value * 255);
		g.fill(0, 0, width, height, 0xA0000000);
		pw = Math.min(720, width - 12); ph = Math.min(410, height - 12);
		px = (width - pw) / 2; py = (height - ph) / 2;

		Draw.glow(g, px, py, pw, ph, 14, Theme.c2(), 6, 0.5f);
		Draw.round(g, px - 1, py - 1, pw + 2, ph + 2, 15, Draw.alpha(Draw.lerp(BASE, Theme.c2(), 0.55f), 0xC0));
		Draw.round(g, px, py, pw, ph, 14, Draw.alpha(0x08050E, a));

		drawSidebar(g, mx, my, a);
		drawContent(g, mx, my);
		if (popup != null) drawPopup(g, mx, my);
		if (tipText != null && popup == null) {
			int tw = Fonts.width(tipText) + 14;
			int tx = Math.min(tipX, width - tw - 4), ty = tipY + 14;
			Draw.round(g, tx - 1, ty - 1, tw + 2, 18, 8, Draw.alpha(Theme.c2(), 0xA0));
			Draw.round(g, tx, ty, tw, 16, 7, 0xFF0E0818);
			Fonts.draw(g, tipText, tx + 7, ty + 4, TEXT);
		}
	}

	private int enabledIn(Category c) { int n = 0; for (Module m : ModuleManager.of(c)) if (m.enabled) n++; return n; }

	private void drawSidebar(GuiGraphics g, int mx, int my, int a) {
		int sx = px + 8, sy = py + 8, sw = SIDE - 14, sh = ph - 16;
		Draw.round(g, sx - 1, sy - 1, sw + 2, sh + 2, 11, Draw.alpha(Draw.lerp(BASE, Theme.c2(), 0.40f), 0xD0));
		Draw.round(g, sx, sy, sw, sh, 10, Draw.alpha(0x0D0816, a));
		g.fillGradient(sx + 4, sy + sh / 2, sx + sw - 4, sy + sh - 8, 0x00000000, Draw.alpha(Theme.c2(), 0x46));

		// logo
		Draw.glow(g, sx + 12, sy + 12, 22, 22, 8, Theme.c1(), 4, 0.9f);
		Draw.round(g, sx + 12, sy + 12, 22, 22, 8, Theme.c1());
		Draw.round(g, sx + 18, sy + 18, 10, 10, 5, 0xFF0D0816);
		g.fill(sx + 24, sy + 21, sx + 30, sy + 25, 0xFF0D0816);
		Fonts.drawScaled(g, "BRICK", sx + 42, sy + 12, 0xFFFFFFFF, 1.5f);
		Fonts.drawScaled(g, GeneralSettings.SHOW_BETA.value ? "v1.0 BETA" : "v1.0", sx + 42, sy + 28, DIM, 0.75f);
		g.fill(sx + 10, sy + 44, sx + sw - 10, sy + 45, 0x1CFFFFFF);

		int y = sy + 52;
		String group = "";
		for (Page p : Page.values()) {
			if (!p.group.equals(group)) {
				group = p.group;
				if (!p.group.equals("MODULES")) y += 6;
				Fonts.drawScaled(g, group, sx + 12, y, 0xFF8F84A6, 0.75f);
				y += 13;
			}
			int tx = sx + 2, tw = sw - 4, th = 19;
			boolean sel = p == page, hov = Draw.in(mx, my, tx, y, tw, th);
			if (sel) {
				Draw.gradH(g, tx, y, tw, th, Draw.alpha(Theme.c2(), 0x70), Draw.alpha(Theme.c2(), 0x10));
				Draw.round(g, tx, y + 1, 2, th - 2, 1, Theme.c1());
			} else if (hov) Draw.gradH(g, tx, y, tw, th, 0x16FFFFFF, 0x04FFFFFF);
			Icons.draw(g, p.ordinal(), tx + 10, y + 5, sel ? Theme.c1() : 0xFF9A90AE);
			Fonts.draw(g, p.label, tx + 26, y + 5, sel ? 0xFFFFFFFF : 0xFFC8C0D8);
			if (p.cat != null) {
				int n = enabledIn(p.cat);
				if (n > 0) {
					String s = String.valueOf(n);
					int bw = Math.max(13, Fonts.width(s) + 8);
					Draw.round(g, tx + tw - bw - 6, y + 4, bw, 11, 5.5f, Draw.alpha(Theme.c2(), 0x55));
					Fonts.center(g, s, tx + tw - 6 - bw / 2, y + 5, 0xFFE9DDFF);
				}
			}
			final Page target = p;
			hit(tx, y, tw, th, (b, x, yy) -> { page = target; popup = null; listening = null; scrollAnim = scrollTarget[target.ordinal()]; });
			y += th + 1;
		}

		// profile card with pixel avatar
		var pl = Minecraft.getInstance().player;
		String name = pl == null ? "Player" : pl.getName().getString();
		int ay = sy + sh - 42;
		Draw.round(g, sx + 6, ay - 1, sw - 12, 34, 9, Draw.alpha(Theme.c2(), 0x50));
		Draw.round(g, sx + 7, ay, sw - 14, 32, 8, 0xFF110A1C);
		int hash = name.hashCode();
		for (int r = 0; r < 4; r++) for (int c = 0; c < 4; c++) {
			int v = (hash >>> ((r * 4 + c) * 2)) & 3;
			int col = switch (v) { case 0 -> 0xFF2D6BE0; case 1 -> 0xFF39B6E8; case 2 -> 0xFFEDEDF5; default -> 0xFF1B2A55; };
			g.fill(sx + 14 + c * 5, ay + 6 + r * 5, sx + 19 + c * 5, ay + 11 + r * 5, col);
		}
		Draw.round(g, sx + 28, ay + 22, 6, 6, 3, 0xFF3DDC84);
		Fonts.draw(g, Fonts.trim(name, sw - 62), sx + 40, ay + 7, 0xFFFFFFFF);
		Fonts.drawScaled(g, GeneralSettings.SHOW_BETA.value ? "Beta Build" : "Build", sx + 40, ay + 19, DIM, 0.8f);
	}

	private void drawHeader(GuiGraphics g, int mx, int my, int cx, int cw) {
		int hy = py + 10, hh = 28;
		Draw.round(g, cx - 1, hy - 1, cw + 2, hh + 2, 9, Draw.alpha(Draw.lerp(BASE, Theme.c2(), 0.38f), 0xD0));
		Draw.round(g, cx, hy, cw, hh, 8, 0xFF0F0919);
		var pl = Minecraft.getInstance().player;
		Fonts.draw(g, "Hello, " + (pl == null ? "Player" : pl.getName().getString()), cx + 12, hy + 10, 0xFFFFFFFF);
		String clock = LocalTime.now().format(DateTimeFormatter.ofPattern("HH:mm"));
		Fonts.center(g, clock, cx + (int) (cw * 0.42f), hy + 10, Theme.c1());

		int sw = Math.min(150, cw / 3), sx = cx + cw - sw - 6;
		Draw.round(g, sx - 1, hy + 3, sw + 2, 22, 9, searchFocus ? Draw.alpha(Theme.c1(), 0xB0) : Draw.alpha(Theme.c2(), 0x50));
		Draw.round(g, sx, hy + 4, sw, 20, 8, 0xFF0B0612);
		Icons.draw(g, 3, sx + 7, hy + 10, 0xFFB3A8C8);
		boolean caret = searchFocus && (System.currentTimeMillis() / 500) % 2 == 0;
		String shown = search.isEmpty() && !searchFocus ? "Search modules..." : Fonts.trim(search, sw - 30) + (caret ? "|" : "");
		Fonts.draw(g, shown, sx + 20, hy + 10, search.isEmpty() ? 0xFF8F84A6 : TEXT);
		hit(sx, hy + 4, sw, 20, (b, x, yy) -> searchFocus = true);

		int bx = sx - 28;
		Draw.round(g, bx - 1, hy + 3, 22, 22, 7, Draw.alpha(Theme.c2(), 0x50));
		Draw.round(g, bx, hy + 4, 20, 20, 6, 0xFF0B0612);
		Icons.draw(g, 7, bx + 6, hy + 10, 0xFFB3A8C8);

		Draw.glow(g, cx, hy + hh + 3, cw, 2, 1, Theme.c2(), 3, 0.6f);
		Draw.gradH(g, cx, hy + hh + 3, cw, 2, Theme.c1(), Theme.c2());
	}

	private void drawContent(GuiGraphics g, int mx, int my) {
		int cx = px + SIDE + 4, cw = pw - SIDE - 14;
		boolean searching = !search.isEmpty() && page.cat != null;
		List<Module> shownMods = new ArrayList<>();
		if (searching) { String q = search.toLowerCase(); for (Module m : ModuleManager.ALL) if (m.name.toLowerCase().contains(q)) shownMods.add(m); }
		else if (page.cat != null) shownMods = ModuleManager.of(page.cat);
		drawHeader(g, mx, my, cx, cw);

		int vy = py + 52, vh = ph - 52 - 12, vw = cw - 12;
		if (page == Page.BOTS && !searching) {
			drawBots(g, mx, my, cx, vy, cw, vh);
		} else {
			clip = new int[]{cx - 4, vy, cx + cw, vy + vh};
			g.enableScissor(clip[0], clip[1], clip[2], clip[3]);
			int top = vy - (int) scrollAnim;
			int y;
			if (page.cat == null) {
				Fonts.drawScaled(g, page.label, cx, top + 2, 0xFFFFFFFF, 1.25f);
				Fonts.draw(g, page.sub, cx, top + 17, DIM);
				int t2 = top + 32;
				y = switch (page) {
					case SETTINGS -> drawSettingsPage(g, mx, my, cx, t2, vw);
					case THEMES -> drawThemes(g, mx, my, cx, t2, vw);
					case SOCIAL -> drawSocial(g, mx, my, cx, t2, vw);
					default -> drawConfigs(g, mx, my, cx, t2, vw);
				};
			} else y = drawGrid(g, mx, my, cx, top, vw, shownMods);
			g.disableScissor();
			clip = null;
			float contentH = y - top;
			maxScroll = Math.max(0, contentH - vh);
			int pi = page.ordinal();
			scrollTarget[pi] = Math.max(0, Math.min(maxScroll, scrollTarget[pi]));
			scrollAnim += (scrollTarget[pi] - scrollAnim) * 0.3f;
			if (maxScroll > 0) scrollbar(g, cx + cw - 5, vy, vh, contentH);
		}
	}

	private void scrollbar(GuiGraphics g, int tx, int vy, int vh, float contentH) {
		int thumbH = Math.max(24, (int) (vh * (vh / contentH)));
		int thumbY = vy + (int) ((vh - thumbH) * (scrollAnim / Math.max(1, maxScroll)));
		Draw.round(g, tx, vy, 4, vh, 2, 0x14FFFFFF);
		Draw.round(g, tx, thumbY, 4, thumbH, 2, Theme.c1());
		final int fvy = vy, fvh = vh, fth = thumbH;
		Hit h = hit(tx - 4, vy, 12, vh, null);
		Drag d = (mx2, my2) -> {
			float f = (float) ((my2 - fvy - fth / 2.0) / Math.max(1, fvh - fth));
			scrollTarget[page.ordinal()] = Math.max(0, Math.min(maxScroll, f * maxScroll));
			scrollAnim = scrollTarget[page.ordinal()];
		};
		h.click = (b, x, yy) -> d.on(x, yy);
		h.drag = d;
	}

	// ------------------------------------------------------------------ module grid (Corz-style cards)
	private int drawGrid(GuiGraphics g, int mx, int my, int x, int y, int w, List<Module> list) {
		if (list.isEmpty()) { Fonts.draw(g, "Nothing here.", x, y + 6, DIM); return y + 24; }
		int cols = w >= 380 ? 2 : 1, gap = 7, cardW = (w - gap * (cols - 1)) / cols, h = 40, i = 0;
		for (Module m : list) {
			int cxp = x + (i % cols) * (cardW + gap), cyp = y + (i / cols) * (h + gap);
			i++;
			m.anim += ((m.enabled ? 1 : 0) - m.anim) * 0.25f;
			boolean hov = Draw.in(mx, my, cxp, cyp, cardW, h) && popup == null;
			float e = m.anim;
			int border = Draw.lerp(Draw.lerp(BASE, Theme.c2(), 0.40f), Draw.lerp(BASE, Theme.c2(), 0.95f), e);
			int fill = Draw.lerp(Draw.lerp(BASE, Theme.c2(), hov ? 0.17f : 0.11f), Draw.lerp(BASE, Theme.c2(), 0.30f), e);
			if (e > 0.05f) Draw.glow(g, cxp, cyp, cardW, h, 8, Theme.c2(), 4, 0.55f * e);
			Draw.round(g, cxp - 1, cyp - 1, cardW + 2, h + 2, 9, border);
			Draw.round(g, cxp, cyp, cardW, h, 8, fill);
			g.fill(cxp + 6, cyp + h - 1, cxp + cardW - 6, cyp + h, Draw.alpha(Theme.c2(), 0xC0));

			String nm = Fonts.trim(m.name, cardW - 110);
			Fonts.draw(g, nm, cxp + 12, cyp + 8, 0xFFFFFFFF);
			int ix = cxp + 12 + Fonts.width(nm) + 6;
			boolean overInfo = Draw.in(mx, my, ix, cyp + 7, 10, 10);
			Icons.info(g, ix, cyp + 7, overInfo ? 0xFFFFFFFF : 0xFFD6CFE6, fill);
			if (overInfo && popup == null) { tipText = m.desc; tipX = mx; tipY = my; }
			if (RISKY.contains(m.name)) Icons.diamond(g, ix + 15, cyp + 8, 0xFFE5242D);

			Fonts.drawScaled(g, "KeyBind:", cxp + 12, cyp + 23, 0xFFD6CFE6, 0.85f);
			int kx = cxp + 12 + (int) (Fonts.width("KeyBind:") * 0.85f) + 5;
			if (m.bind < 0) Icons.keybox(g, kx, cyp + 23, 0xFFD6CFE6, fill);
			else Fonts.drawScaled(g, Keys.name(m.bind), kx, cyp + 23, Theme.c1(), 0.85f);

			Draw.toggleL(g, cxp + cardW - 40, cyp + 12, e);
			hit(cxp, cyp, cardW, h, (b, cx2, cy2) -> {
				if (b == 0) m.toggle();
				else if (b == 1 && !m.settings.isEmpty()) { popup = m; popX = (int) cx2; popY = (int) cy2; popScroll = 0; }
			});
		}
		int rows = (list.size() + cols - 1) / cols;
		return y + rows * (h + gap);
	}

	// ------------------------------------------------------------------ bots page (list | preview | settings)
	private void drawBots(GuiGraphics g, int mx, int my, int x, int y, int w, int h) {
		List<Module> bots = ModuleManager.of(Category.BOTS);
		if (bots.isEmpty()) { Fonts.draw(g, "No bots.", x, y + 6, DIM); return; }
		botSel = Math.max(0, Math.min(bots.size() - 1, botSel));
		Module bot = bots.get(botSel);

		int listW = 38;
		for (int i = 0; i < bots.size(); i++) {
			Module m = bots.get(i);
			int by = y + i * 44;
			boolean sel = i == botSel;
			if (sel) Draw.round(g, x - 1, by - 1, listW + 2, listW + 2, 10, Draw.alpha(Theme.c1(), 0xB0));
			Draw.round(g, x, by, listW, listW, 9, 0xFF111826);
			Fonts.drawScaled(g, m.name.substring(0, 1), x + 12, by + 9, sel ? Theme.c1() : 0xFF6B7788, 1.6f);
			if (m.enabled) Draw.round(g, x + listW - 9, by + 4, 5, 5, 2.5f, 0xFF3DDC84);
			final int idx = i;
			hit(x, by, listW, listW, (b, cx, cy) -> botSel = idx);
		}

		int pvx = x + listW + 10, pvw = Math.max(90, Math.min(170, (w - listW) * 38 / 100));
		Draw.round(g, pvx, y, pvw, h, 10, CARD);
		Fonts.drawScaled(g, "BOT-0" + (botSel + 1), pvx + 10, y + 9, DIM, 0.75f);
		String st = bot.enabled ? "ACTIVE" : "OFFLINE";
		int sw = (int) (Fonts.width(st) * 0.75f);
		Draw.round(g, pvx + pvw - sw - 20, y + 11, 5, 5, 2.5f, bot.enabled ? 0xFF3DDC84 : 0xFF5E6A7C);
		Fonts.drawScaled(g, st, pvx + pvw - sw - 10, y + 9, bot.enabled ? 0xFF3DDC84 : DIM, 0.75f);
		int ccx = pvx + pvw / 2, ccy = y + h / 2 - 8;
		Draw.glow(g, ccx - 28, ccy - 28, 56, 56, 28, Theme.c1(), 10, bot.enabled ? 0.9f : 0.35f);
		Draw.round(g, ccx - 28, ccy - 28, 56, 56, 28, Draw.alpha(Theme.c1(), 0x26));
		Draw.round(g, ccx - 24, ccy - 24, 48, 48, 24, 0xFF0D1420);
		g.pose().pushMatrix(); g.pose().translate(ccx - 12, ccy - 12); g.pose().scale(3f, 3f);
		Icons.draw(g, 6, 0, 0, Theme.c1());
		g.pose().popMatrix();
		Fonts.center(g, Fonts.trim(bot.name, pvw - 12), ccx, y + h - 34, 0xFFFFFFFF);
		Fonts.drawScaled(g, "right panel: settings", pvx + 10, y + h - 16, 0xFF4F5B6D, 0.7f);

		int dx = pvx + pvw + 10, dw = x + w - dx;
		Draw.round(g, dx, y, dw, h, 10, CARD);
		Fonts.drawScaled(g, bot.name.contains("Builder") ? "BUILDER BOT" : "PVP BOT", dx + 14, y + 10, Theme.c1(), 0.75f);
		Fonts.drawScaled(g, bot.name, dx + 14, y + 22, 0xFFFFFFFF, 1.2f);
		int nameW = (int) (Fonts.width(bot.name) * 1.2f);
		int bx = dx + 14 + nameW + 6;
		if (bx + 30 < dx + dw - 50) {
			Draw.round(g, bx, y + 25, 30, 11, 5.5f, Draw.alpha(Theme.c1(), 0x40));
			Fonts.center(g, "BETA", bx + 15, y + 27, Theme.c1());
		}
		bot.anim += ((bot.enabled ? 1 : 0) - bot.anim) * 0.25f;
		Draw.toggle(g, dx + dw - 40, y + 14, bot.anim);
		hit(dx + dw - 44, y + 10, 36, 22, (b, cx, cy) -> bot.toggle());
		Fonts.draw(g, Fonts.trim(bot.desc, dw - 28), dx + 14, y + 42, DIM);
		g.fill(dx + 14, y + 58, dx + dw - 14, y + 59, 0x14FFFFFF);

		int sy = y + 64, sh = h - 70;
		List<Setting> rows = bot.settings;
		int contentH = rowsHeight(rows) + 6;
		maxScroll = Math.max(0, contentH - sh);
		int pi = page.ordinal();
		scrollTarget[pi] = Math.max(0, Math.min(maxScroll, scrollTarget[pi]));
		scrollAnim += (scrollTarget[pi] - scrollAnim) * 0.3f;
		clip = new int[]{dx + 4, sy, dx + dw - 4, sy + sh};
		g.enableScissor(clip[0], clip[1], clip[2], clip[3]);
		int ry = sy - (int) scrollAnim;
		for (Setting s : rows) ry += drawSetting(g, s, dx + 14, ry, dw - 28 - (maxScroll > 0 ? 8 : 0), mx, my);
		g.disableScissor();
		clip = null;
		if (maxScroll > 0) scrollbar(g, dx + dw - 12, sy, sh, contentH);
	}

	// ----------------------------------------------------------------- pages
	private int drawSettingsPage(GuiGraphics g, int mx, int my, int x, int y, int w) {
		int hh = rowsHeight(GeneralSettings.LIST) + 12;
		Draw.round(g, x, y, w, hh, 8, CARD);
		int ry = y + 6;
		for (Setting s : GeneralSettings.LIST) ry += drawSetting(g, s, x + 12, ry, w - 24, mx, my);
		return y + hh + 6;
	}

	private int drawThemes(GuiGraphics g, int mx, int my, int x, int y, int w) {
		for (int i = 0; i < Theme.ALL.length; i++) {
			Theme.T t = Theme.ALL[i];
			int h = 36;
			boolean sel = i == Math.floorMod(BrickConfig.theme, Theme.ALL.length);
			boolean hov = Draw.in(mx, my, x, y, w, h) && popup == null;
			if (sel) Draw.round(g, x - 1, y - 1, w + 2, h + 2, 9, Draw.alpha(t.a(), 0x90));
			Draw.round(g, x, y, w, h, 8, hov ? CARD_HOV : CARD);
			Draw.round(g, x + 10, y + 9, 18, 18, 9, t.a());
			Draw.round(g, x + 20, y + 9, 18, 18, 9, t.b());
			Fonts.draw(g, t.name(), x + 50, y + 13, TEXT);
			if (sel) Fonts.draw(g, "Selected", x + w - 12 - Fonts.width("Selected"), y + 13, t.a());
			final int idx = i;
			hit(x, y, w, h, (b, cx, cy) -> { BrickConfig.theme = idx; BrickConfig.save(); });
			y += h + 6;
		}
		return y;
	}

	private void sectionLabel(GuiGraphics g, String t, int x, int y) {
		Fonts.drawScaled(g, t, x, y, 0xFF5E5E70, 0.8f);
	}

	private int drawSocial(GuiGraphics g, int mx, int my, int x, int y, int w) {
		Minecraft mc = Minecraft.getInstance();
		sectionLabel(g, "FRIENDS  \u2022  combat modules never hit friends", x, y);
		y += 14;
		var friends = Friends.all();
		if (friends.isEmpty()) { Fonts.draw(g, "No friends yet. Add someone nearby below, or middle-click a player.", x, y + 2, DIM); y += 20; }
		for (String f : friends) {
			int h = 26;
			boolean hov = Draw.in(mx, my, x, y, w, h) && popup == null;
			Draw.round(g, x, y, w, h, 8, hov ? CARD_HOV : CARD);
			Draw.round(g, x + 8, y + 5, 16, 16, 8, Draw.alpha(Theme.c1(), 0xB0));
			Fonts.center(g, f.substring(0, 1).toUpperCase(), x + 16, y + 9, 0xFFFFFFFF);
			Fonts.draw(g, f, x + 32, y + 9, TEXT);
			Fonts.draw(g, "FRIEND  \u2022  click to remove", x + w - 12 - Fonts.width("FRIEND  \u2022  click to remove"), y + 9, Theme.c1());
			hit(x, y, w, h, (b, cx, cy) -> Friends.remove(f));
			y += h + 4;
		}
		y += 6;
		sectionLabel(g, "NEARBY PLAYERS", x, y);
		y += 14;
		int shown = 0;
		if (mc.level != null) {
			for (var pl : mc.level.players()) {
				String n = pl.getName().getString();
				if (pl == mc.player || Friends.is(n) || shown >= 8) continue;
				int h = 26;
				boolean hov = Draw.in(mx, my, x, y, w, h) && popup == null;
				Draw.round(g, x, y, w, h, 8, hov ? CARD_HOV : CARD);
				Fonts.draw(g, n, x + 12, y + 9, TEXT);
				Fonts.draw(g, "ADD", x + w - 12 - Fonts.width("ADD"), y + 9, Theme.c1());
				hit(x, y, w, h, (b, cx, cy) -> Friends.add(n));
				y += h + 4; shown++;
			}
		}
		if (shown == 0) { Fonts.draw(g, "Nobody else is around.", x, y + 2, DIM); y += 20; }

		y += 8;
		sectionLabel(g, "HOST WORLD  \u2022  share your singleplayer world on your network", x, y);
		y += 14;
		int hh = rowsHeight(HostWorld.LIST) + 12;
		Draw.round(g, x, y, w, hh, 8, CARD);
		int ry = y + 6;
		for (Setting s : HostWorld.LIST) ry += drawSetting(g, s, x + 12, ry, w - 24, mx, my);
		y += hh + 12;

		sectionLabel(g, "LINKS  \u2022  edit them in config/brickclient.json", x, y);
		y += 14;
		for (Map.Entry<String, String> e : BrickConfig.social.entrySet()) {
			int h = 34;
			String v = e.getValue();
			boolean set = !v.isEmpty();
			boolean hov = Draw.in(mx, my, x, y, w, h) && popup == null;
			Draw.round(g, x, y, w, h, 8, hov && set ? CARD_HOV : CARD);
			Fonts.draw(g, e.getKey(), x + 12, y + 6, TEXT);
			Fonts.draw(g, set ? Fonts.trim(v, w - 110) : "not set", x + 12, y + 18, set ? Theme.c1() : 0xFF5E5E70);
			if (set) {
				String lbl = System.currentTimeMillis() - flashAt < 1200 && flash.equals(e.getKey()) ? "Copied!" : "Click to copy";
				Fonts.draw(g, lbl, x + w - 12 - Fonts.width(lbl), y + 12, DIM);
				final String key = e.getKey();
				hit(x, y, w, h, (b, cx, cy) -> { mc.keyboardHandler.setClipboard(v); flash = key; flashAt = System.currentTimeMillis(); });
			}
			y += h + 5;
		}
		return y;
	}

	private int drawConfigs(GuiGraphics g, int mx, int my, int x, int y, int w) {
		boolean hov = Draw.in(mx, my, x, y, w, 30) && popup == null;
		Draw.round(g, x, y, w, 30, 8, Draw.alpha(Theme.c1(), hov ? 0x70 : 0x45));
		Fonts.center(g, "Save Current Setup As New Config", x + w / 2, y + 11, 0xFFFFFFFF);
		hit(x, y, w, 30, (b, cx, cy) -> { if (b == 0) BrickConfig.saveProfile(BrickConfig.nextProfileName()); });
		y += 38;
		Fonts.draw(g, "Click a config to load it  \u2022  right-click to delete", x, y, DIM);
		y += 16;
		var list = BrickConfig.profiles();
		if (list.isEmpty()) { Fonts.draw(g, "No saved configs yet.", x, y + 2, DIM); y += 20; }
		for (String n : list) {
			int h = 32;
			boolean hv = Draw.in(mx, my, x, y, w, h) && popup == null;
			Draw.round(g, x, y, w, h, 8, hv ? CARD_HOV : CARD);
			Fonts.draw(g, n, x + 12, y + 11, TEXT);
			Fonts.draw(g, "LOAD", x + w - 12 - Fonts.width("LOAD"), y + 11, Theme.c1());
			hit(x, y, w, h, (b, cx, cy) -> { if (b == 0) BrickConfig.loadProfile(n); else if (b == 1) BrickConfig.deleteProfile(n); });
			y += h + 5;
		}
		return y;
	}

	// ------------------------------------------------------------ setting rows
	private int settingH(Setting s) {
		if (!s.isVisible()) return 0;
		if (s instanceof Num) return 32;
		if (s instanceof Setting.Key) return 24;
		if (s instanceof Action) return 28;
		if (s instanceof Info) return 18;
		return 24;
	}

	private int rowsHeight(List<Setting> list) {
		int h = 0;
		for (Setting s : list) h += settingH(s);
		return h;
	}

	private int drawSetting(GuiGraphics g, Setting s, int x, int y, int w, int mx, int my) {
		int rh = settingH(s);
		if (rh == 0) return 0;
		if (s instanceof Bool b) {
			b.anim += ((b.value ? 1 : 0) - b.anim) * 0.3f;
			Fonts.draw(g, b.name, x, y + 5, TEXT);
			Draw.toggle(g, x + w - 26, y + 5, b.anim);
			hit(x, y, w, 24, (bt, cx, cy) -> { if (bt == 0) b.set(!b.value); });
		} else if (s instanceof Setting.Key k) {
			Fonts.draw(g, "Keybind", x, y + 5, TEXT);
			boolean listen = listening == k.owner;
			String cur = listen ? "press a key..." : Keys.name(k.owner.bind);
			int bw = Fonts.width(cur) + 18;
			Draw.round(g, x + w - bw, y + 2, bw, 18, 9, Draw.alpha(Theme.c1(), listen ? 0x90 : 0x40));
			Fonts.center(g, cur, x + w - bw / 2, y + 7, 0xFFFFFFFF);
			hit(x, y, w, 24, (bt, cx, cy) -> { if (bt == 0) listening = listen ? null : k.owner; else if (bt == 1) { k.owner.bind = -1; listening = null; BrickConfig.save(); } });
		} else if (s instanceof Num n) {
			Fonts.draw(g, n.name, x, y + 2, TEXT);
			String v = n.format();
			Fonts.draw(g, v, x + w - Fonts.width(v), y + 2, Theme.c1());
			int tx = x + 4, tw = w - 8, ty = y + 20;
			float f = n.fraction();
			int kx = tx + (int) (tw * f);
			Draw.round(g, x, ty, w, 4, 2, 0xFF2C2C38);
			Draw.round(g, x, ty, Math.max(4, kx - x), 4, 2, Theme.c1());
			Draw.round(g, kx - 4, ty - 2, 8, 8, 4, 0xFFFFFFFF);
			Drag d = (cx, cy) -> n.setFraction((cx - tx) / (double) tw);
			Hit h = hit(x, y + 14, w, 18, (bt, cx, cy) -> { if (bt == 0) d.on(cx, cy); });
			h.drag = d;
		} else if (s instanceof Mode m) {
			Fonts.draw(g, m.name, x, y + 5, TEXT);
			String cur = m.get();
			int bw = Math.max(86, Fonts.width(cur) + 40);
			int bx = x + w - bw;
			Draw.round(g, bx, y + 2, bw, 18, 9, 0xFF152033);
			Fonts.draw(g, "<", bx + 8, y + 7, DIM);
			Fonts.draw(g, ">", bx + bw - 8 - Fonts.width(">"), y + 7, DIM);
			Fonts.center(g, cur, bx + bw / 2, y + 7, 0xFFFFFFFF);
			hit(x, y, w, 24, (bt, cx, cy) -> m.next(bt == 1 ? -1 : (cx < bx + bw / 2.0 ? -1 : 1)));
		} else if (s instanceof Action a) {
			boolean hov = Draw.in(mx, my, x, y + 2, w, 22);
			Draw.round(g, x, y + 2, w, 22, 8, Draw.alpha(Theme.c1(), hov ? 0x70 : 0x40));
			Fonts.center(g, a.name, x + w / 2, y + 8, 0xFFFFFFFF);
			hit(x, y + 2, w, 22, (bt, cx, cy) -> { if (bt == 0) a.run.run(); });
		} else if (s instanceof Info i) {
			String t = i.name + ": " + i.text.get();
			Fonts.draw(g, Fonts.trim(t, w), x, y + 4, DIM);
		}
		return rh;
	}

	// ------------------------------------------------------------------ popup
	private void drawPopup(GuiGraphics g, int mx, int my) {
		int w = 250;
		int bodyH = rowsHeight(popup.settings);
		int maxBody = Math.max(60, Math.min(bodyH, Math.min(270, height - 70)));
		int h = maxBody + 46;
		int x = Math.max(6, Math.min(popX, width - w - 6));
		int y = Math.max(6, Math.min(popY, height - h - 6));
		popRect[0] = x; popRect[1] = y; popRect[2] = w; popRect[3] = h;

		Draw.glow(g, x, y, w, h, 12, Theme.c1(), 7, 1f);
		Draw.round(g, x - 1, y - 1, w + 2, h + 2, 13, Draw.alpha(Theme.c1(), 0x90));
		Draw.round(g, x, y, w, h, 12, 0xFF0E0818);
		hit(x, y, w, h, (b, cx, cy) -> {}); // absorbs clicks on the panel itself

		Fonts.drawScaled(g, popup.name, x + 14, y + 11, 0xFFFFFFFF, 1.2f);
		Fonts.draw(g, "Options", x + w - 14 - Fonts.width("Options"), y + 13, DIM);
		Draw.gradH(g, x + 14, y + 31, 30, 1, Theme.c1(), Theme.c2());
		g.fill(x + 44, y + 31, x + w - 14, y + 32, 0x14FFFFFF);

		int bx = x + 14, by = y + 40, bw = w - 28 - (bodyH > maxBody ? 8 : 0);
		popScroll = Math.max(0, Math.min(Math.max(0, bodyH - maxBody), popScroll));
		clip = new int[]{x + 6, by, x + w - 6, by + maxBody};
		g.enableScissor(clip[0], clip[1], clip[2], clip[3]);
		int ry = by - (int) popScroll;
		for (Setting s : popup.settings) ry += drawSetting(g, s, bx, ry, bw, mx, my);
		g.disableScissor();
		clip = null;

		if (bodyH > maxBody) {
			int th = Math.max(20, maxBody * maxBody / bodyH);
			int ty = by + (int) ((maxBody - th) * (popScroll / (bodyH - maxBody)));
			Draw.round(g, x + w - 12, by, 4, maxBody, 2, 0x18FFFFFF);
			Draw.round(g, x + w - 12, ty, 4, th, 2, Theme.c1());
		}
	}

	// ------------------------------------------------------------------ input
	@Override
	public boolean mouseClicked(MouseButtonEvent ev, boolean dbl) {
		double mx = ev.x(), my = ev.y();
		int b = ev.button();
		searchFocus = false;
		if (popup != null && !Draw.in(mx, my, popRect[0], popRect[1], popRect[2], popRect[3])) {
			popup = null;
			return true;
		}
		for (int i = hits.size() - 1; i >= 0; i--) {
			Hit h = hits.get(i);
			if (!h.contains(mx, my)) continue;
			if (h.click != null) h.click.on(b, mx, my);
			if (h.drag != null && b == 0) active = h;
			return true;
		}
		return super.mouseClicked(ev, dbl);
	}

	@Override
	public boolean mouseDragged(MouseButtonEvent ev, double dx, double dy) {
		if (active != null && active.drag != null) { active.drag.on(ev.x(), ev.y()); return true; }
		return super.mouseDragged(ev, dx, dy);
	}

	@Override
	public boolean mouseReleased(MouseButtonEvent ev) {
		if (active != null) { active = null; BrickConfig.save(); }
		return super.mouseReleased(ev);
	}

	@Override
	public boolean mouseScrolled(double mx, double my, double sx, double sy) {
		if (popup != null && Draw.in(mx, my, popRect[0], popRect[1], popRect[2], popRect[3])) {
			popScroll -= (float) (sy * 24);
			return true;
		}
		scrollTarget[page.ordinal()] -= (float) (sy * 28);
		return true;
	}

	@Override
	public boolean keyPressed(KeyEvent ev) {
		if (listening != null) {
			int k = ev.key();
			listening.bind = (k == GLFW.GLFW_KEY_ESCAPE || k == GLFW.GLFW_KEY_BACKSPACE) ? -1 : k;
			listening = null; BrickConfig.save();
			return true;
		}
		if (ev.key() == GLFW.GLFW_KEY_RIGHT_SHIFT) {
			if (System.currentTimeMillis() - openedAt > 500) onClose();
			return true;
		}
		if (searchFocus) {
			int k = ev.key();
			if (k == GLFW.GLFW_KEY_BACKSPACE) { if (!search.isEmpty()) search = search.substring(0, search.length() - 1); }
			else if (k == GLFW.GLFW_KEY_ESCAPE) { search = ""; searchFocus = false; }
			else if (k == GLFW.GLFW_KEY_ENTER || k == GLFW.GLFW_KEY_KP_ENTER) searchFocus = false;
			return true;
		}
		if (ev.key() == GLFW.GLFW_KEY_ESCAPE && popup != null) { popup = null; return true; }
		return super.keyPressed(ev);
	}

	@Override
	public boolean charTyped(CharacterEvent ev) {
		if (searchFocus && ev.codepoint() >= 32 && search.length() < 24) { search += new String(Character.toChars(ev.codepoint())); return true; }
		return super.charTyped(ev);
	}

	@Override
	public void onClose() { BrickConfig.save(); super.onClose(); }
}
