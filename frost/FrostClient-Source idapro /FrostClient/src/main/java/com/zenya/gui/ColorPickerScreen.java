package com.zenya.gui;

import com.zenya.module.modules.client.ZenyaPlus;
import com.zenya.setting.Setting;
import com.zenya.utils.ZenyaFont;
import com.zenya.utils.renderer.RenderUtil;
import net.minecraft.client.gui.Click;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.input.KeyInput;
import net.minecraft.text.Text;
import org.lwjgl.glfw.GLFW;

import java.awt.*;

/**
 * Transactional V2 color editor used by every color setting.
 */
public final class ColorPickerScreen extends Screen {
    private static final int W = 300;
    private static final int H = 238;
    private static final int PANEL = 0xFF080E17;
    private static final int SURFACE = 0xFF0D1622;
    private static final int BORDER = 0xFF214866;
    private static final int TEXT = 0xFFF2F6FA;
    private static final int MUTED = 0xFF7E8B9E;
    /** Preserve a small dark edge without turning half the picker black. */
    private static final float MIN_PICKER_BRIGHTNESS = 0.18f;

    private final Screen parent;
    private final Setting<Color> setting;
    private final Color original;
    private float hue;
    private float saturation;
    private float brightness;
    private int alpha;
    private Drag drag = Drag.NONE;

    public ColorPickerScreen(Screen parent, Setting<Color> setting) {
        super(Text.literal("Color"));
        this.parent = parent;
        this.setting = setting;
        this.original = setting.getValue();
        float[] hsb = Color.RGBtoHSB(original.getRed(), original.getGreen(), original.getBlue(), null);
        hue = hsb[0];
        saturation = hsb[1];
        brightness = hsb[2];
        alpha = original.getAlpha();
    }

    private static boolean hit(double mx, double my, int x, int y, int w, int h) {
        return mx >= x && mx <= x + w && my >= y && my <= y + h;
    }

    private static float clamp(float value) {
        return Math.max(0, Math.min(1, value));
    }

    @Override
    public boolean shouldPause() {
        return false;
    }

    @Override
    public void renderBackground(DrawContext context, int mouseX, int mouseY, float delta) {
    }

    @Override
    public void render(DrawContext ctx, int mx, int my, float delta) {
        int x = (width - W) / 2;
        int y = (height - H) / 2;
        int accent = ZenyaPlus.getAccentARGB();
        RenderUtil.drawRoundedRect(ctx, x, y, W, H, 14f, PANEL, false);
        RenderUtil.drawOutline(ctx, x, y, W, H, 14f, 1f, BORDER, false);
        ZenyaFont.drawHeading(ctx, textRenderer, setting.getDisplayName(), x + 16, y + 13, TEXT);
        ZenyaFont.drawDetail(ctx, textRenderer, "COLOR EDITOR", x + 16, y + 33, MUTED);
        RenderUtil.drawRoundedRect(ctx, x + W - 50, y + 14, 34, 24, 7f, current().getRGB(), false);

        int svX = x + 16, svY = y + 54, svW = W - 32, svH = 100;
        for (int i = 0; i < 48; i++) {
            float sx = i / 47f;
            int top = Color.HSBtoRGB(hue, sx, 1f);
            int bottom = Color.HSBtoRGB(hue, sx, MIN_PICKER_BRIGHTNESS);
            RenderUtil.drawRoundedRect(ctx, svX + i * svW / 48f, svY, svW / 48f + 1, svH,
                    i == 0 ? 7f : 0f, i == 47 ? 7f : 0f, i == 47 ? 7f : 0f, i == 0 ? 7f : 0f,
                    false, top, top, bottom, bottom);
        }
        float px = svX + saturation * svW;
        float py = svY + (1f - pickerBrightness(brightness)) * svH;
        RenderUtil.drawRoundedRect(ctx, px - 4, py - 4, 8, 8, 4f, 0xFFFFFFFF, false);
        RenderUtil.drawOutline(ctx, px - 4, py - 4, 8, 8, 4f, 1f, 0xFF111111, false);

        int hueY = y + 165;
        for (int i = 0; i < 48; i++) {
            int c = Color.HSBtoRGB(i / 47f, 1f, 1f);
            RenderUtil.drawRoundedRect(ctx, svX + i * svW / 48f, hueY, svW / 48f + 1, 8, 0f, c, false);
        }
        RenderUtil.drawRoundedRect(ctx, svX + hue * svW - 2, hueY - 2, 4, 12, 2f, 0xFFFFFFFF, false);
        int alphaY = y + 182;
        Color rgb = current();
        for (int i = 0; i < 48; i++) {
            int a = Math.round(i / 47f * 255);
            int c = (a << 24) | (rgb.getRGB() & 0xFFFFFF);
            RenderUtil.drawRoundedRect(ctx, svX + i * svW / 48f, alphaY, svW / 48f + 1, 8, 0f, c, false);
        }
        RenderUtil.drawRoundedRect(ctx, svX + alpha / 255f * svW - 2, alphaY - 2, 4, 12, 2f, 0xFFFFFFFF, false);

        int saveX = x + W - 82, buttonY = y + H - 34;
        button(ctx, x + 16, buttonY, 66, 22, "Cancel", false, mx, my, accent);
        button(ctx, saveX, buttonY, 66, 22, "Save", true, mx, my, accent);
        ctx.drawDeferredElements();
    }

