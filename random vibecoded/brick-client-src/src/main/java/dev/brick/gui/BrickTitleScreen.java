package dev.brick.gui;

import dev.brick.module.ModuleManager;
import dev.brick.util.Draw;
import dev.brick.util.Fonts;
import dev.brick.util.ImageManager;
import dev.brick.util.Theme;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.multiplayer.JoinMultiplayerScreen;
import net.minecraft.client.gui.screens.options.OptionsScreen;
import net.minecraft.client.gui.screens.worldselection.SelectWorldScreen;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.network.chat.Component;

import java.util.List;

public class BrickTitleScreen extends Screen {
	private record Btn(String label, Runnable run) {}
	private List<Btn> buttons = List.of();
	private static final int BW = 220, BH = 24, GAP = 8;

	public BrickTitleScreen() { super(Component.literal("Brick Client")); }

	@Override public boolean shouldCloseOnEsc() { return false; }
	@Override public boolean isPauseScreen() { return false; }

	@Override
	protected void init() {
		Minecraft mc = Minecraft.getInstance();
		buttons = List.of(
			new Btn("Singleplayer", () -> mc.setScreen(new SelectWorldScreen(this))),
			new Btn("Multiplayer", () -> mc.setScreen(new JoinMultiplayerScreen(this))),
			new Btn("Options", () -> mc.setScreen(new OptionsScreen(this, mc.options))),
			new Btn("Quit", mc::stop));
	}

	private int top() { return Math.max(height / 2 - 6, 110); }

	@Override
	public void render(GuiGraphics g, int mx, int my, float pt) {
		var sky = ModuleManager.SKY_IMAGE;
		boolean useImg = sky != null && sky.enabled && sky.title.value && ImageManager.has();
		if (useImg) {
			ImageManager.drawCover(g, width, height);
			g.fill(0, 0, width, height, Draw.alpha(0x000000, (int) (sky.dim.value * 255)));
		} else {
			g.fillGradient(0, 0, width, height, 0xFF09090F, Draw.lerp(0xFF09090F, Theme.c1(), 0.30f));
			Draw.glow(g, width / 2 - 80, height / 4, 160, 60, 30, Theme.c2(), 14, 0.7f);
		}

		float scale = 4f;
		String title = "Brick Client";
		int tw = (int) (Fonts.width(title) * scale);
		int tx = (width - tw) / 2, ty = Math.max(24, top() - 90);
		Fonts.drawScaled(g, title, tx + 2, ty + 2, 0x66000000, scale);
		Fonts.drawScaled(g, title, tx, ty, 0xFFFFFFFF, scale);
		Draw.gradH(g, tx, ty + (int) (11 * scale) + 6, tw, 2, Theme.c1(), Theme.c2());

		if (GeneralSettings.SHOW_BETA.value) {
			int bw = Fonts.width("BETA") + 12, bx = tx + tw + 8;
			Draw.glow(g, bx, ty + 2, bw, 15, 7.5f, Theme.c1(), 4, 0.8f);
			Draw.round(g, bx, ty + 2, bw, 15, 7.5f, Draw.alpha(Theme.c1(), 0xE0));
			Fonts.draw(g, "BETA", bx + 6, ty + 5, 0xFFFFFFFF);
		}

		int x = (width - BW) / 2, y = top();
		for (Btn b : buttons) {
			boolean hov = Draw.in(mx, my, x, y, BW, BH);
			if (hov) Draw.glow(g, x, y, BW, BH, 9, Theme.c1(), 4, 0.9f);
			Draw.round(g, x, y, BW, BH, 9, hov ? Draw.alpha(Theme.c1(), 0xB0) : 0xC0121218);
			Draw.round(g, x, y, BW, BH, 9, hov ? 0x00000000 : 0x10FFFFFF);
			Fonts.center(g, b.label, width / 2, y + 8, 0xFFFFFFFF);
			y += BH + GAP;
		}

		Fonts.draw(g, "Brick Client Beta  \u2022  Minecraft 1.21.11", 8, height - 14, 0xAAFFFFFF);
		String hint = "Right Shift opens the menu in-game";
		Fonts.draw(g, hint, width - 8 - Fonts.width(hint), height - 14, 0xAAFFFFFF);
	}

	@Override
	public boolean mouseClicked(MouseButtonEvent ev, boolean dbl) {
		if (ev.button() == 0) {
			int x = (width - BW) / 2, y = top();
			for (Btn b : buttons) {
				if (Draw.in(ev.x(), ev.y(), x, y, BW, BH)) { b.run.run(); return true; }
				y += BH + GAP;
			}
		}
		return super.mouseClicked(ev, dbl);
	}
}