    private void button(DrawContext ctx, int x, int y, int w, int h, String label, boolean primary, int mx, int my, int accent) {
        boolean hover = hit(mx, my, x, y, w, h);
        RenderUtil.drawRoundedRect(ctx, x, y, w, h, 7f, primary ? accent : (hover ? 0x74172333 : SURFACE), false);
        if (!primary) RenderUtil.drawOutline(ctx, x, y, w, h, 7f, 1f, BORDER, false);
        ZenyaFont.drawCentered(ctx, textRenderer, label, x + w / 2, y + 8, primary ? 0xFFFFFFFF : TEXT, false);
    }

    @Override
    public boolean mouseClicked(Click click, boolean doubled) {
        int x = (width - W) / 2, y = (height - H) / 2;
        int mx = (int) click.x(), my = (int) click.y();
        if (click.button() != GLFW.GLFW_MOUSE_BUTTON_LEFT) return true;
        if (hit(mx, my, x + 16, y + 54, W - 32, 100)) {
            drag = Drag.SV;
            update(mx, my);
            return true;
        }
        if (hit(mx, my, x + 16, y + 165, W - 32, 8)) {
            drag = Drag.HUE;
            update(mx, my);
            return true;
        }
        if (hit(mx, my, x + 16, y + 182, W - 32, 8)) {
            drag = Drag.ALPHA;
            update(mx, my);
            return true;
        }
        if (hit(mx, my, x + 16, y + H - 34, 66, 22)) {
            setting.setValue(original);
            close();
            return true;
        }
        if (hit(mx, my, x + W - 82, y + H - 34, 66, 22)) {
            setting.setValue(current());
            close();
            return true;
        }
        return true;
    }

    @Override
    public boolean mouseDragged(Click click, double dx, double dy) {
        if (drag != Drag.NONE) {
            update(click.x(), click.y());
            return true;
        }
        return super.mouseDragged(click, dx, dy);
    }

    @Override
    public boolean mouseReleased(Click click) {
        drag = Drag.NONE;
        return true;
    }

    private void update(double mx, double my) {
        int x = (width - W) / 2, y = (height - H) / 2;
        if (drag == Drag.SV) {
            saturation = clamp((float) ((mx - x - 16) / (W - 32)));
            brightness = fromPickerBrightness(1f - clamp((float) ((my - y - 54) / 100)));
        } else if (drag == Drag.HUE) hue = clamp((float) ((mx - x - 16) / (W - 32)));
        else if (drag == Drag.ALPHA) alpha = Math.round(clamp((float) ((mx - x - 16) / (W - 32))) * 255);
    }

    private Color current() {
        int rgb = Color.HSBtoRGB(hue, saturation, brightness);
        return new Color((rgb >> 16) & 255, (rgb >> 8) & 255, rgb & 255, alpha);
    }

    private static float pickerBrightness(float realBrightness) {
        return clamp((clamp(realBrightness) - MIN_PICKER_BRIGHTNESS) / (1f - MIN_PICKER_BRIGHTNESS));
    }

    private static float fromPickerBrightness(float pickerBrightness) {
        return MIN_PICKER_BRIGHTNESS + clamp(pickerBrightness) * (1f - MIN_PICKER_BRIGHTNESS);
    }

    @Override
    public boolean keyPressed(KeyInput input) {
        if (input.isEscape()) {
            setting.setValue(original);
            close();
            return true;
        }
        return super.keyPressed(input);
    }

    @Override
    public void close() {
        if (client != null) client.setScreen(parent);
    }

    private enum Drag {NONE, SV, HUE, ALPHA}
}
